CREATE TABLE longitudinal_observations (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    scan_id BIGINT NOT NULL,
    segmentation_result_id BIGINT NOT NULL,
    reviewed_by_user_id BIGINT NOT NULL,
    reviewed_at DATETIME(6) NOT NULL,
    lesion_key VARCHAR(64) COLLATE utf8mb4_bin NOT NULL,
    reference_grid_key VARCHAR(64) COLLATE utf8mb4_bin NOT NULL,
    study_key VARCHAR(64) COLLATE utf8mb4_bin NOT NULL,
    scan_date DATE NOT NULL,
    row_spacing_mm DECIMAL(12,6) NOT NULL,
    column_spacing_mm DECIMAL(12,6) NOT NULL,
    CONSTRAINT fk_long_obs_patient FOREIGN KEY (patient_id) REFERENCES patients (id),
    CONSTRAINT fk_long_obs_scan FOREIGN KEY (scan_id) REFERENCES scans (id),
    CONSTRAINT fk_long_obs_seg FOREIGN KEY (segmentation_result_id) REFERENCES segmentation_results (id),
    CONSTRAINT fk_long_obs_reviewer FOREIGN KEY (reviewed_by_user_id) REFERENCES users (id),
    CONSTRAINT uq_long_obs_seg UNIQUE (segmentation_result_id),
    CONSTRAINT uq_long_obs_scan UNIQUE (patient_id, lesion_key, scan_id),
    CONSTRAINT uq_long_obs_study UNIQUE (patient_id, lesion_key, study_key),
    CONSTRAINT uq_long_obs_date UNIQUE (patient_id, lesion_key, scan_date),
    CONSTRAINT ck_long_obs_spacing CHECK (row_spacing_mm > 0 AND column_spacing_mm > 0),
    INDEX ix_long_obs_series (patient_id, lesion_key, reference_grid_key, scan_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE growth_predictions
    ADD COLUMN lesion_key VARCHAR(64) NULL,
    ADD COLUMN reference_grid_key VARCHAR(64) NULL,
    ADD COLUMN input_segmentation_ids JSON NULL;
