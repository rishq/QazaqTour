package defpackage;

import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w12 {
    public final String a;
    public final long b;
    public final List c;
    public final String d;

    public w12(String str, List list, long j) {
        list.getClass();
        this.a = str;
        this.b = j;
        this.c = list;
        new UUID(2L, j);
        this.d = "area:" + j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w12)) {
            return false;
        }
        w12 w12Var = (w12) obj;
        return this.a.equals(w12Var.a) && this.b == w12Var.b && Intrinsics.f(this.c, w12Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "Params(areaName=", this.a, ", areaId=");
        sbT.append(", areaTrailIds=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
