# Playlist

## 1. What the program does

This program is the core of a small music app with three classes: Artist, Song and Playlist.
A song belongs to one artist and counts how many times it was played and liked.
A playlist keeps songs in a fixed order, and the same song can be in several playlists.
Missing or impossible values are stored as unknown, so bad input does not crash the program.

![Class diagram](docs/classes.png)

## 2. How to compile and run

Java 17 or newer is required. Run these commands in the project folder:

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main output

![Main output, part 1](docs/screenshots/main-1.png)
![Main output, part 2](docs/screenshots/main-2.png)

### Tests

![All tests passing](docs/screenshots/tests.png)

## 3. Questions

### Why may getArtist() return the object itself, while getSongs() must return a new array?

getArtist() can return the original Artist object because Artist is immutable: its fields are final and it has no setters. This means other code cannot change the artist through the returned object. getSongs() must return a new array because arrays can be changed. If the playlist returned its internal array, other code could change the playlist by replacing, removing or rearranging its songs.

### Why is the link between Playlist and Song an aggregation?

The link between Playlist and Song is an aggregation because a Song can exist without a Playlist. The same Song object can also be added to more than one playlist. Deleting or changing a playlist does not mean that the Song itself must be deleted.

### One bug I met and how I fixed it

I had a Git problem when I tried to create a commit. I entered `git commit`, but Git showed `Author identity unknown`, and the push did not work either. The reason was that Git did not know my name and email address, so the commit was not created. I fixed this by setting them with `git config --global user.name` and `git config --global user.email`. After that, I ran `git commit` again and then `git push`.

## 4. AI use

Tool: Claude (Anthropic).

Used for: explaining how to write the Java code, giving guidance on the class diagram and README, and helping with Git.
