package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sji {
    public final boolean a;
    public final Long b;
    public final h0t c;
    public final j220 d;
    public final l220 e;
    public final boolean f;
    public final String g;
    public final String h;
    public final boolean i;

    public /* synthetic */ sji(boolean z, Long l, j220 j220Var, l220 l220Var, String str, String str2, int i) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : l, null, (i & 8) != 0 ? null : j220Var, (i & 16) != 0 ? null : l220Var, false, (i & 64) != 0 ? "" : str, (i & 128) != 0 ? "" : str2);
    }

    public final h0t a() {
        return this.c;
    }

    public final l220 b() {
        return this.e;
    }

    public final boolean c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sji)) {
            return false;
        }
        sji sjiVar = (sji) obj;
        return this.a == sjiVar.a && Intrinsics.f(this.b, sjiVar.b) && Intrinsics.f(this.c, sjiVar.c) && Intrinsics.f(this.d, sjiVar.d) && Intrinsics.f(this.e, sjiVar.e) && this.f == sjiVar.f && Intrinsics.f(this.g, sjiVar.g) && Intrinsics.f(this.h, sjiVar.h);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        h0t h0tVar = this.c;
        int iHashCode3 = (iHashCode2 + (h0tVar == null ? 0 : Long.hashCode(h0tVar.a))) * 31;
        j220 j220Var = this.d;
        int iHashCode4 = (iHashCode3 + (j220Var == null ? 0 : Long.hashCode(j220Var.a))) * 31;
        l220 l220Var = this.e;
        return this.h.hashCode() + fbu.a(jg3.b((iHashCode4 + (l220Var != null ? Long.hashCode(l220Var.a) : 0)) * 31, 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListLoadInfo(isSelfUser=");
        sb.append(this.a);
        sb.append(", userRemoteId=");
        sb.append(this.b);
        sb.append(", ownerRemoteId=");
        sb.append(this.c);
        sb.append(", localId=");
        sb.append(this.d);
        sb.append(", remoteId=");
        sb.append(this.e);
        sb.append(", isCollaborative=");
        sb.append(this.f);
        sb.append(", invite=");
        return rr4.r(sb, this.g, ", slug=", this.h, ")");
    }

    public sji(boolean z, Long l, h0t h0tVar, j220 j220Var, l220 l220Var, boolean z2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = z;
        this.b = l;
        this.c = h0tVar;
        this.d = j220Var;
        this.e = l220Var;
        this.f = z2;
        this.g = str;
        this.h = str2;
        boolean z3 = false;
        if (j220Var != null && j220Var.a > 0) {
            z3 = true;
        }
        this.i = z3;
    }
}
