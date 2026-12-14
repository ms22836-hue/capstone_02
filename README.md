# HR Incident Record

## Summary
This is a web application for recording HR incidents. You can add and manage your employee's information and violations in the database. In addition, this app allows you to terminate employees and restore with their records.

## Technology Stack
#Backend: Java, Spring Boot
#Frontend: Thymeleaf, HTML
#Database: MySql
#Build Tool: IntelliJ IDEA

## How to Run
1. Please sign up with username "owner5825", It will be resister as a manager role account. There is employee role and manager role but, only a manager role account can change account's role. 

2. All employees can sign up their account with their information. But only a manager role account can terminate or restore an account.

3. when you add violation record, choose the employee and violation type you can use checkboxes "today" and "now". You can also choose any date and time manually.

4. when you click edit, You can edit the employee's information and violations 

5. An employee role account only see their violations record. Manager role account can see all employees violations.