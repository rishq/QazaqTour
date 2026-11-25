package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class g7b implements k7b {
    public static final f7b Companion = new f7b();
    public final rkx a;
    public final e20 b;
    public final j2t c;

    public /* synthetic */ g7b(int i, rkx rkxVar, e20 e20Var, j2t j2tVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, e7b.a.getDescriptor());
            throw null;
        }
        this.a = rkxVar;
        this.b = e20Var;
        this.c = j2tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g7b)) {
            return false;
        }
        g7b g7bVar = (g7b) obj;
        return Intrinsics.f(this.a, g7bVar.a) && Intrinsics.f(this.b, g7bVar.b) && Intrinsics.f(this.c, g7bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Resolved(currentSubscription=" + this.a + ", subscriptionDetails=" + this.b + ", renewalOffer=" + this.c + ")";
    }

    public g7b(rkx rkxVar, e20 e20Var, j2t j2tVar) {
        rkxVar.getClass();
        e20Var.getClass();
        j2tVar.getClass();
        this.a = rkxVar;
        this.b = e20Var;
        this.c = j2tVar;
    }
}
