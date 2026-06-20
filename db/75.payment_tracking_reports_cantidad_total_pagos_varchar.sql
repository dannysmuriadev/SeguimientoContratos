ALTER TABLE IF EXISTS seguimientos.payment_tracking_reports
    ALTER COLUMN cantidad_total_pagos TYPE varchar(50)
    USING cantidad_total_pagos::text;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_tracking
    ALTER COLUMN total_pagos TYPE varchar(50)
    USING total_pagos::text;
