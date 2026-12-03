# Race Timing App

CIS-2232 Project

## Development Team

Business Client:  Connor Chappelle </br>
Lead Developer:  Aidan Chappelle </br>
Quality Control:  John Raicent Aquino </br>

## Description

This application will allow the user to read and enter timings for motorsport races, including information such as driver lap times, driver names, track name, number of laps, and flags thrown. The application will calculate the delta differences between positions based on their respective times.

## Color

Main Color:  Brescian Blue

## Required Fields

| Field | Type | Description |
| id | int | Unique identifier for database table |
| raceDate | String | Date of race event |
| raceStartTime | String | Time of day that race started |
| createdDateTime | String | Date entered in the application |
| trackName | String | Name of track being raced |
| driverName | String | Names of drivers in race |
| driverLapTime | double | Lap time per driver in the race |
| lapNumber | int | Lap that a particular time was recorded in |
| raceTotalLaps | int | How many laps the race will run |
| leaderboardPosition | int | The position that the driver is in |

## Calculation

The app will calculate the sum of drivers’ lap times over each lap of the race. The sums of each driver’s lap times will determine their final position on the leaderboard.

## Report Details

The sums of each driver’s lap times will be used to determine their final position on the leaderboard, as well as the average lap time of each driver based on their completed laps across the total planned number of laps in the race.
