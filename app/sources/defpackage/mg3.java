package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mg3 {
    public l61 a = null;
    public d31 b = null;
    public m74 c = null;
    public v71 d = null;

    public static final /* synthetic */ k74 a(mg3 mg3Var) {
        return mg3Var.b;
    }

    public static final /* synthetic */ m74 b(mg3 mg3Var) {
        return mg3Var.c;
    }

    public static final /* synthetic */ l61 c(mg3 mg3Var) {
        return mg3Var.a;
    }

    public static final /* synthetic */ void d(mg3 mg3Var, d31 d31Var) {
        mg3Var.b = d31Var;
    }

    public static final /* synthetic */ void e(mg3 mg3Var, m74 m74Var) {
        mg3Var.c = m74Var;
    }

    public static final /* synthetic */ void f(mg3 mg3Var, l61 l61Var) {
        mg3Var.a = l61Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mg3)) {
            return false;
        }
        mg3 mg3Var = (mg3) obj;
        return Intrinsics.f(this.a, mg3Var.a) && Intrinsics.f(this.b, mg3Var.b) && Intrinsics.f(this.c, mg3Var.c) && Intrinsics.f(this.d, mg3Var.d);
    }

    public final v71 g() {
        v71 v71Var = this.d;
        if (v71Var != null) {
            return v71Var;
        }
        v71 v71VarA = z71.a();
        this.d = v71VarA;
        return v71VarA;
    }

    public final int hashCode() {
        l61 l61Var = this.a;
        int iHashCode = (l61Var == null ? 0 : l61Var.hashCode()) * 31;
        d31 d31Var = this.b;
        int iHashCode2 = (iHashCode + (d31Var == null ? 0 : d31Var.hashCode())) * 31;
        m74 m74Var = this.c;
        int iHashCode3 = (iHashCode2 + (m74Var == null ? 0 : m74Var.hashCode())) * 31;
        v71 v71Var = this.d;
        return iHashCode3 + (v71Var != null ? v71Var.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
