**Code Description**
The code contains: an ERD document explaining the creation of the database, a DDL and DML file to make a PostgreSQL database and populate it with some initial data, and an app that connects to the created database and runs a health and fitness club management system demo. In the app, the DBInteraction class, the Member class, the Trainer class, and the AdministrativeStaff class, handle all of the interaction with the database. In the Main class, the demo is run.

Video demonstration: https://drive.google.com/file/d/13tmWduV7OHtck8rh-_BRGuG2giRXAxix/view?usp=sharing

**Compiling and Running Instructions**
1. Open pgAdmin 4 and create a new database called `healthAndFitnessClub`.
2. Open the Query Tool for the database, and then open and run the provided `DDL.sql` file located in the `sql` directory.
3. Open and run the provided `DML.sql` file, located in the `sql` directory, in the Query Tool as well.
4. On the same device, download the `app` directory and open it up in IntelliJ. For reference, I am using IntelliJ IDEA Community Edition version 2023.3.8 with SDK 17.
5. Set the port number in the DBInteraction class' `URL` attribute to match your PostgreSQL server port number.
6. Set the `PASSWORD` attribute in the DBInteraction class to match the password for your `postgres` user.
7. Run the `main()` function in the Main class.