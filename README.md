# Hummerce Allegro API Library

A Java library for integrating with the [Allegro REST API](https://developer.allegro.pl/), providing comprehensive access to Allegro marketplace functionality including offer management, marketplace operations, delivery methods, and OAuth authentication.

## Overview

This library generates API client code from the official Allegro Swagger specification using OpenAPI Generator, while also providing hand-written models and utilities for enhanced functionality. It's built with Spring Framework and uses RestTemplate for HTTP communication.

**Group ID:** `com.hummerce`
**Artifact ID:** `hummerce-allegro-api`
**Version:** `0.0.17`

## Features

- **OAuth 2.0 Authentication**
  - Device code flow for user authorization
  - Token refresh mechanism
  - Automatic token management

- **Marketplace API**
  - List available marketplaces
  - Query marketplace details
  - Multi-language and multi-currency support

- **Delivery Management**
  - Retrieve delivery methods
  - Configure shipping options
  - Manage delivery constraints

- **Offer Management**
  - Create and update product offers
  - Custom `SaleProductOffer` model with validation
  - API consistency checking against Swagger specification

- **Request/Response Logging**
  - Configurable logging interceptor
  - Request and response tracking
  - Exception logging

- **Code Generation**
  - Automatic client generation from Swagger spec
  - Download latest Allegro API specification
  - Maintain API consistency with validation tools

## Requirements

- Java 8 or higher
- Gradle 8.5+
- Spring Framework 5.3.23

## Installation

### Gradle

```gradle
repositories {
    maven {
        url "http://repo.best.net.pl:8081/content/groups/public"
        allowInsecureProtocol = true
    }
}

dependencies {
    implementation 'com.hummerce:hummerce-allegro-api:0.0.17'
}
```

### Maven

```xml
<repositories>
    <repository>
        <id>best-net</id>
        <url>http://repo.best.net.pl:8081/content/groups/public</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.hummerce</groupId>
    <artifactId>hummerce-allegro-api</artifactId>
    <version>0.0.17</version>
</dependency>
```

## Quick Start

### 1. OAuth Authentication (Device Code Flow)

```java
import com.hummerce.modules.allegroApi.*;

// Configure API client
AllegroApiConfig apiConfig = new AllegroApiConfig()
    .setOauthUrl("https://allegro.pl.allegrosandbox.pl")
    .setClientId("your-client-id")
    .setClientSecret("your-client-secret");

RestTemplate restTemplate = new RestTemplate();
OAuthService oAuthService = new OAuthService(apiConfig, restTemplate);

// Obtain device code
AllegroDeviceResponse deviceResponse = oAuthService.obtainDeviceCode();
System.out.println("Visit: " + deviceResponse.getVerificationUriComplete());

// Poll for access token
AllegroTokenResponse tokenResponse = null;
while (tokenResponse == null) {
    try {
        tokenResponse = oAuthService.obtainAccessToken(deviceResponse);
    } catch (AllegroTokenException e) {
        if (e.getAllegroTokenError().getError().equals("authorization_pending")) {
            Thread.sleep(deviceResponse.getInterval() * 1000);
        } else {
            throw e;
        }
    }
}

System.out.println("Access token: " + tokenResponse.getAccessToken());
```

### 2. Refresh Access Token

```java
String refreshToken = "your-refresh-token";
AllegroTokenResponse newToken = oAuthService.refreshToken(refreshToken);
```

### 3. Using the API Client

```java
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.marketplace.AllegroMarketPlaceApi;
import com.hummerce.modules.allegroApi.delivery.AllegroDeliveriesApi;

// Configure API client
ApiClient apiClient = new ApiClient();
apiClient.setAccessToken(tokenResponse.getAccessToken());
apiClient.setBasePath("https://api.allegro.pl");

// Marketplace API
AllegroMarketPlaceApi marketplaceApi = new AllegroMarketPlaceApi(apiClient);
System.out.println(marketplaceApi.getMarketPlaceList());

// Delivery API
AllegroDeliveriesApi deliveryApi = new AllegroDeliveriesApi(apiClient);
System.out.println(deliveryApi.getListOfDelivery("allegro-pl"));
```

### 4. Creating Product Offers

```java
import com.hummerce.modules.allegroApi.offer.HummerceManagementApi;
import com.hummerce.modules.allegroApi.offer.model.SaleProductOffer;

HummerceManagementApi offerApi = new HummerceManagementApi(apiClient);

SaleProductOffer offer = new SaleProductOffer();
// Configure your offer...

SaleProductOfferResponseV1 response = offerApi.createProductOffers(offer, "pl-PL");
```

## Building from Source

### Clone and Build

```bash
git clone <repository-url>
cd hummerce-allegro-api
./gradlew build
```

### Available Gradle Tasks

| Task | Description |
|------|-------------|
| `./gradlew build` | Compile, test, and package the library |
| `./gradlew test` | Run Spock test suite |
| `./gradlew generateApi` | Generate API client from Swagger spec |
| `./gradlew downloadSwagger` | Download latest Allegro Swagger specification |
| `./gradlew compareApiSpec` | Validate model consistency with Swagger spec |
| `./gradlew publishToMavenLocal` | Install to local Maven repository |
| `./gradlew publish` | Publish to configured repository |

## API Consistency Validation

The library includes a validation tool (`CompareApiChanges`) to ensure that hand-written models stay synchronized with the Allegro API specification.

```bash
./gradlew compareApiSpec
```

This compares the `SaleProductOffer` class against the `SaleProductOfferRequestV1` schema in `swagger.yaml` and reports any discrepancies.

### How It Works

- Recursively validates field types, presence, and required/optional status
- Checks nested objects and arrays
- Maintains a whitelist of known acceptable differences
- Fails the build if unexpected differences are detected

## Project Structure

```
hummerce-allegro-api/
├── src/main/java/com/hummerce/modules/allegroApi/
│   ├── AllegroApiConfig.java           # Configuration
│   ├── OAuthService.java               # OAuth authentication
│   ├── AllegroTokenService.java        # Token management
│   ├── LoggingInterceptor.java         # Request/response logging
│   ├── delivery/                       # Delivery API
│   ├── marketplace/                    # Marketplace API
│   ├── offer/                          # Offer management
│   │   ├── HummerceManagementApi.java  # Custom offer API
│   │   └── model/                      # Hand-written models
│   │       └── SaleProductOffer.java   # Main offer model
│   ├── exceptions/                     # Custom exceptions
│   └── utils/                          # Utilities
│       └── CompareApiChanges.java      # API validation tool
├── src/main/resources/
│   └── swagger.yaml                    # Allegro API specification
├── build/generated/source/             # Generated API clients
└── build.gradle                        # Build configuration
```

## Configuration Options

### AllegroApiConfig

```java
AllegroApiConfig config = new AllegroApiConfig()
    .setOauthUrl("https://allegro.pl")              // OAuth endpoint
    .setApiUrl("https://api.allegro.pl")            // API endpoint
    .setUploadApiUrl("https://upload.allegro.pl")   // Upload endpoint
    .setClientId("your-client-id")
    .setClientSecret("your-client-secret")
    .setRedirectUri("your-redirect-uri")            // For web flow
    .setEnableLogging(true);                        // Enable request logging
```

### Environment URLs

**Production:**
- OAuth: `https://allegro.pl`
- API: `https://api.allegro.pl`

**Sandbox:**
- OAuth: `https://allegro.pl.allegrosandbox.pl`
- API: `https://api.allegro.pl.allegrosandbox.pl`

## Testing

The project uses [Spock Framework](https://spockframework.org/) for testing (Groovy-based).

```bash
./gradlew test
```

Tests are located in `src/test/groovy/` and follow the `*Spec.groovy` naming convention.

## Development

### Updating the Swagger Specification

```bash
./gradlew downloadSwagger
```

This downloads the latest specification from `https://developer.allegro.pl/swagger.yaml`.

### Regenerating API Clients

```bash
./gradlew generateApi
```

Generated code is placed in `build/generated/source/` and automatically included in the compilation classpath.

### Publishing

Configure credentials in `~/.gradle/gradle.properties`:

```properties
nexus.userName=your-username
nexus.password=your-password
```

Then publish:

```bash
./gradlew publish
```

## Contributing

1. Follow Java 8 coding standards
2. Use 4 spaces for indentation
3. Keep one class per file
4. Write Spock tests for new features
5. Run `./gradlew compareApiSpec` before committing
6. Update documentation for API changes

See [AGENTS.md](AGENTS.md) for detailed repository guidelines.

## License

This library is used to communicate with the Allegro API. Please refer to [Allegro's API Terms of Service](https://developer.allegro.pl/terms) for API usage guidelines.

## Resources

- [Allegro Developer Portal](https://developer.allegro.pl/)
- [Allegro REST API Documentation](https://developer.allegro.pl/documentation/)
- [Allegro Swagger Specification](https://developer.allegro.pl/swagger.yaml)
- [OpenAPI Generator](https://openapi-generator.tech/)

## Authors

- Ryszard Łęt - [ryszard.let@gmail.com](mailto:ryszard.let@gmail.com)

## Project Links

- Project Wiki: https://pm.best.net.pl/projects/extreme_commerce/wiki/AllegroApi
