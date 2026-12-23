# Google Play Console — Release checklist

## App setup
- [ ] App title and default language confirmed.
- [ ] Package/application ID copied from the Android Gradle configuration.
- [ ] App type set to Game.
- [ ] Free/paid choice confirmed (changing a free app to paid later is not generally available).
- [ ] Developer policy, Play App Signing, and export declarations read and accepted only where applicable.

## Store presence
- [ ] Localized listings reviewed: German, Russian, English.
- [ ] 512×512 app icon exported and checked.
- [ ] Feature graphic exported at 1024×500.
- [ ] Phone screenshots captured from the real release build.
- [ ] Short and full descriptions match shipped functionality.

## App content and compliance
- [ ] Target audience and content rating completed accurately.
- [ ] Ads declaration matches the actual app.
- [ ] App access instructions supplied if access is restricted.
- [ ] Privacy policy hosted at a public HTTPS URL.
- [ ] Data safety answers verified against code, dependencies, and network behavior.
- [ ] Permissions and SDK declarations reviewed.
- [ ] Any required testing track and tester requirements completed.

## Release
- [ ] Release AAB built from the intended commit.
- [ ] AAB signed using the intended release configuration / Play App Signing.
- [ ] Version code/name checked.
- [ ] Internal test installed and smoke-tested.
- [ ] Closed test completed if required for this developer account.
- [ ] Production release submitted only after all checks pass.

Never upload debug builds or expose signing keys/passwords in Git.
