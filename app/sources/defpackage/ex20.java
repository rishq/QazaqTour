package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ex20 {
    public static final dx20 Companion = new dx20();
    public final fw20 a;
    public final fw20 b;

    public /* synthetic */ ex20(int i, fw20 fw20Var, fw20 fw20Var2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = fw20Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = fw20Var2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex20)) {
            return false;
        }
        ex20 ex20Var = (ex20) obj;
        return Intrinsics.f(this.a, ex20Var.a) && Intrinsics.f(this.b, ex20Var.b);
    }

    public final int hashCode() {
        fw20 fw20Var = this.a;
        int iHashCode = (fw20Var == null ? 0 : fw20Var.hashCode()) * 31;
        fw20 fw20Var2 = this.b;
        return iHashCode + (fw20Var2 != null ? fw20Var2.hashCode() : 0);
    }

    public final String toString() {
        return "WearSchemaTrackRecorderLocation(start=" + this.a + ", last=" + this.b + ")";
    }

    public ex20(fw20 fw20Var, fw20 fw20Var2) {
        this.a = fw20Var;
        this.b = fw20Var2;
    }
}
