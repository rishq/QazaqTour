package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class cf4 {
    public static final bf4 Companion = new bf4();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new te4(2))};
    public final ff4 a;
    public final List b;

    public cf4(int i, ff4 ff4Var, List list) {
        this.a = (i & 1) == 0 ? null : ff4Var;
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
        if (!(obj instanceof cf4)) {
            return false;
        }
        cf4 cf4Var = (cf4) obj;
        return Intrinsics.f(this.a, cf4Var.a) && Intrinsics.f(this.b, cf4Var.b);
    }

    public final int hashCode() {
        ff4 ff4Var = this.a;
        return this.b.hashCode() + ((ff4Var == null ? 0 : ff4Var.hashCode()) * 31);
    }

    public final String toString() {
        return "ChallengePageEnvelopeDto(meta=" + this.a + ", sections=" + this.b + ")";
    }
}
