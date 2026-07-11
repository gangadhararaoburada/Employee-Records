# Employee-Records
The main purpose of this project is to maintain the employee records

## How to run the application
1.Set up the spring boot project file with spring initlizr.
 - Go to spring initializr website throught the browser.
 - select the options Project-Maven, Language-Java, Spring Boot Version, artifcat-employees, Java Version-21 and leave the remaining options.
 - Add the spring web dependency and click on generate to download the spring boot setup file.

2.Download and Install the JDK 21 (Java Development Kit) to support Spring Boot features.

3.Download the Apache Maven and extract it in the permenant folder.

4.Open Environmental Variables page by searching through the windows search.
 - Go to the Variable Section and click on the new button.
 - Add the name: "MAVEN_HOME", directory of maven by browsing directory option and click on ok.
 - Select Path and click on edit and click on new to add the "%MAVEN_HOME%\bin".
 - Add the name: "JAVA_HOME", directory of jdk-21 by browsing directory option and click on ok.
 - Select Path and click on edit and click on new to add the "%JAVA_HOME%\bin".

5.Add the Java and Spring Boot Extension Packs to support the code and strating the spring boot server.

6.Extract and Open the downloaded Spring Boot zip file which is generated from the spring intializr.

7.Then, add these Employee.java, EmployeeController.java, EmployeeRepository.java, EmployeeService.java to employees folder and this specific path for the employees folder $src>main>java>com>example>employees$
 - Employee.java --> this file acts as  the mediater to perform actions which are setting and getting the specific employee details upon the EmployeeService.
 - EmployeeController.java --> This is the controller file which controlls the API's of retreving, creating, updating, deleting actions intact witht the Employee Service.
 - EmployeeRepository.java --> This file for the maintaining the data abstraction which hides the critical information and shows the essential information of the employees.
 - EmployeeService.java --> This file contains the main logic to storing the all employee records, adding the new employee, data modifying and manipulating of the employees.

8.setup the vs code for 
