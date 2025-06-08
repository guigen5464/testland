package work.guigen.knowledge.entity;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;
import com.thoughtworks.xstream.converters.basic.BooleanConverter;
import com.thoughtworks.xstream.converters.extended.ToAttributedValueConverter;

import java.util.Calendar;
import java.util.GregorianCalendar;

@XStreamAlias("message")
@XStreamConverter(value = ToAttributedValueConverter.class, strings = {"content"})
public class RendezvousMessage2 {

    @XStreamAlias("type")
    private int messageType;

    private String content;

    @XStreamConverter(value = BooleanConverter.class, booleans = {false}, strings = {"yes", "no"})
    private boolean important;

    @XStreamConverter(SingleValueCalendarConverter2.class)
    private Calendar created = new GregorianCalendar();

    public RendezvousMessage2(int messageType, boolean important, String content) {
        this.messageType = messageType;
        this.important = important;
        this.content = content;
    }

}