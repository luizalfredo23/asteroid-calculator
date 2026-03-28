/**
 * Inserts spaces around operators for readable WhatsApp messages. Only for display; API calls use the raw expression.
 */
export function formatOperationForShare(raw: string): string {
  const compact = raw.replace(/\s+/g, '');
  if (!compact) return '';
  return compact
    .replace(/([+\-*/()])/g, ' $1 ')
    .replace(/\s+/g, ' ')
    .trim();
}

export function formatResultForDisplay(value: number): string {
  const rounded = Math.round(value * 1e12) / 1e12;
  if (Number.isInteger(rounded)) return String(rounded);
  return String(rounded);
}
