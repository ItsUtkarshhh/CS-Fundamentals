// ---------------------------------------------------- Mental Model ---------------------------------------------------->
// Step 1 : Problem Understanding : Understand the problem, Objective Scope & Boundaries
// Step 2 : Requirement Gathering : Identify Functional & Non Functional Requirements, Actors & Usecases
//                                : Actors : Who uses or interacts with the system?
//                                : Functional Requirements & Use Cases : What must the system DO?
//                                : Non-Functional Requirements : System qualities & constraints
// Step 3 : Domain Modelling : Identify Entities, Objects, their Responsibilities, Attributes, Behaviours
// Step 4 : Relationship Modelling : Identify association, aggregation, composition, inheritance, dependencies
// Step 5 : Object Interaction Modelling : Define how each objects communicate to complete each use case
// Step 6 : State & Lifecycle Modelling : Identify objects states, valid transitions, invariants & edge cases
// Step 7 : Design Principles : Apply encapsulation, abstraction, SOLID, DRY, KISS & Separation of concerns
// Step 8 : Design Patterns : Identify recurring problems and introduce suitable patterns where justified
// Step 9 : Architecture & Execution : Define services, interfaces, dependencies, APIs & execution flow
// Step 10 : Robustness : Address exception handling, I/O validations, concurrency, extensibility & persistence
// Step 11 : Implementation & Verification : Write code, test scenarios, review trade offs & refactor accordingly

// ---------------------------------------------------- Parking Lot System ---------------------------------------------------->
// Step 1 : Problem Understanding : We need to design a parking lot system, suppose for a supermarket where there can be many different types of vehicles coming & going.
//                                : At the entry gate vehicle will recieve a ticket & time tracking will be done & during exit the final cost/money will be calculated based on amount of time spent & payment will be made
//                                : Multi-floor structure with multiple entry and exit gates, each floor having multiple spots. Supports two vehicle types (Car, Bike) mapped 1-to-1 to dedicated spot types (CarSpot, BikeSpot).
//        : Boundaries : No dynamic space optimization (e.g., fitting bikes into car spots), no pre-booking/reservations, no EV charging, and in-memory persistence only.

// Step 2 : Requirement Gathering : Actors : Customer/Driver - Enters, parks, pays, and exits.
//                                         : Parking Manager / Admin - Configures floors, spots, and pricing rates.
//                                         : Payment Provider (External System) : Processes the parking fee payment.
//                                : Functional Requirements & Use Cases : Admin Setup : Manager can add/remove floors, parking spots, and entry/exit gates.
//                                                                      : Vehicle Entry : System checks spot availability for the vehicle type (Car or Bike), assigns a spot, marks it occupied, and generates a Ticket with entry timestamp.
//                                                                      : Live Display : System displays available spot counts per floor/spot type.
//                                                                      : Vehicle Exit & Payment : Customer scans ticket at exit gate -> System calculates fee based on duration & vehicle type -> Payment Provider processes payment -> System frees the spot and opens the exit gate.
//                                : Non-Functional Requirements : Concurrency / Thread-Safety : Two vehicles entering simultaneously at different gates must never get assigned the exact same spot.
//                                                              : Extensibility : Easy to add new vehicle types (e.g., Truck, EV) or new pricing rules (e.g., WeekendPricing, FlatRate) later without rewriting core code.
//                                                              : Accuracy : Spot availability counts must stay consistent with actual occupied spots.

// Step 3 : Domain Modelling : Entities : Class : Parking Manager, Parking Building, Floors, Parking Spots, Entry Gate & Exit Gate
//                                      : Interface : Payment Provider
//                                      : Abstract Class : Vehicles & Building Gate
//                                      : Enum : Spot Type, Vehicle Type
//                           : Parking Building : Attributes : buiding number, list of building floors, list of building gates
//                                              : Behaviours : getTotalCapacity(), addFloor(), removeFloor(), addGate(), remoteGate()
//                           : Building Gate : Attributes : gate number, parking manager
//                           : Entry Gate : Attributes : None
//                                        : Behaviour : enterVehicle()
//                           : Exit Gate : Attributes : payment provider
//                                       : Behaviour : pay()
//                           : Payment Provider : Behaviour : processPayment()
//                           : Floors : Attributes : building number, floor number, list of parking spots
//                                    : Behaviours : getFloorCapacity(), addParkingSpots(), removeParkingSpots()
//                           : Parking Spot : Attributes : floor number, spot number, spot type, spot status, vehicle reference
//                                          : Behaviours : getSpotStatus(), blockSpot(), freeSpot()
//                           : Ticket : Attributes : ticketID, entry time, exit time, spot reference, vehicle reference
//                           : Parking System Manager : Attributes : List of buildings, List of Tickets
//                                             : Behaviours : findAndAssignSpot(), generateTicket(), validateTicket(), revokeTicket(), totalCars(), totalBikes(), getTotalTickets()
//                           : Vehicle : vehicle number, vehicle type
//                           : Spot Type : CarSpot, BikeSpot
//                           : Vehicle Type : Car, Bike
//                           : Spot status : Free, Occupied

// Step 4 : Parking Building : (Composition Has-A) Building Floors & One-To-Many
//                           : (Composition Has-A) Building Gates & One-To-Many
//        : Building Gate : (Association Has-A) Parking System Manager & Many-To-One
//        : Entry Gate : (Is-A) Building Gate
//        : Exit Gate : (Is-A) Building Gate
//                    : (Association Uses-A) Payment Provider & One-To-One
//        : Floors : (Composition Has-A) Parking Spots & One-To-Many
//        : Parking Spot : (Has-A) Vehicle & One-To-One
//        : Ticket : (Association Uses-A) Parking Spot & One-To-One
//                 : (Association Uses-A) Vehicle & One-To-One
//        : Parking System Manager : (Aggregation Has-A) Parking Buildings & One-To-Many
//                                 : (Aggregation Has-A) List of Tickets & One-To-Many
//        : Car Vehicle : (Is-A) Vehicle
//        : Bike Vehicle : (Is-A) Vehicle

// Step 5 : Flow 1 : Driver arrived at the entry gate with vehicle
//                 : Entry gate called enterVehicle() method inside it
//                 : enterVehicle() internally called the Parking System Manager which further validates the vehicle & look for available spots in the building & if available it finally generates a ticket & blocks that spot and mark as occupied
//                 : And this ticket is returned to the parking manager and it gets stored in the list of tickets
//        : Flow 2 : Driver came back and reached the exit gate!
//                 : And now at the exit gate, the parking system manager verified the vehicle number and revoked the ticket!
//                 : And also freed up the parking spot allocated to that ticket