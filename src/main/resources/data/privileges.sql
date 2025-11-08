-- Initial privileges and roles for MOCARD-Clean
-- Insert privileges
INSERT INTO privilege (privilege, description, uuid, date_created, retired) VALUES
('View Patients', 'Ability to view patients', '00000000-0000-0000-0000-000000000001', CURRENT_TIMESTAMP, FALSE),
('Add Patients', 'Ability to add patients', '00000000-0000-0000-0000-000000000002', CURRENT_TIMESTAMP, FALSE),
('Edit Patients', 'Ability to edit patients', '00000000-0000-0000-0000-000000000003', CURRENT_TIMESTAMP, FALSE),
('Delete Patients', 'Ability to delete patients', '00000000-0000-0000-0000-000000000004', CURRENT_TIMESTAMP, FALSE),
('View Encounters', 'Ability to view encounters', '00000000-0000-0000-0000-000000000005', CURRENT_TIMESTAMP, FALSE),
('Add Encounters', 'Ability to add encounters', '00000000-0000-0000-0000-000000000006', CURRENT_TIMESTAMP, FALSE),
('Edit Encounters', 'Ability to edit encounters', '00000000-0000-0000-0000-000000000007', CURRENT_TIMESTAMP, FALSE),
('Delete Encounters', 'Ability to delete encounters', '00000000-0000-0000-0000-000000000008', CURRENT_TIMESTAMP, FALSE),
('View Observations', 'Ability to view observations', '00000000-0000-0000-0000-000000000009', CURRENT_TIMESTAMP, FALSE),
('Add Observations', 'Ability to add observations', '00000000-0000-0000-0000-000000000010', CURRENT_TIMESTAMP, FALSE),
('Edit Observations', 'Ability to edit observations', '00000000-0000-0000-0000-000000000011', CURRENT_TIMESTAMP, FALSE),
('Delete Observations', 'Ability to delete observations', '00000000-0000-0000-0000-000000000012', CURRENT_TIMESTAMP, FALSE),
('View Orders', 'Ability to view orders', '00000000-0000-0000-0000-000000000013', CURRENT_TIMESTAMP, FALSE),
('Add Orders', 'Ability to add orders', '00000000-0000-0000-0000-000000000014', CURRENT_TIMESTAMP, FALSE),
('Edit Orders', 'Ability to edit orders', '00000000-0000-0000-0000-000000000015', CURRENT_TIMESTAMP, FALSE),
('Delete Orders', 'Ability to delete orders', '00000000-0000-0000-0000-000000000016', CURRENT_TIMESTAMP, FALSE),
('View Concepts', 'Ability to view concepts', '00000000-0000-0000-0000-000000000017', CURRENT_TIMESTAMP, FALSE),
('Manage Concepts', 'Ability to manage concepts', '00000000-0000-0000-0000-000000000018', CURRENT_TIMESTAMP, FALSE),
('View Users', 'Ability to view users', '00000000-0000-0000-0000-000000000019', CURRENT_TIMESTAMP, FALSE),
('Manage Users', 'Ability to manage users', '00000000-0000-0000-0000-000000000020', CURRENT_TIMESTAMP, FALSE),
('View Roles', 'Ability to view roles', '00000000-0000-0000-0000-000000000021', CURRENT_TIMESTAMP, FALSE),
('Manage Roles', 'Ability to manage roles', '00000000-0000-0000-0000-000000000022', CURRENT_TIMESTAMP, FALSE),
('Purge Data', 'Ability to permanently delete data', '00000000-0000-0000-0000-000000000023', CURRENT_TIMESTAMP, FALSE),
('System Administration', 'Full system administration access', '00000000-0000-0000-0000-000000000024', CURRENT_TIMESTAMP, FALSE);

-- Create roles
INSERT INTO role (role, description, uuid, date_created, retired) VALUES
('System Administrator', 'Full system access', '00000000-0000-0000-0000-000000000101', CURRENT_TIMESTAMP, FALSE),
('Physician', 'Doctor with patient care privileges', '00000000-0000-0000-0000-000000000102', CURRENT_TIMESTAMP, FALSE),
('Nurse', 'Nurse with limited patient care privileges', '00000000-0000-0000-0000-000000000103', CURRENT_TIMESTAMP, FALSE),
('Clerk', 'Registration and administrative tasks', '00000000-0000-0000-0000-000000000104', CURRENT_TIMESTAMP, FALSE);

-- Assign all privileges to System Administrator
INSERT INTO role_privilege (role, privilege)
SELECT 'System Administrator', privilege FROM privilege WHERE retired = FALSE;

-- Assign typical physician privileges
INSERT INTO role_privilege (role, privilege) VALUES
('Physician', 'View Patients'),
('Physician', 'Add Patients'),
('Physician', 'Edit Patients'),
('Physician', 'View Encounters'),
('Physician', 'Add Encounters'),
('Physician', 'Edit Encounters'),
('Physician', 'View Observations'),
('Physician', 'Add Observations'),
('Physician', 'Edit Observations'),
('Physician', 'View Orders'),
('Physician', 'Add Orders'),
('Physician', 'Edit Orders'),
('Physician', 'View Concepts');
