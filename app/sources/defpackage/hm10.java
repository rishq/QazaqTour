package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hm10 implements xm10 {
    public final String a;
    public final List b;

    public hm10(String str, List list) {
        str.getClass();
        this.a = str;
        this.b = list;
    }

    public static hm10 d(hm10 hm10Var, String str) {
        List list = hm10Var.b;
        str.getClass();
        return new hm10(str, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm10)) {
            return false;
        }
        hm10 hm10Var = (hm10) obj;
        return Intrinsics.f(this.a, hm10Var.a) && this.b.equals(hm10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.h("PlanList(selectedId=", this.a, ", planList=", this.b, ")");
    }
}
