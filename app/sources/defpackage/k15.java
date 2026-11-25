package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k15 implements o7l {
    public final o7l b;
    public final o7l c;

    public k15(o7l o7lVar, o7l o7lVar2) {
        this.b = o7lVar;
        this.c = o7lVar2;
    }

    @Override // defpackage.o7l
    public final Object a(Object obj, Function2 function2) {
        return this.c.a(this.b.a(obj, function2), function2);
    }

    @Override // defpackage.o7l
    public final boolean b(Function1 function1) {
        return this.b.b(function1) && this.c.b(function1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k15)) {
            return false;
        }
        k15 k15Var = (k15) obj;
        return this.b.equals(k15Var.b) && Intrinsics.f(this.c, k15Var.c);
    }

    public final int hashCode() {
        return (this.c.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return u.o(new StringBuilder("["), (String) a("", va1.m), ']');
    }
}
