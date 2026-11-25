package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sb30 extends mcj {
    public final boolean a;
    public final Integer b;
    public final Integer c;

    public sb30(boolean z, Integer num, Integer num2) {
        this.a = z;
        this.b = num;
        this.c = num2;
    }

    @Override // defpackage.mcj
    public final zb30 O() {
        boolean z = this.a;
        int iIntValue = 5;
        int i = 0;
        Integer num = this.b;
        if (num != null) {
            int iIntValue2 = num.intValue() - (z ? 10 : 5);
            if (iIntValue2 >= 0) {
                i = iIntValue2;
            }
        }
        Integer num2 = this.c;
        if (num2 != null) {
            iIntValue = (z ? 10 : 5) + num2.intValue();
        } else if (z) {
            iIntValue = 10;
        }
        return new zb30(i, iIntValue);
    }

    @Override // defpackage.mcj
    public final uoy Q() {
        return dpy.e(this.a ? R.string.distance_centimeters_label : R.string.inches_indicator, dpy.f(String.valueOf(O().b)));
    }

    @Override // defpackage.mcj
    public final uoy R() {
        int i = this.a ? R.string.distance_centimeters_label : R.string.inches_indicator;
        int i2 = O().a;
        if (i2 < 0) {
            i2 = 0;
        }
        return dpy.e(i, dpy.f(String.valueOf(i2)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sb30)) {
            return false;
        }
        sb30 sb30Var = (sb30) obj;
        return this.a == sb30Var.a && Intrinsics.f(this.b, sb30Var.b) && Intrinsics.f(this.c, sb30Var.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SnowDepth(isMetric=");
        sb.append(this.a);
        sb.append(", min=");
        sb.append(this.b);
        sb.append(", max=");
        return jwo.l(sb, this.c, ")");
    }
}
