package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bay implements cay {
    public final ArrayList a;
    public final double b;
    public final double c;
    public final double d;
    public final cuq e;

    public bay(ArrayList arrayList, double d, double d2, double d3, cuq cuqVar) {
        cuqVar.getClass();
        this.a = arrayList;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = cuqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bay)) {
            return false;
        }
        bay bayVar = (bay) obj;
        return this.a.equals(bayVar.a) && n3l.g(this.b, bayVar.b) && n3l.g(this.c, bayVar.c) && n3l.g(this.d, bayVar.d) && Intrinsics.f(this.e, bayVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        String strK = n3l.k(this.b);
        String strK2 = n3l.k(this.c);
        String strK3 = n3l.k(this.d);
        StringBuilder sb = new StringBuilder("Success(polylines=");
        sb.append(this.a);
        sb.append(", distance=");
        sb.append(strK);
        sb.append(", elevationGain=");
        rr4.B(sb, strK2, ", elevationLoss=", strK3, ", elevationProfile=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
