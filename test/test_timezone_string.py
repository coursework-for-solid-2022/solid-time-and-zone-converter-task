import unittest
from dtos import TimezoneString


class TimezoneStringTest(unittest.TestCase):
    def test_should_create_valid_timezone_string(self):
        raised_1: bool = False
        try:
            TimezoneString("CET")
        except Exception:
            raised_1 = True
        self.assertEqual(raised_1, False)
        #
        raised_2: bool = False
        try:
            TimezoneString("gmt")
        except Exception:
            raised_2 = True
        self.assertEqual(raised_2, False)
        #
        raised_3: bool = False
        try:
            TimezoneString("pDt")
        except Exception:
            raised_3 = True
        self.assertEqual(raised_3, False)

    def test_should_raise_type_exception(self):
        with self.assertRaises(TypeError):
            TimezoneString("abc13")

    def test_should_be_equal(self):
        pdt_zone_lowercase = TimezoneString("pdt")
        pdt_zone_uppercase = TimezoneString("PDT")
        result_1: bool = pdt_zone_lowercase == pdt_zone_lowercase
        result_2: bool = pdt_zone_uppercase == pdt_zone_uppercase
        result_3: bool = pdt_zone_lowercase == pdt_zone_uppercase
        self.assertEqual(result_1, True)
        self.assertEqual(result_2, True)
        self.assertEqual(result_3, True)


if __name__ == '__main__':
    unittest.main()
