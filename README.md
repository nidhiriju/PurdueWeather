# PurdueWeather

A command-line Java app that tells a Purdue student whether to walk or take the bus based on their own weather comfort limits and the current weather in West Lafayette.

## The Problem

Deciding whether to walk across campus or take the bus depends heavily on personal weather tolerance. One student is fine at 35F in light wind, and another wants the bus below 50F. Standard weather and map apps give one generic answer for everyone. PurdueWeather lets each student save their own limits (temperature range, wind, rain) and checks live weather against them, so the recommendation fits the person asking.

## How It Works

1. On startup the program loads saved profiles from `data/profiles.csv`. If there are none, it walks you through creating one. Otherwise you pick a profile, create a new one, or edit/delete an existing one.
2. It sends a request to the Open-Meteo API for the current temperature, wind speed, and precipitation at Purdue's campus (without the need of an API key).
3. It compares each value to the chosen profile's limits.
4. It then prints WALK or TAKE THE BUS, along with the limits that were exceeded.

Each class has one job:
1. `Main.java` - Runs the flow (pick profile, fetch weather, print recommendation)
2. `Profile.java` - A user's name and comfort limits
3. `ProfileStorage.java` - Reads and writes `data/profiles.csv`
4. `ProfileSelector.java` - Startup menu (pick, create, or manage profiles)
5. `ProfileCreator.java` - Prompts for a new profile's values and saves it 
6. `ProfileManager.java` - Edit and delete flow for existing profiles 
7. `IntConsoleInput.java` - Validated integer input (retries on bad input) 
8. `Weather.java` - Current temperature, wind, and rain
9. `WeatherAction.java` - Calls Open-Meteo and parses the response 
10. `CommuteAdvisor.java` - Compares weather to a profile's limits and returns the recommendation text

### Changes from the original plan

- Editing and deleting profiles was planned as a "Schedule" item and is now built (was built in its own branch, then merged into main branch).
- Clear error messages (no network, API error, bad data file) were also a "Schedule" item and are now built.
- Rain is measured in whole millimeters, and all units are fixed at F, mph, and mm so API values compare directly with profile limits.

## Tech Stack

- **Language:** Java (JDK 25 or newer, since the program uses `java.io.IO` for console input and output)
- **External API:** Open-Meteo for current weather (no API key required)
- **Built-in Java libraries:**
  - `java.net.http.HttpClient`: sends the weather request
  - `java.io.IO`: reads and prints on the console
  - `java.io`: reads and writes the profile file
  - Java `String` methods: parse the API response and the profile file
- **Testing:** JUnit 5
- **Data storage:** a local CSV file (`data/profiles.csv`)

## Setup and Running

**You need:** Git, JDK 25 or newer (`java -version` should show 25 or higher), and an internet connection (for the weather request).

```bash
git clone <your-repo-url>
cd PurdueWeather
javac -d out src/*.java
java -cp out Main
```

Run the commands from the project's top folder, because the program looks for `data/profiles.csv` relative to where you run it. The `data/` folder is created automatically the first time you save a profile.

### Example: first run (no saved profiles)

```
No saved profiles found. Let's create one.
Profile name: Nidhi
Coldest temperature you'll walk in (F): 35
Hottest temperature you'll walk in (F): 90
Strongest wind you'll walk in (mph): 15
Most rain you'll walk in (mm per hour): 1
Walk: Temperature, wind, and rain are all within your limits.
```

### Example: later run (picking a saved profile)

```
Saved profiles:
1. Nidhi
2. Create a new profile
3. Edit or delete a profile
Choose an option: 1
Take the bus: it's 28.4F, colder than your 35F minimum.
```

Choosing option 3 lets you edit or delete a profile. To start over, delete `data/profiles.csv`.

### Running the tests

The tests are in `tests/` and use JUnit 5. In VS Code with the Java extensions installed, open the **Testing** tab, enable JUnit if prompted, and run all tests.

## Roadmap

- [x] Project plan (Eisenhower matrix) and flowchart in `docs/`
- [x] `Profile` class holding comfort limits
- [x] Save profiles to a CSV file
- [x] Load profiles, handling a missing file and malformed lines
- [x] Profile creation prompts with input validation
- [x] Startup menu to select a saved profile
- [x] Fetch current West Lafayette weather from Open-Meteo
- [x] Parse temperature, wind, and rain from the response
- [x] Compare weather to limits and recommend Walk or Take the bus with reasons
- [x] JUnit tests for the recommendation logic, weather parsing, and name validation
- [x] **Schedule feature:** edit and delete existing profiles
- [x] **Schedule feature:** clear error messages when the weather can't be fetched

## Future Features

- [ ] Weighted scoring (for example, rain counts more than wind)
- [ ] Commute distance and walking time
- [ ] Colored terminal output (green for walking, red for the bus)
- [ ] Class schedule file with a recommendation per class

## Demo

Video walkthrough: []

what to still do:
- comments
- update plan flowchart drawing
- project video