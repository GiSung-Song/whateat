import { useNavigate } from 'react-router-dom';
import useAuthStore from '../../store/authStore';

export default function HomePage() {
  const navigate = useNavigate();
  const { logout } = useAuthStore();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <div style={{ maxWidth: 600, margin: '60px auto', padding: '0 20px', textAlign: 'center' }}>
      <h1>🍽️ 뭐 먹을까?</h1>
      <p style={{ color: '#666', marginBottom: 40 }}>오늘 뭐 먹을지 고민된다면?</p>
      <div style={{ display: 'flex', flexDirection: 'column', gap: 16 }}>
        <button
          onClick={() => navigate('/tournament')}
          style={{ padding: '20px', fontSize: 18, cursor: 'pointer', borderRadius: 8, border: '2px solid #ff6b35', background: '#fff', color: '#ff6b35' }}
        >
          🏆 음식 이상형 월드컵
        </button>
        <button
          onClick={() => navigate('/search')}
          style={{ padding: '20px', fontSize: 18, cursor: 'pointer', borderRadius: 8, border: '2px solid #4caf50', background: '#fff', color: '#4caf50' }}
        >
          📍 주변 식당 찾기
        </button>
        <button
          onClick={() => navigate('/weather')}
          style={{ padding: '20px', fontSize: 18, cursor: 'pointer', borderRadius: 8, border: '2px solid #2196f3', background: '#fff', color: '#2196f3' }}
        >
          🌤️ 날씨별 추천
        </button>
      </div>
      <button onClick={handleLogout} style={{ marginTop: 40, padding: '8px 20px', cursor: 'pointer' }}>
        로그아웃
      </button>
    </div>
  );
}
