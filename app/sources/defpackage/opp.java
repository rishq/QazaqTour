package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class opp {
    public static final npp Companion = new npp();
    public final ch6 a;

    public /* synthetic */ opp(int i, ch6 ch6Var) {
        if (1 == (i & 1)) {
            this.a = ch6Var;
        } else {
            waj.j0(i, 1, mpp.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof opp) && Intrinsics.f(this.a, ((opp) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PartnerCollectionEnvelopeDto(content=" + this.a + ")";
    }
}
