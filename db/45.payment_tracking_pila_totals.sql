ALTER TABLE seguimientos.payment_tracking_step_pila
ADD COLUMN IF NOT EXISTS total_contract_value_to_quote numeric(15,2),
ADD COLUMN IF NOT EXISTS total_quote_accumulated numeric(15,2);
