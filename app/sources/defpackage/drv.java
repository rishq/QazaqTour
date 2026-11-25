package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class drv {
    public static final rqv Companion = new rqv();
    public static final xvh[] o;
    public final long a;
    public final String b;
    public final long c;
    public final long d;
    public final double e;
    public final boolean f;
    public final String g;
    public final tqv h;
    public final boolean i;
    public final List j;
    public final List k;
    public final List l;
    public final List m;
    public final List n;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        o = new xvh[]{null, null, null, null, null, null, null, myh.a(f2iVar, new kqv((byte) 1)), null, myh.a(f2iVar, new kqv((byte) 2)), myh.a(f2iVar, new kqv((byte) 3)), myh.a(f2iVar, new kqv((byte) 4)), myh.a(f2iVar, new kqv((byte) 5)), myh.a(f2iVar, new kqv((byte) 6))};
    }

    public drv(int i, long j, String str, long j2, long j3, double d, boolean z, String str2, tqv tqvVar, boolean z2, List list, List list2, List list3, List list4, List list5) {
        if (511 != (i & 511)) {
            waj.j0(i, 511, qqv.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = j3;
        this.e = d;
        this.f = z;
        this.g = str2;
        this.h = tqvVar;
        this.i = z2;
        this.j = (i & 512) == 0 ? y9a.b : list;
        this.k = (i & 1024) == 0 ? y9a.b : list2;
        this.l = (i & 2048) == 0 ? y9a.b : list3;
        this.m = (i & 4096) == 0 ? y9a.b : list4;
        this.n = (i & 8192) == 0 ? y9a.b : list5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof drv)) {
            return false;
        }
        drv drvVar = (drv) obj;
        return this.a == drvVar.a && Intrinsics.f(this.b, drvVar.b) && this.c == drvVar.c && this.d == drvVar.d && Double.compare(this.e, drvVar.e) == 0 && this.f == drvVar.f && Intrinsics.f(this.g, drvVar.g) && this.h == drvVar.h && this.i == drvVar.i && Intrinsics.f(this.j, drvVar.j) && Intrinsics.f(this.k, drvVar.k) && Intrinsics.f(this.l, drvVar.l) && Intrinsics.f(this.m, drvVar.m) && Intrinsics.f(this.n, drvVar.n);
    }

    public final int hashCode() {
        return this.n.hashCode() + fbu.b(fbu.b(fbu.b(fbu.b(jg3.b((this.h.hashCode() + fbu.a(jg3.b(jg3.a(this.e, u.b(u.b(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f), 31, this.g)) * 31, 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "SessionDataSession(sessionId=", ", processId=", this.b);
        u.B(this.c, ", startTime=", ", endTime=", sbS);
        sbS.append(this.d);
        jg3.o(sbS, ", duration=", this.e, ", isActiveSession=");
        jg3.n(", logModelVersion=", this.g, ", appState=", sbS, this.f);
        sbS.append(this.h);
        sbS.append(", coldStart=");
        sbS.append(this.i);
        sbS.append(", spans=");
        rr4.C(sbS, this.j, ", events=", this.k, ", sessionProperties=");
        rr4.C(sbS, this.l, ", locations=", this.m, ", recordingIds=");
        return u.l(")", sbS, this.n);
    }

    public drv(long j, String str, long j2, long j3, double d, String str2, tqv tqvVar, boolean z, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, List list) {
        str.getClass();
        str2.getClass();
        tqvVar.getClass();
        list.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = j3;
        this.e = d;
        this.f = false;
        this.g = str2;
        this.h = tqvVar;
        this.i = z;
        this.j = arrayList;
        this.k = arrayList2;
        this.l = arrayList3;
        this.m = arrayList4;
        this.n = list;
    }
}
