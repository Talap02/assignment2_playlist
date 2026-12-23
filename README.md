# Assignment 2: Playlist

## 1. Overview & Class Diagram
This Java program models the core of a music streaming application using object-oriented programming principles, focusing on encapsulation and object relationships. An `Artist` is an immutable object whose name, genre, and debut year are validated upon creation and cannot be modified afterward. A `Song` belongs to one `Artist` (association), stores its title and duration, and tracks its play and like counts (ensuring at most one like per play). A `Playlist` manages an ordered collection of songs using a fixed-size array (aggregation), allowing the same `Song` object to be shared across multiple playlists simultaneously without duplicating it. All classes validate input parameters so invalid data never crashes the program.

![UML Class Diagram](docs/Classes_diagram.jpg)

## 2. How to Compile and Run
Open a terminal in the root directory of the repository (`assignment2-playlist`) and run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Screenshots

#### Main Output
![Main Output](docs/screenshots/Class_Main.png)

#### LabTests Output
![LabTests Output](docs/screenshots/Class_LabTests.png)

## 3. Reflection & Design Questions

* **Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
  `Artist` is completely immutable: all of its fields (`name`, `genre`, `debutYear`) are `private final`, and it has no setters. Because external code cannot modify an `Artist` object after it is created, returning the reference directly from `getArtist()` is completely safe. In contrast, a Java array (`Song[]`) is mutable even when the field itself is `final`—if `getSongs()` returned the internal array directly, external code could write `playlist.getSongs()[0] = null;` and corrupt the playlist's internal state. Returning a new array copy (`new Song[count]`) protects the playlist's encapsulation while still giving callers access to the same `Song` objects.

* **Why is the link between `Playlist` and `Song` an aggregation?**
  In aggregation, one object holds references to other objects, but those objects have an independent lifecycle and can exist on their own. In this project, a `Song` can be created before a `Playlist` exists, can belong to multiple playlists at the same time (sharing the exact same play and like counts), and continues to exist even if it is removed from a playlist.

* **One bug I encountered and how I fixed it:**
  While writing `Playlist.java`, I initially forgot to use `else if` when validating `capacity` in the constructor and wrote two separate `if` statements (`if (capacity < 1)` followed by `if (capacity > 100) ... else`). When `capacity` was below `1`, Java tried to initialize the `final` array `songs` twice, causing a compiler error. I also accidentally declared `mostPlayedSong` as `String` instead of `Song` in `mostPlayed()`. I fixed both issues by chaining the capacity check with `else if` and correcting the variable type to `Song`.

## 4. AI Use
I used **Gemini** as a learning and documentation assistant during this assignment. Specifically, Gemini was used to:
* Clarify the assignment specification, encapsulation rules (`final` fields, defensive copying, and validation logic), and Git/GitHub workflow.
* Review my code for syntax and logic bugs (such as constructor validation, `moveUp()` index swapping, duplicate checking in `add()`, and `mostPlayed()`).
* Help structure and draft the text for this `README.md` file.

IDE AI code completion was turned off while working on this project.
