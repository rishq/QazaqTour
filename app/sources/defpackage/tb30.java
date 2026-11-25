package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tb30 extends mcj {
    public final boolean a;
    public final Integer b;
    public final Integer c;

    public tb30(boolean z, Integer num, Integer num2) {
        this.a = z;
        this.b = num;
        this.c = num2;
    }

    @Override // defpackage.mcj
    public final zb30 O() {
        int iIntValue;
        boolean z = this.a;
        int iIntValue2 = 5;
        Integer num = this.b;
        if (num != null) {
            iIntValue = num.intValue() - (z ? 5 : 10);
        } else {
            iIntValue = 0;
        }
        Integer num2 = this.c;
        if (num2 != null) {
            iIntValue2 = (z ? 5 : 10) + num2.intValue();
        }
        return new zb30(iIntValue, iIntValue2);
    }

    @Override // defpackage.mcj
    public final uoy Q() {
        return dpy.e(R.string.temperature_degree_symbol, dpy.f(String.valueOf(O().b)));
    }

    @Override // defpackage.mcj
    public final uoy R() {
        return dpy.e(R.string.temperature_degree_symbol, dpy.f(String.valueOf(O().a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tb30)) {
            return false;
        }
        tb30 tb30Var = (tb30) obj;
        return this.a == tb30Var.a && Intrinsics.f(this.b, tb30Var.b) && Intrinsics.f(this.c, tb30Var.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Temperature(isMetric=");
        sb.append(this.a);
        sb.append(", min=");
        sb.append(this.b);
        sb.append(", max=");
        return jwo.l(sb, this.c, ")");
    }
}
