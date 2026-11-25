package defpackage;

import android.util.Range;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ev2 {
    public static final Range h = new Range(0, 0);
    public final Size a;
    public final Size b;
    public final cx9 c;
    public final int d;
    public final Range e;
    public final lq5 f;
    public final boolean g;

    public ev2(Size size, Size size2, cx9 cx9Var, int i, Range range, lq5 lq5Var, boolean z) {
        this.a = size;
        this.b = size2;
        this.c = cx9Var;
        this.d = i;
        this.e = range;
        this.f = lq5Var;
        this.g = z;
    }

    public static ov9 a(Size size) {
        ov9 ov9Var = new ov9();
        if (size == null) {
            k530.j("Null resolution");
            return null;
        }
        ov9Var.b = size;
        ov9Var.c = size;
        ov9Var.f = 0;
        Range range = h;
        if (range == null) {
            k530.j("Null expectedFrameRateRange");
            return null;
        }
        ov9Var.g = range;
        ov9Var.d = cx9.d;
        ov9Var.e = Boolean.FALSE;
        return ov9Var;
    }

    public final ov9 b() {
        ov9 ov9Var = new ov9();
        ov9Var.b = this.a;
        ov9Var.c = this.b;
        ov9Var.d = this.c;
        ov9Var.f = Integer.valueOf(this.d);
        ov9Var.g = this.e;
        ov9Var.h = this.f;
        ov9Var.e = Boolean.valueOf(this.g);
        return ov9Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ev2) {
            ev2 ev2Var = (ev2) obj;
            if (this.a.equals(ev2Var.a) && this.b.equals(ev2Var.b) && this.c.equals(ev2Var.c) && this.d == ev2Var.d && this.e.equals(ev2Var.e)) {
                lq5 lq5Var = ev2Var.f;
                lq5 lq5Var2 = this.f;
                if (lq5Var2 != null ? lq5Var2.equals(lq5Var) : lq5Var == null) {
                    if (this.g == ev2Var.g) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        lq5 lq5Var = this.f;
        return (this.g ? 1231 : 1237) ^ ((iHashCode ^ (lq5Var == null ? 0 : lq5Var.hashCode())) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamSpec{resolution=");
        sb.append(this.a);
        sb.append(", originalConfiguredResolution=");
        sb.append(this.b);
        sb.append(", dynamicRange=");
        sb.append(this.c);
        sb.append(", sessionType=");
        sb.append(this.d);
        sb.append(", expectedFrameRateRange=");
        sb.append(this.e);
        sb.append(", implementationOptions=");
        sb.append(this.f);
        sb.append(", zslDisabled=");
        return u.m("}", sb, this.g);
    }
}
