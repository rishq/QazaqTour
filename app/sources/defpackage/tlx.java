package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class tlx implements ulx {
    public static final slx Companion = new slx();
    public final j2t a;

    public /* synthetic */ tlx(int i, j2t j2tVar) {
        if (1 == (i & 1)) {
            this.a = j2tVar;
        } else {
            waj.j0(i, 1, rlx.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tlx) && Intrinsics.f(this.a, ((tlx) obj).a);
    }

    public final int hashCode() {
        j2t j2tVar = this.a;
        if (j2tVar == null) {
            return 0;
        }
        return j2tVar.hashCode();
    }

    public final String toString() {
        return "RetentionOffer(renewalOffer=" + this.a + ")";
    }

    public tlx(j2t j2tVar) {
        this.a = j2tVar;
    }
}
