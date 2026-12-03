# Haunted-House-On-The-Hill
A Horror RPG made in NetBeans Java
This RPG follows the protagonist as they happen upon a strange mansion in the woods after their car broke down.
Run with a JDK installed:

```sh
./run.sh
```

Or run `hauntedhousehill.HauntedHouseHill` in NetBeans. Click **Start**, choose a class, then click **Continue** after reading the story. Use **Attack** or one of your class skills in battle. If you lose, **Keep Going** returns you to the title screen.

Run the game flow test on a desktop with a graphical display:

```sh
build=$(mktemp -d)
javac -d "$build" ./*.java tests/GameFlowTest.java
java -cp "$build" hauntedhousehill.GameFlowTest
```

This project was developed by Christian Murphy, Bidhan Bhandari, and Thomas Lamb.
