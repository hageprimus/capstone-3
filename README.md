# Video Game Store REST Application
This repository features the backend of a hypothetical online sale platform for physical video games. The example *frontend* is included as a .zip file in the root folder of the repository.

## Features
* Fully featured cart system with transactions saved persistently in the backing database
* Basic user permissions and security implementation
* Robust search feature to find specific products hosted in the store

## How To Use
* Run [create_database_videogamestore.sql](create_database_videogamestore.sql) in order to populate your own version of the database required for the backend. MySQL Workbench is recommended for this task.
* Run the backend with a compatible Java runtime.
* To test the API, import the `.yaml` file into Insomnia. Make sure to reload the database each time you run the tests as they assume a "clean" version of the database is in place.
* The frontend file contains embedded JavaScript which needs to be run in order for it to work. One way to do this is to open the file in IntelliJ and then open it in your browser from there.
* The project was built under the Amazon Coretto 17.0.21 JDK.