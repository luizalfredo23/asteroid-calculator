import { useCallback, useEffect, useState } from 'react';
import { calculateExpression, markOperationShared } from '../services/calculateApi';
import { formatOperationForShare, formatResultForDisplay } from '../utils/formatOperationForShare';
import { CalculatorDisplay } from './CalculatorDisplay';
import { CalculatorKey } from './CalculatorKey';

const ALLOWED_KEYS = new Set('0123456789+-*/()');

export function AsteroidCalculator() {
  const [expression, setExpression] = useState('');
  const [result, setResult] = useState<number | null>(null);
  const [error, setError] = useState<string | null>(null);
  const [loading, setLoading] = useState(false);
  const [lastShareOperation, setLastShareOperation] = useState<string | null>(null);
  const [lastShareResult, setLastShareResult] = useState<string | null>(null);
  const [lastOperationId, setLastOperationId] = useState<string | null>(null);

  const clearShareState = useCallback(() => {
    setLastShareOperation(null);
    setLastShareResult(null);
    setLastOperationId(null);
  }, []);

  const clear = useCallback(() => {
    setExpression('');
    setResult(null);
    setError(null);
    clearShareState();
  }, [clearShareState]);

  const append = useCallback(
    (ch: string) => {
      setError(null);
      setResult(null);
      clearShareState();
      setExpression((prev) => prev + ch);
    },
    [clearShareState],
  );

  const backspace = useCallback(() => {
    setError(null);
    setResult(null);
    clearShareState();
    setExpression((prev) => prev.slice(0, -1));
  }, [clearShareState]);

  const submit = useCallback(async () => {
    const trimmed = expression.trim();
    if (!trimmed) {
      setError('Enter an expression');
      setResult(null);
      return;
    }
    setLoading(true);
    setError(null);
    setResult(null);
    try {
      const data = await calculateExpression(expression);
      setResult(data.result);
      setLastOperationId(data.id);
      setLastShareOperation(formatOperationForShare(expression));
      setLastShareResult(formatResultForDisplay(data.result));
    } catch (e) {
      setResult(null);
      clearShareState();
      setError(e instanceof Error ? e.message : 'Something went wrong');
    } finally {
      setLoading(false);
    }
  }, [clearShareState, expression]);

  const shareWhatsApp = useCallback(async () => {
    if (!lastShareOperation || lastShareResult === null || !lastOperationId) return;
    try {
      await markOperationShared(lastOperationId);
    } catch {
      /* still open WhatsApp */
    }
    const message = `Olá\n\nDescobri que a operação ${lastShareOperation} é igual a ${lastShareResult}`;
    const url = `https://wa.me/?text=${encodeURIComponent(message)}`;
    window.open(url, '_blank', 'noopener,noreferrer');
  }, [lastOperationId, lastShareOperation, lastShareResult]);

  useEffect(() => {
    const onKeyDown = (e: KeyboardEvent) => {
      if (e.key.length === 1 && ALLOWED_KEYS.has(e.key)) {
        e.preventDefault();
        append(e.key);
        return;
      }
      if (e.key === 'Enter') {
        e.preventDefault();
        void submit();
        return;
      }
      if (e.key === 'Backspace') {
        e.preventDefault();
        backspace();
        return;
      }
      if (e.key === 'Escape') {
        e.preventDefault();
        clear();
      }
    };
    window.addEventListener('keydown', onKeyDown);
    return () => window.removeEventListener('keydown', onKeyDown);
  }, [append, backspace, clear, submit]);

  return (
    <div className="calc-shell">
      <CalculatorDisplay
        expression={expression}
        result={result}
        error={error}
        loading={loading}
      />

      <div className="calc-grid" role="group" aria-label="Asteroid Calculator keypad">
        <CalculatorKey label="(" onClick={() => append('(')} variant="operator" />
        <CalculatorKey label=")" onClick={() => append(')')} variant="operator" />
        <CalculatorKey label="C" onClick={clear} variant="action" ariaLabel="Clear" />
        <CalculatorKey label="=" onClick={() => void submit()} variant="equals" ariaLabel="Calculate" />

        <CalculatorKey label="7" onClick={() => append('7')} />
        <CalculatorKey label="8" onClick={() => append('8')} />
        <CalculatorKey label="9" onClick={() => append('9')} />
        <CalculatorKey label="/" onClick={() => append('/')} variant="operator" />

        <CalculatorKey label="4" onClick={() => append('4')} />
        <CalculatorKey label="5" onClick={() => append('5')} />
        <CalculatorKey label="6" onClick={() => append('6')} />
        <CalculatorKey label="*" onClick={() => append('*')} variant="operator" />

        <CalculatorKey label="1" onClick={() => append('1')} />
        <CalculatorKey label="2" onClick={() => append('2')} />
        <CalculatorKey label="3" onClick={() => append('3')} />
        <CalculatorKey label="-" onClick={() => append('-')} variant="operator" />

        <button
          type="button"
          className="calc-whatsapp-icon-btn"
          onClick={() => void shareWhatsApp()}
          disabled={!lastShareOperation || lastShareResult === null || !lastOperationId}
          aria-label="Share on WhatsApp"
          title="Share on WhatsApp"
        >
          <svg viewBox="0 0 24 24" width="22" height="22" aria-hidden="true" focusable="false">
            <path
              fill="currentColor"
              d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347m-5.421 7.403h-.004a9.87 9.87 0 01-5.031-1.378l-.361-.214-3.741.982.998-3.648-.235-.374a9.86 9.86 0 01-1.51-5.26c.001-5.45 4.436-9.884 9.888-9.884 2.64 0 5.122 1.03 6.988 2.898a9.825 9.825 0 012.893 6.994c-.003 5.45-4.435 9.884-9.885 9.884m8.413-18.297A11.815 11.815 0 0012.05 0C5.495 0 .16 5.335.157 11.892c0 2.096.547 4.142 1.588 5.945L.057 24l6.305-1.654a11.882 11.882 0 005.683 1.448h.005c6.554 0 11.89-5.335 11.893-11.893a11.821 11.821 0 00-3.48-8.413Z"
            />
          </svg>
        </button>
        <CalculatorKey label="0" onClick={() => append('0')} className="calc-key--zero" />
        <CalculatorKey
          label="+"
          onClick={() => append('+')}
          variant="operator"
          className="calc-key--plus-below-minus"
        />
      </div>

      <p className="calc-hint text-muted small mt-3 mb-0">
        Keyboard: 0–9, + − * / ( ), Enter to calculate, Backspace to delete, Escape to clear.
      </p>
    </div>
  );
}
