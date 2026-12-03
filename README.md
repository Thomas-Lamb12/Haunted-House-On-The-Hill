# Haunted-House-On-The-Hill
A Horror RPG made in NetBeans Java
This RPG follows the protagonist as they happen upon a strange mansion in the woods after their car broke down.

Install a Java JDK. Java 17 is the version used for the Windows smoke test.

On Windows, double-click `run.bat` or run it from the project folder in Command Prompt. The launcher uses `JAVA_HOME` or the Java executables on `PATH`.

```bat
run.bat
```

On macOS or Linux, run:

```sh
./run.sh
```

Or run `hauntedhousehill.HauntedHouseHill` in NetBeans. Click **Start**, choose a class, then click **Continue** after reading the story. Use **Attack** or one of your class skills in battle. If you lose, **Keep Going** returns you to the title screen.

Run the game flow test on a desktop with a graphical display. On Windows, use `run.bat --test`. On macOS or Linux, use:

```sh
build=$(mktemp -d)
javac -encoding UTF-8 -d "$build" ./*.java tests/GameFlowTest.java
java -cp "$build" hauntedhousehill.GameFlowTest
```

This project was developed by Christian Murphy, Bidhan Bhandari, and Thomas Lamb.
