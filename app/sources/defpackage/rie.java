package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rie {
    public final vie a;
    public final vie b;
    public final vie c;
    public final vie d;

    public rie(vie vieVar, vie vieVar2, vie vieVar3, vie vieVar4) {
        this.a = vieVar;
        this.b = vieVar2;
        this.c = vieVar3;
        this.d = vieVar4;
    }

    public final List a() {
        return iz4.j(this.a, this.b, this.c, this.d);
    }

    public final boolean b(vie vieVar) {
        boolean z;
        vieVar.getClass();
        double dF = f();
        double d = d();
        double d2 = vieVar.b;
        boolean z2 = dF <= d2 && d2 <= d;
        List listC = c();
        if (!(listC instanceof Collection) || !listC.isEmpty()) {
            Iterator it = listC.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((pr4) it.next()).k(Double.valueOf(vieVar.c))) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        return z2 && z;
    }

    public final List c() {
        return e() - g() > 180.0d ? iz4.j(new nr4(-180.0d, g()), new nr4(e(), 180.0d)) : a.c(new nr4(g(), e()));
    }

    public final double d() {
        double dMax = this.c.b;
        double[] dArr = {this.d.b, this.a.b, this.b.b};
        for (int i = 0; i < 3; i++) {
            dMax = Math.max(dMax, dArr[i]);
        }
        return dMax;
    }

    public final double e() {
        double dMax = this.c.c;
        double[] dArr = {this.d.c, this.a.c, this.b.c};
        for (int i = 0; i < 3; i++) {
            dMax = Math.max(dMax, dArr[i]);
        }
        return dMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rie)) {
            return false;
        }
        rie rieVar = (rie) obj;
        return this.a.equals(rieVar.a) && this.b.equals(rieVar.b) && this.c.equals(rieVar.c) && this.d.equals(rieVar.d);
    }

    public final double f() {
        double dMin = this.c.b;
        double[] dArr = {this.d.b, this.a.b, this.b.b};
        for (int i = 0; i < 3; i++) {
            dMin = Math.min(dMin, dArr[i]);
        }
        return dMin;
    }

    public final double g() {
        double dMin = this.c.c;
        double[] dArr = {this.d.c, this.a.c, this.b.c};
        for (int i = 0; i < 3; i++) {
            dMin = Math.min(dMin, dArr[i]);
        }
        return dMin;
    }

    public final int hashCode() {
        return this.d.hashCode() + jwo.a(this.c, jwo.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "GeoBounds(topLeft=" + this.a + ", topRight=" + this.b + ", bottomLeft=" + this.c + ", bottomRight=" + this.d + ")";
    }
}
