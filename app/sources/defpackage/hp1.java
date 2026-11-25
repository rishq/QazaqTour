package defpackage;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hp1 {
    public final String a;
    public final long b;
    public final long c;
    public final Map d;
    public final ArrayList e;
    public final hta f;

    public hp1(String str, long j, long j2, Map map, ArrayList arrayList, hta htaVar) {
        str.getClass();
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = map;
        this.e = arrayList;
        this.f = htaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp1)) {
            return false;
        }
        hp1 hp1Var = (hp1) obj;
        return Intrinsics.f(this.a, hp1Var.a) && this.b == hp1Var.b && this.c == hp1Var.c && Intrinsics.f(this.d, hp1Var.d) && this.e.equals(hp1Var.e) && Intrinsics.f(this.f, hp1Var.f);
    }

    public final int hashCode() {
        int iC = jwo.c(this.e, yjx.a(u.b(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31);
        hta htaVar = this.f;
        return iC + (htaVar == null ? 0 : htaVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "TrackedInterval(name=", this.a, ", startTimeMs=");
        u.B(this.c, ", endTimeMs=", ", attributes=", sbT);
        sbT.append(this.d);
        sbT.append(", events=");
        sbT.append(this.e);
        sbT.append(", errorCode=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
