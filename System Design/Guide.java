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
// Step 1 : Problem Understanding : Think of parking lot system as a combination of different actors, objects & flows working together. And this whole process is being overlooked by a single system class which behaves like a orchestrator and runner class. And then client side is simply using those orchestrated flows and calling their functions
//                                : The driver arrived at the entry gate with the vehicle!
//                                : It triggers the parking lot system to find a vacant parking spot in the available buildings!
//                                : The moment the first free spot is found, that spot will be marked OCCUPIED and a ticket will be generated with some identification content! which may include some details like vehicle number, spot number, timestamp and more.
//                                : Now while exiting the parking lot system the driver will again arrive at the exit gate! And there again the parking lot system will trigger the exit process for that vehicle viewing its ticket... which will first calculate the time spent vehicle spend inside the parking lot.
//                                : After calculation, it will calculate the total cost/charge for that ticket. And then ask the driver to proceed with the payment! And once the payment is done! THen simply that valid spot will be again FREE and driver can leave!

// Step 2 : Requirement Gathering : Functional Requirement : Vehicle arrived -> vehicle number & type got scanned at the entry gate -> availability of parking spots for that vehicle type got checked in multiple buildings -> moment the first available parking spot found (driver got notified) and further process executed -> vehicle number, parking spot number, vehicle type, parking spot type, entry time, exit time & ticket ID is generated and printed
//                                                         : One hard copy is provided to the driver & one got stored into the system using a hashmap with vehicle number as the key & ticketID as the value -> the parking spot is marked occupied
//                                                         : Now, after some time driver arrived at the exit gate -> vehicle number got scanned -> ticket Id is fetched though the hashmap -> final cost is calculated using the exit - entry time -> driver is asked to pay the amount -> once payment done -> parking spot got marked FREE/AVAILABLE
//                                                         : Core Features : Vehicle number & vehicle type gets scanned at the entry gate
//                                                                         : Algorithm to check for the available spots for requirement
//                                                                         : Ticket generation system with the details
//                                                                         : Vehicle number scanned at the exit gate & ticket fetched
//                                                                         : Ticket validation system during exit
//                                                                         : Final price calculation
//                                                                         : Payment provider during exit
//                                                                         : Ticket revocation system
//                                                                         : Freeup that occupied spot
//                                 : Non Functional Requirement : Follow the SRP & OCP
//                                                              : Good Extensibility & Maintainability
//                                                              : Good concurrency control & edge case handling
//                                                              : Clean code
//                                                              : Multi threading enabled code
//                                                              : Consistency

// Step 3 : Domain Modelling : Entities : Class : Building, Floors, Parking Spots, Ticket
//                                      : Interface : Payment Provider, Spot Allocation Strategy & Pricing Strategy
//                                      : Abstract Class : Vehicle, Gates
//                                      : Enums : Spot Type, Spot Status, Ticket Status, Vehicle Type
//                           : Building Class : State : Building number, list of floors, list of gates
//                                            : Behaviours : addFloor(), removeFloor(), addGate(), removeGate(), getTotalCapacity()
//                           : Floor Class : State : Floor Number, list of parking spots
//                                         : Behaviours : addParkingSpot(), removeParkingSpot(), getFloorCapacity()
//                           : Parking Spots Class : State : spot number, spot type, spot status
//                                                 : Behaviours : occupySpot(), vacateSpot()
//                           : Ticket Class : State : ticket ID, parking spot reference, vehicle reference, entry time, exit time, ticket status, amount
//                                          : Behaviours : setTicketStatus()
//                           : Payment Provider Interface : processPayment()
//                                                        : Concrete Classes : UPIPaymentProvider, CCPaymentProvider & CashPaymentProvider
//                           : Spot Allocation Strategy Interface : findSpot()
//                                                                : Concrete Classes : FirstFreeSpot
//                           : Pricing Strategy Interface : finalPrice()
//                                                        : Concrete Classes : FestivePriceStrategy, WeekendPriceStrategy & WeekdayPriceStrategy
//                           : Vehicle Abstract Class : State : vehicle number, vehicle type
//                                                    : Behaviour : None
//                                                    : Implementation Classes : Car, Bike
//                           : Gate Abstract Class : State : gate number
//                                                 : Implementation Classes : Entry Gate : State : No state
//                                                                                       : Behaviour : enterVehicle()
//                                                                          : Exit Gate : State : no state
//                                                                                      : Behaviour : exitVehicle()
//                           : Parking Lot Manager : State : List of buildings, Map of active tickets, Spot allocation strategy, pricing strategy, payment provider
//                                                 : Behaviour : parkVehicle(), exitVehicle(), getTotalCapacity(), getAllFreeSpots(), getAllOccupiedSpots()
//                           : Spot Type Enum : CAR_SPOT, BIKE_SPOT
//                           : Spot Status Enum : FREE & OCCUPIED
//                           : Ticket Status Enum : ACTIVE, PAID
//                           : Vehicle Type : CAR, BIKE

// Step 4 : Relationship Modelling : Building Class : (Composition Has-A) Floor & One-To-Many
//                                                  : (Composition Has-A) Gate & One-To-Many
//                                 : Floor : (Composition Has-A) Parking Spot & One-To-Many
//                                 : Ticket : (Association Has-A) Vehicle & One-To-One
//                                          : (Association Has-A) Parking Spot & One-To-One
//                                 : Parking Lot Manager : (Composition Has-A) Buildings & One-To-Many
//                                                       : (Aggregation Has-A) Tickets & One-To-Many
//                                                       : (Association Has-A) Spot Allocation Strategy & One-To-Many
//                                                       : (Association Has-A) Pricing Strategy & One-To-Many
//                                                       : (Dependency Uses-A) Payment Provider & No Cardinality
//                                 : Car : (Is-A) Vehicle
//                                 : Bike : (Is-A) Vehicle
//                                 : Entry Gate : (Is-A) Gate
//                                 : Exit Gate : (Is-A) Gate