import { useEffect, useState } from 'react';
import { httpClient } from '../api/httpClient';
import { useAuth } from '../auth/AuthContext';
import { CreateTodoForm } from './CreateTodoForm';

export interface Todo {
  id: string;
  title: string;
  description: string | null;
  completed: boolean;
  ownerId: string;
  ownerUsername: string;
  createdAt: string;
}

export function TodoListPage() {
  const { user, logout } = useAuth();
  const [todos, setTodos] = useState<Todo[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    httpClient
      .get<Todo[]>('/api/todos')
      .then((response) => setTodos(response.data))
      .finally(() => setLoading(false));
  }, []);

  return (
    <div>
      <header>
        <p>
          Logged in as {user?.username} ({user?.role})
        </p>
        <button onClick={() => logout()}>Log out</button>
      </header>

      <h1>Todos</h1>
      <CreateTodoForm onCreated={(todo) => setTodos((prev) => [todo, ...prev])} />

      {loading ? (
        <p>Loading...</p>
      ) : (
        <ul>
          {todos.map((todo) => (
            <li key={todo.id}>
              <strong>{todo.title}</strong>
              {todo.description && <span> — {todo.description}</span>}
              {user?.role === 'ADMIN' && <em> (owner: {todo.ownerUsername})</em>}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}
