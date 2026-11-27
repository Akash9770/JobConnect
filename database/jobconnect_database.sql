--TABLES
-- USERS
-- JOBS1
-- APPLICATIONS
--
--SEQUENCES
-- USERS_SEQ
-- JOBS1_SEQ
-- APPLICATIONS_SEQ
--
--TRIGGERS
-- USERS_TRIGGER
-- JOBS1_TRIGGER
-- APPLICATIONS_TRIGGER


------------------------------------------------------------
-- JOBCONNECT - FINAL ORACLE DATABASE SCRIPT
------------------------------------------------------------


------------------------------------------------------------
-- 1. USERS TABLE
------------------------------------------------------------

CREATE TABLE USERS (
    USER_ID NUMBER PRIMARY KEY,
    FIRST_NAME VARCHAR2(50) NOT NULL,
    LAST_NAME VARCHAR2(50),
    EMAIL VARCHAR2(100) NOT NULL UNIQUE,
    PHONE VARCHAR2(15),
    PASSWORD VARCHAR2(100) NOT NULL,
    ACCOUNT_TYPE VARCHAR2(20) NOT NULL,
    STATUS VARCHAR2(20) DEFAULT 'Active',

    CONSTRAINT CHK_USERS_ROLE
    CHECK (ACCOUNT_TYPE IN ('Job Seeker', 'Recruiter', 'Admin')),

    CONSTRAINT CHK_USERS_STATUS
    CHECK (STATUS IN ('Active', 'Inactive'))
);


------------------------------------------------------------
-- USERS SEQUENCE
------------------------------------------------------------

CREATE SEQUENCE USERS_SEQ
START WITH 1
INCREMENT BY 1
NOCACHE
NOCYCLE;


------------------------------------------------------------
-- USERS TRIGGER
------------------------------------------------------------

CREATE OR REPLACE TRIGGER USERS_TRIGGER
BEFORE INSERT ON USERS
FOR EACH ROW
BEGIN
    IF :NEW.USER_ID IS NULL THEN
        SELECT USERS_SEQ.NEXTVAL
        INTO :NEW.USER_ID
        FROM DUAL;
    END IF;
END;
/

------------------------------------------------------------
-- 2. JOBS1 TABLE
------------------------------------------------------------

CREATE TABLE JOBS1 (
    JOB_ID NUMBER PRIMARY KEY,

    JOB_TITLE VARCHAR2(100) NOT NULL,

    COMPANY_NAME VARCHAR2(100) NOT NULL,

    LOCATION VARCHAR2(100),

    SALARY VARCHAR2(50),

    EXPERIENCE VARCHAR2(50),

    SKILLS VARCHAR2(500),

    DESCRIPTION VARCHAR2(2000),

    RECRUITER_ID NUMBER NOT NULL,

    STATUS VARCHAR2(20) DEFAULT 'Active',

    POSTED_DATE DATE DEFAULT SYSDATE,

    CONSTRAINT FK_JOBS_RECRUITER
    FOREIGN KEY (RECRUITER_ID)
    REFERENCES USERS(USER_ID),

    CONSTRAINT CHK_JOBS_STATUS
    CHECK (STATUS IN ('Active', 'Closed'))
);


------------------------------------------------------------
-- JOBS1 SEQUENCE
------------------------------------------------------------

CREATE SEQUENCE JOBS1_SEQ
START WITH 1
INCREMENT BY 1
NOCACHE
NOCYCLE;


------------------------------------------------------------
-- JOBS1 TRIGGER
------------------------------------------------------------

CREATE OR REPLACE TRIGGER JOBS1_TRIGGER
BEFORE INSERT ON JOBS1
FOR EACH ROW
BEGIN
    IF :NEW.JOB_ID IS NULL THEN
        SELECT JOBS1_SEQ.NEXTVAL
        INTO :NEW.JOB_ID
        FROM DUAL;
    END IF;
END;
/

------------------------------------------------------------
-- 3. APPLICATIONS TABLE
------------------------------------------------------------

CREATE TABLE APPLICATIONS (
    APPLICATION_ID NUMBER PRIMARY KEY,

    USER_ID NUMBER NOT NULL,

    JOB_ID NUMBER NOT NULL,

    APPLIED_DATE DATE DEFAULT SYSDATE,

    STATUS VARCHAR2(30) DEFAULT 'Applied',

    CONSTRAINT CHK_APPLICATION_STATUS
    CHECK (
        STATUS IN (
            'Applied',
            'Under Review',
            'Shortlisted',
            'Selected',
            'Rejected'
        )
    ),

    CONSTRAINT UK_USER_JOB
    UNIQUE (USER_ID, JOB_ID)
);


------------------------------------------------------------
-- APPLICATIONS ? USERS
------------------------------------------------------------

ALTER TABLE APPLICATIONS
ADD CONSTRAINT FK_APPLICATION_USER
FOREIGN KEY (USER_ID)
REFERENCES USERS(USER_ID);


------------------------------------------------------------
-- APPLICATIONS ? JOBS1
------------------------------------------------------------

ALTER TABLE APPLICATIONS
ADD CONSTRAINT FK_APPLICATION_JOB
FOREIGN KEY (JOB_ID)
REFERENCES JOBS1(JOB_ID);


------------------------------------------------------------
-- APPLICATIONS SEQUENCE
------------------------------------------------------------

CREATE SEQUENCE APPLICATIONS_SEQ
START WITH 1
INCREMENT BY 1
NOCACHE
NOCYCLE;


------------------------------------------------------------
-- APPLICATIONS TRIGGER
------------------------------------------------------------

CREATE OR REPLACE TRIGGER APPLICATIONS_TRIGGER
BEFORE INSERT ON APPLICATIONS
FOR EACH ROW
BEGIN
    IF :NEW.APPLICATION_ID IS NULL THEN
        SELECT APPLICATIONS_SEQ.NEXTVAL
        INTO :NEW.APPLICATION_ID
        FROM DUAL;
    END IF;
END;
/


------------------------------------------------------------
-- SAMPLE USERS
------------------------------------------------------------

INSERT INTO USERS
(FIRST_NAME, LAST_NAME, EMAIL, PHONE, PASSWORD, ACCOUNT_TYPE)
VALUES
(
    'Akash',
    'Tiwari',
    'akash@example.com',
    '9876543210',
    'akash123',
    'Job Seeker'
);


INSERT INTO USERS
(FIRST_NAME, LAST_NAME, EMAIL, PHONE, PASSWORD, ACCOUNT_TYPE)
VALUES
(
    'Rahul',
    'Sharma',
    'rahul@example.com',
    '9876543211',
    'rahul123',
    'Job Seeker'
);


INSERT INTO USERS
(FIRST_NAME, LAST_NAME, EMAIL, PHONE, PASSWORD, ACCOUNT_TYPE)
VALUES
(
    'ABC',
    'HR',
    'hr@abc.com',
    '9876543212',
    'abc123',
    'Recruiter'
);


INSERT INTO USERS
(FIRST_NAME, LAST_NAME, EMAIL, PHONE, PASSWORD, ACCOUNT_TYPE)
VALUES
(
    'Admin',
    'User',
    'admin@jobconnect.com',
    '9876543213',
    'admin123',
    'Admin'
);

COMMIT;


------------------------------------------------------------
-- SAMPLE JOBS
------------------------------------------------------------

INSERT INTO JOBS1
(
    JOB_TITLE,
    COMPANY_NAME,
    LOCATION,
    SALARY,
    EXPERIENCE,
    SKILLS,
    DESCRIPTION,
    RECRUITER_ID
)
VALUES
(
    'Java Developer',
    'ABC Technologies',
    'Pune',
    '4 - 7 LPA',
    'Fresher / 0-2 Years',
    'Java, SQL, JDBC, Servlet, JSP',
    'We are looking for a Java Developer to join our development team.',
    (
        SELECT USER_ID
        FROM USERS
        WHERE EMAIL = 'hr@abc.com'
    )
);


INSERT INTO JOBS1
(
    JOB_TITLE,
    COMPANY_NAME,
    LOCATION,
    SALARY,
    EXPERIENCE,
    SKILLS,
    DESCRIPTION,
    RECRUITER_ID
)
VALUES
(
    'Software Tester',
    'ABC Technologies',
    'Pune',
    '3 - 6 LPA',
    'Fresher / 0-2 Years',
    'Manual Testing, SQL, Selenium',
    'Looking for a Software Tester for our testing team.',
    (
        SELECT USER_ID
        FROM USERS
        WHERE EMAIL = 'hr@abc.com'
    )
);


INSERT INTO JOBS1
(
    JOB_TITLE,
    COMPANY_NAME,
    LOCATION,
    SALARY,
    EXPERIENCE,
    SKILLS,
    DESCRIPTION,
    RECRUITER_ID
)
VALUES
(
    'SQL Developer',
    'ABC Technologies',
    'Pune',
    '4 - 7 LPA',
    '0-2 Years',
    'Oracle SQL, PL/SQL',
    'Looking for a SQL Developer with Oracle SQL knowledge.',
    (
        SELECT USER_ID
        FROM USERS
        WHERE EMAIL = 'hr@abc.com'
    )
);

COMMIT;

------------------------------------------------------------
-- SAMPLE APPLICATIONS
------------------------------------------------------------

INSERT INTO APPLICATIONS
(
    USER_ID,
    JOB_ID,
    STATUS
)
VALUES
(
    (
        SELECT USER_ID
        FROM USERS
        WHERE EMAIL = 'akash@example.com'
    ),

    (
        SELECT JOB_ID
        FROM JOBS1
        WHERE JOB_TITLE = 'Java Developer'
    ),

    'Applied'
);


INSERT INTO APPLICATIONS
(
    USER_ID,
    JOB_ID,
    STATUS
)
VALUES
(
    (
        SELECT USER_ID
        FROM USERS
        WHERE EMAIL = 'rahul@example.com'
    ),

    (
        SELECT JOB_ID
        FROM JOBS1
        WHERE JOB_TITLE = 'Java Developer'
    ),

    'Under Review'
);


INSERT INTO APPLICATIONS
(
    USER_ID,
    JOB_ID,
    STATUS
)
VALUES
(
    (
        SELECT USER_ID
        FROM USERS
        WHERE EMAIL = 'akash@example.com'
    ),

    (
        SELECT JOB_ID
        FROM JOBS1
        WHERE JOB_TITLE = 'Software Tester'
    ),

    'Shortlisted'
);

COMMIT;

------------------------------------------------------------
-- VERIFY USERS
------------------------------------------------------------

SELECT *
FROM USERS;


------------------------------------------------------------
-- VERIFY JOBS
------------------------------------------------------------

SELECT *
FROM JOBS1;


------------------------------------------------------------
-- VERIFY APPLICATIONS
------------------------------------------------------------

SELECT *
FROM APPLICATIONS;


------------------------------------------------------------
-- VERIFY CONSTRAINTS
------------------------------------------------------------

SELECT
    CONSTRAINT_NAME,
    CONSTRAINT_TYPE
FROM USER_CONSTRAINTS
WHERE TABLE_NAME = 'APPLICATIONS';


------------------------------------------------------------
-- VERIFY SEQUENCES
------------------------------------------------------------

SELECT SEQUENCE_NAME
FROM USER_SEQUENCES
WHERE SEQUENCE_NAME IN
(
    'USERS_SEQ',
    'JOBS1_SEQ',
    'APPLICATIONS_SEQ'
);


------------------------------------------------------------
-- VERIFY TRIGGERS
------------------------------------------------------------

SELECT
    TRIGGER_NAME,
    TABLE_NAME,
    STATUS
FROM USER_TRIGGERS
WHERE TRIGGER_NAME IN
(
    'USERS_TRIGGER',
    'JOBS1_TRIGGER',
    'APPLICATIONS_TRIGGER'
); 