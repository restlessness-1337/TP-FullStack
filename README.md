# 🚗 Gestion de Voitures - Full Stack Application
### Développé par **Ilyass Chraa**

---

## 📖 Vue d'Ensemble

Projet académique de gestion de voitures développé avec une architecture **Full Stack moderne**, entièrement containerisée avec Docker. Cette application démontre l'intégration complète d'un backend Spring Boot, d'une interface React interactive, et d'une infrastructure de monitoring professionnelle.

---

## 🎯 Objectifs du Projet

- 🔹 Maîtriser l'architecture microservices avec Spring Boot
- 🔹 Développer des interfaces modernes avec React
- 🔹 Implémenter une authentification sécurisée
- 🔹 Containeriser une application complète avec Docker
- 🔹 Mettre en place un système de monitoring professionnel

---

## 🛠️ Stack Technologique

### Backend
| Technologie | Version | Utilisation |
|------------|---------|-------------|
| ☕ Java | 17 | Langage principal |
| 🍃 Spring Boot | 3.2.0 | Framework REST API |
| 🐬 MariaDB | 10.11 | Base de données |
| 🔐 Spring Security | Latest | Authentification |
| 📊 Spring Actuator | Latest | Métriques |

### Frontend
| Technologie | Version | Utilisation |
|------------|---------|-------------|
| ⚛️ React | 18 | Framework UI |
| 🎨 React Bootstrap | Latest | Composants UI |
| 🔄 React Router | Latest | Navigation |
| 📡 Axios | Latest | Client HTTP |

### DevOps & Monitoring
| Technologie | Utilisation |
|------------|-------------|
| 🐳 Docker | Containerisation |
| 📈 Prometheus | Collecte métriques |
| 📊 Grafana | Visualisation |
| 🖥️ Node Exporter | Métriques système |

---

## 📂 Architecture du Projet
```
gestion-voitures-fullstack/
│
├── 📁 src/main/java/org/cours/
│   ├── 📄 modele/              → Entités JPA (Voiture, Proprietaire)
│   ├── 📄 service/             → Logique métier
│   ├── 📄 web/                 → Controllers REST
│   └── 📄 config/              → Configuration Spring
│
├── 📁 frontend/src/
│   ├── 📄 Components/          → Composants React
│   │   ├── NavigationBar.js
│   │   ├── VoitureListe.js
│   │   ├── Voiture.js
│   │   ├── Footer.js          → Crédits développeur
│   │   └── Bienvenue.js
│   └── 📄 App.js              → Application principale
│
├── 📁 monitoring/
│   ├── prometheus.yml         → Config Prometheus
│   └── grafana/dashboards/    → Dashboards personnalisés
│
├── 🐳 docker-compose.yml      → Orchestration services
├── 🐳 Dockerfile              → Image Spring Boot
└── 📊 init.sql                → Données initiales
```

---

## 🚀 Installation & Lancement

### Prérequis
```bash
✅ Docker Desktop installé
✅ Docker Compose disponible
✅ Git configuré
```

### Étapes d'Installation

**1️⃣ Cloner le projet**
```bash
git clone https://github.com/IlyassChraa/gestion-voitures-fullstack.git
cd gestion-voitures-fullstack
```

**2️⃣ Démarrer tous les services**
```bash
docker-compose up -d
```

**3️⃣ Vérifier le statut**
```bash
docker-compose ps
```

**4️⃣ Consulter les logs**
```bash
docker-compose logs -f
```

**5️⃣ Arrêter l'application**
```bash
docker-compose down
```

---

## 🌐 Accès aux Services

| 🔗 Service | URL | Identifiants |
|-----------|-----|--------------|
| 🎨 **Application React** | [http://localhost:3000](http://localhost:3000) | - |
| 🔌 **API Spring Boot** | [http://localhost:8081](http://localhost:8081) | user / password |
| 📚 **Swagger UI** | [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html) | user / password |
| 📊 **Grafana** | [http://localhost:3001](http://localhost:3001) | admin / admin |
| 📈 **Prometheus** | [http://localhost:9090](http://localhost:9090) | - |
| 🗄️ **MariaDB** | localhost:3306 | root / root |

---

## ✨ Fonctionnalités Principales

### 🎯 Gestion des Voitures
- ➕ **Création** : Ajouter une nouvelle voiture avec formulaire complet
- 📋 **Liste** : Affichage de toutes les voitures avec pagination
- ✏️ **Modification** : Édition simple ou en lot des voitures
- 🗑️ **Suppression** : Suppression avec confirmation et refresh automatique
- 🔍 **Recherche** : Filtrage par marque, couleur, année

### 🔐 Sécurité
- 🔒 Authentification HTTP Basic
- 👤 Rôles : USER et ADMIN
- 🛡️ Endpoints sécurisés
- 🔑 Gestion des sessions

### 📊 Monitoring en Temps Réel
- 🖥️ **Métriques Système** : CPU, RAM, Disque
- ⚙️ **Métriques Application** : Requêtes HTTP, latence
- ☕ **JVM Monitoring** : Heap, threads, garbage collection
- 🗄️ **Base de Données** : Connexions actives, pool

### 🎨 Interface Utilisateur
- 🌈 Design moderne avec gradient personnalisé
- 📱 Totalement responsive (mobile, tablet, desktop)
- ⚡ Navigation fluide avec React Router
- 🎭 Composants Bootstrap stylisés
- 💻 Footer avec crédits développeur

---

## 🔧 Configuration Avancée

### Variables d'Environnement
```env
# Base de données
MYSQL_ROOT_PASSWORD=root
MYSQL_DATABASE=springboot
MYSQL_USER=user
MYSQL_PASSWORD=password

# Application
SPRING_PROFILES_ACTIVE=prod
SERVER_PORT=8081

# Grafana
GF_SECURITY_ADMIN_PASSWORD=admin
GF_INSTALL_PLUGINS=grafana-piechart-panel
```

### Ports Réseau

| Port | Service | Description |
|------|---------|-------------|
| 3000 | React | Interface utilisateur |
| 3001 | Grafana | Dashboards monitoring |
| 3306 | MariaDB | Base de données |
| 8081 | Spring Boot | API REST |
| 9090 | Prometheus | Collecte métriques |
| 9100 | Node Exporter | Métriques système |

---

## 📡 API REST - Endpoints

### Voitures
```http
GET    /api/voitures              # Liste toutes les voitures
GET    /api/voitures/{id}         # Récupère une voiture
POST   /api/voitures              # Crée une voiture
PUT    /api/voitures/{id}         # Modifie une voiture
DELETE /api/voitures/{id}         # Supprime une voiture
```

### Recherche
```http
GET /api/voitures/search/marque?marque=Toyota
GET /api/voitures/search/couleur?couleur=Rouge
GET /api/voitures/search/annee?annee=2020
```

### Monitoring
```http
GET /actuator/health              # État de l'application
GET /actuator/prometheus          # Métriques pour Prometheus
GET /actuator/metrics             # Métriques détaillées
```

### Exemple cURL
```bash
# Lister les voitures
curl -u user:password http://localhost:8081/api/voitures

# Créer une voiture
curl -X POST http://localhost:8081/api/voitures \
  -u user:password \
  -H "Content-Type: application/json" \
  -d '{
    "marque": "BMW",
    "modele": "X5",
    "couleur": "Noir",
    "immatricule": "AB-123-CD",
    "annee": 2023,
    "prix": 45000
  }'
```

---

## 🧪 Tests

### Backend (JUnit)
```bash
# Tous les tests
mvn test

# Test spécifique
mvn test -Dtest=VoitureControllerTest

# Avec couverture
mvn test jacoco:report
```

### Frontend (Jest)
```bash
cd frontend
npm test

# Mode watch
npm test -- --watch

# Couverture
npm test -- --coverage
```

---

## 📊 Dashboards Grafana

### Dashboards Disponibles

1. **📈 Main Dashboard**
    - Vue d'ensemble de l'application
    - Nombre total de voitures
    - Requêtes par seconde
    - Temps de réponse moyen

2. **🖥️ System Metrics**
    - Utilisation CPU
    - Consommation RAM
    - Espace disque
    - Trafic réseau

3. **☕ Spring Boot Monitoring**
    - Heap memory usage
    - Threads actifs
    - Garbage collection
    - Connexions DB

4. **🗄️ Database Dashboard**
    - Requêtes SQL
    - Pool de connexions
    - Slow queries
    - Transactions

---

## 🚀 Déploiement

### Mode Développement
```bash
# Avec logs en temps réel
docker-compose up

# Reconstruction complète
docker-compose up --build --force-recreate
```

### Mode Production
```bash
# Build optimisé
docker-compose -f docker-compose.prod.yml build

# Démarrage
docker-compose -f docker-compose.prod.yml up -d

# Vérification
docker-compose -f docker-compose.prod.yml ps
```

---

## 🐛 Dépannage

### React ne démarre pas ?
```bash
docker-compose logs react-app
docker-compose restart react-app
```

### Base de données inaccessible ?
```bash
docker-compose logs springboot-mariadb
docker exec -it <container-id> mysql -uroot -proot
```

### Port déjà utilisé ?
```bash
# Linux/Mac
sudo lsof -i :3000
sudo kill -9 <PID>

# Windows
netstat -ano | findstr :3000
taskkill /PID <PID> /F
```

---

## 📚 Documentation Complémentaire

- 📖 [Guide Spring Boot](https://spring.io/guides)
- ⚛️ [Documentation React](https://react.dev)
- 🐳 [Docker Best Practices](https://docs.docker.com/develop/dev-best-practices/)
- 📊 [Grafana Tutorials](https://grafana.com/tutorials/)

---

## 🎓 Compétences Démontrées

✅ Architecture Full Stack complète  
✅ API REST avec Spring Boot  
✅ Interface React moderne et responsive  
✅ Authentification et sécurité  
✅ Containerisation avec Docker  
✅ Monitoring et observabilité  
✅ Gestion de base de données relationnelle  
✅ CI/CD et DevOps

---

## 👨‍💻 Auteur

**Ilyass Chraa**  
📧 Email: [ilyass.chraa1@gmail.com]  
🔗 LinkedIn: [https://www.linkedin.com/in/ilyas-chraa/]  
🐙 GitHub: [@restlessness-1337](https://github.com/restlessness-1337)

---

## 📄 Licence

Ce projet est un projet académique développé dans le cadre d'une formation en développement Full Stack.

---

## 🙏 Remerciements

Merci aux technologies open-source utilisées dans ce projet :
- Spring Framework Team
- React Team
- Docker Inc.
- Prometheus & Grafana Communities

---

<div align="center">

### ⭐ Si ce projet vous a aidé, n'hésitez pas à lui donner une étoile !


*Développé avec ❤️ pour l'apprentissage*

</div>