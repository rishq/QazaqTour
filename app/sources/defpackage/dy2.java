package defpackage;

import com.alltrails.alltrails.ui.homepage.HomepageState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dy2 {
    public static final dy2 f;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final HomepageState e;

    static {
        int i = HomepageState.b;
        f = new dy2(false, false, false, false, HomepageState.Default.c);
    }

    public dy2(boolean z, boolean z2, boolean z3, boolean z4, HomepageState homepageState) {
        homepageState.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = homepageState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy2)) {
            return false;
        }
        dy2 dy2Var = (dy2) obj;
        return this.a == dy2Var.a && this.b == dy2Var.b && this.c == dy2Var.c && this.d == dy2Var.d && Intrinsics.f(this.e, dy2Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.b(jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("BackState(hasSelectedTrails=", this.a, ", isParkSelected=", this.b, ", isPoiSelected=");
        cy3.r(", isInDownloadAreaMode=", ", homepageState=", sbE, this.c, this.d);
        sbE.append(this.e);
        sbE.append(")");
        return sbE.toString();
    }
}
