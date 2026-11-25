package defpackage;

import android.content.Context;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ayr {
    public final ws5 a;
    public final double b;
    public final double c;
    public final yxr d;
    public final yxr e;

    public ayr(Context context, t01 t01Var) {
        jy9 jy9Var = new jy9((byte) 29);
        double dNextDouble = new Random().nextDouble();
        double dNextDouble2 = new Random().nextDouble();
        ws5 ws5VarE = ws5.e();
        this.d = null;
        this.e = null;
        boolean z = false;
        if (!(0.0d <= dNextDouble && dNextDouble < 1.0d)) {
            k530.l("Sampling bucket ID should be in range [0.0, 1.0).");
            throw null;
        }
        if (0.0d <= dNextDouble2 && dNextDouble2 < 1.0d) {
            z = true;
        }
        if (!z) {
            k530.l("Fragment sampling bucket ID should be in range [0.0, 1.0).");
            throw null;
        }
        this.b = dNextDouble;
        this.c = dNextDouble2;
        this.a = ws5VarE;
        this.d = new yxr(t01Var, jy9Var, ws5VarE, "Trace");
        this.e = new yxr(t01Var, jy9Var, ws5VarE, "Network");
        pny.c(context);
    }

    public static boolean a(awg awgVar) {
        return awgVar.size() > 0 && ((xup) awgVar.get(0)).y() > 0 && ((xup) awgVar.get(0)).x() == htv.GAUGES_AND_SYSTEM_EVENTS;
    }
}
