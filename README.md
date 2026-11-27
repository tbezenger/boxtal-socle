# Boxtal Socle

Socle commun Boxtal : BOM et librairies communes, consommées par tous les
services de la plateforme.

## Organisation

| Module | Rôle |
|---|---|
| `boxtal-bom` | BOM : versions des librairies communes Boxtal |
| `commons/commons-core` | Utilitaires (montants, codes postaux) |
| `commons/commons-contract` | DTO échangés entre services |
| `commons/commons-spring` | Starter Spring Boot du socle |
| `catalog-service` | Service démo : catalogue des transporteurs |
| `pricing-service` | Service démo : calcul de devis |

## Prise en main

Pour créer un nouveau service : importer `boxtal-bom` **en premier** dans le
`dependencyManagement` de votre pom, puis la BOM Spring Boot de votre stack.
La BOM vous donne toutes les versions des librairies communes, vous n'avez
plus rien à gérer.

```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>com.boxtal.socle</groupId>
            <artifactId>boxtal-bom</artifactId>
            <version>1.4.0</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
        <!-- puis la BOM Spring Boot de votre stack -->
    </dependencies>
</dependencyManagement>
```

## Build

```bash
./mvnw verify
```

## Lancer la démo

```bash
./mvnw package -DskipTests
docker compose -f docker/docker-compose.yml up --build
```

- catalogue : http://localhost:28080/api/v1/carriers
- pricing : http://localhost:28081/api/v1/quotes (POST)
- Keycloak (realm `boxtal`, utilisateur `demo` / `demo`) : http://localhost:28090

## Starter (`commons-spring`)

Le starter fournit le client du catalogue et la propagation du
correlation-id.

Pour l'activer dans votre service :

```yaml
boxtal:
  socle:
    enabled: true
```

| Propriété | Rôle |
|---|---|
| `boxtal.socle.enabled` | Active le starter |
| `boxtal.socle.catalog-base-url` | Adresse du catalogue |
| `boxtal.socle.correlation-header` | En-tête de corrélation |
