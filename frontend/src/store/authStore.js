import { create } from 'zustand';

const useAuthStore = create((set) => ({
  isAuthenticated: !!localStorage.getItem('accessToken'),
  login: (accessToken) => {
    localStorage.setItem('accessToken', accessToken);
    set({ isAuthenticated: true });
  },
  logout: () => {
    localStorage.removeItem('accessToken');
    set({ isAuthenticated: false });
  },
}));

export default useAuthStore;
