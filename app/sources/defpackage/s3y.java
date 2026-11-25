package defpackage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ls3y;", "Lw7l;", "Lt3y;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class s3y extends w7l {
    public final Function1 c;

    public s3y(Function1 function1) {
        this.c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s3y) {
            return this.c == ((s3y) obj).c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        t3y t3yVar = new t3y(uq50.f);
        t3yVar.s = this.c;
        return t3yVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        Unit unit = Unit.a;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        t3y t3yVar = (t3y) n7lVar;
        Function1 function1 = t3yVar.s;
        Function1 function2 = this.c;
        if (function1 != function2) {
            t3yVar.s = function2;
            p530 p530Var = t3yVar.t;
            if (p530Var != null) {
                g430 g430Var = (g430) function2.invoke(p530Var);
                if (Intrinsics.f(g430Var, t3yVar.r)) {
                    return;
                }
                t3yVar.r = g430Var;
                t3yVar.d1();
            }
        }
    }
}
