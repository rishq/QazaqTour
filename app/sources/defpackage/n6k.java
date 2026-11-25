package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n6k implements q6k {
    public final qlo a;
    public final qn10 b;
    public final List c;

    public n6k(qlo qloVar, qn10 qn10Var, List list) {
        qloVar.getClass();
        list.getClass();
        this.a = qloVar;
        this.b = qn10Var;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6k)) {
            return false;
        }
        n6k n6kVar = (n6k) obj;
        return this.a == n6kVar.a && this.b.equals(n6kVar.b) && Intrinsics.f(this.c, n6kVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleUpsellResult(overlay=");
        sb.append(this.a);
        sb.append(", upsellResult=");
        sb.append(this.b);
        sb.append(", currentOverlaysEnabled=");
        return u.l(")", sb, this.c);
    }
}
