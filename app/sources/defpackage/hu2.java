package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hu2 {
    public final Object a;
    public final u0b b;
    public final int c;
    public final Size d;
    public final Rect e;
    public final int f;
    public final Matrix g;
    public final b24 h;

    public hu2(Object obj, u0b u0bVar, int i, Size size, Rect rect, int i2, Matrix matrix, b24 b24Var) {
        if (obj == null) {
            k530.j("Null data");
            throw null;
        }
        this.a = obj;
        this.b = u0bVar;
        this.c = i;
        this.d = size;
        this.e = rect;
        this.f = i2;
        this.g = matrix;
        if (b24Var != null) {
            this.h = b24Var;
        } else {
            k530.j("Null cameraCaptureResult");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hu2) {
            hu2 hu2Var = (hu2) obj;
            if (this.a.equals(hu2Var.a)) {
                u0b u0bVar = hu2Var.b;
                u0b u0bVar2 = this.b;
                if (u0bVar2 == null) {
                    if (u0bVar == null) {
                    }
                } else if (u0bVar2 != u0bVar) {
                    return false;
                }
                if (this.c == hu2Var.c && this.d.equals(hu2Var.d) && this.e.equals(hu2Var.e) && this.f == hu2Var.f && this.g.equals(hu2Var.g) && this.h.equals(hu2Var.h)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        u0b u0bVar = this.b;
        return this.h.hashCode() ^ ((((((((((((iHashCode ^ (u0bVar == null ? 0 : u0bVar.hashCode())) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ this.g.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Packet{data=" + this.a + ", exif=" + this.b + ", format=" + this.c + ", size=" + this.d + ", cropRect=" + this.e + ", rotationDegrees=" + this.f + ", sensorToBufferTransform=" + this.g + ", cameraCaptureResult=" + this.h + "}";
    }
}
