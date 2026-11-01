# For hccis.ca version of the database
# DROP DATABASE IF EXISTS bjmac_squash_skills_w26;
# CREATE DATABASE bjmac_squash_skills_w26;
# use bjmac_squash_skills_w26;

#For localhost
DROP DATABASE IF EXISTS cis2232_race_timing;
CREATE DATABASE cis2232_race_timing;
use cis2232_race_timing;

-- ------------------------------------------------------------------------------
-- Note the table below to hold data associated with your project.  Expect one
-- table with 7-9 fields.
-- ------------------------------------------------------------------------------

CREATE TABLE RaceEvent (
id                  INT              NOT NULL AUTO_INCREMENT,
raceDate            VARCHAR(10)      NOT NULL,
createdDateTime     VARCHAR(100)     NOT NULL,
trackName           VARCHAR(100)     NOT NULL,
driverName          VARCHAR(100)     NOT NULL,
driverLapTime       DOUBLE UNSIGNED  NOT NULL DEFAULT 0.0,
lapNumber           TINYINT UNSIGNED NOT NULL DEFAULT 0,
raceTotalLaps       TINYINT UNSIGNED NOT NULL DEFAULT 0,
PRIMARY KEY (id)
);

INSERT INTO RaceEvent
(raceDate, createdDateTime, trackName,
 driverName, driverLapTime, lapNumber, raceTotalLaps)
VALUES
-- Brands Hatch, 2026-09-28 14:08:14, 5 laps, 3 drivers
    -- Michael Schumacher
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Michael Schumacher', 124.5, 1, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Michael Schumacher', 119.8, 2, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Michael Schumacher', 131.0, 3, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Michael Schumacher', 124.7, 4, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Michael Schumacher', 120.5, 5, 5),
    -- Max Verstappen
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Max Verstappen', 102.3, 1, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Max Verstappen', 100.2, 2, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Max Verstappen', 107.4, 3, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Max Verstappen', 99.8, 4, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Max Verstappen', 101.9, 5, 5),
    -- Mario Andretti
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Mario Andretti', 119.8, 1, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Mario Andretti', 121.4, 2, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Mario Andretti', 132.6, 3, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Mario Andretti', 124.5, 4, 5),
('2026-09-28', '2026-09-28 14:08:14', 'Brands Hatch', 'Mario Andretti', 111.7, 5, 5),

-- Brands Hatch - identical to below, 2026-09-10
    -- John Smith
('2026-09-10', '2026-09-10 12:34:56', 'Brands Hatch', 'John Smith', 124.0, 1, 3),
('2026-09-10', '2026-09-10 12:34:56', 'Brands Hatch', 'John Smith', 119.8, 2, 3),
('2026-09-10', '2026-09-10 12:34:56', 'Brands Hatch', 'John Smith', 120.7, 3, 3),
    -- Jane Doe
('2026-09-10', '2026-09-10 12:34:56', 'Brands Hatch', 'Jane Doe', 122.9, 1, 3),
('2026-09-10', '2026-09-10 12:34:56', 'Brands Hatch', 'Jane Doe', 132.6, 2, 3),
('2026-09-10', '2026-09-10 12:34:56', 'Brands Hatch', 'Jane Doe', 129.5, 3, 3),

-- Monza, 2026-09-28 12:34:56, 3 laps, 2 drivers - same date as above race
    -- John Smith
('2026-09-28', '2026-09-28 12:34:56', 'Autodromo Nationale Monza', 'John Smith', 124.0, 1, 3),
('2026-09-28', '2026-09-28 12:34:56', 'Autodromo Nationale Monza', 'John Smith', 119.8, 2, 3),
('2026-09-28', '2026-09-28 12:34:56', 'Autodromo Nationale Monza', 'John Smith', 120.7, 3, 3),
    -- Jane Doe
('2026-09-28', '2026-09-28 12:34:56', 'Autodromo Nationale Monza', 'Jane Doe', 122.9, 1, 3),
('2026-09-28', '2026-09-28 12:34:56', 'Autodromo Nationale Monza', 'Jane Doe', 132.6, 2, 3),
('2026-09-28', '2026-09-28 12:34:56', 'Autodromo Nationale Monza', 'Jane Doe', 129.5, 3, 3),

-- Laguna Seca, 2026-09-10 10:15:24, 2 laps, 2 drivers
    -- Bob
('2026-09-10', '2026-09-10 10:15:24', 'Laguna Seca', 'Bob', 100.5, 1, 2),
('2026-09-10', '2026-09-10 10:15:24', 'Laguna Seca', 'Bob', 99.9, 2, 2),
    -- Alice
('2026-09-10', '2026-09-10 10:15:24', 'Laguna Seca', 'Alice', 110.6, 1, 2),
('2026-09-10', '2026-09-10 10:15:24', 'Laguna Seca', 'Alice', 112.9, 2, 2);

# ALTER TABLE lapTimeAssessmentTechnical
#     ADD PRIMARY KEY (id);
# ALTER TABLE lapTimeAssessmentTechnical
#     MODIFY id int(4) NOT NULL AUTO_INCREMENT COMMENT 'This is the primary key',
#     AUTO_INCREMENT = 1;


# CREATE TABLE CodeType (codeTypeId int(3) COMMENT 'This is the primary key for code types',
#                        englishDescription varchar(100) NOT NULL COMMENT 'English description',
#                        frenchDescription varchar(100) DEFAULT NULL COMMENT 'French description',
#                        createdDateTime datetime DEFAULT NULL,
#                        createdUserId varchar(20) DEFAULT NULL,
#                        updatedDateTime datetime DEFAULT NULL,
#                        updatedUserId varchar(20) DEFAULT NULL
# ) COMMENT 'This tables holds the code types that are available for the application';
#
# ALTER TABLE CodeType
#     ADD PRIMARY KEY (CodeTypeId);
#
# INSERT INTO CodeType (CodeTypeId, englishDescription, frenchDescription, createdDateTime, createdUserId, updatedDateTime, updatedUserId) VALUES
#     (1, 'User Types', 'User Types FR', sysdate(), '', CURRENT_TIMESTAMP, '');
# INSERT INTO CodeType (CodeTypeId, englishDescription, frenchDescription, createdDateTime, createdUserId, updatedDateTime, updatedUserId) VALUES
#     (2, 'Squash Technical Types', 'Squash Technical Types FR', sysdate(), '', CURRENT_TIMESTAMP, '');
#
#
#
# CREATE TABLE CodeValue (
# codeTypeId int(3) NOT NULL COMMENT 'see code_type table',
# codeValueSequence int(3) NOT NULL,
# englishDescription varchar(100) NOT NULL COMMENT 'English description',
# englishDescriptionShort varchar(20) NOT NULL COMMENT 'English abbreviation for description',
# frenchDescription varchar(100) DEFAULT NULL COMMENT 'French description',
# frenchDescriptionShort varchar(20) DEFAULT NULL COMMENT 'French abbreviation for description',
# sortOrder int(3) DEFAULT NULL COMMENT 'Sort order if applicable',
# createdDateTime datetime DEFAULT NULL,
# createdUserId varchar(20) DEFAULT NULL,
# updatedDateTime datetime DEFAULT NULL,
# updatedUserId varchar(20) DEFAULT NULL
# ) COMMENT='This will hold code values for the application.';
#
# ALTER TABLE CodeValue
#     ADD PRIMARY KEY (CodeTypeId, codeValueSequence);
#
# INSERT INTO CodeValue (codeTypeId, codeValueSequence, englishDescription, englishDescriptionShort, frenchDescription, frenchDescriptionShort, createdDateTime, createdUserId, updatedDateTime, updatedUserId) VALUES
#     (1, 1, 'General', 'General', 'GeneralFR', 'GeneralFR', '2015-10-25 18:44:37', 'admin', '2015-10-25 18:44:37', 'admin');
# INSERT INTO CodeValue (codeTypeId, codeValueSequence, englishDescription, englishDescriptionShort, frenchDescription, frenchDescriptionShort, createdDateTime, createdUserId, updatedDateTime, updatedUserId) VALUES
#     (1, 2, 'Admin', 'Admin', 'Admin', 'Admin', '2015-10-25 18:44:37', 'admin', '2015-10-25 18:44:37', 'admin');
# INSERT INTO CodeValue (codeTypeId, codeValueSequence, englishDescription, englishDescriptionShort, frenchDescription, frenchDescriptionShort, createdDateTime, createdUserId, updatedDateTime, updatedUserId) VALUES
#     (2, 1, 'Forehand Drives', 'FH Drives', 'Forehand DrivesFR', 'FH DrivesFR', '2024-09-13 18:44:37', 'admin', '2024-09-13 18:44:37', 'admin');
# INSERT INTO CodeValue (codeTypeId, codeValueSequence, englishDescription, englishDescriptionShort, frenchDescription, frenchDescriptionShort, createdDateTime, createdUserId, updatedDateTime, updatedUserId) VALUES
#     (2, 2, 'Backhand Drives', 'BH Drives', 'Backhand DrivesFR', 'BH DrivesFR', '2024-09-13 18:44:37', 'admin', '2024-09-13 18:44:37', 'admin');
#

