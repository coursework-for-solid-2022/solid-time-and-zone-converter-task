# solid-time-and-zone-converter
Implement a simple converter allowing time conversion from GMT (Greenwich Mean) 
to PDT (Pacific Daylight Time (North America)) and vice-versa. 
Converter should be implemented  in a way that allows extending it 
easily when adding new time zones.

## Language

Application is written in Python 3.11 (but it should be executable for any >= 3.8 version of Python).
It does not require any additional modules to have installed.

## How to use it

Program takes 3 parameters as an input: time (HH:MM:SS format), time zone in which that time is given
and time zone to which time will be converted.
example:
```commandline
23:01:03 GMT PDT
```
Program displays output (converted time) in HH:MM:SS format as well.

One can run the program using below command:
```commandline
py main.py <value> <zone_of_value> <zone_after_convertion>
```
or 
```commandline
python main.py <value> <zone_of_value> <zone_after_convertion>
```

**NOTE: It depends on how Python is installed on your machine.**

example: 
```commandline
py main.py 23:01:03 GMT PDT
```

## Tests

In order to run all tests, use command:
```commandline
py -m unittest
```
(or `python -m unittest` - see the note above).

One can also pass additional `-v` flag to above command for verbosity (tests names will be displayed).