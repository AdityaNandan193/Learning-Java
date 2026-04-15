# Learning-Java

JVM stands for Java Virtual Machine.

It is the software layer that runs Java bytecode (the .class files produced by the Java compiler).  
In simple terms:

1. We write Java code(extension -- .java).
2. Java compiler(javac) turns it into bytecode(extension -- .class).
3. JVM executes that bytecode on your machine.

Why it matters:
1. Platform independence: same Java program can run on Windows, Linux, macOS, etc. (if a JVM exists there).
2. Memory management: JVM handles garbage collection.
3. Runtime features: class loading, security checks, and performance optimizations (JIT compilation).

So, devices do not literally have a built-in JVM by default, but they can run Java programs if a JVM is installed or embedded.

JRE stands for Java Runtime Environment.

It is the package you need to run Java programs, and it includes:

1. JVM (Java Virtual Machine) to execute Java bytecode
2. Core Java libraries (classes like String, Math, collections, etc.)
3. Supporting runtime files/config needed by Java apps

Quick difference:

1. JRE: run Java programs
2. JDK: develop and run Java programs (JDK = JRE + jvm + compiler/tools like javac)

So, if you only want to run Java apps, JRE is enough. If you want to write and compile Java code, use JDK.

In Java, data types are mainly of 2 kinds:

Primitive data types
Non-primitive (reference) data types
Primitive data types (8 total):

byte: 8-bit integer
short: 16-bit integer
int: 32-bit integer
long: 64-bit integer (it will always be written as long num = 944l)
float: 32-bit decimal 
double: 64-bit decimal
char: single Unicode character -- 2 bytes
boolean: true or false (and not at all 0 or 1 , in java it is only true or false )

** in java by default double is used for eg.
float num = 9.8 will give error to solve we have explicity specify that 
float num = 9.8f



Non-primitive/reference types:

String
Arrays
Classes/Objects
Interfaces
Enums
Quick tip:
Use primitive types for simple values (number, character, true/false), and reference types for complex data structures and objects

javac arithmetic.java    # Compiles to arithmetic.class
java arithmetic          # Runs the program (note: no .class extension)



In Java, memory is mainly split into two big areas: **Stack** and **Heap**.

1. **Stack memory**
- Used for: method calls and local variables.
- Each time a method runs, Java creates a **stack frame** for it.
- That frame stores things like:
  - primitive locals (`int`, `double`, `boolean`)
  - references (addresses) to objects
- When the method finishes, that frame is removed automatically.

Think of stack like a pile of plates: last plate added is first removed (LIFO).

2. **Heap memory**
- Used for: **objects** and arrays created with `new`.
- Shared by all methods/threads (with proper access).
- Objects stay there until no code references them anymore.
- Java’s **Garbage Collector (GC)** frees unused heap objects automatically.

Think of heap like a storage room where objects live longer and can be shared.

---

### Quick comparison

1. Stack is fast, smaller, automatic cleanup when method ends.  
2. Heap is larger, stores objects, cleanup by GC (not immediately predictable).  
3. Stack holds local data + object references; heap holds actual object data.

---

### Small Java example

```java
void demo() {
    int x = 10;              // stack
    String s = new String("Hi"); // reference `s` on stack, String object on heap
}
```

- `x` is in stack frame of `demo`.
- `s` (reference) is in stack.
- actual `"Hi"` object is in heap.
- when `demo()` ends, `x` and `s` disappear from stack.
- heap object is later garbage-collected if no references remain.

---

If you want, I can also explain this with a diagram and show how **StackOverflowError** and **OutOfMemoryError** relate to stack vs heap.


IN JAVA  WE USE NAMING CONVENTIONS LIKE BELOW :- 

for names of class or interface -- start with capital letter e.g class Calculator

for name of varibles and methods -- use small letter 
void show, marks etc

for constants -- use complete capital letters eg. PIE

and for adding two words use camel casing like below :-
showMyMarks etc...
