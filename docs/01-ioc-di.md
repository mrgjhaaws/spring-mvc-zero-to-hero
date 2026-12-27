# Step 1: Inversion of Control and Dependency Injection

## Problem

```java
private Vehicle vehicle = new Bike();   // VehicleService is stuck with Bike
```

The class chooses its own dependency. Changing it means editing and recompiling.

## Idea

The class only declares what it needs. The Spring container creates objects and hands them over.
*"Don't call us, we'll call you."*

```mermaid
flowchart LR
  X[step01-beans.xml] --> C[Spring IoC container]
  P[Car / Bike / VehicleService] --> C
  C --> O[Wired VehicleService]
```

## Files
- `Vehicle` (interface), `Car`, `Bike` (implementations)
- `VehicleService`: has `setVehicle(...)`
- `step01-beans.xml`: says which vehicle to inject
- `VehicleApp`: starts the container and asks for the bean

## Run
**01 DI**. Output:
```
driving a car
```

## Key lines
| Line | Meaning |
|------|---------|
| `<bean id class>` | create and manage one object |
| `<property name="vehicle" ref="car"/>` | call `setVehicle(car)` |
| `getBean("vehicleService", VehicleService.class)` | fetch it, no cast needed |

## Setter vs constructor injection
| | Setter | Constructor |
|---|---|---|
| XML | `<property>` | `<constructor-arg>` |
| Use for | optional dependencies | mandatory dependencies |
| Field can be `final` | no | yes |

`BeanFactory` is the basic container. `ApplicationContext` extends it with events, messages and web support; use it.

## Exercise
1. Make the service drive a bike without touching Java.
2. Add a `Truck` and inject it.
3. Convert `VehicleService` to constructor injection.
