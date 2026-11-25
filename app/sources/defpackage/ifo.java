package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ifo {
    public final lcw a;
    public final double b;
    public final ArrayList c;
    public final ArrayList d;
    public final rz20 e;
    public final gfo f;
    public final ArrayList g;

    public ifo(lcw lcwVar, double d, ArrayList arrayList, ArrayList arrayList2, rz20 rz20Var, gfo gfoVar, ArrayList arrayList3) {
        this.a = lcwVar;
        this.b = d;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = rz20Var;
        this.f = gfoVar;
        this.g = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ifo)) {
            return false;
        }
        ifo ifoVar = (ifo) obj;
        return this.a.equals(ifoVar.a) && n3l.g(this.b, ifoVar.b) && this.c.equals(ifoVar.c) && this.d.equals(ifoVar.d) && Intrinsics.f(this.e, ifoVar.e) && Intrinsics.f(this.f, ifoVar.f) && this.g.equals(ifoVar.g);
    }

    public final int hashCode() {
        int iC = jwo.c(this.d, jwo.c(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
        rz20 rz20Var = this.e;
        int iHashCode = (iC + (rz20Var == null ? 0 : rz20Var.hashCode())) * 31;
        gfo gfoVar = this.f;
        return this.g.hashCode() + ((iHashCode + (gfoVar != null ? Integer.hashCode(gfoVar.a) : 0)) * 31);
    }

    public final String toString() {
        String strK = n3l.k(this.b);
        StringBuilder sb = new StringBuilder("Point(location=");
        sb.append(this.a);
        sb.append(", distanceTo=");
        sb.append(strK);
        sb.append(", temperature=");
        sb.append(this.c);
        sb.append(", precipitation=");
        sb.append(this.d);
        sb.append(", sunAndMoon=");
        sb.append(this.e);
        sb.append(", aqi=");
        sb.append(this.f);
        sb.append(", steps=");
        return jwo.k(")", sb, this.g);
    }
}
