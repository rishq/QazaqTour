package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bk6 implements ak6 {
    public final cpy a;
    public final jk6 b;
    public final ik6 c;
    public final ik6 d;
    public final x8g e;
    public final Function2 f;
    public final x8g g;
    public final Function2 h;
    public final Function0 i;

    public bk6(cpy cpyVar, jk6 jk6Var, ik6 ik6Var, ik6 ik6Var2, x8g x8gVar, gh5 gh5Var, x8g x8gVar2, Function2 function2, Function0 function0, int i) {
        jk6Var = (i & 2) != 0 ? jk6.Enabled : jk6Var;
        ik6Var = (i & 4) != 0 ? ik6.Tint : ik6Var;
        ik6Var2 = (i & 8) != 0 ? ik6.Tint : ik6Var2;
        x8gVar = (i & 16) != 0 ? null : x8gVar;
        gh5Var = (i & 32) != 0 ? null : gh5Var;
        x8gVar2 = (i & 64) != 0 ? null : x8gVar2;
        function2 = (i & 256) != 0 ? null : function2;
        cpyVar.getClass();
        jk6Var.getClass();
        ik6Var.getClass();
        ik6Var2.getClass();
        function0.getClass();
        this.a = cpyVar;
        this.b = jk6Var;
        this.c = ik6Var;
        this.d = ik6Var2;
        this.e = x8gVar;
        this.f = gh5Var;
        this.g = x8gVar2;
        this.h = function2;
        this.i = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk6)) {
            return false;
        }
        bk6 bk6Var = (bk6) obj;
        return Intrinsics.f(this.a, bk6Var.a) && this.b == bk6Var.b && this.c == bk6Var.c && this.d == bk6Var.d && Intrinsics.f(this.e, bk6Var.e) && Intrinsics.f(this.f, bk6Var.f) && Intrinsics.f(this.g, bk6Var.g) && Intrinsics.f(this.h, bk6Var.h) && Intrinsics.f(this.i, bk6Var.i);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        x8g x8gVar = this.e;
        int iHashCode2 = (iHashCode + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31;
        Function2 function2 = this.f;
        int iHashCode3 = (iHashCode2 + (function2 == null ? 0 : function2.hashCode())) * 31;
        x8g x8gVar2 = this.g;
        int iHashCode4 = (iHashCode3 + (x8gVar2 == null ? 0 : x8gVar2.hashCode())) * 961;
        Function2 function3 = this.h;
        return this.i.hashCode() + ((iHashCode4 + (function3 != null ? function3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "SelectableItem(text=" + this.a + ", state=" + this.b + ", leadingIconStyle=" + this.c + ", trailingIconStyle=" + this.d + ", leadingIcon=" + this.e + ", leadingSlot=" + this.f + ", trailingIcon=" + this.g + ", trailingText=null, trailingSlot=" + this.h + ", onClick=" + this.i + ")";
    }
}
