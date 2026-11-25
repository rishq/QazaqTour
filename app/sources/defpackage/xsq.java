package defpackage;

import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xsq {
    public final uhl a;
    public final uhl b;

    public xsq() {
        vlf vlfVar = vlf.t;
        kqw kqwVarD = b.d(null, vlfVar);
        kqw kqwVarD2 = b.d(null, vlfVar);
        this.a = kqwVarD;
        this.b = kqwVarD2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xsq)) {
            return false;
        }
        xsq xsqVar = (xsq) obj;
        return this.a.equals(xsqVar.a) && this.b.equals(xsqVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PointerInputState(tap=" + this.a + ", drag=" + this.b + ")";
    }
}
