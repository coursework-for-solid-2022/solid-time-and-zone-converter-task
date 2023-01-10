import datetime
from timezones import TimezoneConvertible


class TimezoneConverter:
    """Timezone converter class
    """
    def __init__(
            self,
            from_timezone: TimezoneConvertible,
            to_timezone: TimezoneConvertible
    ):
        """Creates converter from one time zone to another

        :param from_timezone:
        :param to_timezone:
        """
        self.__from_timezone: TimezoneConvertible = from_timezone
        self.__to_timezone: TimezoneConvertible = to_timezone

    def convert(self, time: datetime.datetime) -> datetime.datetime:
        """Method converting given datetime object from one timezone
        (described by `self.from_timezone`) to another (described by
        `self.to_timezone`)

        :param time: time to be converted
        :return: time in other timezone
        """
        return time - self.__from_timezone.get_offset() \
            + self.__to_timezone.get_offset()
