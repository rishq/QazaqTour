package defpackage;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g5p {
    public static final DateTimeFormatter a;
    public static final DateTimeFormatter b;

    static {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("MMM dd");
        dateTimeFormatterOfPattern.getClass();
        a = dateTimeFormatterOfPattern;
        DateTimeFormatter dateTimeFormatterOfLocalizedTime = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);
        dateTimeFormatterOfLocalizedTime.getClass();
        b = dateTimeFormatterOfLocalizedTime;
    }
}
