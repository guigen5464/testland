package work.guigen.knowledge.entity;

import com.thoughtworks.xstream.converters.SingleValueConverter;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class SingleValueCalendarConverter2 implements SingleValueConverter {

    public boolean canConvert(Class type) {
        return type.equals(GregorianCalendar.class);
    }

    @Override
    public String toString(Object obj) {
        Calendar calendar = (Calendar) obj;
        return String.valueOf(calendar.getTime().getTime());
    }

    @Override
    public Object fromString(String str) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(new Date(Long.parseLong(str)));
        return calendar;
    }

}