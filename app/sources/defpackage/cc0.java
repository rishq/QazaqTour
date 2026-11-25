package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class cc0 implements fsp {
    public static final vb0 Companion = new vb0();
    public final List a;
    public final bc0 b;

    public cc0(int i, List list, bc0 bc0Var) {
        this.a = (i & 1) == 0 ? y9a.b : list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bc0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cc0)) {
            return false;
        }
        cc0 cc0Var = (cc0) obj;
        return Intrinsics.f(this.a, cc0Var.a) && Intrinsics.f(this.b, cc0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        bc0 bc0Var = this.b;
        return iHashCode + (bc0Var == null ? 0 : bc0Var.hashCode());
    }

    public final String toString() {
        return "AmplitudeUpsellPayload(components=" + this.a + ", footer=" + this.b + ")";
    }

    public cc0() {
        y9a y9aVar = y9a.b;
        y9aVar.getClass();
        this.a = y9aVar;
        this.b = null;
    }
}
