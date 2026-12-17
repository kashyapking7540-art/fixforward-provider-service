CREATE TABLE complaints (
    id UUID PRIMARY KEY,
    customer_id VARCHAR(255) NOT NULL,
    subject VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    related_booking_id VARCHAR(100),
    status VARCHAR(30) NOT NULL DEFAULT 'OPEN',
    resolution TEXT,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT chk_complaint_status
        CHECK (status IN ('OPEN', 'IN_REVIEW', 'RESOLVED', 'REJECTED'))
);

CREATE INDEX idx_complaints_status ON complaints(status);
CREATE INDEX idx_complaints_customer_id ON complaints(customer_id);
