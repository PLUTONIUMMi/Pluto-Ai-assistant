# PLUTO AI — Android Voice Assistant

A professional Android starter project for a JARVIS-inspired personal assistant.
Built with Kotlin, Jetpack Compose and Android's native speech APIs.

## What is included

- Dark, responsive assistant dashboard
- Chat screen with a local demo response engine
- Voice input using Android `SpeechRecognizer`
- Spoken replies using Android Text-to-Speech
- Settings screen and configurable assistant name
- Clear permission handling
- Modular project structure
- No embedded API keys or secrets

## Important

This is a **starter application**, not a finished always-listening assistant.
Android restricts background microphone use. Wake-word listening and reliable
background operation require additional foreground-service work, notification
disclosure, battery testing and device-specific validation.

The chat currently uses a local demo engine. Connect a secure backend for an
online AI provider. Never put a private AI API key inside the APK.

## Requirements

- Android Studio with JDK 17
- Android SDK 35
- Gradle 8.9 or a compatible Gradle wrapper
- Internet connection for Gradle dependency downloads

## Open and build

1. Extract this ZIP.
2. In Android Studio choose **Open**.
3. Select the `PLUTO-AI-Android` folder.
4. Allow Gradle sync to finish.
5. Connect an Android phone with USB debugging enabled, or use an emulator.
6. Press **Run**.

To create an APK: **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

## Project structure

```text
app/src/main/java/com/pluto/assistant/
  MainActivity.kt
  data/
    AssistantRepository.kt
  ui/
    PlutoApp.kt
    screens/
      HomeScreen.kt
      ChatScreen.kt
      SettingsScreen.kt
    theme/
      Theme.kt
  voice/
    SpeechController.kt
    TtsController.kt
```

## Roadmap

- [ ] Secure backend and online AI provider
- [ ] Persistent encrypted conversation memory
- [ ] Wake-word engine with user-visible foreground service
- [ ] Permission-based notification access
- [ ] User-approved file search and actions
- [ ] Calendar and reminder integrations
- [ ] Automated tests and accessibility review
- [ ] Release signing and privacy policy

## Privacy and safety

PLUTO should request only permissions needed for a feature, explain why they
are needed, and let the user disable them. Do not silently record audio,
read private content, or execute destructive device actions.
