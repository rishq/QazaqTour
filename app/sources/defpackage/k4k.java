package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k4k {
    public final Function0 a;
    public final Function1 b;
    public final Function1 c;

    public k4k(Function0 function0, Function1 function1, Function1 function2) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        this.a = function0;
        this.b = function1;
        this.c = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4k)) {
            return false;
        }
        k4k k4kVar = (k4k) obj;
        return Intrinsics.f(this.a, k4kVar.a) && Intrinsics.f(this.b, k4kVar.b) && Intrinsics.f(this.c, k4kVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "MapLayerOpacity(value=" + this.a + ", onChange=" + this.b + ", onChangeFinished=" + this.c + ")";
    }
}
