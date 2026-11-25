package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dqa {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final Map g;
    public final int h;
    public final String i;
    public final String j;
    public final pe8 k;
    public final pe8 l;
    public final boolean m;

    public dqa(long j, String str, String str2, String str3, long j2, long j3, Map map, int i, String str4, String str5, pe8 pe8Var, pe8 pe8Var2, boolean z) {
        d6e.z(str, str2, str4, str5);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = j2;
        this.f = j3;
        this.g = map;
        this.h = i;
        this.i = str4;
        this.j = str5;
        this.k = pe8Var;
        this.l = pe8Var2;
        this.m = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dqa)) {
            return false;
        }
        dqa dqaVar = (dqa) obj;
        return this.a == dqaVar.a && Intrinsics.f(this.b, dqaVar.b) && Intrinsics.f(this.c, dqaVar.c) && Intrinsics.f(this.d, dqaVar.d) && this.e == dqaVar.e && this.f == dqaVar.f && Intrinsics.f(this.g, dqaVar.g) && this.h == dqaVar.h && Intrinsics.f(this.i, dqaVar.i) && Intrinsics.f(this.j, dqaVar.j) && this.k.equals(dqaVar.k) && Intrinsics.f(this.l, dqaVar.l) && this.m == dqaVar.m;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iB = u.b(u.b((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f);
        Map map = this.g;
        int iHashCode = (this.k.hashCode() + fbu.a(fbu.a(d6e.a(this.h, (iB + (map == null ? 0 : map.hashCode())) * 31, 31), 31, this.i), 31, this.j)) * 31;
        pe8 pe8Var = this.l;
        return Boolean.hashCode(this.m) + ((iHashCode + (pe8Var != null ? pe8Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "EntityLogSpan(sessionId=", ", spanId=", this.b);
        rr4.B(sbS, ", spanName=", this.c, ", parentSpanId=", this.d);
        u.B(this.e, ", startTimeMs=", ", endTimeMs=", sbS);
        sbS.append(this.f);
        sbS.append(", metadata=");
        sbS.append(this.g);
        sbS.append(", logLevel=");
        sbS.append(this.h);
        sbS.append(", subsystem=");
        sbS.append(this.i);
        sbS.append(", category=");
        sbS.append(this.j);
        sbS.append(", startSource=");
        sbS.append(this.k);
        sbS.append(", endSource=");
        sbS.append(this.l);
        sbS.append(", cancelled=");
        sbS.append(this.m);
        sbS.append(")");
        return sbS.toString();
    }
}
