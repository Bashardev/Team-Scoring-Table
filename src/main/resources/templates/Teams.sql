CREATE TABLE IF NOT EXISTS Teams (
                                     TeamID    BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     TeamName  NVARCHAR(100) NOT NULL,
    Continent NVARCHAR(50)  NOT NULL,
    Won       INT NOT NULL,
    Drawn     INT NOT NULL,
    Lost      INT NOT NULL
    );