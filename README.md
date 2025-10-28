
## Getting started

### Installation

```shell
ava -cp h2-2.4.240.jar org.h2.tools.Server -web -webPort 8082 -webAllowOthers -webSSL -browser
```

In browser:

```html
jdbc:h2:file:./test_db
```