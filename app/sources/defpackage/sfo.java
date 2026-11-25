package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sfo {
    public final ArrayList a;
    public final ArrayList b;
    public final hfo c;
    public final boolean d;
    public final lfo e;
    public final ub10 f;
    public final String g;

    public sfo(ArrayList arrayList, ArrayList arrayList2, hfo hfoVar, boolean z, lfo lfoVar, ub10 ub10Var, String str) {
        hfoVar.getClass();
        this.a = arrayList;
        this.b = arrayList2;
        this.c = hfoVar;
        this.d = z;
        this.e = lfoVar;
        this.f = ub10Var;
        this.g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sfo)) {
            return false;
        }
        sfo sfoVar = (sfo) obj;
        return this.a.equals(sfoVar.a) && this.b.equals(sfoVar.b) && this.c == sfoVar.c && this.d == sfoVar.d && Intrinsics.f(this.e, sfoVar.e) && Intrinsics.f(this.f, sfoVar.f) && Intrinsics.f(this.g, sfoVar.g);
    }

    public final int hashCode() {
        int iB = jg3.b((this.c.hashCode() + jwo.c(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d);
        lfo lfoVar = this.e;
        int iHashCode = (iB + (lfoVar == null ? 0 : lfoVar.hashCode())) * 31;
        ub10 ub10Var = this.f;
        int iHashCode2 = (iHashCode + (ub10Var == null ? 0 : ub10Var.hashCode())) * 31;
        String str = this.g;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Overlay(points=");
        sb.append(this.a);
        sb.append(", reviews=");
        sb.append(this.b);
        sb.append(", graphContent=");
        sb.append(this.c);
        sb.append(", isTodaySelected=");
        sb.append(this.d);
        sb.append(", sourceAndTimeStamp=");
        sb.append(this.e);
        sb.append(", currentTemperature=");
        sb.append(this.f);
        sb.append(", alertMessage=");
        return u.p(sb, this.g, ")");
    }
}
