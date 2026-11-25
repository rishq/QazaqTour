package defpackage;

import com.google.android.filament.Engine;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d6d extends n4n {
    public final long q;
    public final zw1 r;
    public final d0g s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6d(Engine engine, cfz cfzVar, float f, long j, zw1 zw1Var) {
        super(engine);
        cfzVar.getClass();
        this.q = j;
        this.r = zw1Var;
        ubd ubdVar = zw1Var.c;
        this.s = new d0g(engine, cfzVar, ubdVar, f);
        l4n.A(this, ubdVar);
    }

    public static boolean C(double d, double d2) {
        double d3 = (d2 - 75.0d) % 360.0d;
        if (d3 != 0.0d && Math.signum(d3) != Math.signum(360.0d)) {
            d3 += 360.0d;
        }
        double d4 = (75.0d + d2) % 360.0d;
        if (d4 != 0.0d && Math.signum(d4) != Math.signum(360.0d)) {
            d4 += 360.0d;
        }
        if (d3 <= d4) {
            return d3 <= d && d <= d4;
        }
        return d > d3 || d < d4;
    }
}
