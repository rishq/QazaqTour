package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xu5 {
    public static final xu5 l;
    public final x0 a;
    public final boolean b;
    public final boolean c;
    public final x73 d;
    public final int e;
    public final x73 f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final String k;

    static {
        w73 w73Var = ss4.e;
        l = new xu5(g06.d, false, true, w73Var, R.raw.loading_dots, w73Var);
    }

    public xu5(x0 x0Var, boolean z, boolean z2, x73 x73Var, int i, x73 x73Var2) {
        this.a = x0Var;
        this.b = z;
        this.c = z2;
        this.d = x73Var;
        this.e = i;
        this.f = x73Var2;
        boolean z3 = x0Var instanceof i06;
        this.g = z3 ? 0 : 4;
        boolean z4 = x0Var instanceof j06;
        this.h = z4 ? 0 : 4;
        boolean z5 = x0Var instanceof h06;
        this.i = z5 ? 0 : 4;
        this.j = z ? 0 : 4;
        String str = "";
        if (!z && !x0Var.equals(g06.d)) {
            if (z5) {
                str = ((h06) x0Var).d;
            } else if (z3) {
                str = ((i06) x0Var).d;
            } else {
                if (!z4) {
                    k530.a();
                    throw null;
                }
                str = ((j06) x0Var).d;
            }
        }
        this.k = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xu5)) {
            return false;
        }
        xu5 xu5Var = (xu5) obj;
        return Intrinsics.f(this.a, xu5Var.a) && this.b == xu5Var.b && this.c == xu5Var.c && Intrinsics.f(this.d, xu5Var.d) && this.e == xu5Var.e && Intrinsics.f(this.f, xu5Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + d6e.a(this.e, (this.d.hashCode() + jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31);
    }

    public final String toString() {
        return "ConnectButtonViewState(buttonStatus=" + this.a + ", loading=" + this.b + ", isClickable=" + this.c + ", clickHandler=" + this.d + ", animationResourceId=" + this.e + ", dismissClickHandler=" + this.f + ")";
    }

    public xu5(x0 x0Var, boolean z, boolean z2, x73 x73Var, int i) {
        this(x0Var, z, z2, x73Var, i, ss4.e);
    }
}
