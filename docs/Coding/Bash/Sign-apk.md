```bash
# Generate keystore (one-time)
keytool -genkey -v \
  -keystore pokemon-engine.keystore \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000 \
  -alias pokemon

# Sign APK
jarsigner -verbose \
  -sigalg SHA1withRSA \
  -digestalg SHA1 \
  -keystore pokemon-engine.keystore \
  app/build/outputs/apk/release/app-release-unsigned.apk \
  pokemon

# Verify
jarsigner -verify -verbose \
  app/build/outputs/apk/release/app-release-unsigned.apk
```
