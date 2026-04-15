package by.skodin.hotel.persistence.model;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class EntityConstants {

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class ColumnDefinitions {

        public static final String OFFSET_DATE_TIME_TYPE = "timestamp with time zone";
        public static final String OFFSET_DATE_TIME_3_TYPE = "timestampz(3)";
        public static final String ZONED_DATE_TIME_TYPE = "timestamp with time zone";
        public static final String OFFSET_TIME_TYPE = "time with time zone";
        public static final String LOCAL_DATE_TYPE = "date";
        public static final String TIME_TYPE = "time";
        public static final String INT_TYPE = "int";
        public static final String JSONB_TYPE = "jsonb";
        public static final String ARRAY_INT_TYPE = "int[]";
        public static final String VARCHAR_TYPE = "varchar";
        public static final String VARCHAR_255_TYPE = "varchar(255)";
        public static final String VARCHAR_16_TYPE = "varchar(16)";
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class ColumnLength {

        public static final int LENGTH_2048 = 2048;
        public static final int LENGTH_1024 = 1024;
        public static final int LENGTH_512 = 512;
        public static final int LENGTH_256 = 256;
        public static final int LENGTH_128 = 128;
        public static final int LENGTH_64 = 64;
        public static final int LENGTH_32 = 32;
        public static final int LENGTH_30 = 30;
        public static final int LENGTH_17 = 17;
        public static final int LENGTH_16 = 16;
        public static final int LENGTH_8 = 8;
    }
}