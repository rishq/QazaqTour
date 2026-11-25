package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cr1 {
    public final List a;
    public final qlo b;
    public final boolean c;

    public cr1(List list, qlo qloVar, boolean z) {
        list.getClass();
        this.a = list;
        this.b = qloVar;
        this.c = z;
    }

    public static cr1 a(cr1 cr1Var, List list, qlo qloVar, boolean z, int i) {
        if ((i & 1) != 0) {
            list = cr1Var.a;
        }
        if ((i & 2) != 0) {
            qloVar = cr1Var.b;
        }
        if ((i & 4) != 0) {
            z = cr1Var.c;
        }
        cr1Var.getClass();
        list.getClass();
        return new cr1(list, qloVar, z);
    }

    public final boolean b() {
        return this.a.size() <= 1 && !c();
    }

    public final boolean c() {
        return (this.a.isEmpty() || this.b == null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr1)) {
            return false;
        }
        cr1 cr1Var = (cr1) obj;
        return Intrinsics.f(this.a, cr1Var.a) && this.b == cr1Var.b && this.c == cr1Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        qlo qloVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (qloVar == null ? 0 : qloVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppliedOverlaysViewState(stack=");
        sb.append(this.a);
        sb.append(", focused=");
        sb.append(this.b);
        sb.append(", isExpanded=");
        return u.m(")", sb, this.c);
    }
}
