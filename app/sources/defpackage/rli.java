package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rli implements qli {
    public final apy a;
    public final zoy b;
    public final apy c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final boolean h;
    public final v30 i;

    public rli(apy apyVar, zoy zoyVar, apy apyVar2, boolean z, long j, long j2, long j3, boolean z2, v30 v30Var) {
        this.a = apyVar;
        this.b = zoyVar;
        this.c = apyVar2;
        this.d = z;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = z2;
        this.i = v30Var;
    }

    @Override // defpackage.qli
    public final cpy a() {
        return this.b;
    }

    @Override // defpackage.sli
    public final String b() {
        return d6e.i(this.f, "list-");
    }

    @Override // defpackage.qli
    public final cpy c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rli)) {
            return false;
        }
        rli rliVar = (rli) obj;
        return this.a.equals(rliVar.a) && this.b.equals(rliVar.b) && this.c.equals(rliVar.c) && this.d == rliVar.d && l220.b(this.e, rliVar.e) && j220.b(this.f, rliVar.f) && h0t.a(this.g, rliVar.g) && this.h == rliVar.h && Intrinsics.f(this.i, rliVar.i);
    }

    @Override // defpackage.qli
    public final cpy getTitle() {
        return this.a;
    }

    public final int hashCode() {
        int iB = jg3.b(u.b(u.b(u.b(jg3.b(cy3.b((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31, 31, this.c.a), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        v30 v30Var = this.i;
        return iB + (v30Var == null ? 0 : Long.hashCode(v30Var.a));
    }

    public final String toString() {
        String strD = l220.d(this.e);
        String strC = j220.c(this.f);
        String strValueOf = String.valueOf(this.g);
        StringBuilder sb = new StringBuilder("UserListTile(title=");
        sb.append(this.a);
        sb.append(", subtitle=");
        sb.append(this.b);
        sb.append(", imageContentDescription=");
        sb.append(this.c);
        sb.append(", showCollabIcon=");
        sb.append(this.d);
        sb.append(", remoteId=");
        rr4.B(sb, strD, ", localId=", strC, ", userRemoteId=");
        hza.j(strValueOf, ", isOwnedByCurrentUser=", ", firstTrailRemoteId=", sb, this.h);
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
