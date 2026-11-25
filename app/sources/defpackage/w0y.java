package defpackage;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w0y {
    public static final DateTimeFormatter c;
    public final fzx a;
    public final pyx b;

    static {
        DateTimeFormatter dateTimeFormatterOfLocalizedTime = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);
        dateTimeFormatterOfLocalizedTime.getClass();
        c = dateTimeFormatterOfLocalizedTime;
    }

    public w0y(fzx fzxVar, pyx pyxVar) {
        fzxVar.getClass();
        pyxVar.getClass();
        this.a = fzxVar;
        this.b = pyxVar;
    }
}
