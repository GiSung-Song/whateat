import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import useAuthStore from './store/authStore';
import LoginPage from './pages/auth/LoginPage';
import RegisterPage from './pages/auth/RegisterPage';
import HomePage from './pages/home/HomePage';
import TournamentPage from './pages/tournament/TournamentPage';

function PrivateRoute({ children }) {
  const { isAuthenticated } = useAuthStore();
  return isAuthenticated ? children : <Navigate to="/login" replace />;
}

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/login" element={<LoginPage />} />
        <Route path="/register" element={<RegisterPage />} />
        <Route path="/" element={<PrivateRoute><HomePage /></PrivateRoute>} />
        <Route path="/tournament" element={<PrivateRoute><TournamentPage /></PrivateRoute>} />
        <Route path="/search" element={<PrivateRoute><div style={{textAlign:'center',marginTop:100}}>주변 식당 찾기 (카카오 키 발급 후 구현)</div></PrivateRoute>} />
        <Route path="/weather" element={<PrivateRoute><div style={{textAlign:'center',marginTop:100}}>날씨 추천 (구현 예정)</div></PrivateRoute>} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
