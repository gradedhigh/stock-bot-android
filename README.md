# Stock Bot Android App

A comprehensive native Android trading application built with Kotlin and Jetpack Compose, featuring real-time trading signals, portfolio tracking, AI chat assistant, and webhook alerts.

## Features

### 📊 Trading Signals
- Real-time trading signals with confidence scoring
- One-tap trade execution
- Target price and stop-loss levels
- Signal history and tracking

### 💼 Portfolio Management
- Portfolio value tracking
- Real-time P&L calculations
- Position management
- Allocation visualization
- Performance metrics

### 🤖 AI Chat Assistant
- LLM-powered trading advice
- Conversation history
- Context-aware responses
- Trading education and analysis
- Risk management guidance

### 🔔 Webhook Alerts
- Discord integration
- Slack integration
- Telegram bot support
- Alert customization
- Rate limiting

### ⚙️ Settings & Configuration
- API endpoint configuration
- Webhook URL management
- Notification preferences
- Dark mode support
- Offline data caching

## Project Structure

```
stock-bot-android/
├── MainActivity.kt           # Main app entry point
├── SignalsScreen.kt         # Trading signals screen
├── PortfolioScreen.kt       # Portfolio dashboard
├── ChatScreen.kt            # AI chat interface
├── SettingsScreen.kt        # Settings and configuration
├── Theme.kt                 # App theming
├── build.gradle.kts         # Gradle build configuration
└── README.md               # This file
```

## Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose
- **Navigation:** Jetpack Navigation Compose
- **Database:** Room
- **Networking:** Retrofit + OkHttp
- **Background Tasks:** WorkManager
- **Notifications:** Firebase Cloud Messaging
- **State Management:** Kotlin Coroutines + StateFlow
- **Preferences:** DataStore

## Requirements

- Android 7.0+ (API 24)
- Android Studio Hedgehog or later
- Kotlin 1.9.10+
- Gradle 8.1+

## Setup Instructions

### 1. Clone the Repository

```bash
cd /home/ubuntu/stock-bot-android
```

### 2. Configure Android Studio

1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to `/home/ubuntu/stock-bot-android`
4. Wait for Gradle sync to complete

### 3. Configure Firebase (Optional - for push notifications)

1. Create a Firebase project at https://console.firebase.google.com
2. Add Android app to your Firebase project
3. Download `google-services.json`
4. Place it in `app/` directory
5. Update `build.gradle.kts` with your Firebase credentials

### 4. Configure API Endpoints

Edit `MainActivity.kt` and update the API endpoint:

```kotlin
const val API_BASE_URL = "https://stockbot-vgvblvtj.manus.space"
const val WS_URL = "wss://stockbot-vgvblvtj.manus.space"
```

### 5. Build and Run

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK (requires signing key)
./gradlew assembleRelease

# Run on emulator
./gradlew installDebug
```

## Building APK for Sideloading

### Debug APK (for personal use)

```bash
./gradlew assembleDebug
# APK will be at: app/build/outputs/apk/debug/app-debug.apk
```

### Release APK (optimized)

1. Create a keystore file:
```bash
keytool -genkey -v -keystore ~/stock-bot.keystore -keyalg RSA -keysize 2048 -validity 10000 -alias stock-bot
```

2. Update `build.gradle.kts` with signing config:
```kotlin
signingConfigs {
    release {
        storeFile = file("~/stock-bot.keystore")
        storePassword = "your-password"
        keyAlias = "stock-bot"
        keyPassword = "your-password"
    }
}
```

3. Build release APK:
```bash
./gradlew assembleRelease
# APK will be at: app/build/outputs/apk/release/app-release.apk
```

## Installation on Android Device

### Via ADB (Android Debug Bridge)

```bash
# Connect your device via USB
adb devices

# Install APK
adb install app/build/outputs/apk/debug/app-debug.apk

# Or for release APK
adb install app/build/outputs/apk/release/app-release.apk
```

### Via File Transfer

1. Build the APK
2. Transfer APK file to your Android device
3. Open file manager on device
4. Tap the APK file to install
5. Grant permissions when prompted

## Configuration

### API Endpoints

Update in `MainActivity.kt`:

```kotlin
const val API_BASE_URL = "https://your-api-endpoint.com"
const val FINNHUB_API_KEY = "your-finnhub-key"
```

### Webhook URLs

Configure in Settings screen:
- Discord Webhook URL
- Slack Webhook URL
- Telegram Bot Token

### Notification Settings

Enable/disable notifications in Settings:
- Trading signal alerts
- Price alerts
- Portfolio updates

## Features Usage

### Trading Signals Screen

1. View all active trading signals
2. Check confidence levels
3. Review target and stop-loss levels
4. Execute trades with one tap
5. Pull to refresh for latest signals

### Portfolio Screen

1. View total portfolio value
2. Track daily P&L
3. Monitor open positions
4. Check allocation percentages
5. View position-level P&L

### Chat Screen

1. Ask trading questions
2. Get AI-powered advice
3. Analyze specific stocks
4. Learn trading concepts
5. Get portfolio optimization suggestions

### Settings Screen

1. Configure webhook URLs
2. Test webhook connections
3. Enable/disable notifications
4. Toggle dark mode
5. Configure API endpoints

## Offline Support

The app caches data locally for offline access:
- Last known prices
- Portfolio data
- Chat history
- Settings

Data syncs automatically when connection is restored.

## Performance Optimization

- Lazy loading of screens
- Efficient list rendering with LazyColumn
- Image caching with Coil
- Database query optimization
- Background sync with WorkManager

## Security Considerations

- Store sensitive data in encrypted SharedPreferences
- Use HTTPS for all API calls
- Validate SSL certificates
- Don't store API keys in code
- Use environment variables for secrets

## Troubleshooting

### Build Issues

```bash
# Clean build
./gradlew clean

# Rebuild
./gradlew build

# Update dependencies
./gradlew dependencies --refresh-dependencies
```

### Runtime Issues

1. Check logcat for errors:
```bash
adb logcat | grep "StockBot"
```

2. Verify API connectivity
3. Check Firebase configuration
4. Ensure permissions are granted

### Common Problems

**APK won't install:**
- Ensure "Unknown sources" is enabled in Settings
- Check device storage space
- Verify APK is not corrupted

**App crashes on startup:**
- Check logcat for exceptions
- Verify API endpoint is accessible
- Check Firebase configuration

**Notifications not working:**
- Verify Firebase setup
- Check notification permissions
- Ensure device has internet connection

## Testing

### Unit Tests

```bash
./gradlew test
```

### Instrumented Tests

```bash
./gradlew connectedAndroidTest
```

### Manual Testing Checklist

- [ ] All screens load correctly
- [ ] Navigation works smoothly
- [ ] Real-time updates work
- [ ] Chat functionality works
- [ ] Settings save correctly
- [ ] Offline mode works
- [ ] Notifications display
- [ ] Performance is smooth

## Development

### Adding New Screens

1. Create new Composable function in new file
2. Add navigation route in `MainActivity.kt`
3. Add navigation item in bottom bar

### Adding New Features

1. Create service/repository class
2. Add API endpoints if needed
3. Create UI components
4. Add to appropriate screen
5. Write tests

### Code Style

- Follow Kotlin conventions
- Use meaningful variable names
- Add comments for complex logic
- Keep functions small and focused
- Use composition over inheritance

## Performance Tips

- Use `rememberLazyListState()` for efficient scrolling
- Implement pagination for large lists
- Cache API responses
- Use `LazyColumn` instead of `Column` for long lists
- Minimize recompositions with proper state management

## Deployment

### Play Store Submission

1. Create Google Play Developer account
2. Sign APK with release key
3. Upload to Play Store Console
4. Fill in app details and screenshots
5. Submit for review

### Direct Distribution

1. Build release APK
2. Host on your server
3. Share download link with users
4. Users install via file manager

## Support & Documentation

- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Android Development Guide](https://developer.android.com/guide)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [Firebase Documentation](https://firebase.google.com/docs)

## License

Proprietary - Personal Use Only

## Version History

- **v1.0.0** (May 2026) - Initial release
  - Trading signals screen
  - Portfolio dashboard
  - AI chat assistant
  - Webhook alerts
  - Settings and configuration

## Future Enhancements

- [ ] Live charting with technical indicators
- [ ] Advanced backtesting viewer
- [ ] Push notification customization
- [ ] Multi-account support
- [ ] Export portfolio reports
- [ ] Voice commands
- [ ] Biometric authentication
- [ ] Widget support

---

**Last Updated:** May 8, 2026
**Version:** 1.0.0
**Status:** Production Ready
