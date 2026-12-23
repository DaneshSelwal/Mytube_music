# MyTube Music

MyTube Music plays local MP3 files on Android 8.0 and later. It uses Jetpack Compose for the interface, Room for the library and Media3 ExoPlayer for playback. It does not stream YouTube music.

## Start listening

1. Put MP3 files on the device where Android indexes them as music. Grant audio access during onboarding to scan the library. On Android 12 and earlier the app requests storage access.
2. Browse **Songs**, **Albums** or **Artists**. Search in Songs matches titles and artist names. Tap a song to play from the displayed list.
3. Open the mini player for seeking, shuffle, repeat, playback speed and the sleep timer. The queue button lets you jump to another track. Shaking the device while the app is active skips to the next track.

The scanner uses MediaStore metadata. For a filename such as `Intro - Live - Artist.mp3`, the last separator divides the title `Intro - Live` from the artist `Artist`. The scan runs during onboarding. Returning with permission already granted opens the saved library.

## Synced lyrics

Place a readable UTF-8 file named `Song.lrc` next to `Song.mp3`. Choose **Show Lyrics** in Now Playing when lyrics are available.

```text
[00:01.25]First line
[00:04.500]Second line
```

Use two digits each for minutes and seconds and two or three for the fraction. The first valid timestamp on each line sets its time. Empty lyrics are skipped. Android storage restrictions can prevent access to a sidecar even when the MP3 plays.

## Data and network use

Playback works offline. When embedded art is missing, viewing the library can send the song title and artist to Google Images and download artwork from a third-party HTTPS host. Artwork is cached locally. The manifest disables cleartext traffic and Android backup.

## Debug APK and tests

[Build Debug APK](https://github.com/DaneshSelwal/Mytube_music/actions/workflows/build_debug.yml) runs on pushes to main, master and finalise and on pull requests targeting main or master. Open a successful run and download **MyTubeMusic-debug** from Artifacts within seven days. Extract the archive to find `app-debug.apk`. The APK stored at the repository root predates these changes.

The workflow uses JDK 17, Android SDK 34 and the Gradle wrapper. It runs these tasks in order.

```sh
./gradlew testDebugUnitTest
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`. The JVM tests cover lyrics, duration formatting and filename parsing. They do not exercise device permissions, playback or remote artwork.

See the [automated PR review](docs/PR_REVIEW.md) for the decisions behind this update.

## License

[MIT](LICENSE)
