# CAS SSO Authentication Integration

This document explains how to configure and use CAS SSO authentication in Judgels.

## Overview

Judgels now supports external authentication via CAS (Central Authentication Service) SSO. This integration uses the Apereo CAS Client library and supports CAS Protocol 3.0.

## Configuration

### 1. Enable CAS Authentication

Add the following configuration to your `judgels-server.yml`:

```yaml
jophiel:
  auth:
    cas:
      serverUrl: https://cas.ipb.ac.id/cas
      serviceUrl: http://localhost:9101
      protocolVersion: CAS30
```

**Configuration Parameters:**

- `serverUrl`: The base URL of your CAS server (e.g., `https://cas.ipb.ac.id/cas`)
- `serviceUrl`: The base URL of your Judgels instance (e.g., `https://judgels.example.com`)
- `protocolVersion`: CAS protocol version (default: `CAS30`)

### 2. User Accounts

**Important:** CAS SSO requires that users already exist in the Judgels database with matching usernames.

When a user logs in via CAS:

1. Judgels validates the CAS ticket with your CAS server
2. Receives the username from CAS
3. Looks up the user in the local database
4. Creates a session if the user exists

**User Creation Options:**

**Option A: Manual User Creation**
Create users in Judgels with usernames that match your CAS usernames.

**Option B: Auto-Registration (Future Enhancement)**
Currently, users must exist in Judgels before they can log in via CAS. Auto-registration can be implemented by modifying the `casCallback` method in `IndexResource.java`.

### 3. CAS Server Configuration

Your CAS server should be configured to:

- Support CAS Protocol 3.0
- Allow your Judgels service URL as a registered service
- Optionally return user attributes (email, name) for enhanced user experience

## Login Flow

1. User visits `/login` page
2. User clicks "Log in with IPB SSO" button
3. User is redirected to CAS server at `https://cas.ipb.ac.id/cas/login?service=...`
4. User authenticates with CAS
5. CAS redirects back to Judgels with a ticket: `/login/cas/callback?ticket=ST-xxx`
6. Judgels validates the ticket with CAS server
7. Judgels creates a session for the authenticated user
8. User is redirected to `/problems`

## API Endpoints

### GET `/login/cas`

Initiates CAS login flow. Redirects to CAS server login page.

### GET `/login/cas/callback?ticket=<ticket>`

CAS callback endpoint. Validates the ticket and creates user session.

**Query Parameters:**

- `ticket`: CAS service ticket returned by CAS server

**Responses:**

- Success: Redirect to `/problems` with session cookie
- User not found: Redirect to `/login?error=user_not_found`
- Auth failed: Redirect to `/login?error=cas_auth_failed`

## Testing

### Local Development

1. Configure `serviceUrl` to match your local Judgels instance:

   ```yaml
   cas:
     serverUrl: https://cas.ipb.ac.id/cas
     serviceUrl: http://localhost:9101
   ```

2. Ensure the CAS server allows `http://localhost:9101` as a valid service

3. Create test users in Judgels with usernames matching CAS accounts

### Production Deployment

1. Update `serviceUrl` to your production domain:

   ```yaml
   cas:
     serverUrl: https://cas.ipb.ac.id/cas
     serviceUrl: https://judgels.yourdomain.com
   ```

2. Ensure HTTPS is enabled for production
3. Register your production URL with the CAS server administrator

## Troubleshooting

### "User not found" error

- Verify the user exists in Judgels with the exact username from CAS
- Check CAS server logs to confirm the username being returned

### "CAS auth failed" error

- Check that `serverUrl` is correct and accessible
- Verify `serviceUrl` matches the registered service in CAS
- Check Judgels server logs for detailed error messages
- Ensure CAS server certificate is trusted (for HTTPS)

### Login button not appearing

- Verify CAS configuration is present in `judgels-server.yml`
- Restart Judgels server after configuration changes
- Check that `jophiel.auth.cas` section is properly indented in YAML

## Security Considerations

1. **Always use HTTPS in production** for both Judgels and CAS communication
2. **Service URL validation**: CAS server should validate that service URLs match registered services
3. **Session management**: Sessions expire after 7 days by default
4. **User verification**: Users must exist in Judgels before CAS login is permitted

## Implementation Details

### Files Modified/Created

**Backend:**

- `CasAuthConfiguration.java`: Configuration class for CAS settings
- `CasAuth.java`: CAS authentication handler
- `AuthConfiguration.java`: Updated to include CAS config
- `AuthModule.java`: Updated to provide CasAuth dependency
- `IndexResource.java`: Added CAS login endpoints
- `LoginView.java`: Updated to pass CAS auth availability
- `build.gradle`: Added Apereo CAS client dependency

**Frontend:**

- `loginView.ftl`: Updated to show CAS login button

**Configuration:**

- `gradle.properties`: Added CAS client version
- `judgels-server.yml.example`: Added CAS configuration example

## Future Enhancements

Potential improvements:

1. **Auto-registration**: Automatically create users on first CAS login
2. **Attribute mapping**: Use CAS attributes to populate user profile (email, name)
3. **Single logout**: Implement CAS single logout (SLO) to logout from CAS when logging out of Judgels
4. **SAML support**: Add SAML 2.0 as an alternative to CAS protocol
5. **Multiple identity providers**: Support multiple CAS/SAML providers

## Support

For issues or questions:

1. Check CAS server connectivity and configuration
2. Review Judgels server logs at `var/log/judgels-server.log`
3. Verify user exists in database
4. Contact CAS server administrator for service registration issues
