package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class cdc implements ddc {
    public static final bdc Companion = new bdc();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new jyb(14))};
    public final nnx a;

    public /* synthetic */ cdc(int i, nnx nnxVar) {
        if (1 == (i & 1)) {
            this.a = nnxVar;
        } else {
            waj.j0(i, 1, adc.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cdc) && Intrinsics.f(this.a, ((cdc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "UpgradeCancelledSub(tier=" + this.a + ")";
    }

    public cdc(lnx lnxVar) {
        lnxVar.getClass();
        this.a = lnxVar;
    }
}
