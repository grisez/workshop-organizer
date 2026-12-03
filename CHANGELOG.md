# [2.0.0](https://github.com/grisez/workshop-organizer/compare/v1.1.0...v2.0.0) (2026-12-03)


* feat(api)!: cap the lists at 100 items ([0a4bbae](https://github.com/grisez/workshop-organizer/commit/0a4bbae1e160b5779b3b13f9198f1fc1bc03c75f))


### BREAKING CHANGES

* GET /api/workshops and /api/notions return at most 100 items, even without limit.

# [1.1.0](https://github.com/grisez/workshop-organizer/compare/v1.0.0...v1.1.0) (2026-12-03)


### Features

* **api:** limit the number of notions returned ([797021f](https://github.com/grisez/workshop-organizer/commit/797021f25bd75149ad7386651a02d4e55b19ae74))

# 1.0.0 (2026-12-03)


### Bug Fixes

* **api:** return at most the requested number of workshops ([455e896](https://github.com/grisez/workshop-organizer/commit/455e896a22c3e5641518bd0dde15fa289f3168ce))
