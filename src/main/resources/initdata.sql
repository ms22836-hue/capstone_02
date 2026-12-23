USE my_project_db;


INSERT INTO `user` (
  username, role, first_name, last_name, password, phone_num, address, status
)
VALUES
  ('owner5825', 'MANAGER', 'David', 'Kim', '0000', 12345678, '123 st', 'Active'),
  ('test1', 'EMPLOYEE', 'David', 'Beckham', '1111', 103333444, '456 st', 'Active')
AS new_user
ON DUPLICATE KEY UPDATE
  role = new_user.role,
  first_name = new_user.first_name,
  last_name = new_user.last_name,
  phone_num = new_user.phone_num,
  address = new_user.address,
  status = new_user.status;