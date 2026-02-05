# Quick Start Guide: CAS SSO Integration

## Setup Steps

### 1. Add CAS Configuration

Edit `judgels-backends/judgels-server-app/var/conf/judgels-server.yml` and add:

```yaml
jophiel:
  auth:
    cas:
      serverUrl: https://cas.ipb.ac.id/cas
      serviceUrl: http://localhost:9101 # Change to your domain in production
      protocolVersion: CAS30
```

### 2. Restart Judgels Server

```bash
cd judgels-backends
./gradlew :judgels-server-app:run
```

### 3. Test the Integration

1. Navigate to `http://localhost:9101/login`
2. You should see a new button: **"Log in with IPB SSO"**
3. Click the button to be redirected to CAS server
4. After successful CAS authentication, you'll be redirected back to Judgels

## Important Notes

### User Requirements

- Users **must already exist** in Judgels database
- Username in Judgels **must match** CAS username
- Create users before they can log in via CAS

### Creating Test Users

If using the default setup, you can create users via:

1. Direct database insertion
2. User registration (if enabled)
3. Superadmin account creation

Example SQL:

```sql
INSERT INTO judgels_jophiel.jophiel_user (jid, username, email)
VALUES ('JIDUSERxxxxxxxx', 'cas_username', 'user@ipb.ac.id');
```

### Production Deployment

For production, update the configuration:

```yaml
jophiel:
  auth:
    cas:
      serverUrl: https://cas.ipb.ac.id/cas
      serviceUrl: https://judgels.yourdomain.com
      protocolVersion: CAS30
```

### Troubleshooting

**Button doesn't appear:**

- Check YAML indentation
- Verify configuration is under `jophiel.auth.cas`
- Restart server after config changes

**"User not found" error:**

- User doesn't exist in Judgels
- Username mismatch between CAS and Judgels
- Check database for exact username

**CAS authentication fails:**

- Verify `serverUrl` is correct
- Check network connectivity to CAS server
- Ensure service URL is registered with CAS admin

## What Was Changed

### Backend Files Added/Modified:

- ✅ `CasAuthConfiguration.java` - CAS settings
- ✅ `CasAuth.java` - CAS authentication logic
- ✅ `AuthConfiguration.java` - Added CAS support
- ✅ `AuthModule.java` - Dependency injection for CAS
- ✅ `IndexResource.java` - CAS login endpoints
- ✅ `LoginView.java` - UI data for CAS button
- ✅ `build.gradle` - CAS client dependency
- ✅ `gradle.properties` - CAS version config

### Frontend Files Modified:

- ✅ `loginView.ftl` - CAS login button UI

### Configuration:

- ✅ `judgels-server.yml.example` - Configuration template

## Next Steps

See `CAS_SSO_INTEGRATION.md` for:

- Detailed configuration options
- Security considerations
- API documentation
- Advanced features
- Future enhancements
