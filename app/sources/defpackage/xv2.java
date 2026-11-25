package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xv2 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final List e;

    public xv2(boolean z, boolean z2, boolean z3, boolean z4, vei veiVar) {
        veiVar.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = veiVar;
    }

    public final boolean a() {
        return this.d;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xv2)) {
            return false;
        }
        xv2 xv2Var = (xv2) obj;
        return this.a == xv2Var.a && this.b == xv2Var.b && this.c == xv2Var.c && this.d == xv2Var.d && Intrinsics.f(this.e, xv2Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.b(jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        vei veiVarB = a.b();
        if (this.a) {
            veiVarB.add("sessions");
        }
        if (this.b) {
            veiVarB.add("appLifecycles");
        }
        if (this.d) {
            veiVarB.add("deepLinks");
        }
        if (this.c) {
            veiVarB.add("screenViews");
        }
        List<jvg> list = this.e;
        boolean z = list instanceof Collection;
        if (!z || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((jvg) it.next()) instanceof hvg) {
                    veiVarB.add("elementInteractions");
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            for (jvg jvgVar : list) {
                if ((jvgVar instanceof ivg) || (jvgVar instanceof gvg)) {
                    veiVarB.add("frustrationInteractions");
                    break;
                }
            }
        }
        vei veiVarA = a.a(veiVarB);
        return veiVarA.isEmpty() ? "none" : CollectionsKt.b0(veiVarA, ",", null, null, null, 62);
    }
}
