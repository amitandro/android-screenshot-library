# Deployment Guide

Production deployment guide for the Screenshot Library system.

## Table of Contents

1. [Backend Deployment](#backend-deployment)
2. [Android App Deployment](#android-app-deployment)
3. [iOS App Deployment](#ios-app-deployment)
4. [Environment Configuration](#environment-configuration)
5. [Monitoring & Maintenance](#monitoring--maintenance)

## Backend Deployment

### Option 1: Traditional Server Deployment

#### Prerequisites
- Ubuntu 20.04+ or similar Linux distribution
- Java 17 installed
- PostgreSQL 12+ installed
- Nginx (optional, for reverse proxy)

#### Steps

1. **Prepare the server**
   ```bash
   sudo apt update
   sudo apt install openjdk-17-jdk postgresql nginx
   ```

2. **Create database**
   ```bash
   sudo -u postgres psql
   CREATE DATABASE screenshotdb;
   CREATE USER screenshot WITH PASSWORD 'your_password';
   GRANT ALL PRIVILEGES ON DATABASE screenshotdb TO screenshot;
   \q
   ```

3. **Build application**
   ```bash
   cd backend
   mvn clean package -DskipTests
   ```

4. **Create service file**
   ```bash
   sudo nano /etc/systemd/system/screenshot-backend.service
   ```

   Add:
   ```ini
   [Unit]
   Description=Screenshot Backend Service
   After=network.target postgresql.service

   [Service]
   Type=simple
   User=screenshot
   WorkingDirectory=/opt/screenshot-backend
   ExecStart=/usr/bin/java -jar /opt/screenshot-backend/screenshot-backend-1.0.0.jar
   Restart=on-failure
   RestartSec=10
   StandardOutput=syslog
   StandardError=syslog
   SyslogIdentifier=screenshot-backend

   [Install]
   WantedBy=multi-user.target
   ```

5. **Deploy application**
   ```bash
   sudo mkdir -p /opt/screenshot-backend
   sudo cp target/screenshot-backend-1.0.0.jar /opt/screenshot-backend/
   sudo cp src/main/resources/application-prod.yml /opt/screenshot-backend/application.yml
   ```

6. **Configure environment**
   ```bash
   sudo nano /opt/screenshot-backend/application.yml
   ```

   Update database credentials and other settings.

7. **Start service**
   ```bash
   sudo systemctl daemon-reload
   sudo systemctl enable screenshot-backend
   sudo systemctl start screenshot-backend
   sudo systemctl status screenshot-backend
   ```

8. **Configure Nginx (optional)**
   ```nginx
   server {
       listen 80;
       server_name api.yourdomaincom;

       location / {
           proxy_pass http://localhost:8080;
           proxy_set_header Host $host;
           proxy_set_header X-Real-IP $remote_addr;
           proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
           proxy_set_header X-Forwarded-Proto $scheme;
       }
   }
   ```

### Option 2: Docker Deployment

#### Single Container

1. **Build image**
   ```bash
   cd backend
   mvn clean package
   docker build -t screenshot-backend:1.0.0 .
   ```

2. **Run container**
   ```bash
   docker run -d \
     --name screenshot-backend \
     -p 8080:8080 \
     -e SPRING_PROFILES_ACTIVE=prod \
     -e SPRING_DATASOURCE_URL=jdbc:postgresql://db-host:5432/screenshotdb \
     -e SPRING_DATASOURCE_USERNAME=screenshot \
     -e SPRING_DATASOURCE_PASSWORD=your_password \
     -v /opt/screenshots:/app/screenshots \
     screenshot-backend:1.0.0
   ```

#### Using Docker Compose

1. **Configure docker-compose.yml**
   ```yaml
   version: '3.8'
   
   services:
     backend:
       image: screenshot-backend:1.0.0
       ports:
         - "8080:8080"
       environment:
         - SPRING_PROFILES_ACTIVE=prod
         - SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/screenshotdb
         - SPRING_DATASOURCE_USERNAME=postgres
         - SPRING_DATASOURCE_PASSWORD=postgres
       depends_on:
         - db
       restart: unless-stopped
     
     db:
       image: postgres:15
       environment:
         - POSTGRES_DB=screenshotdb
         - POSTGRES_USER=postgres
         - POSTGRES_PASSWORD=postgres
       volumes:
         - postgres-data:/var/lib/postgresql/data
       restart: unless-stopped
   
   volumes:
     postgres-data:
   ```

2. **Deploy**
   ```bash
   docker-compose up -d
   ```

### Option 3: Cloud Platform Deployment

#### AWS Elastic Beanstalk

1. **Install EB CLI**
   ```bash
   pip install awsebcli
   ```

2. **Initialize**
   ```bash
   cd backend
   eb init
   ```

3. **Create environment**
   ```bash
   eb create screenshot-backend-prod
   ```

4. **Deploy**
   ```bash
   mvn clean package
   eb deploy
   ```

#### Google Cloud Platform (Cloud Run)

1. **Build container**
   ```bash
   gcloud builds submit --tag gcr.io/PROJECT-ID/screenshot-backend
   ```

2. **Deploy**
   ```bash
   gcloud run deploy screenshot-backend \
     --image gcr.io/PROJECT-ID/screenshot-backend \
     --platform managed \
     --region us-central1 \
     --allow-unauthenticated
   ```

#### Heroku

1. **Login to Heroku**
   ```bash
   heroku login
   ```

2. **Create app**
   ```bash
   heroku create screenshot-backend
   ```

3. **Add PostgreSQL**
   ```bash
   heroku addons:create heroku-postgresql:hobby-dev
   ```

4. **Deploy**
   ```bash
   git push heroku main
   ```

## Android App Deployment

### Google Play Store

#### 1. Prepare for Release

**Update build.gradle:**
```gradle
android {
    defaultConfig {
        versionCode 1
        versionName "1.0.0"
    }
    
    signingConfigs {
        release {
            storeFile file("release-keystore.jks")
            storePassword System.getenv("KEYSTORE_PASSWORD")
            keyAlias "screenshot-app"
            keyPassword System.getenv("KEY_PASSWORD")
        }
    }
    
    buildTypes {
        release {
            minifyEnabled true
            shrinkResources true
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
            signingConfig signingConfigs.release
        }
    }
}
```

#### 2. Generate Signing Key

```bash
keytool -genkey -v -keystore release-keystore.jks \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -alias screenshot-app
```

**Store keystore safely and never commit to version control!**

#### 3. Build Release APK/AAB

**APK:**
```bash
./gradlew assembleRelease
```

**AAB (recommended for Play Store):**
```bash
./gradlew bundleRelease
```

Output: `app/build/outputs/bundle/release/app-release.aab`

#### 4. Upload to Play Store

1. Go to [Google Play Console](https://play.google.com/console)
2. Create new application
3. Fill in store listing details
4. Upload AAB
5. Set up content rating
6. Set pricing & distribution
7. Submit for review

### Internal Distribution (Firebase App Distribution)

1. **Add Firebase to project**
   ```bash
   # In app/build.gradle
   plugins {
       id 'com.google.firebase.appdistribution'
   }
   ```

2. **Upload APK**
   ```bash
   ./gradlew assembleDebug appDistributionUploadDebug
   ```

## iOS App Deployment

### App Store

#### 1. Prepare for Release

**Update version in Xcode:**
1. Select project → Target → General
2. Set Version to "1.0.0"
3. Set Build to "1"

**Update Info.plist:**
- Add privacy usage descriptions
- Configure capabilities
- Set bundle identifier

#### 2. Archive Build

1. Select "Any iOS Device" or "Generic iOS Device"
2. Product → Archive
3. Wait for archive to complete

#### 3. Distribute

1. Window → Organizer
2. Select your archive
3. Click "Distribute App"
4. Choose "App Store Connect"
5. Follow the wizard
6. Upload to App Store Connect

#### 4. Submit for Review

1. Go to [App Store Connect](https://appstoreconnect.apple.com)
2. Select your app
3. Complete app information:
   - Screenshots
   - Description
   - Keywords
   - Support URL
   - Privacy Policy
4. Submit for review

### TestFlight (Beta Testing)

1. **Upload build** (same as App Store steps 1-3)
2. **Configure TestFlight:**
   - Go to App Store Connect
   - Select TestFlight tab
   - Add external testers
   - Add test information
3. **Distribute:**
   - Testers receive email invitation
   - Install via TestFlight app

## Environment Configuration

### Backend Production Settings

**application-prod.yml:**
```yaml
spring:
  datasource:
    url: ${DATABASE_URL}
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
    
  jpa:
    hibernate:
      ddl-auto: validate  # Never use 'create' or 'update' in production
    show-sql: false

server:
  port: ${PORT:8080}
  
logging:
  level:
    root: INFO
    pl.polidea.asl: INFO
  file:
    name: /var/log/screenshot-backend/app.log

screenshot:
  storage:
    location: ${STORAGE_PATH:/opt/screenshots}
```

### Mobile App Configuration

**Android (build.gradle):**
```gradle
android {
    buildTypes {
        release {
            buildConfigField "String", "API_BASE_URL", "\"https://api.yourapp.com/\""
        }
        debug {
            buildConfigField "String", "API_BASE_URL", "\"http://10.0.2.2:8080/\""
        }
    }
}
```

**iOS (Config.swift):**
```swift
struct Config {
    #if DEBUG
    static let apiBaseURL = "http://localhost:8080"
    #else
    static let apiBaseURL = "https://api.yourapp.com"
    #endif
}
```

## SSL/TLS Configuration

### Backend (using Let's Encrypt)

1. **Install Certbot**
   ```bash
   sudo apt install certbot python3-certbot-nginx
   ```

2. **Obtain certificate**
   ```bash
   sudo certbot --nginx -d api.yourapp.com
   ```

3. **Auto-renewal**
   ```bash
   sudo certbot renew --dry-run
   ```

### Mobile Apps

**Android:** Update Network Security Config

**iOS:** App Transport Security already enforces HTTPS

## Monitoring & Maintenance

### Backend Monitoring

**Application logs:**
```bash
# Systemd service
sudo journalctl -u screenshot-backend -f

# Docker
docker logs -f screenshot-backend
```

**Database monitoring:**
```sql
-- Check table sizes
SELECT 
    schemaname,
    tablename,
    pg_size_pretty(pg_total_relation_size(schemaname||'.'||tablename)) AS size
FROM pg_tables
WHERE schemaname = 'public'
ORDER BY pg_total_relation_size(schemaname||'.'||tablename) DESC;

-- Check active connections
SELECT count(*) FROM pg_stat_activity;
```

**Health checks:**
```bash
# Add Spring Actuator
# In pom.xml:
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>

# Check health
curl http://localhost:8080/actuator/health
```

### Backup Strategy

**Database backups:**
```bash
# PostgreSQL backup
pg_dump -U screenshot screenshotdb > backup_$(date +%Y%m%d).sql

# Restore
psql -U screenshot screenshotdb < backup_20240101.sql
```

**Automated backups (cron):**
```bash
# Edit crontab
crontab -e

# Add daily backup at 2 AM
0 2 * * * /usr/local/bin/backup-screenshot-db.sh
```

### Scaling Considerations

**Horizontal Scaling:**
- Deploy multiple backend instances
- Use load balancer (AWS ALB, nginx)
- Configure session management

**Database Scaling:**
- Read replicas for reporting
- Connection pooling
- Query optimization

**Caching:**
- Add Redis for session storage
- Cache frequently accessed data
- Use CDN for static assets

## CI/CD Pipeline

### GitHub Actions Example

```yaml
name: Deploy

on:
  push:
    branches: [ main ]

jobs:
  deploy-backend:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 17
        uses: actions/setup-java@v2
        with:
          java-version: '17'
      - name: Build with Maven
        run: cd backend && mvn clean package
      - name: Deploy to server
        run: |
          scp target/*.jar user@server:/opt/screenshot-backend/
          ssh user@server 'sudo systemctl restart screenshot-backend'
```

## Rollback Procedures

### Backend Rollback

```bash
# Stop current version
sudo systemctl stop screenshot-backend

# Deploy previous version
sudo cp /opt/screenshot-backend/backup/screenshot-backend-0.9.0.jar \
       /opt/screenshot-backend/screenshot-backend-1.0.0.jar

# Start service
sudo systemctl start screenshot-backend
```

### Mobile App Rollback

- **Android:** Release previous version from Play Console
- **iOS:** Submit previous build from App Store Connect

---

## Post-Deployment Checklist

- [ ] Backend health check passes
- [ ] Database connections working
- [ ] SSL certificates valid
- [ ] Monitoring alerts configured
- [ ] Backup system tested
- [ ] Mobile apps can reach API
- [ ] Error tracking enabled
- [ ] Performance metrics collected
- [ ] Documentation updated
- [ ] Team notified of deployment

---

For detailed setup instructions, see [INSTALL.md](INSTALL.md)
