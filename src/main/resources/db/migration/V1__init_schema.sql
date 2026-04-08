-- Tabla: franchise (franquicia)
CREATE TABLE franchise (
    id   UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(100) NOT NULL,
    CONSTRAINT uq_franchise_name UNIQUE (name)
);

-- Tabla: branch (sucursal)
CREATE TABLE branch (
    id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name         VARCHAR(100) NOT NULL,
    franchise_id UUID NOT NULL REFERENCES franchise(id) ON DELETE CASCADE,
    CONSTRAINT uq_branch_name_per_franchise UNIQUE (franchise_id, name)
);

-- Tabla: product (producto)
CREATE TABLE product (
    id        UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name      VARCHAR(100) NOT NULL,
    stock     INTEGER NOT NULL DEFAULT 0 CHECK (stock >= 0),
    branch_id UUID NOT NULL REFERENCES branch(id) ON DELETE CASCADE,
    CONSTRAINT uq_product_name_per_branch UNIQUE (branch_id, name)
);

-- Índices para mejorar rendimiento de búsquedas por FK
CREATE INDEX idx_branch_franchise ON branch(franchise_id);
CREATE INDEX idx_product_branch   ON product(branch_id);
