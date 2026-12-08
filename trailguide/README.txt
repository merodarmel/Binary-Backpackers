Trail Guide (Binary Backpackers) | CNIT 25501 Pair Project
Team: Matthew Rodarmel & Paul Sheridan

WHAT IT IS
A desktop gear and inventory application for hiking and backpacking trips. Users can create, list, update, and delete trail items, and all records are stored in a local SQLite database between runs.

HOW TO RUN
1. Copy db.properties.example to db.properties in the same folder as the jar file.
2. Open a terminal in the folder holding the jar file, its lib folder, and db.properties, then run:
       java -jar TrailGuide.jar
The first run automatically creates the ITEMS table inside trailguide.db and loads the sample items.

PERSISTENCE
SQLite through JDBC (driver jars in lib/: sqlite-jdbc and slf4j-api).
Database file: trailguide.db | Table: ITEMS
To run without a database, swap the commented repository line in Main.java to use InMemoryItemRepository.

WHAT WORKS
* Create, Read, Update, Delete, and Clear through the window
* Item IDs are assigned automatically by SQLite
* Saved items survive closing and restarting the application
* Clear error dialogs and status bar messages appear if db.properties or the database cannot be reached

WHAT DOES NOT / KNOWN LIMITS
