package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v76 implements muh {
    public final g76 b;
    public final Function1 c;
    public final Object d;

    public v76(g76 g76Var, Function1 function1) {
        this.b = g76Var;
        this.c = function1;
        this.d = g76Var.b;
    }

    @Override // defpackage.muh
    public final Object d0() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v76)) {
            return false;
        }
        v76 v76Var = (v76) obj;
        return Intrinsics.f(this.b.b, v76Var.b.b) && this.c == v76Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.b.hashCode() * 31);
    }
}
