package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i1q {
    public final DateTimeFormatter a;
    public final DateTimeFormatter b;
    public final DateTimeFormatter c;

    public i1q(Locale locale) {
        locale.getClass();
        this.a = d8j.H("yMMMM", locale);
        this.b = d8j.H(DateTokenConverter.CONVERTER_KEY, locale);
        this.c = d8j.H("EEEEMMMMd", locale);
    }
}
