CREATE TABLE IF NOT EXISTS transactions
(
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,

    step             BIGINT         NOT NULL,
    type             VARCHAR(30)    NOT NULL,
    amount           DECIMAL(19, 2) NOT NULL,

    name_orig        VARCHAR(255)   NOT NULL,
    old_balance_org  DECIMAL(19, 2) NOT NULL,
    new_balance_orig DECIMAL(19, 2) NOT NULL,

    name_dest        VARCHAR(255)   NOT NULL,
    old_balance_dest DECIMAL(19, 2) NOT NULL,
    new_balance_dest DECIMAL(19, 2) NOT NULL,

    is_fraud         BOOLEAN        NOT NULL,
    is_flagged_fraud BOOLEAN        NOT NULL
);