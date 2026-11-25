package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rra {
    public final ceh a;
    public final Function1 b;
    public final Function1 c;
    public final gh5 d;

    public rra(ceh cehVar, Function1 function1, Function1 function2, gh5 gh5Var) {
        this.a = cehVar;
        this.b = function1;
        this.c = function2;
        this.d = gh5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rra) {
            rra rraVar = (rra) obj;
            return Intrinsics.f(this.a, rraVar.a) && this.b.equals(rraVar.b) && this.c.equals(rraVar.c) && this.d == rraVar.d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EntryClassProvider(clazz=" + this.a + ", clazzContentKey=" + this.b + ", metadata=" + this.c + ", content=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
