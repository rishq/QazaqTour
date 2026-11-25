package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ert {
    public final lr10 a;
    public final boolean b;
    public final crt c;
    public final Integer d;
    public final Integer e;

    public ert(lr10 lr10Var, boolean z) {
        this.a = lr10Var;
        this.b = z;
        crt crtVarB0 = (lr10Var == null || (crtVarB0 = szi.b0(lr10Var)) == null) ? crt.Hidden : crtVarB0;
        this.c = crtVarB0;
        int[] iArr = drt.a;
        int i = iArr[crtVarB0.ordinal()];
        Integer numValueOf = null;
        this.d = i != 1 ? i != 2 ? null : Integer.valueOf(R.string.unfollow) : Integer.valueOf(R.string.follow_member);
        int i2 = iArr[crtVarB0.ordinal()];
        if (i2 == 1) {
            numValueOf = Integer.valueOf(R.drawable.ic_denali_connect);
        } else if (i2 == 2) {
            numValueOf = Integer.valueOf(R.drawable.ic_denali_check_outline);
        }
        this.e = numValueOf;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ert)) {
            return false;
        }
        ert ertVar = (ert) obj;
        return Intrinsics.f(this.a, ertVar.a) && this.b == ertVar.b;
    }

    public final int hashCode() {
        lr10 lr10Var = this.a;
        return Boolean.hashCode(this.b) + ((lr10Var == null ? 0 : lr10Var.hashCode()) * 31);
    }

    public final String toString() {
        return "ReviewUserFollowStatusViewState(connection=" + this.a + ", isUpdating=" + this.b + ")";
    }
}
