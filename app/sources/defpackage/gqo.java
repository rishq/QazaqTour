package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class gqo {
    public static final eqo Companion = new eqo();
    public static final xvh[] c;
    public final List a;
    public final fqo b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new vpo((byte) 2)), myh.a(f2iVar, new vpo((byte) 3))};
    }

    public gqo(int i, List list, fqo fqoVar) {
        this.a = (i & 1) == 0 ? y9a.b : list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = fqoVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gqo)) {
            return false;
        }
        gqo gqoVar = (gqo) obj;
        return Intrinsics.f(this.a, gqoVar.a) && this.b == gqoVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        fqo fqoVar = this.b;
        return iHashCode + (fqoVar == null ? 0 : fqoVar.hashCode());
    }

    public final String toString() {
        return "OverlaysMetadataResponseItem(legends=" + this.a + ", type=" + this.b + ")";
    }
}
