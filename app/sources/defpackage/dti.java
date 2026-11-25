package defpackage;

import android.content.res.Resources;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dti {
    public static final DateTimeFormatter i;
    public final gvi a;
    public final Resources b;
    public final ofy c;
    public final to6 d;
    public final e6x e;
    public final ced f;
    public y1x g;
    public ArrayList h;

    static {
        DateTimeFormatter dateTimeFormatterOfLocalizedTime = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);
        dateTimeFormatterOfLocalizedTime.getClass();
        i = dateTimeFormatterOfLocalizedTime;
    }

    public dti(gvi gviVar, Resources resources, ofy ofyVar, to6 to6Var) {
        gviVar.getClass();
        resources.getClass();
        ofyVar.getClass();
        to6Var.getClass();
        this.a = gviVar;
        this.b = resources;
        this.c = ofyVar;
        this.d = to6Var;
        e6x e6xVarO = al6.O(null);
        this.e = e6xVarO;
        this.f = new ced(new w8b(e6xVarO, (byte) 3), new ra0((Object) this, (Continuation) null, (byte) 6), (byte) 2);
    }
}
