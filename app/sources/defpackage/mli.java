package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mli implements qli {
    public final bpy a;
    public final zoy b;
    public final bpy c;
    public final long d;
    public final v30 e;

    public mli(bpy bpyVar, zoy zoyVar, bpy bpyVar2, long j, v30 v30Var) {
        this.a = bpyVar;
        this.b = zoyVar;
        this.c = bpyVar2;
        this.d = j;
        this.e = v30Var;
    }

    @Override // defpackage.qli
    public final cpy a() {
        return this.b;
    }

    @Override // defpackage.sli
    public final String b() {
        return "favorites";
    }

    @Override // defpackage.qli
    public final cpy c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mli)) {
            return false;
        }
        mli mliVar = (mli) obj;
        return this.a.equals(mliVar.a) && this.b.equals(mliVar.b) && this.c.equals(mliVar.c) && l220.b(1000L, 1000L) && h0t.a(this.d, mliVar.d) && Intrinsics.f(this.e, mliVar.e);
    }

    @Override // defpackage.qli
    public final cpy getTitle() {
        return this.a;
    }

    public final int hashCode() {
        int iB = u.b(u.b(d6e.a(this.c.a, (this.b.hashCode() + (Integer.hashCode(this.a.a) * 31)) * 31, 31), 31, 1000L), 31, this.d);
        v30 v30Var = this.e;
        return iB + (v30Var == null ? 0 : Long.hashCode(v30Var.a));
    }

    public final String toString() {
        return "FavoritesListTile(title=" + this.a + ", subtitle=" + this.b + ", imageContentDescription=" + this.c + ", remoteId=" + l220.d(1000L) + ", userRemoteId=" + String.valueOf(this.d) + ", firstTrailCanonicalId=" + this.e + ")";
    }
}
