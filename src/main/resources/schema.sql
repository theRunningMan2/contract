ALTER TABLE contract_blocking_by_financial_monitoring DROP constraint IF EXISTS pk_contract_blocking;
ALTER TABLE contract DROP constraint IF EXISTS pk_contract;
ALTER TABLE contract DROP constraint IF EXISTS fk_organization;
ALTER TABLE organization DROP constraint IF EXISTS pk_organization;
-- ALTER TABLE "user" DROP constraint IF EXISTS pk_user;
DROP TABLE IF EXISTS contract_blocking_by_financial_monitoring;
DROP TABLE IF EXISTS contract;
DROP TABLE IF EXISTS organization;
-- DROP TABLE IF EXISTS "user";

/*CREATE TABLE "user"
(
    id INT NOT NULL,
    username VARCHAR(250) NOT NULL,
    password VARCHAR(250) NOT NULL,
    role VARCHAR(250) NOT NULL,
    CONSTRAINT pk_user PRIMARY KEY (id)
);
*/
CREATE TABLE organization
(
    id                         INT NOT NULL,
    name                       VARCHAR(250) NOT NULL,
    inn                        VARCHAR(10) NOT NULL,
    CONSTRAINT pk_organization PRIMARY KEY (id)
);

CREATE TABLE contract
(
    id                     INT NOT NULL,
    number                 VARCHAR(250) NOT NULL,
    organization_id        INT NOT NULL,
    commission_percentage  INT,
    commission_min_amount  DECIMAL(15, 2),
    commission_amount      DECIMAL(15, 2),
    CONSTRAINT pk_contract PRIMARY KEY (id)
);

ALTER TABLE contract ADD CONSTRAINT fk_organization FOREIGN KEY (organization_id) REFERENCES organization(id);
CREATE INDEX ix_number_organization ON contract (number, organization_id);

CREATE TABLE contract_blocking_by_financial_monitoring
(
    id                    INT NOT NULL AUTO_INCREMENT,
    contract_id           INT NOT NULL,
    block_reason          VARCHAR(250),
    kind                  VARCHAR(50),
    commission_percentage INT,
    commission_min_amount DECIMAL(15, 2),
    commission_amount     DECIMAL(15, 2),
    CONSTRAINT pk_contract_blocking PRIMARY KEY (id)
);