import datetime


class TimeString(object):
    """Data transfer class trimming datetime.datetime object to string
    containing only the HH:MM:SS part.
    """
    __create_key = object()  # needed for making __init__ 'private'
    time_format = "%H:%M:%S"

    def __init__(self, time_string: str, create_key=None):
        assert create_key == TimeString.__create_key, "Constructor is private"
        self.time_string = time_string

    @classmethod
    def from_datetime(cls, _datetime: datetime.datetime):
        """Static method constructing an object from a datetime.datetime object
        :param _datetime:
        :return: TimeString object
        """
        time_string = datetime.datetime.strftime(_datetime, cls.time_format)
        return TimeString(time_string, cls.__create_key)

    @classmethod
    def from_string(cls, time_string: str):
        try:
            datetime.datetime.strptime(time_string, cls.time_format)
        except ValueError:
            message: str = f"Incorrect time format for {time_string}. Please use HH:mm:ss"
            raise ValueError(message)
        return TimeString(time_string, cls.__create_key)

    def __repr__(self) -> str:
        """Method to represent the object
        :return: string representation of an object
        """
        return self.time_string

    def convert_to_datetime(self) -> datetime.datetime:
        return datetime.datetime.strptime(
            self.time_string,
            TimeString.time_format
        )


class TimezoneString:
    """Data transfer class for strings containing time zone acronym.
    """

    def __init__(self, timezone_string: str):
        if not timezone_string.isalpha():
            message: str = f"Incorrect timezone for {timezone_string}."
            message += " It must contain only letters"
            raise TypeError(message)
        self.timezone_string = timezone_string.upper()

    def __repr__(self) -> str:
        """Method to represent the object
        :return: string representation of an object
        """
        return f"Timezone {self.timezone_string}"

    def __eq__(self, other):
        return self.timezone_string == other.timezone_string

    def __hash__(self):
        return hash(self.timezone_string)
