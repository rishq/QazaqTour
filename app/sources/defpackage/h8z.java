package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h8z extends i8z {
    public final g800 a;
    public final q8z b;
    public final boolean c;
    public final ga00 d;

    public h8z(g800 g800Var, q8z q8zVar, boolean z, ga00 ga00Var) {
        q8zVar.getClass();
        ga00Var.getClass();
        this.a = g800Var;
        this.b = q8zVar;
        this.c = z;
        this.d = ga00Var;
    }

    @Override // defpackage.j8z
    public final boolean a() {
        return this.c;
    }

    @Override // defpackage.i8z
    public final g800 b() {
        return this.a;
    }

    @Override // defpackage.i8z
    public final q8z c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h8z)) {
            return false;
        }
        h8z h8zVar = (h8z) obj;
        return this.a.equals(h8zVar.a) && Intrinsics.f(this.b, h8zVar.b) && this.c == h8zVar.c && Intrinsics.f(this.d, h8zVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "TrailName(elevationGraph=" + this.a + ", playback=" + this.b + ", visible=" + this.c + ", trailInfo=" + this.d + ")";
    }
}
