import { useState, type FormEvent } from 'react';
import { httpClient } from '../api/httpClient';
import type { Todo } from './TodoListPage';

export function CreateTodoForm({ onCreated }: { onCreated: (todo: Todo) => void }) {
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [error, setError] = useState<string | null>(null);

  async function handleSubmit(event: FormEvent) {
    event.preventDefault();
    setError(null);
    try {
      const response = await httpClient.post<Todo>('/api/todos', { title, description });
      onCreated(response.data);
      setTitle('');
      setDescription('');
    } catch {
      setError('Could not create todo');
    }
  }

  return (
    <form onSubmit={handleSubmit}>
      {error && <p role="alert">{error}</p>}
      <label>
        Title
        <input value={title} onChange={(e) => setTitle(e.target.value)} required />
      </label>
      <label>
        Description
        <input value={description} onChange={(e) => setDescription(e.target.value)} />
      </label>
      <button type="submit">Add todo</button>
    </form>
  );
}
