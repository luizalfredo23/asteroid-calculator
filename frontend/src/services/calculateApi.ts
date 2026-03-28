const DEFAULT_BASE = 'http://localhost:8080';

export interface CalculateSuccess {
  expression: string;
  result: number;
  id: string;
}

export interface CalculateErrorBody {
  error: string;
  expression?: string | null;
}

function baseUrl(): string {
  const v = import.meta.env.VITE_API_URL;
  return typeof v === 'string' && v.length > 0 ? v.replace(/\/$/, '') : DEFAULT_BASE;
}

export async function calculateExpression(expression: string): Promise<CalculateSuccess> {
  const res = await fetch(`${baseUrl()}/calculate`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ expression }),
  });

  if (!res.ok) {
    let message = 'Failed to calculate';
    try {
      const body = (await res.json()) as CalculateErrorBody;
      if (body.error) message = body.error;
    } catch {
      /* ignore */
    }
    throw new Error(message);
  }

  return res.json() as Promise<CalculateSuccess>;
}

export async function markOperationShared(operationId: string): Promise<void> {
  const res = await fetch(`${baseUrl()}/operations/${encodeURIComponent(operationId)}/share`, {
    method: 'POST',
  });
  if (!res.ok && res.status !== 404) {
    let message = 'Could not record share';
    try {
      const body = (await res.json()) as CalculateErrorBody;
      if (body.error) message = body.error;
    } catch {
      /* ignore */
    }
    throw new Error(message);
  }
}
