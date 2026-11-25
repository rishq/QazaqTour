package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class jul extends oul {
    public static final iul Companion = new iul();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new prl(24))};
    public final ss10 b;

    public /* synthetic */ jul(int i, ss10 ss10Var) {
        if (1 == (i & 1)) {
            this.b = ss10Var;
        } else {
            waj.j0(i, 1, hul.a.getDescriptor());
            throw null;
        }
    }

    public final ss10 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jul) && Intrinsics.f(this.b, ((jul) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "UserContentList(navType=" + this.b + ")";
    }

    public jul(ss10 ss10Var) {
        this.b = ss10Var;
    }
}
