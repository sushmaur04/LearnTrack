# JVM, JRE, JDK, and Bytecode

## JDK

The Java Development Kit (JDK) is the complete development environment. It includes tools used to compile and run Java applications, such as `javac` and `java`.

## JRE

The Java Runtime Environment (JRE) provides libraries and runtime components needed to execute Java applications. A JDK normally includes the JRE components required for development.

## JVM

The Java Virtual Machine (JVM) executes Java bytecode. It manages runtime services such as memory and provides the execution environment for Java programs.

## Bytecode

The Java compiler converts `.java` source code into platform-independent `.class` files containing bytecode. The JVM reads this bytecode and executes it on the current operating system.

## Write Once, Run Anywhere

Java source code is compiled once into bytecode instead of native machine code for a specific platform. Any device with a compatible JVM can execute that bytecode.

Java is therefore highly portable, although applications still depend on a suitable JVM and must handle platform-specific resources correctly.

## Compilation Flow

```text
.java source code
       |
       | javac
       v
.class bytecode
       |
       | JVM
       v
Program execution
```
