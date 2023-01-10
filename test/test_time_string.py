import datetime
import unittest
from dtos import TimeString


class TimeStringTest(unittest.TestCase):
    def test_should_create_valid_time_string(self):
        raised_1: bool = False
        try:
            TimeString.from_string("14:00:00")
        except Exception:
            raised_1 = True
        self.assertEqual(raised_1, False)
        #
        raised_2: bool = False
        try:
            TimeString.from_string("18:50:31")
        except Exception:
            raised_2 = True
        self.assertEqual(raised_2, False)
        #
        raised_3: bool = False
        try:
            TimeString.from_string("04:33:17")
        except Exception:
            raised_3 = True
        self.assertEqual(raised_3, False)
        #
        raised_4: bool = False
        datetime_1: datetime.datetime = datetime.datetime(1900, 1, 1, 4, 33, 17)
        try:
            TimeString.from_datetime(datetime_1)
        except Exception as e:
            raised_4 = True
        self.assertEqual(raised_4, False)

    def test_invalid_build_should_raise_value_error(self):
        with self.assertRaises(ValueError):
            TimeString.from_string("24:00:00")

        with self.assertRaises(ValueError):
            TimeString.from_string("18:60:00")

        with self.assertRaises(ValueError):
            TimeString.from_string("6a:35:00")

        with self.assertRaises(ValueError):
            TimeString.from_string("::")

    def test_repr_method(self):
        time_string_1 = TimeString.from_string("12:34:56")
        time_string_2 = TimeString.from_datetime(
            _datetime=datetime.datetime(1900, 1, 1, 12, 34, 56)
        )
        expected: str = "12:34:56"
        self.assertEqual(str(time_string_1), expected)
        self.assertEqual(str(time_string_2), expected)

    def test_convert_to_datetime(self):
        time_string = TimeString.from_string("12:34:56")
        expected = datetime.datetime(1900, 1, 1, 12, 34, 56)
        self.assertEqual(time_string.convert_to_datetime(), expected)


if __name__ == '__main__':
    unittest.main()
