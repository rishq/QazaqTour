package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rfo {
    public final int a;
    public final int b;
    public final long c;
    public final pfo d;
    public final jy20 e;
    public final String f;
    public final ub10 g;
    public final gfo h;
    public final ArrayList i;

    public rfo(int i, int i2, long j, pfo pfoVar, jy20 jy20Var, String str, ub10 ub10Var, gfo gfoVar, ArrayList arrayList) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = pfoVar;
        this.e = jy20Var;
        this.f = str;
        this.g = ub10Var;
        this.h = gfoVar;
        this.i = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rfo) {
            rfo rfoVar = (rfo) obj;
            if (this.a == rfoVar.a && this.b == rfoVar.b && this.c == rfoVar.c && this.d.equals(rfoVar.d) && Intrinsics.f(this.e, rfoVar.e) && Intrinsics.f(this.f, rfoVar.f) && Intrinsics.f(this.g, rfoVar.g) && Intrinsics.f(this.h, rfoVar.h) && this.i.equals(rfoVar.i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + u.b(d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c)) * 31;
        jy20 jy20Var = this.e;
        int iHashCode2 = (iHashCode + (jy20Var == null ? 0 : Integer.hashCode(jy20Var.a))) * 31;
        String str = this.f;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ub10 ub10Var = this.g;
        int iHashCode4 = (iHashCode3 + (ub10Var == null ? 0 : ub10Var.hashCode())) * 31;
        gfo gfoVar = this.h;
        return this.i.hashCode() + ((iHashCode4 + (gfoVar != null ? Integer.hashCode(gfoVar.a) : 0)) * 31);
    }

    public final String toString() {
        String strJ = d6e.j(this.c, "RgbColor(value=", ")");
        StringBuilder sbS = d6e.s(this.a, this.b, "TimeStep(dataIntervalMinutes=", ", step=", ", rgbValue=");
        sbS.append(strJ);
        sbS.append(", chartValue=");
        sbS.append(this.d);
        sbS.append(", iconCode=");
        sbS.append(this.e);
        sbS.append(", weatherDescription=");
        sbS.append(this.f);
        sbS.append(", temperature=");
        sbS.append(this.g);
        sbS.append(", aqi=");
        sbS.append(this.h);
        sbS.append(", params=");
        return jwo.k(")", sbS, this.i);
    }
}
