import { Button, Intent } from '@blueprintjs/core';

import { APP_CONFIG } from '../../../../conf';

import './CasAuth.scss';

export default function CasAuth() {
  if (!APP_CONFIG.casAuth) {
    return null;
  }

  const handleCasLogin = () => {
    // Redirect to backend CAS login endpoint (not API route, direct backend route)
    const baseUrl = APP_CONFIG.apiUrl.replace('/api/v2', '');
    window.location.href = `${baseUrl}/login/cas`;
  };

  return (
    <>
      <Button
        className="cas-auth-button"
        intent={Intent.PRIMARY}
        text="Log in with IPB SSO"
        icon="log-in"
        onClick={handleCasLogin}
        fill
        large
      />
      <hr />
    </>
  );
}
