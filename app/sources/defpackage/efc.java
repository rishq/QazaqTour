package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class efc implements ffc {
    public static final cfc Companion = new cfc();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new jyb(21)), null, null};
    public final nnx a;
    public final boolean b;
    public final j2t c;

    public /* synthetic */ efc(int i, nnx nnxVar, boolean z, j2t j2tVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, bfc.a.getDescriptor());
            throw null;
        }
        this.a = nnxVar;
        this.b = z;
        this.c = j2tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof efc)) {
            return false;
        }
        efc efcVar = (efc) obj;
        return Intrinsics.f(this.a, efcVar.a) && this.b == efcVar.b && Intrinsics.f(this.c, efcVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "WebCancellationRetentionDiscount(currentTier=" + this.a + ", isInTrial=" + this.b + ", renewalOffer=" + this.c + ")";
    }

    public efc(nnx nnxVar, boolean z, j2t j2tVar) {
        nnxVar.getClass();
        this.a = nnxVar;
        this.b = z;
        this.c = j2tVar;
    }
}
