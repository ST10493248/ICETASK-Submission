import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    public class SeriesTest {

        private Series series;

        @BeforeEach
        public void setUp() {
            series = new Series();
            SeriesModel s = new SeriesModel();
            s.SeriesId = "S001";
            s.SeriesName = "Breaking Code";
            s.SeriesAge = "16";
            s.SeriesNumberOfEpisodes = "10";
            series.addSeriesDirect(s);
        }

        @Test
        public void TestSearchSeries() {
            SeriesModel found = series.searchById("S001");
            assertNotNull(found);
            assertEquals("Breaking Code", found.SeriesName);
        }

        @Test
        public void TestSearchSeries_SeriesNotFound() {
            SeriesModel found = series.searchById("S999");
            assertNull(found);
        }

        @Test
        public void TestUpdateSeries() {
            boolean updated = series.updateSeriesDirect("S001", "Better Code", "15", "12");
            assertTrue(updated);
            assertEquals("Better Code", series.searchById("S001").SeriesName);
        }

        @Test
        public void TestDeleteSeries() {
            boolean deleted = series.deleteSeriesDirect("S001");
            assertTrue(deleted);
            assertNull(series.searchById("S001"));
        }

        @Test
        public void TestDeleteSeries_SeriesNotFound() {
            boolean deleted = series.deleteSeriesDirect("S999");
            assertFalse(deleted);
        }

        @Test
        public void TestSeriesAgeRestriction_AgeValid() {
            assertTrue(series.isValidAgeRestriction("10"));
        }

        @Test
        public void TestSeriesAgeRestriction_SeriesAgeInValid() {
            assertFalse(series.isValidAgeRestriction("20"));
            assertFalse(series.isValidAgeRestriction("abc"));
        }
    }