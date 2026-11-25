package defpackage;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gyp {
    public final DateTimeFormatter a;
    public final DateTimeFormatter b;
    public final DateTimeFormatter c;
    public final DateTimeFormatter d;
    public final DateTimeFormatter e;

    public gyp(Locale locale) {
        locale.getClass();
        this.a = d8j.H("EEEEMMMd", locale);
        this.b = d8j.H("EEEMd", locale);
        this.c = d8j.H("MMdd", locale);
        this.d = d8j.H("jmm", locale);
        this.e = d8j.H("jmmz", locale);
    }
}
