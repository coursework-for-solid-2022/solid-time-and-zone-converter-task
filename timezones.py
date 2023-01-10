import datetime
from abc import ABC, abstractmethod


class TimezoneConvertible(ABC):
    """Abstract class (Python interface) of time zone object, which contains
    its offset to UTC
    """

    @abstractmethod
    def get_offset(self) -> datetime.timedelta:
        pass


class UTC(TimezoneConvertible):
    def __init__(self):
        self.offset = datetime.timedelta(hours=0)

    def get_offset(self) -> datetime.timedelta:
        return self.offset


class PDT(TimezoneConvertible):
    def __init__(self):
        self.offset = datetime.timedelta(hours=-7)

    def get_offset(self) -> datetime.timedelta:
        return self.offset


class GMT(TimezoneConvertible):
    def __init__(self):
        self.offset = datetime.timedelta(hours=0)

    def get_offset(self) -> datetime.timedelta:
        return self.offset


class CET(TimezoneConvertible):
    def __init__(self):
        self.offset = datetime.timedelta(hours=1)

    def get_offset(self) -> datetime.timedelta:
        return self.offset


# new time zones can be added below
