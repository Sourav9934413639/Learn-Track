## JVM Basics

### 1. What is JDK?

**JDK (Java Development Kit)** is a software package used to develop Java applications.

It includes:

* Java Compiler (javac)
* Java Runtime Environment (JRE)
* Development tools and libraries

Developers use JDK to write, compile, and run Java programs.

---

### 2. What is JRE?

**JRE (Java Runtime Environment)** provides the environment required to run Java applications.

It contains:

* JVM
* Core Java libraries

JRE allows users to execute Java programs but does not include development tools.

---

### 3. What is JVM?

**JVM (Java Virtual Machine)** is the engine that runs Java programs.

Responsibilities of JVM:

* Loads bytecode
* Verifies code safety
* Converts bytecode into machine code
* Executes the program

Each operating system has its own JVM implementation.

---

### 4. What is Bytecode?

When a Java program is compiled, it is not converted directly into machine language.

Instead, the Java compiler converts source code (`.java`) into **bytecode (`.class`)**.

Bytecode is platform-independent and can run on any system that has a JVM.

---

### 5. Write Once, Run Anywhere (WORA)

Java follows the principle **"Write Once, Run Anywhere"**.

A developer writes Java code once and compiles it into bytecode. This bytecode can run on any operating system such as Windows, Linux, or macOS, provided a JVM is installed.

Because JVM converts bytecode into system-specific machine code at runtime, Java programs become highly portable across platforms,i.e., it is platform independent.
