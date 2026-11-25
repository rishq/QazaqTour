package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rp9 {
    public final Function0 a;
    public final Function1 b;
    public final Function0 c;
    public final Function0 d;

    public rp9(Function0 function0, Function1 function1, Function0 function2, Function0 function3) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        this.a = function0;
        this.b = function1;
        this.c = function2;
        this.d = function3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp9)) {
            return false;
        }
        rp9 rp9Var = (rp9) obj;
        return Intrinsics.f(this.a, rp9Var.a) && Intrinsics.f(this.b, rp9Var.b) && Intrinsics.f(this.c, rp9Var.c) && Intrinsics.f(this.d, rp9Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DragCallbacks(onDragStart=" + this.a + ", onDrag=" + this.b + ", onDragEnd=" + this.c + ", onDragCancel=" + this.d + ")";
    }
}
