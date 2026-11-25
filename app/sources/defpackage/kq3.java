package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kq3 {
    public final bpy a;
    public final bpy b;
    public final Function0 c;

    public kq3(bpy bpyVar, bpy bpyVar2, Function0 function0) {
        function0.getClass();
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq3)) {
            return false;
        }
        kq3 kq3Var = (kq3) obj;
        return this.a.equals(kq3Var.a) && this.b.equals(kq3Var.b) && Intrinsics.f(this.c, kq3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        return "ButtonParams(text=" + this.a + ", onClickLabel=" + this.b + ", onClick=" + this.c + ")";
    }
}
