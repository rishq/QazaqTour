package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pm9 {
    public static final pm9 c;
    public final vn9 a;
    public final vn9 b;

    static {
        un9 un9Var = un9.a;
        c = new pm9(un9Var, un9Var);
    }

    public pm9(vn9 vn9Var, vn9 vn9Var2) {
        vn9Var.getClass();
        vn9Var2.getClass();
        this.a = vn9Var;
        this.b = vn9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pm9)) {
            return false;
        }
        pm9 pm9Var = (pm9) obj;
        return Intrinsics.f(this.a, pm9Var.a) && Intrinsics.f(this.b, pm9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DownloadIndicatorViewState(previousState=" + this.a + ", currentState=" + this.b + ")";
    }
}
