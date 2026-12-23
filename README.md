Small Business HR incident system

Repository: https://github.com/ms22836-hue/capstone_02.git

## Prerequisites & Setup
- Java: 17+ (check your project JDK)
- MySQL
- Database: Start your local MySQL server, create the database
- Environment Variables (.env): 
1. You must create a local MySQL server first 
2. database use query CREATE DATABASE my_project_db;
3. put that server's username and password into .env like ex) so the application can run. 
 Ex)  DB_USERNAME=your_local_mysql_username
      DB_PASSWORD=your_local_mysql_password



## Test Accounts (Initial Seed Data)
Initial accounts are seeded on first run (for example, owner5825 as MANAGER, along with test1 for testing):
- Manager: owner5825 / pw 0000(role: MANAGER) 
- Employee: test1 / pw 1111(role: EMPLOYEE)  

## How to Run & Usage
1. Log in with the seeded MANAGER account (owner5825) rather than signing up again with owner5825. Both EMPLOYEE and MANAGER roles exist, but only a MANAGER account can change an account's role.
2. Additional employees can sign up with their information, but only a MANAGER account can terminate or restore an account.
3. When adding a violation record, select the employee and violation type. You can use the "Today" and "Now" checkboxes or choose any date and time manually.
4. When you click Edit, you can update the employee's information and violation records.
5. An EMPLOYEE account can only view its own violation records, while a MANAGER account can view all employees' violations.