import datetime
import unittest
from converters import TimezoneConverter
import timezones


class TimezoneConverterTest(unittest.TestCase):
    def setUp(self) -> None:
        self.time = datetime.datetime.strptime(
            "18:50:50",
            "%H:%M:%S"
        )

    def tearDown(self) -> None:
        pass

    def test_should_convert_datetime(self):
        GMTtoPDT = TimezoneConverter(
            from_timezone=timezones.GMT(),
            to_timezone=timezones.PDT()
        )
        expected_time1: datetime.datetime = self.time + datetime.timedelta(
            hours=-7
        )
        self.assertEqual(GMTtoPDT.convert(time=self.time), expected_time1)
        #
        PDTtoGMT = TimezoneConverter(
            from_timezone=timezones.PDT(),
            to_timezone=timezones.GMT()
        )
        expected_time2: datetime.datetime = self.time + datetime.timedelta(
            hours=7
        )
        self.assertEqual(PDTtoGMT.convert(time=self.time), expected_time2)
        #
        GMTtoCET = TimezoneConverter(
            from_timezone=timezones.GMT(),
            to_timezone=timezones.CET()
        )
        expected_time3: datetime.datetime = self.time + datetime.timedelta(
            hours=1
        )
        self.assertEqual(GMTtoCET.convert(time=self.time), expected_time3)
        #
        CETtoGMT = TimezoneConverter(
            from_timezone=timezones.CET(),
            to_timezone=timezones.GMT()
        )
        expected_time4: datetime.datetime = self.time + datetime.timedelta(
            hours=-1
        )
        self.assertEqual(CETtoGMT.convert(time=self.time), expected_time4)


if __name__ == '__main__':
    unittest.main()
