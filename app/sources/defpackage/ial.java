package defpackage;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ial {
    public static final long g;
    public static final int h;
    public final to6 a;
    public final io6 b;
    public final Context c;
    public final g4y d;
    public final tfj e;
    public final mpd f;

    static {
        vu9 vu9Var = wu9.c;
        g = wu9.f(bb20.G0(60, cv9.SECONDS));
        h = 90000;
    }

    public ial(to6 to6Var, io6 io6Var, Context context, g4y g4yVar, tfj tfjVar, mpd mpdVar) {
        to6Var.getClass();
        io6Var.getClass();
        g4yVar.getClass();
        tfjVar.getClass();
        this.a = to6Var;
        this.b = io6Var;
        this.c = context;
        this.d = g4yVar;
        this.e = tfjVar;
        this.f = mpdVar;
    }

    public final y1x a(fcz fczVar) {
        fczVar.getClass();
        return ln1.f0(this.a, this.b, null, new n0j((Object) this, (Object) fczVar, (Continuation) null, (byte) 24), 2);
    }
}
