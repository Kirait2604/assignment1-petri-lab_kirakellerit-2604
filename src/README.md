# Petri lab: Grow Your First Colony

# 1.
The Java program which simulates a colony of microbes living in a Petri dish. Each microbe object stores its name, species, energy, size, generation and can eat food. Also they spend energy every tick, divide into a daughter cell when energy reach 80, or die when energy drops to 0. The PetriDish class manages an array of microbes across simulation ticks, statistics such as average energy and the strongest microbe, and removes dead cells. Main runs an 8-tick simulation with priknted reports, while PetriTests verifies normal, boundary, and invalid cases.
# 2 
To compile and run the project from the root directory of the repository. 
Execute `javac -d out src/*.java` to compile all source files into the 'out' folder. Then run `java -cp out Main` for the simulation. And use `java -cp out PetriTests`to verify all unit test.
# 3 Screenshots
![Main output 1](docs/screenshots/main-output-1.png)
![Main output 2](docs/screenshots/main-output-2.png)
![Main output 3](docs/screenshots/main-output-3.png)
![Main output 4](docs/screenshots/main-output-4.png)
![Tests](docs/screenshots/test.png)
![Class diagram](docs/classes.png)

# 4
There are no setters for `species`, `energy` and `generation`, because these fields must not be changed from outside after the microbe is created.
A microbe cannot change its species during its life: if it was created as "E.coli", it stays "E.coli". The generation always starts from 1, and a new generation appears only when a microbe divides (`divide()`), so nobody should set it by hand.
Energy is protected for the same reason. If `setEnergy(400)` existed, anyone could give energy to a microbe without food and without the rules. In the assignment, energy can change only through life processes: `eat()`, `live()` and `divide()`.

In `tick()`, `before` saves how many microbes were in the dish before the tick started. This matters because new daughter cells are added to the end of the array during division, so the loop only runs up to `before - 1` and does not make a newborn daughter live or divide in the same tick it was born. Even without `before`, a daughter could not divide right away because a parent can have at most 100 energy (98 after `live()`), and dividing splits energy in half, so a daughter starts with at most 49 energy, which is below the 80 required by `canDivide()`.

One bug I ran into was in `Microbe.setSize(double size)`. At first I checked `if (size < 0.5 || size > 10.0) return false;`, which worked for normal wrong numbers like `-3` or `50`. I caught the problem while writing invalid test cases in `PetriTests`: when I called `setSize(Double.NaN)`, the test failed because `setSize` returned `true` instead of rejecting `NaN`. That happened because every comparison with `NaN` is `false`, so neither part of my condition triggered. I fixed it by checking the valid range and negating it: `if (!(size >= 0.5 && size <= 10.0)) return false;`. Now `NaN` is rejected and the test passes.

# 5. AI use

I used AI (Claude) as a helper to understand the requirements and check edge cases. I kept my chat history so I can show my prompts on request.

What I used it for:
- Git and project setup: clarifying the repository structure, `.gitignore` rules, and resolving a Git login (403) error.
- Reviewing logic and edge cases: checking my `Microbe` and `PetriDish` logic against the specification and brainstorming boundary/invalid scenarios for `PetriTests` (such as `Double.NaN` and capacity limits).
- Class diagram and README: reviewing UML aggregation notation before I drew the diagram on my iPad, and checking the English grammar in my `README.md`.
All code was written, compiled, and debugged by me in IntelliJ IDEA, with AI code completion turned off.