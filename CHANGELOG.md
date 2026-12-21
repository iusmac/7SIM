# Changelog

## [2.5.0](https://github.com/iusmac/7SIM/compare/v2.4.0...v2.5.0) (2026-12-21)


### :sparkles: Features

* adapt to Android 17 ([#103](https://github.com/iusmac/7SIM/issues/103)) ([ca4bd3e](https://github.com/iusmac/7SIM/commit/ca4bd3ec24642f672fa387b4b148ba28415b0b5a))

## [2.4.0](https://github.com/iusmac/7SIM/compare/v2.3.1...v2.4.0) (2026-02-14)


### :sparkles: Features

* merge December 2025 QPR2 Patches (android-16.0.0_r4) ([#97](https://github.com/iusmac/7SIM/issues/97)) ([4eea8dc](https://github.com/iusmac/7SIM/commit/4eea8dcaf4ff7dd1f0f818d164d18af6137310d5))
* **ui/sim:** change SIM icon colors in dark mode ([#96](https://github.com/iusmac/7SIM/issues/96)) ([d6bf017](https://github.com/iusmac/7SIM/commit/d6bf017836f47379266de49a4ffc6474e2a954a3))

## [2.3.1](https://github.com/iusmac/7SIM/compare/v2.3.0...v2.3.1) (2025-10-05)


### :bug: Bug Fixes

* **#82:** ensure content is scrolled beneath toolbar ([#83](https://github.com/iusmac/7SIM/issues/83)) ([6254db4](https://github.com/iusmac/7SIM/commit/6254db44a65c677b1a388121ab54c81bdcd16409))

## [2.3.0](https://github.com/iusmac/7SIM/compare/v2.2.0...v2.3.0) (2025-09-28)


### :sparkles: Features

* **ToolbarDecorator:** enable fading and scrolling of long subtitles ([#77](https://github.com/iusmac/7SIM/issues/77)) ([22797d7](https://github.com/iusmac/7SIM/commit/22797d7606ded603e97d303e0e7f7fe35ca9c3f7))


### :bug: Bug Fixes

* **ui/PrimarySwitchPreference:** address extra divider empty space [Expressive Design] ([#79](https://github.com/iusmac/7SIM/issues/79)) ([60c5164](https://github.com/iusmac/7SIM/commit/60c51647e439e22d10c2e50144e798e02580abe7))


### :wrench: Feature Tweaks

* **SimListActivity:** improve next upcoming subscription schedule summary readability ([#81](https://github.com/iusmac/7SIM/issues/81)) ([9474266](https://github.com/iusmac/7SIM/commit/9474266206a266a413b80d51d0a6c1b01ed1872e))

## [2.2.0](https://github.com/iusmac/7SIM/compare/v2.1.0...v2.2.0) (2025-09-27)


### :sparkles: Features

* adapt to Android 16 ([#75](https://github.com/iusmac/7SIM/issues/75)) ([7fe3181](https://github.com/iusmac/7SIM/commit/7fe31819b0c0c4ec93ea28e5a4bd8ff41b498977))

## [2.1.0](https://github.com/iusmac/7SIM/compare/v2.0.2...v2.1.0) (2025-07-05)


### :sparkles: Features

* adapt to Android 15 ([#43](https://github.com/iusmac/7SIM/issues/43)) ([f84198c](https://github.com/iusmac/7SIM/commit/f84198c13ecb7a6201d9ff747310bf4b2fdbda05))
* enable predictive back gesture ([#65](https://github.com/iusmac/7SIM/issues/65)) ([d23b644](https://github.com/iusmac/7SIM/commit/d23b644beb113c4ccb420efb26a16237a7a80875))


### :bug: Bug Fixes

* **CollapsingToolbarBaseActivity:** handle `Expressive Design` theme ([#60](https://github.com/iusmac/7SIM/issues/60)) ([28da048](https://github.com/iusmac/7SIM/commit/28da048d60fde4e58e7b3ba05372e6da8357adb3))
* **ui/AuthenticationPromptActivity:** bring back translucency ([#61](https://github.com/iusmac/7SIM/issues/61)) ([6bb3384](https://github.com/iusmac/7SIM/commit/6bb33841e657f63a574f8fea5dce596962e7e8d7))
* **ui/CollapsingToolbarBaseActivity:** handle `Edge-to-Edge` after SDK 35 ([#49](https://github.com/iusmac/7SIM/issues/49)) ([096884c](https://github.com/iusmac/7SIM/commit/096884cb9c613cd0a15c40b77b090731dd7f7664))
* **ui/SchedulerFragment:** handle `Edge-to-Edge` after SDK 35 ([#51](https://github.com/iusmac/7SIM/issues/51)) ([ce1c6ba](https://github.com/iusmac/7SIM/commit/ce1c6bae941aa0ba77743096f84ebec68dbb38ec))

## [2.0.2](https://github.com/iusmac/7SIM/compare/v2.0.1...v2.0.2) (2024-12-06)


### :hammer_and_wrench: Miscellaneous Chores

* stability improvements and minor fixes (v2.0.2) ([9c63427](https://github.com/iusmac/7SIM/commit/9c634279972fed1818c24cb5a02c5b1bf890b3f6))

## [2.0.1](https://github.com/iusmac/7SIM/compare/v2.0.0...v2.0.1) (2024-08-24)


### :bug: Bug Fixes

* address highly critical errorprone issues ([5ca206f](https://github.com/iusmac/7SIM/commit/5ca206ffdf1a26086d8cd7397a46d82de9aca435))
* **telephony/legacy:** handle potential NPE crash on SIM state change request ([ee36352](https://github.com/iusmac/7SIM/commit/ee36352cf1bd49e20436e6027a350435a45d38cb))
* **telephony:** prevent SIM subscriptions sync when altering SIM state ([f84351e](https://github.com/iusmac/7SIM/commit/f84351e49ab8519f6559a471bef0e66f6f21a574))

## [2.0.0](https://github.com/iusmac/7SIM/compare/v1.2.2-beta...v2.0.0) (2024-08-11)


### :sparkles: Features

* **#1:** add an arbitrary number of schedules per SIM card ([#24](https://github.com/iusmac/7SIM/issues/24)) ([97d5aff](https://github.com/iusmac/7SIM/commit/97d5affbfd93464324c3c54a42eb181fa75503de))


### :hammer_and_wrench: Miscellaneous Chores

* release 2.0.0 ([e10b842](https://github.com/iusmac/7SIM/commit/e10b8425b1dac4becd173ef90392d9784059618f))

## [1.2.2-beta](https://github.com/iusmac/7SIM/compare/v1.2.1-beta...v1.2.2-beta) (2024-08-08)


### :bug: Bug Fixes

* don't force reset user SIM enabled state after system time alter ([5b414e9](https://github.com/iusmac/7SIM/commit/5b414e937399527d443b9a1bf6307d606df8a0e9))
* ignore carrier config changes during early boot before syncing SIM cards ([75fbe4b](https://github.com/iusmac/7SIM/commit/75fbe4b1a57262a96926830d951362f841586df7))

## [1.2.1-beta](https://github.com/iusmac/7SIM/compare/v1.2.0-beta...v1.2.1-beta) (2024-06-24)


### :bug: Bug Fixes

* handle SIM PIN decryption on devices without FBE support ([6cb9afa](https://github.com/iusmac/7SIM/commit/6cb9afa7ff06a1549d4587f5b59df9276c450f44))

## [1.2.0-beta](https://github.com/iusmac/7SIM/compare/v1.1.0-beta...v1.2.0-beta) (2024-06-02)


### :sparkles: Features

* **#2:** automatically supply the PIN code to unlock the SIM card ([#20](https://github.com/iusmac/7SIM/issues/20)) ([bf404f6](https://github.com/iusmac/7SIM/commit/bf404f62a51f831cf8e6f3a753800166c9c24a13))


### :wrench: Feature Tweaks

* get the background restriction option faster ([#22](https://github.com/iusmac/7SIM/issues/22)) ([c2c64e4](https://github.com/iusmac/7SIM/commit/c2c64e4f82b5bf89369664146905346558cc54b2))

## [1.1.0-beta](https://github.com/iusmac/7SIM/compare/v1.0.3-beta...v1.1.0-beta) (2024-05-01)


### :sparkles: Features

* **#15:** adapt to Android 14.0 ([#16](https://github.com/iusmac/7SIM/issues/16)) ([e15dda0](https://github.com/iusmac/7SIM/commit/e15dda0ff164878cee05c5a914c60f49bd3c9a17))

## [1.0.3-beta](https://github.com/iusmac/7SIM/compare/v1.0.2-beta...v1.0.3-beta) (2024-04-29)


### :wrench: Feature Tweaks

* **ui/CollapsingToolbar:** enforce fade collapse effect for the title & header content background color ([#17](https://github.com/iusmac/7SIM/issues/17)) ([43becdb](https://github.com/iusmac/7SIM/commit/43becdb92586d506dd8b97422710bc6a67f6327c))

## [1.0.2-beta](https://github.com/iusmac/7SIM/compare/v1.0.1-beta...v1.0.2-beta) (2024-04-11)


### :bug: Bug Fixes

* **#12:** resume scheduler after background restriction removed ([#13](https://github.com/iusmac/7SIM/issues/13)) ([3644913](https://github.com/iusmac/7SIM/commit/3644913300f188c7e5ab3e195301227a01f934f5))

## [1.0.1-beta](https://github.com/iusmac/7SIM/compare/v1.0.0-beta...v1.0.1-beta) (2024-04-10)


### :bug: Bug Fixes

* **#5:** fix crash on Android 14 due to QPR2 API changes ([#9](https://github.com/iusmac/7SIM/issues/9)) ([5b0e4ba](https://github.com/iusmac/7SIM/commit/5b0e4ba920d076970aa33e25e680747eb42f4cfd))
* **#7:** make scheduler respect user SIM enabled/disabled state if time matches current system time ([#11](https://github.com/iusmac/7SIM/issues/11)) ([1e63492](https://github.com/iusmac/7SIM/commit/1e634928b2a04c86379cb398777cd33fddb338e8))

## 1.0.0-beta (2024-04-08)


### :hammer_and_wrench: Miscellaneous Chores

* release 1.0.0-beta ([2e32df2](https://github.com/iusmac/7SIM/commit/2e32df2c80fa7ec779a7b724735aa6b260a8fbfb))
