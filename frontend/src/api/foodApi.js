import api from './axios';

export const getFoods = () => api.get('/api/foods');
export const getTournamentFoods = () => api.get('/api/foods/tournament');
export const getFoodsByWeather = (tag) => api.get('/api/foods/weather', { params: { tag } });
