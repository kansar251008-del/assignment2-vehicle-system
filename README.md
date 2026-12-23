# Vehicle Management System

Angsar Kabduali · BDA2606 · OOP Assignment 2

The program shows who drives each vehicle and simulates starting and stopping its engine. In the sample run, Arman drives both the Toyota and the BYD. They share a driver but respond differently to the same method calls.

## Run

From the project root with a JDK installed, run

```sh
javac -d out src/*.java
java -cp out Main
```

## Class hierarchy

`Vehicle` stores the brand, year and driver. Its constructor sets the brand and year, and `displayInfo()` prints them. The abstract methods `startEngine()` and `stopEngine()` leave the engine behavior to each subclass.

| Class | Extends | Details printed |
| --- | --- | --- |
| Car | Vehicle | Door count and fuel type |
| Motorcycle | Vehicle | Whether it has a sidecar |
| Truck | Vehicle | Capacity in tonnes and axle count |
| ElectricCar | Car | Door count and electric power source |

The three direct subclasses call `super(brand, year)` and extend `super.displayInfo()` with their own fields. `ElectricCar` inherits from `Vehicle` indirectly. It passes `"electric"` to the car constructor and overrides both engine methods to switch the motor on and off.

![Vehicle inheritance and driver association](docs/uml-diagram.png)

## Drivers and access

For the Honda and Volvo, `assignDriver(name, licenseNumber)` creates a private driver record inside the vehicle. This models composition. For the Toyota and BYD, `assignDriver(arman)` stores a reference to the same existing object. This models aggregation. Changing one assignment leaves the other intact. A missing driver prints `Driver: unassigned`.

The engine and display methods are public. The brand is `protected final` so subclasses can read it in their messages. All other fields are private. Both versions of `assignDriver` have default (package-private) access, so `Main` can call them from the same package.

## Output

`Main` uses one loop over a `Vehicle[]`. Each iteration starts the engine, prints the vehicle and driver details, then stops the engine.

<img src="docs/screenshots/main.png" width="380" alt="Output for the Toyota, Honda, Volvo and BYD">

## Tests

```sh
javac -d out src/*.java tests/VehicleTest.java
java -cp out VehicleTest
```

The tests check each vehicle's messages and inherited brand and year. They also cover sharing a driver, replacing one assignment and clearing it. A successful run prints `All vehicle tests passed.`

## Reflection

Adding the BYD showed me where inheritance saved the most work. It already had a door count and a way to print it through Car. I only had to set the fuel type in the constructor and override the two engine methods. The loop in Main stayed the same.

The tricky part was that both protected and package-private access worked while all the classes were in one package. I used protected for the brand because a subclass in another package could still use it in its own engine messages. Assigning drivers only happens within this package, so I left those methods without a modifier.
