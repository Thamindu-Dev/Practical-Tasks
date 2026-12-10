```
// temptracker

START
  DECLARE temps[7] AS DOUBLE
  SET sum = 0
  FOR i = 0 TO 6
    PROMPT "Enter temperature"
    READ input
    WHILE input < -10.0 OR input > 50.0
      PRINT "Invalid temperature! Re-enter:"
      READ input
    END WHILE
    SET temps[i] = input
    SET sum = sum + temps[i]
  END FOR
  SET avg = sum / 7
  SET highest = temps[0], lowest = temps[0], highIndex = 0
  FOR i = 1 TO 6
    IF temps[i] > highest THEN
      SET highest = temps[i]
      SET highIndex = i
    END IF
    IF temps[i] < lowest THEN
      SET lowest = temps[i]
    END IF
  END FOR
  PRINT avg, highest, highIndex, lowest
END

```

```
// ElecBillCal

START
  DECLARE bills[10] AS DOUBLE
  SET lowStatus = 0, midStatus = 0, highStatus = 0
  FOR i = 0 TO 9
    READ bills[i]
  END FOR
  FOR i = 0 TO 9
    PRINT bills[i]
    IF bills[i] < 2500.00 THEN
      SET lowStatus = lowStatus + 1
    ELSE IF bills[i] <= 7500.00 THEN
      SET midStatus = midStatus + 1
    ELSE
      SET highStatus = highStatus + 1
    END IF
  END FOR
  PRINT lowStatus, midStatus, highStatus
END
```

```
// ParkingLotVehicleCounter

START
  DECLARE vehicles[15] AS CHAR
  SET countCar = 0, countBike = 0, countVan = 0, countTwheel = 0
  FOR i = 0 TO 14
    READ type
    SET vehicles[i] = type
    IF type == 'C' THEN countCar = countCar + 1
    ELSE IF type == 'B' THEN countBike = countBike + 1
    ELSE IF type == 'V' THEN countVan = countVan + 1
    ELSE IF type == 'T' THEN countTwheel = countTwheel + 1
  END FOR
  SET totalRevenue = (countCar * 200) + (countBike * 50) + (countVan * 300) + (countTwheel * 100)
  PRINT countCar, countBike, countVan, countTwheel, totalRevenue
END

```

```
Q1.7 Reverse & Odd/Even Split

START
  DECLARE original[8], evenArr[8], oddArr[8] AS INTEGER
  SET evenCount = 0, oddCount = 0
  FOR i = 0 TO 7
    READ original[i]
  END FOR
  FOR i = 7 DOWNTO 0
    PRINT original[i]
  END FOR
  FOR i = 0 TO 7
    IF original[i] MOD 2 == 0 THEN
      SET evenArr[evenCount] = original[i]
      SET evenCount = evenCount + 1
    ELSE
      SET oddArr[oddCount] = original[i]
      SET oddCount = oddCount + 1
    END IF
  END FOR
  FOR i = 0 TO evenCount - 1 PRINT evenArr[i]
  FOR i = 0 TO oddCount - 1 PRINT oddArr[i]
END

```
