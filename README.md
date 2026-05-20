# Java 2D Game Engine

A component-based 2D game engine built in Java, implementing core game engine patterns: a game loop, object lifecycle management, collision detection between geometric shapes, and an input event system.

## Architecture

### Core Classes

| Class / Interface | Role |
|---|---|
| `GameEngine` | Main engine — manages active/disabled objects, runs the game loop, detects collisions |
| `GameEngineSingleton` | Global state (score, game-over flag, win flag) — accessed across all components |
| `GameObject` | Base entity — holds a `Transform`, `ICollider`, and `IBehaviour` |
| `Transform` | Spatial data: position (`Ponto`), rotation, scale, layer |
| `ITransform` | Interface for transform operations |

### Collision System

| Class | Shape |
|---|---|
| `CircleCollider` | Circle-circle and circle-polygon intersection |
| `PolygonCollider` | Convex polygon collision via SAT or AABB |
| `Collider` | Base collider |
| `ICollider` | Collision interface |
| `IShape` | Shape geometry interface |

### Behaviour & Input

| Interface | Description |
|---|---|
| `IBehaviour` | Lifecycle hooks: `onEnabled`, `onDisabled`, `onUpdate(dt, input)`, `onCollision(list)`, `onDestroy` |
| `IInputEvent` | Input abstraction passed into `onUpdate` |

### Geometry

| Class | Description |
|---|---|
| `Ponto` | 2D point / vector |
| `SegmentoReta` | Line segment — used for collision math |

## Game Loop

```java
GameEngine engine = new GameEngine();
engine.addEnabled(gameObject, new double[]{dx, dy, dlayer, drot, dscale});
engine.run(frames, inputEvent);
```

Each call to `run(frames, input)`:
1. Applies movement vectors to all active objects
2. Calls `onUpdate` on each active object's behaviour
3. Detects pairwise collisions (same layer only) and triggers `onCollision`

## How to Compile

```bash
javac src/*.java -d out
```

## Project Structure

```
src/
├── GameEngine.java
├── GameEngineSingleton.java
├── GameObject.java
├── Transform.java  /  ITransform.java
├── CircleCollider.java  /  PolygonCollider.java  /  Collider.java  /  ICollider.java
├── IBehaviour.java
├── IInputEvent.java
├── IGameObject.java
├── Ponto.java
├── SegmentoReta.java
└── IShape.java
```

## Tech Stack

- **Java** — no external dependencies
