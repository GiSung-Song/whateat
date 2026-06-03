import { useState, useEffect } from 'react';
import { getTournamentFoods } from '../../api/foodApi';

export default function TournamentPage() {
  const [candidates, setCandidates] = useState([]);
  const [current, setCurrent] = useState(0);
  const [winners, setWinners] = useState([]);
  const [champion, setChampion] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    getTournamentFoods().then((res) => {
      setCandidates(res.data.data);
      setLoading(false);
    });
  }, []);

  const getRoundName = () => {
    const remaining = candidates.length;
    if (remaining === 2) return '결승';
    if (remaining === 4) return '4강';
    if (remaining === 8) return '8강';
    return `${remaining}강`;
  };

  const pick = (chosen) => {
    const next = winners.concat(chosen);
    const nextIdx = current + 2;

    if (nextIdx >= candidates.length) {
      if (next.length === 1) {
        setChampion(next[0]);
        return;
      }
      setCandidates(next);
      setWinners([]);
      setCurrent(0);
    } else {
      setWinners(next);
      setCurrent(nextIdx);
    }
  };

  if (loading) return <div style={{ textAlign: 'center', marginTop: 100 }}>불러오는 중...</div>;

  if (champion) {
    return (
      <div style={{ textAlign: 'center', marginTop: 80 }}>
        <h2>🏆 오늘의 음식은...</h2>
        <div style={{ fontSize: 60, margin: '30px 0' }}>🍽️</div>
        <h1 style={{ fontSize: 48, color: '#ff6b35' }}>{champion.name}</h1>
        <p style={{ color: '#666' }}>{champion.description}</p>
        <button onClick={() => window.location.reload()} style={{ marginTop: 30, padding: '12px 30px', fontSize: 16, cursor: 'pointer' }}>
          다시 하기
        </button>
      </div>
    );
  }

  const left = candidates[current];
  const right = candidates[current + 1];

  return (
    <div style={{ maxWidth: 700, margin: '40px auto', padding: '0 20px', textAlign: 'center' }}>
      <h2>🏆 음식 이상형 월드컵</h2>
      <p style={{ color: '#888' }}>{getRoundName()} — {Math.floor(current / 2) + 1} / {candidates.length / 2} 경기</p>
      <div style={{ display: 'flex', gap: 20, marginTop: 30 }}>
        {[left, right].map((food, i) => (
          <button
            key={food.id}
            onClick={() => pick(food)}
            style={{
              flex: 1, padding: '40px 20px', fontSize: 22, fontWeight: 'bold',
              cursor: 'pointer', borderRadius: 12, border: '2px solid #ddd',
              background: '#fff', transition: 'all 0.2s',
            }}
            onMouseEnter={(e) => { e.currentTarget.style.borderColor = '#ff6b35'; e.currentTarget.style.background = '#fff5f2'; }}
            onMouseLeave={(e) => { e.currentTarget.style.borderColor = '#ddd'; e.currentTarget.style.background = '#fff'; }}
          >
            {food.name}
            <p style={{ fontSize: 14, fontWeight: 'normal', color: '#666', marginTop: 8 }}>{food.description}</p>
          </button>
        ))}
      </div>
      <p style={{ marginTop: 20, color: '#bbb', fontSize: 13 }}>VS</p>
    </div>
  );
}
