package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l6e {
    public final tgh a;
    public final xar b;
    public final c7e c;
    public final x3j d;
    public ArrayList e;
    public pzc f;
    public final qut g;
    public final qut h;
    public final qut i;

    public l6e(tgh tghVar, xar xarVar, c7e c7eVar) {
        c7eVar.getClass();
        this.a = tghVar;
        this.b = xarVar;
        this.c = c7eVar;
        this.e = new ArrayList();
        this.g = new qut();
        this.h = new qut();
        this.i = new qut();
        new kd20(3);
        new kd20(3);
        fv5.k(3, 3);
        fv5.k(3, 3);
        fv5.c(3);
        fv5.c(3);
        new kd20(2);
        fv5.k(2, 3);
        fv5.c(2);
        fv5.k(2, 2);
        fv5.k(2, 2);
        fv5.k(3, 2);
        fv5.k(3, Math.max(1, 0));
        fv5.k(3, 3);
        fv5.k(3, 2);
        new kd20(3);
        fv5.k(3, 3);
        fv5.k(3, 3);
        fv5.c(3);
        new kd20(2);
        fv5.k(2, 2);
        x3j x3jVarR = vzd.r(c7eVar);
        this.d = x3jVarR;
        this.f = new pzc(c7eVar, x3jVarR.a(c7eVar.a.c()), 1.0d, new id20(3, new double[]{0.0d, 0.0d, 0.0d}));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l6e) {
            l6e l6eVar = (l6e) obj;
            if (this.a == l6eVar.a && this.b.equals(l6eVar.b) && Intrinsics.f(this.c, l6eVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "GPSFilterContext(kalmanFilter=" + this.a + ", constants=" + this.b + ", initialMeasurement=" + this.c + ")";
    }
}
