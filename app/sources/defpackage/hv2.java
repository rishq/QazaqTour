package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hv2 {
    public final Size a;
    public final Rect b;
    public final k34 c;
    public final int d;
    public final boolean e;

    public hv2(Size size, Rect rect, k34 k34Var, int i, boolean z) {
        if (size == null) {
            k530.j("Null inputSize");
            throw null;
        }
        this.a = size;
        this.b = rect;
        this.c = k34Var;
        this.d = i;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hv2)) {
            return false;
        }
        hv2 hv2Var = (hv2) obj;
        if (!this.a.equals(hv2Var.a) || !this.b.equals(hv2Var.b)) {
            return false;
        }
        k34 k34Var = hv2Var.c;
        k34 k34Var2 = this.c;
        if (k34Var2 == null) {
            if (k34Var != null) {
                return false;
            }
        } else if (!k34Var2.equals(k34Var)) {
            return false;
        }
        return this.d == hv2Var.d && this.e == hv2Var.e;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        k34 k34Var = this.c;
        return (this.e ? 1231 : 1237) ^ ((((iHashCode ^ (k34Var == null ? 0 : k34Var.hashCode())) * 1000003) ^ this.d) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraInputInfo{inputSize=");
        sb.append(this.a);
        sb.append(", inputCropRect=");
        sb.append(this.b);
        sb.append(", cameraInternal=");
        sb.append(this.c);
        sb.append(", rotationDegrees=");
        sb.append(this.d);
        sb.append(", mirroring=");
        return u.m("}", sb, this.e);
    }
}
