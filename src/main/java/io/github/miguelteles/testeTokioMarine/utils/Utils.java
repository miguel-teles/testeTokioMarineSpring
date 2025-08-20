package io.github.miguelteles.testeTokioMarine.utils;

import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Utils {

    public static Integer diferencaEmDias(Date dtInicio, Date dtFim) {
        Long dtInicioTime = dtInicio.getTime();
        Long dtFimTime = dtFim.getTime();

        return (int) TimeUnit.DAYS.convert(dtInicioTime - dtFimTime, TimeUnit.MILLISECONDS);
    }

    public static Date addDias(Date date, Integer dias) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);

        cal.add(Calendar.DATE, dias);
        return cal.getTime();
    }

}
