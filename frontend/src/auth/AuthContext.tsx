import { createContext, useContext, useEffect, useState, type ReactNode } from 'react';
import { httpClient } from '../api/httpClient';

export interface CurrentUser {
  id: string;
  username: string;
  role: 'USER' | 'ADMIN';
}

interface AuthContextValue {
  user: CurrentUser | null;
  loading: boolean;
  login: (username: string, password: string) => Promise<void>;
  register: (username: string, email: string, password: string) => Promise<void>;
  logout: () => Promise<void>;
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined);

export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<CurrentUser | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    // This also primes the XSRF-TOKEN cookie for the session, since the backend
    // sets it on every response regardless of authentication outcome.
    httpClient
      .get<CurrentUser>('/api/auth/me')
      .then((response) => setUser(response.data))
      .catch(() => setUser(null))
      .finally(() => setLoading(false));
  }, []);

  async function login(username: string, password: string) {
    const response = await httpClient.post<CurrentUser>('/api/auth/login', { username, password });
    setUser(response.data);
  }

  async function register(username: string, email: string, password: string) {
    await httpClient.post('/api/auth/register', { username, email, password });
    await login(username, password);
  }

  async function logout() {
    await httpClient.post('/api/auth/logout');
    setUser(null);
    // Logout clears the XSRF-TOKEN cookie server-side. Without re-priming it here,
    // the next login/register submission would carry a stale-or-missing token and
    // be rejected with 403 before credentials are even checked.
    await httpClient.get('/api/auth/me').catch(() => {});
  }

  return (
    <AuthContext.Provider value={{ user, loading, login, register, logout }}>{children}</AuthContext.Provider>
  );
}

export function useAuth(): AuthContextValue {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth must be used within an AuthProvider');
  }
  return context;
}
