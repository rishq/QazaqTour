package defpackage;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s77 {
    public static final DateTimeFormatter h;
    public static final DateTimeFormatter i;
    public final ofy a;
    public final mpd b;
    public final vu c;
    public final hs7 d;
    public final mpd e;
    public final dgn f;
    public final v2y g;

    static {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("MMM dd");
        dateTimeFormatterOfPattern.getClass();
        h = dateTimeFormatterOfPattern;
        DateTimeFormatter dateTimeFormatterOfLocalizedTime = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);
        dateTimeFormatterOfLocalizedTime.getClass();
        i = dateTimeFormatterOfLocalizedTime;
    }

    public s77(ofy ofyVar, mpd mpdVar, vu vuVar, hs7 hs7Var, mpd mpdVar2, vua vuaVar, dgn dgnVar, n030 n030Var) {
        ofyVar.getClass();
        hs7Var.getClass();
        this.a = ofyVar;
        this.b = mpdVar;
        this.c = vuVar;
        this.d = hs7Var;
        this.e = mpdVar2;
        this.f = dgnVar;
        this.g = myh.b(new p77(n030Var, (byte) 0));
    }
}
