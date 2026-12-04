# Setup Instructions

## JDK Information

- JDK version used: JDK 17
- IDE: IntelliJ IDEA
- Project type: Plain Java project

Confirm the installation by opening a terminal and running:

```text
java -version
javac -version
```

Both commands should display JDK 17 or another compatible Java version.

## Run in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Select **Open** and choose the `LearnTrack` project folder.
3. Open `src/com/airtribe/learntrack/ui/Main.java`.
4. Click the Run icon beside the `main` method.

## Hello World Check

Create a Java file containing:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile and run it from a terminal:

```text
javac HelloWorld.java
java HelloWorld
```

The expected output is:

```text
Hello, World!
```

## Compile LearnTrack

Open a terminal in the project root:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter "*.java" -Path src | ForEach-Object { $_.FullName })
```

Run the application:

```text
java -cp out com.airtribe.learntrack.ui.Main
```
