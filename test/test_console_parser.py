import unittest
from parsers import ConsoleParser
from mappers import TimezoneMapper
from dtos import TimezoneString
import timezones


class ConsoleParserTest(unittest.TestCase):
    def setUp(self) -> None:
        mapper: TimezoneMapper = TimezoneMapper(
            dictionary={
                TimezoneString("PDT"): timezones.PDT(),
                TimezoneString("GMT"): timezones.GMT(),
                TimezoneString("CET"): timezones.CET(),
            }
        )
        self.parser = ConsoleParser(mapper)

    def test_parse_valid_list_should_be_ok(self):
        raised_1: bool = False
        valid_args = ["script_name", "18:50:00", "PDT", "GMT"]
        try:
            self.parser.parse(valid_args)
        except Exception as e:
            raised_1 = True
        self.assertEqual(raised_1, False)

    def test_parse_invalid_list_should_raise_exception(self):
        invalid_args_1 = []
        invalid_args_2 = ["script_name", "11:11:11", "GMT"]
        invalid_args_3 = ["script_name", "11:11:11", "GMT", "PDT", "GMT"]
        invalid_args_4 = ["script_name", "33:33:33", "GMT", "PDT"]
        invalid_args_5 = ["script_name", "22:22:22", "GMT", "P0T"]

        with self.assertRaises(Exception):
            self.parser.parse(invalid_args_1)
            self.parser.parse(invalid_args_2)
            self.parser.parse(invalid_args_3)

        with self.assertRaises(ValueError):
            self.parser.parse(invalid_args_4)

        with self.assertRaises(TypeError):
            self.parser.parse(invalid_args_5)


if __name__ == '__main__':
    unittest.main()
