import { formatResultForDisplay } from '../utils/formatOperationForShare';

interface CalculatorDisplayProps {
  expression: string;
  result: number | null;
  error: string | null;
  loading: boolean;
}

export function CalculatorDisplay({
  expression,
  result,
  error,
  loading,
}: CalculatorDisplayProps) {
  return (
    <div className="calc-display">
      <div className="calc-display__expr" aria-live="polite">
        {expression || '\u00a0'}
      </div>
      {error ? (
        <div className="calc-display__err" role="alert">
          {error}
        </div>
      ) : null}
      {!error && result !== null ? (
        <div className="calc-display__res">= {formatResultForDisplay(result)}</div>
      ) : null}
      {loading ? <div className="calc-display__loading">…</div> : null}
    </div>
  );
}
