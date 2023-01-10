import datetime
import sys
from parsers import ConsoleParser
from mappers import TimezoneMapper
from converters import TimezoneConverter
from dtos import TimeString, TimezoneString
from timezones import PDT, GMT, CET


if __name__ == "__main__":
    mapper: TimezoneMapper = TimezoneMapper(
        dictionary={
            TimezoneString("PDT"): PDT(),
            TimezoneString("GMT"): GMT(),
            TimezoneString("CET"): CET(),
        }
    )
    parser: ConsoleParser = ConsoleParser(mapper)
    try:
        time, from_timezone, to_timezone = parser.parse(sys.argv)
        converter: TimezoneConverter = TimezoneConverter(
            from_timezone=from_timezone,
            to_timezone=to_timezone
        )
        converted_time: datetime.datetime = converter.convert(time)
        time_string: TimeString = TimeString.from_datetime(converted_time)
        print(time_string)
    except Exception as e:
        print(e)
