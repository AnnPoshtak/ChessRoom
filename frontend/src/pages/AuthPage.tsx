import { GoogleLogin } from '@react-oauth/google';
import { useNavigate } from 'react-router-dom';
import { useState } from 'react';
import { api } from '../api/api';

export default function AuthPage() {
  const navigate = useNavigate();
  const [error, setError] = useState('');

  const handleSuccess = async (credentialResponse) => {
    try {
      setError('');
      const { data } = await api.post('/api/auth/google', {
        token: credentialResponse.credential,
      });

      localStorage.setItem('accessToken', data.accessToken || credentialResponse.credential);
      if (data.refreshToken) {
        localStorage.setItem('refreshToken', data.refreshToken);
      }
      localStorage.setItem('user', JSON.stringify(data));

      navigate('/', { replace: true });
    } catch (err) {
      console.error('Помилка авторизації:', err);
      setError('Не вдалося увійти. Спробуйте ще раз.');
    }
  };

  return (
    <div
      className="flex min-h-screen w-full items-center justify-center bg-[#f4ede2] px-6 py-10 text-[#3e3127]"
      style={{
        backgroundImage:
          'linear-gradient(45deg, rgba(168,142,115,0.12) 25%, transparent 25%), linear-gradient(-45deg, rgba(168,142,115,0.12) 25%, transparent 25%), linear-gradient(45deg, transparent 75%, rgba(168,142,115,0.12) 75%), linear-gradient(-45deg, transparent 75%, rgba(168,142,115,0.12) 75%)',
        backgroundSize: '72px 72px',
        backgroundPosition: '0 0, 0 36px, 36px -36px, -36px 0',
      }}
    >
      <div className="flex w-full max-w-[360px] flex-col items-center rounded-2xl border border-[#e3d4c0] bg-[#fffdf8] px-8 py-10 text-center shadow-[0_12px_36px_rgba(92,68,48,0.08)]">
        <h1 className="mb-6 text-2xl font-semibold text-[#2d2118]">
          Вхід в акаунт
        </h1>

        <GoogleLogin
          onSuccess={handleSuccess}
          onError={() => setError('Помилка входу через Google.')}
          theme="outline"
          shape="pill"
          size="large"
          text="continue_with"
        />

        {error && <p className="mt-3 text-xs text-[#c2413b]">{error}</p>}
      </div>
    </div>
  );
}