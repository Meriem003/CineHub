# 🎬 CineHub - Catalogue de Films

## 📖 Contexte du Projet

**CineHub** est une application web permettant de gérer un catalogue complet de films. Le système offre une API REST pour créer, consulter, modifier et supprimer des films, des catégories et des réalisateurs.

### 🎯 Objectifs

- Gérer un catalogue de films avec leurs métadonnées complètes
- Organiser les films par catégories (Action, Science-Fiction, Drame, etc.)
- Référencer les réalisateurs et leurs filmographies
- Fournir une API REST pour l'intégration avec des applications front-end ou mobiles
- Respecter les règles métier strictes de l'industrie cinématographique

---

## 🛠️ Architecture Technique

### Stack Technologique

| Technologie | Version | Rôle |
|-------------|---------|------|
| **Java** | Langage de programmation |
| **Spring Framework** | 5.3.30 | Framework MVC et IoC |
| **Spring Data JPA** | - | Repositories et persistance |
| **Hibernate** | 5.6.15.Final | ORM (JPA Provider) |
| **MySQL** | 8.0.33 | Base de données |
| **Maven** | 3.9.11 | Gestionnaire de dépendances |
| **Apache Tomcat** | 9.x / 10.x | Serveur d'applications |

### Architecture MVC en Couches

```
┌─────────────────────────────────────┐
│   Controllers (REST API)            │  ← Exposition des endpoints REST
├─────────────────────────────────────┤
│   Services (Logique métier)         │  ← Règles de gestion
├─────────────────────────────────────┤
│   Repositories (Accès données)      │  ← Spring Data JPA
├─────────────────────────────────────┤
│   Entities (Modèle de données)      │  ← Entités JPA
└─────────────────────────────────────┘
```

---

## 📂 Structure du Projet

```
cine_films/
├── src/main/java/com/cinehub/
│   ├── controller/              # Controllers REST
│   │   ├── FilmController.java
│   │   ├── CategoryController.java
│   │   └── DirectorController.java
│   ├── service/                 # Services métier
│   │   ├── FilmService.java
│   │   ├── CategoryService.java
│   │   ├── DirectorService.java
│   │   └── impl/                # Implémentations
│   ├── repository/              # Repositories JPA
│   │   ├── FilmRepository.java
│   │   ├── CategoryRepository.java
│   │   └── DirectorRepository.java
│   ├── entity/                  # Entités JPA
│   │   ├── Film.java
│   │   ├── Category.java
│   │   └── Director.java
│   └── exception/               # Gestion des erreurs
│       ├── GlobalExceptionHandler.java
│       ├── ResourceNotFoundException.java
│       └── BusinessException.java
├── src/main/resources/
│   └── META-INF/
│       └── persistence.xml      # Configuration JPA
├── src/main/webapp/WEB-INF/
│   ├── web.xml                  # Configuration servlet
│   ├── applicationContext.xml   # Configuration Spring
│   └── dispatcher-servlet.xml   # Configuration MVC
└── pom.xml                      # Configuration Maven
```

---

## 🗄️ Modèle de Données

### 🎬 Film
```java
- idFilm: Long (Primary Key)
- title: String (Titre du film)
- releaseYear: Integer (Année de sortie)
- duration: Integer (Durée en minutes)
- synopsis: String (Description)
- rating: Double (Note sur 10)
- director: Director (Réalisateur)
- category: Category (Catégorie)
```

**Validations** :
- Titre obligatoire (1-200 caractères)
- Année entre 1888 et 2100
- Durée > 0
- Note entre 0 et 10

### 🎭 Category
```java
- idCategory: Long (Primary Key)
- name: String (Nom de la catégorie)
- description: String (Description)
- films: List<Film> (Films associés)
```

### 🎬 Director
```java
- idDirector: Long (Primary Key)
- firstName: String (Prénom)
- lastName: String (Nom)
- nationality: String (Nationalité)
- birthDate: LocalDate (Date de naissance)
- biography: String (Biographie)
- films: List<Film> (Filmographie)
```

### Relations
- **Film ↔ Category** : Many-to-One
- **Film ↔ Director** : Many-to-One

---

## 🚀 Installation et Démarrage

### Prérequis

- ✅ JDK 11 ou supérieur
- ✅ Maven 3.6+
- ✅ MySQL 8.0+
- ✅ Apache Tomcat 9.x ou 10.x

### 1️⃣ Cloner le Projet

```bash
git clone https://github.com/Meriem003/CineHub.git
cd CineHub/cine_films
```

### 2️⃣ Configurer la Base de Données

**Créer la base de données** :
```sql
CREATE DATABASE cinehub_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

**Configurer les credentials** dans `src/main/resources/META-INF/persistence.xml` :
```xml
<property name="javax.persistence.jdbc.url" value="jdbc:mysql://localhost:3306/cinehub_db"/>
<property name="javax.persistence.jdbc.user" value="root"/>
<property name="javax.persistence.jdbc.password" value="VOTRE_MOT_DE_PASSE"/>
```

> **Note** : Hibernate créera automatiquement les tables au démarrage grâce à `hibernate.hbm2ddl.auto=update`

### 3️⃣ Compiler le Projet

```bash
mvn clean package
```

✅ **Résultat** : Le fichier WAR sera créé dans `target/cine_films.war`

### 4️⃣ Déployer sur Tomcat

**Option 1 : Déploiement manuel**
```bash
# Copier le WAR dans Tomcat
cp target/cine_films.war [TOMCAT_HOME]/webapps/

# Démarrer Tomcat
cd [TOMCAT_HOME]/bin
./startup.sh      # Linux/Mac
startup.bat       # Windows
```

**Option 2 : Via Tomcat Manager**
1. Accéder à `http://localhost:8080/manager/html`
2. Section "WAR file to deploy"
3. Sélectionner `target/cine_films.war`
4. Cliquer sur "Deploy"

### 5️⃣ Vérifier le Déploiement

```bash
curl http://localhost:8080/cine_films/api/films
```

✅ **Résultat attendu** : `[]` (liste vide si aucun film)

---

## 📡 Documentation de l'API REST

### URL de Base

```
http://localhost:8080/cine_films/api
```

### 🎬 Films

#### Récupérer tous les films
```bash
GET /api/films
```

**Exemple** :
```bash
curl http://localhost:8080/cine_films/api/films
```

**Réponse** :
```json
[
  {
    "idFilm": 1,
    "title": "Inception",
    "releaseYear": 2010,
    "duration": 148,
    "synopsis": "Dom Cobb est un voleur expérimenté...",
    "rating": 8.8,
    "director": {
      "idDirector": 1,
      "firstName": "Christopher",
      "lastName": "Nolan"
    },
    "category": {
      "idCategory": 1,
      "name": "Science-Fiction"
    }
  }
]
```

#### Récupérer un film par ID
```bash
GET /api/films/{id}
```

#### Créer un nouveau film
```bash
POST /api/films
Content-Type: application/json

{
  "title": "Interstellar",
  "releaseYear": 2014,
  "duration": 169,
  "synopsis": "Une équipe d'explorateurs voyage à travers un trou de ver...",
  "rating": 8.6,
  "director": {"idDirector": 1},
  "category": {"idCategory": 1}
}
```

#### Modifier un film
```bash
PUT /api/films/{id}
Content-Type: application/json

{
  "title": "Inception (Director's Cut)",
  "releaseYear": 2010,
  "duration": 152,
  "rating": 9.0,
  "director": {"idDirector": 1},
  "category": {"idCategory": 1}
}
```

#### Supprimer un film
```bash
DELETE /api/films/{id}
```

#### Rechercher des films par titre
```bash
GET /api/films/search?title=inception
```

---

### 🎭 Catégories

#### Récupérer toutes les catégories
```bash
GET /api/categories
```

#### Récupérer une catégorie par ID
```bash
GET /api/categories/{id}
```

#### Créer une catégorie
```bash
POST /api/categories
Content-Type: application/json

{
  "name": "Science-Fiction",
  "description": "Films de science-fiction et futurisme"
}
```

#### Modifier une catégorie
```bash
PUT /api/categories/{id}
Content-Type: application/json

{
  "name": "Sci-Fi",
  "description": "Science-Fiction et anticipation"
}
```

#### Supprimer une catégorie
```bash
DELETE /api/categories/{id}
```

> **⚠️ Règle** : La suppression n'est possible que si la catégorie ne contient aucun film.

#### Récupérer les films d'une catégorie
```bash
GET /api/categories/{id}/films
```

---

### 🎬 Réalisateurs

#### Récupérer tous les réalisateurs
```bash
GET /api/directors
```

#### Récupérer un réalisateur par ID
```bash
GET /api/directors/{id}
```

#### Créer un réalisateur
```bash
POST /api/directors
Content-Type: application/json

{
  "firstName": "Christopher",
  "lastName": "Nolan",
  "nationality": "British-American",
  "birthDate": "1970-07-30",
  "biography": "Réalisateur britannico-américain..."
}
```

#### Modifier un réalisateur
```bash
PUT /api/directors/{id}
Content-Type: application/json

{
  "firstName": "Christopher",
  "lastName": "Nolan",
  "nationality": "British-American",
  "birthDate": "1970-07-30",
  "biography": "Biographie mise à jour..."
}
```

#### Supprimer un réalisateur
```bash
DELETE /api/directors/{id}
```

> **⚠️ Règle** : La suppression n'est possible que si le réalisateur n'a aucun film associé.

#### Récupérer la filmographie d'un réalisateur
```bash
GET /api/directors/{id}/films
```

---

## 📝 Codes de Statut HTTP

| Code | Signification | Description |
|------|---------------|-------------|
| 200 | OK | Requête réussie |
| 201 | Created | Ressource créée avec succès |
| 204 | No Content | Suppression réussie |
| 400 | Bad Request | Données invalides |
| 404 | Not Found | Ressource introuvable |
| 500 | Internal Server Error | Erreur serveur |

---

## 🔧 Configuration

### Configuration Spring (applicationContext.xml)

```xml
<!-- DataSource avec HikariCP -->
<bean id="dataSource" class="com.zaxxer.hikari.HikariDataSource">
    <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
    <property name="jdbcUrl" value="jdbc:mysql://localhost:3306/cinehub_db"/>
    <property name="username" value="root"/>
    <property name="password" value=""/>
</bean>

<!-- EntityManagerFactory -->
<bean id="entityManagerFactory" 
      class="org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean">
    <property name="dataSource" ref="dataSource"/>
    <property name="packagesToScan" value="com.cinehub.entity"/>
</bean>

<!-- Transaction Manager -->
<bean id="transactionManager" class="org.springframework.orm.jpa.JpaTransactionManager">
    <property name="entityManagerFactory" ref="entityManagerFactory"/>
</bean>
```

### Configuration JPA (persistence.xml)

```xml
<persistence-unit name="cinehubPU" transaction-type="RESOURCE_LOCAL">
    <provider>org.hibernate.jpa.HibernatePersistenceProvider</provider>
    <properties>
        <property name="hibernate.dialect" value="org.hibernate.dialect.MySQL8Dialect"/>
        <property name="hibernate.hbm2ddl.auto" value="update"/>
        <property name="hibernate.show_sql" value="true"/>
    </properties>
</persistence-unit>
```

---

## 🐛 Dépannage

### Erreur 404 - Not Found

**Symptôme** : Les endpoints retournent 404

**Solutions** :
1. Vérifier l'URL : `http://localhost:8080/cine_films/api/films` (pas `/api/api/films`)
2. Vérifier que Tomcat est démarré
3. Consulter les logs : `[TOMCAT_HOME]/logs/catalina.out`

### Erreur 500 - Internal Server Error

**Causes possibles** :

1. **Base de données non accessible** :
```bash
# Vérifier MySQL
mysql -u root -p -e "SHOW DATABASES LIKE 'cinehub_db';"
```

2. **Credentials incorrects** :
- Vérifier `persistence.xml` : username/password

3. **Hibernate ne peut pas créer les tables** :
- Vérifier `hibernate.hbm2ddl.auto=update`

---

## 📈 Évolutions Futures

- [ ] Recherche avancée (filtres par année, note, réalisateur)
- [ ] Pagination des résultats
- [ ] Authentification JWT
- [ ] Upload d'images (affiches de films)
- [ ] Système de notation par utilisateurs
- [ ] API de recommandations

---

## 👥 Contribution

1. Fork le projet
2. Créer une branche (`git checkout -b feature/ma-fonctionnalite`)
3. Commit les changements (`git commit -m 'Ajout de ma fonctionnalité'`)
4. Push vers la branche (`git push origin feature/ma-fonctionnalite`)
5. Ouvrir une Pull Request

---

**Fait avec ❤️ pour les amoureux du cinéma** 🎬🍿
