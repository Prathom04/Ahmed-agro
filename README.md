## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).

---

Video background setup

This project uses JavaFX to render a video as the background inside a Swing `JFrame` using `JFXPanel`.

Prerequisites
- JDK 11+ (or matching JDK for your JavaFX SDK)
- OpenJFX SDK matching your JDK version. Download from https://openjfx.io/ and unzip.

Place your background video file (MP4, H.264/AAC recommended) at:

src/Company/background.mp4

Windows compile & run (example, replace C:\\javafx\\lib with your JavaFX SDK lib folder):

```bash
javac -d bin --module-path "C:\\javafx\\lib" --add-modules javafx.controls,javafx.media,javafx.swing src\\Company\\Login.java src\\Company\\start.java

java --module-path "C:\\javafx\\lib" --add-modules javafx.controls,javafx.media,javafx.swing -cp bin Company.start
```

Notes
- JavaFX `Media` requires platform codec support; use H.264/AAC MP4 for best compatibility. If playback fails, consider using VLC via `vlcj` for broader codec support.
- The code prints an error if `background.mp4` is missing. Ensure the file path is correct relative to the project root.

---

Using VLC (vlcj) instead of JavaFX

If you want broader codec support and avoid installing OpenJFX, use VLC with `vlcj`.

Requirements
- Install VLC on your machine (https://www.videolan.org/vlc/). Ensure VLC is in PATH or note its installation directory.
- Download `vlcj` (and dependencies) jars and place them in the project's `lib/` folder. Example required jars: `vlcj-4.x.x.jar` and its dependencies (check vlcj docs).

Place your background video at:

src/Company/background.mp4

Compile & run (example Windows commands):

```powershell
javac -d bin -cp "lib/*" src\Company\Login.java src\Company\start.java

java -cp "bin;lib/*" Company.start
```

Notes
- `Login.java` now uses vlcj's `EmbeddedMediaPlayerComponent`. If `lib/` does not contain vlcj jars, the program falls back to a dark background panel and prints an error to stderr.
- Make sure the vlcj version you download is compatible with your VLC installation.
