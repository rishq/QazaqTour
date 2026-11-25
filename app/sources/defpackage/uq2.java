package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uq2 {
    public final itx a;
    public final int b;
    public final Size c;
    public final cx9 d;
    public final List e;
    public final lq5 f;
    public final int g;
    public final Range h;
    public final boolean i;

    public uq2(itx itxVar, int i, Size size, cx9 cx9Var, List list, lq5 lq5Var, int i2, Range range, boolean z) {
        this.a = itxVar;
        this.b = i;
        if (size == null) {
            k530.j("Null size");
            throw null;
        }
        this.c = size;
        if (cx9Var == null) {
            k530.j("Null dynamicRange");
            throw null;
        }
        this.d = cx9Var;
        if (list == null) {
            k530.j("Null captureTypes");
            throw null;
        }
        this.e = list;
        this.f = lq5Var;
        this.g = i2;
        if (range == null) {
            k530.j("Null targetFrameRate");
            throw null;
        }
        this.h = range;
        this.i = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uq2)) {
            return false;
        }
        uq2 uq2Var = (uq2) obj;
        if (!this.a.equals(uq2Var.a) || this.b != uq2Var.b || !this.c.equals(uq2Var.c) || !this.d.equals(uq2Var.d) || !this.e.equals(uq2Var.e)) {
            return false;
        }
        lq5 lq5Var = uq2Var.f;
        lq5 lq5Var2 = this.f;
        if (lq5Var2 == null) {
            if (lq5Var != null) {
                return false;
            }
        } else if (!lq5Var2.equals(lq5Var)) {
            return false;
        }
        return this.g == uq2Var.g && this.h.equals(uq2Var.h) && this.i == uq2Var.i;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        lq5 lq5Var = this.f;
        return (this.i ? 1231 : 1237) ^ ((((((iHashCode ^ (lq5Var == null ? 0 : lq5Var.hashCode())) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AttachedSurfaceInfo{surfaceConfig=");
        sb.append(this.a);
        sb.append(", imageFormat=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", dynamicRange=");
        sb.append(this.d);
        sb.append(", captureTypes=");
        sb.append(this.e);
        sb.append(", implementationOptions=");
        sb.append(this.f);
        sb.append(", sessionType=");
        sb.append(this.g);
        sb.append(", targetFrameRate=");
        sb.append(this.h);
        sb.append(", strictFrameRateRequired=");
        return u.m("}", sb, this.i);
    }
}
