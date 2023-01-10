import datetime
from timezones import TimezoneConvertible
from mappers import TimezoneMapper
from dtos import TimeString, TimezoneString
from typing import List, Tuple


class ConsoleParser:
    """Console parser class
    """
    def __init__(self, mapper: TimezoneMapper):
        """
        :param mapper: helps convert string to proper timezone
        """
        self.__mapper: TimezoneMapper = mapper

    def parse(self, arguments_list: List[str]) \
            -> Tuple[datetime.datetime, TimezoneConvertible, TimezoneConvertible]:
        """Method parsing arguments from a console. It reads args from given list
        and tries to transform them to proper types using mapper defined in the
        constructor.

        :param arguments_list: console arguments stored in a list
        :return: Tuple of datetime and 2x TimezoneConvertible objects.
        :raises Exception: if number of given arguments in list is incorrect
        """
        # zeroth argument is the name of the script so there will be 4 arguments
        if len(arguments_list) != 4:
            raise Exception("There have to be 3 arguments")

        time_str: str = arguments_list[1]
        time: datetime.datetime = TimeString.from_string(time_str) \
            .convert_to_datetime()

        from_timezone_str: TimezoneString = TimezoneString(arguments_list[2])
        to_timezone_str: TimezoneString = TimezoneString(arguments_list[3])

        from_timezone: TimezoneConvertible = self.__mapper.map_string(
            from_timezone_str
        )
        to_timezone: TimezoneConvertible = self.__mapper.map_string(
            to_timezone_str
        )

        return time, from_timezone, to_timezone
