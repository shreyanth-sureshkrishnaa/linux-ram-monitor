# Linux RAM Monitor

A simple, modular, high-performance system memory monitor built for Linux.

Displays RAM Usage %, Used RAM in MB, and Total RAM in MB, every second.

## Project Architecture

* **`SystemStats.java`**: The Service Layer. Interfaces directly with the Linux `/proc` filesystem to retrieve raw memory metrics.

* **`MonitorGUI.java`**: The Presentation Layer. Implements a JavaFX-based UI with dark-theme styling and real-time polling.

* **`App.java`**: The Entry Point. Orchestrates the application lifecycle.

## Prerequisites

Ensure the OpenJFX modules are installed on your system.

## Compilation

Ensure the bin directory exists

```bash
mkdir -p bin
```

```bash
javac --module-path /usr/share/java/java-openjfx/ \
      --add-modules javafx.controls,javafx.fxml,javafx.graphics \
      -d bin \
      src/*.java
```

## Execution

Run the application by pointing the JVM to both the module path and the native library path:

```bash
java --module-path /usr/share/java/java-openjfx/ \
     --add-modules javafx.controls,javafx.graphics \
     -Djava.library.path=/usr/lib/java-openjfx/ \
     -cp bin \
     App
```
