-- Existing forecasts do not record whether their source masks were synthetic.
ALTER TABLE growth_predictions
    ADD COLUMN inputs_screened_for_synthetic BOOLEAN NOT NULL DEFAULT FALSE;
