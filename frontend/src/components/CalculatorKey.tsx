export type CalculatorKeyVariant = 'digit' | 'operator' | 'action' | 'equals';

interface CalculatorKeyProps {
  label: string;
  onClick: () => void;
  variant?: CalculatorKeyVariant;
  className?: string;
  disabled?: boolean;
  ariaLabel?: string;
}

export function CalculatorKey({
  label,
  onClick,
  variant = 'digit',
  className = '',
  disabled,
  ariaLabel,
}: CalculatorKeyProps) {
  return (
    <button
      type="button"
      className={`calc-key calc-key--${variant} ${className}`.trim()}
      onClick={onClick}
      disabled={disabled}
      aria-label={ariaLabel ?? label}
    >
      {label}
    </button>
  );
}
