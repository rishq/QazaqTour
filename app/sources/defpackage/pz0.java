package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class pz0 extends qz0 {
    public static final oz0 Companion = new oz0();
    public static final xvh[] p;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final boolean g;
    public final of0 h;
    public final long i;
    public final qf0 j;
    public final ol0 k;
    public final af0 l;
    public final long m;
    public final Long n;
    public final Integer o;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        p = new xvh[]{null, null, null, null, null, myh.a(f2iVar, new u6((byte) 19)), null, myh.a(f2iVar, new u6((byte) 20)), myh.a(f2iVar, new u6((byte) 21)), myh.a(f2iVar, new u6((byte) 22)), null, null, null};
    }

    public /* synthetic */ pz0(int i, String str, long j, long j2, long j3, boolean z, of0 of0Var, long j4, qf0 qf0Var, ol0 ol0Var, af0 af0Var, long j5, Long l, Integer num) {
        if (1791 != (i & 1791)) {
            waj.j0(i, 1791, nz0.a.getDescriptor());
            throw null;
        }
        this.c = str;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z;
        this.h = of0Var;
        this.i = j4;
        this.j = qf0Var;
        if ((i & 256) == 0) {
            this.k = null;
        } else {
            this.k = ol0Var;
        }
        this.l = af0Var;
        this.m = j5;
        if ((i & 2048) == 0) {
            this.n = null;
        } else {
            this.n = l;
        }
        if ((i & 4096) == 0) {
            this.o = null;
        } else {
            this.o = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz0)) {
            return false;
        }
        pz0 pz0Var = (pz0) obj;
        return Intrinsics.f(this.c, pz0Var.c) && this.d == pz0Var.d && this.e == pz0Var.e && this.f == pz0Var.f && this.g == pz0Var.g && this.h == pz0Var.h && this.i == pz0Var.i && this.j == pz0Var.j && this.k == pz0Var.k && this.l == pz0Var.l && this.m == pz0Var.m && Intrinsics.f(this.n, pz0Var.n) && Intrinsics.f(this.o, pz0Var.o);
    }

    public final int hashCode() {
        int iHashCode = (this.j.hashCode() + u.b((this.h.hashCode() + jg3.b(u.b(u.b(u.b(this.c.hashCode() * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g)) * 31, 31, this.i)) * 31;
        ol0 ol0Var = this.k;
        int iB = u.b((this.l.hashCode() + ((iHashCode + (ol0Var == null ? 0 : ol0Var.hashCode())) * 31)) * 31, 31, this.m);
        Long l = this.n;
        int iHashCode2 = (iB + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.o;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.d, "Feed(id=", this.c, ", index=");
        u.B(this.e, ", numLikes=", ", numComments=", sbT);
        sbT.append(this.f);
        sbT.append(", isPro=");
        sbT.append(this.g);
        sbT.append(", postContentType=");
        sbT.append(this.h);
        sbT.append(", remoteId=");
        sbT.append(this.i);
        sbT.append(", postType=");
        sbT.append(this.j);
        sbT.append(", mapType=");
        sbT.append(this.k);
        sbT.append(", location=");
        sbT.append(this.l);
        u.B(this.m, ", userRemoteId=", ", subContentRemoteId=", sbT);
        sbT.append(this.n);
        sbT.append(", subContentCount=");
        sbT.append(this.o);
        sbT.append(")");
        return sbT.toString();
    }

    public pz0(String str, long j, long j2, long j3, boolean z, of0 of0Var, long j4, qf0 qf0Var, ol0 ol0Var, af0 af0Var, long j5, Long l, Integer num, int i) {
        ol0 ol0Var2 = (i & 256) != 0 ? null : ol0Var;
        Long l2 = (i & 2048) != 0 ? null : l;
        Integer num2 = (i & 4096) == 0 ? num : null;
        str.getClass();
        of0Var.getClass();
        qf0Var.getClass();
        af0Var.getClass();
        this.c = str;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z;
        this.h = of0Var;
        this.i = j4;
        this.j = qf0Var;
        this.k = ol0Var2;
        this.l = af0Var;
        this.m = j5;
        this.n = l2;
        this.o = num2;
    }
}
