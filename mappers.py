from typing import Dict
from timezones import TimezoneConvertible, PDT, GMT
from dtos import TimezoneString


class TimezoneMapper:
    """Wrapper class for dictionary containing strings and TimezoneConvertible
    objects in order to allow mapping between them.
    """
    def __init__(
            self,
            dictionary: Dict[TimezoneString, TimezoneConvertible] | None = None
    ):
        if dictionary is None:
            self.map = {}
        else:
            self.map = dictionary

    def map_string(self, timezone_string: TimezoneString) -> TimezoneConvertible:
        """Gets proper TimezoneConvertible in the mapper (if exists) based on
        given string

        :param timezone_string: string representing timezone (case will be
            automatically converted to the upper one)
        :return: TimezoneConvertible object
        :raises KeyError: if there is no such key in the mapper
            (dictionary)
        """
        try:
            return self.map[timezone_string]
        except KeyError as error:
            message: str = f"Timezone {error} has not been found in the mapper"
            raise KeyError(message)
