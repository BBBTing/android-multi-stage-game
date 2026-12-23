package com.example.assianment;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class FormatHelper {

    public String formatPlayDate(LocalDate gameDate) { //format the localdate to Local date
        return gameDate.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public String formatPlayTime(LocalTime gameTime) {//format the localtime to Local time
        return gameTime.format(DateTimeFormatter.ISO_LOCAL_TIME);
    }

    public String formatGameTime(long playTimeMs) { //make a long to formatted string
        long seconds = playTimeMs / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        seconds %= 60;
        minutes %= 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
}
