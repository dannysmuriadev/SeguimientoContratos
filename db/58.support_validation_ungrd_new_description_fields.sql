ALTER TABLE IF EXISTS seguimientos.payment_tracking_support_validation_ungrd_details
    ADD COLUMN IF NOT EXISTS rubro_description varchar(500) NULL;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_support_validation_ungrd_details
    ADD COLUMN IF NOT EXISTS budget_use_description varchar(500) NULL;
