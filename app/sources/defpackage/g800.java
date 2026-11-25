package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g800 {
    public final tfg a;
    public final tfg b;
    public final zb30 c;
    public final tfg d;
    public final tfg e;
    public final jai f;
    public final hai g;

    public g800(tfg tfgVar, tfg tfgVar2, zb30 zb30Var, tfg tfgVar3, tfg tfgVar4) {
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = zb30Var;
        this.d = tfgVar3;
        this.e = tfgVar4;
        mx8 mx8Var = zfx.a;
        l29 l29Var = l29.d;
        this.f = new jai(l29Var, 4.0f, 26);
        hz8 hz8Var = hz8.d;
        float f = tfgVar2.b.size() < 10 ? 2.0f : 1.0f;
        tai taiVar = new tai(f, f);
        rai raiVar = new rai(l29Var, py8.d, 1.0f);
        d19 d19Var = d19.d;
        this.g = new hai(hz8Var, null, null, taiVar, raiVar, 0.0f, uiy.Size50, null, null, 3302);
    }

    public final int a(int i) {
        Iterator it = this.a.b.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((j800) it.next()).f == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g800)) {
            return false;
        }
        g800 g800Var = (g800) obj;
        return this.a.equals(g800Var.a) && this.b.equals(g800Var.b) && this.c.equals(g800Var.c) && this.d.equals(g800Var.d) && this.e.equals(g800Var.e);
    }

    public final int hashCode() {
        return this.e.b.hashCode() + fbu.b((this.c.hashCode() + fbu.b(this.a.b.hashCode() * 31, 31, this.b.b)) * 31, 31, this.d.b);
    }

    public final String toString() {
        return "TrailGalleryTourElevationGraph(points=" + this.a + ", markers=" + this.b + ", yAxisRange=" + this.c + ", xAxisLabels=" + this.d + ", yAxisLabels=" + this.e + ")";
    }
}
