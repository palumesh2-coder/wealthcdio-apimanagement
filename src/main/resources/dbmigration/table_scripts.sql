CREATE TABLE traffic_controller.intersection (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    green_direction VARCHAR(20) NOT NULL,
    current_color VARCHAR(20) NOT NULL,
    last_changed_at TIMESTAMP NOT NULL,
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE traffic_controller.traffic_history (
    id UUID PRIMARY KEY,

    intersection_id UUID NOT NULL,

    direction VARCHAR(20) NOT NULL,

    color VARCHAR(20) NOT NULL,

    changed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_intersection
        FOREIGN KEY (intersection_id)
        REFERENCES intersection(id)
        ON DELETE CASCADE
);