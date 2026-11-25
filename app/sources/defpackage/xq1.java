package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xq1 {
    public final List a;
    public final cr1 b;
    public final zq1 c;
    public final Function2 d;
    public final Function2 e;
    public final Function1 f;
    public final Function0 g;

    public xq1(List list, cr1 cr1Var, zq1 zq1Var, Function2 function2, Function2 function3, Function1 function1, Function0 function0) {
        list.getClass();
        cr1Var.getClass();
        zq1Var.getClass();
        this.a = list;
        this.b = cr1Var;
        this.c = zq1Var;
        this.d = function2;
        this.e = function3;
        this.f = function1;
        this.g = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xq1)) {
            return false;
        }
        xq1 xq1Var = (xq1) obj;
        return Intrinsics.f(this.a, xq1Var.a) && Intrinsics.f(this.b, xq1Var.b) && Intrinsics.f(this.c, xq1Var.c) && this.d.equals(xq1Var.d) && this.e.equals(xq1Var.e) && this.f.equals(xq1Var.f) && this.g.equals(xq1Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AppliedOverlays(stack=" + this.a + ", viewState=" + this.b + ", card=" + this.c + ", onMove=" + this.d + ", onOpacityChange=" + this.e + ", onRemove=" + this.f + ", onAddClick=" + this.g + ")";
    }
}
