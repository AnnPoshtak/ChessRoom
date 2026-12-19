import { GoogleLogin } from '@react-oauth/google';
import { useNavigate } from 'react-router-dom';
import { api } from '../api/api'; // перевір шлях до свого api.js

export default function AuthPage() {
  const navigate = useNavigate();

  const handleSuccess = async (credentialResponse) => {
    try {
      const { data } = await api.post('/api/auth/google', {
        token: credentialResponse.credential,
      });

      // Поки бекенд ще не видає власний JWT, можна тимчасово класти token від Google,
      // або data.accessToken, коли додаси JWT на бекенді
      localStorage.setItem('cq_token', data.accessToken || credentialResponse.credential);
      
      navigate('/home');
    } catch (error) {
      console.error('Помилка авторизації:', error);
    }
  };

  return (
    <div
      style={{
        minHeight: '100vh',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        backgroundColor: '#ffffff',
      }}
    >
      <GoogleLogin
        onSuccess={handleSuccess}
        onError={() => console.log('Помилка входу через Google')}
      />
    </div>
  );
}