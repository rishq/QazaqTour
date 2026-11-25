package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ch6 {
    public static final bh6 Companion = new bh6();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new nj5(8))};
    public final ih6 a;
    public final List b;

    public ch6(int i, ih6 ih6Var, List list) {
        this.a = (i & 1) == 0 ? null : ih6Var;
        if ((i & 2) == 0) {
            this.b = y9a.b;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch6)) {
            return false;
        }
        ch6 ch6Var = (ch6) obj;
        return Intrinsics.f(this.a, ch6Var.a) && Intrinsics.f(this.b, ch6Var.b);
    }

    public final int hashCode() {
        ih6 ih6Var = this.a;
        return this.b.hashCode() + ((ih6Var == null ? 0 : ih6Var.hashCode()) * 31);
    }

    public final String toString() {
        return "ContentPageEnvelopeDto(meta=" + this.a + ", sections=" + this.b + ")";
    }
}
