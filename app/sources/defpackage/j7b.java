package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class j7b implements k7b {
    public static final i7b Companion = new i7b();
    public final j2t a;

    public /* synthetic */ j7b(int i, j2t j2tVar) {
        if (1 == (i & 1)) {
            this.a = j2tVar;
        } else {
            waj.j0(i, 1, h7b.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j7b) && Intrinsics.f(this.a, ((j7b) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Unresolved(renewalOffer=" + this.a + ")";
    }

    public j7b(j2t j2tVar) {
        j2tVar.getClass();
        this.a = j2tVar;
    }
}
