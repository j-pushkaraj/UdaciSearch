package com.udacity.webcrawler.profiler;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

/**
 * A method interceptor that checks whether {@link Method}s are annotated with the {@link Profiled}
 * annotation. If they are, the method interceptor records how long the method invocation took.
 */
final class ProfilingMethodInterceptor implements InvocationHandler {

  private final Clock clock;
  final Object delegate;
  private final ProfilingState state;

  ProfilingMethodInterceptor(Clock clock, Object delegate, ProfilingState state) {
    this.clock = Objects.requireNonNull(clock);
    this.delegate = Objects.requireNonNull(delegate);
    this.state = Objects.requireNonNull(state);
  }

  @Override
  public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
    // Specially handle equals(Object)
    if (method.getDeclaringClass().equals(Object.class) && method.getName().equals("equals")) {
      Object other = (args == null || args.length == 0) ? null : args[0];
      if (other == null) {
        return false;
      }
      if (java.lang.reflect.Proxy.isProxyClass(other.getClass())) {
        InvocationHandler handler = java.lang.reflect.Proxy.getInvocationHandler(other);
        if (handler instanceof ProfilingMethodInterceptor) {
          return this.delegate.equals(((ProfilingMethodInterceptor) handler).delegate);
        }
      }
      return this.delegate.equals(other);
    }

    // Specially handle hashCode()
    if (method.getName().equals("hashCode") && method.getParameterCount() == 0) {
      return delegate.hashCode();
    }

    // Specially handle toString()
    if (method.getName().equals("toString") && method.getParameterCount() == 0) {
      return delegate.toString();
    }

    // Check if the method is annotated with @Profiled (either in the interface or implementation class)
    boolean isProfiled = method.isAnnotationPresent(Profiled.class);
    if (!isProfiled) {
      try {
        Method delegateMethod = delegate.getClass().getMethod(method.getName(), method.getParameterTypes());
        isProfiled = delegateMethod.isAnnotationPresent(Profiled.class);
      } catch (NoSuchMethodException ignored) {
      }
    }

    Instant start = null;
    if (isProfiled) {
      start = clock.instant();
    }

    try {
      return method.invoke(delegate, args);
    } catch (InvocationTargetException e) {
      throw e.getCause();
    } catch (IllegalAccessException e) {
      throw new RuntimeException(e);
    } finally {
      if (isProfiled && start != null) {
        Instant end = clock.instant();
        state.record(delegate.getClass(), method, Duration.between(start, end));
      }
    }
  }
}
