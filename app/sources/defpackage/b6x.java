package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b6x extends bl20 implements a6x {
    public final e6x c;
    public final g1s d;

    public b6x(p73 p73Var) {
        p73Var.getClass();
        e6x e6xVarO = al6.O(p73Var);
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        e6x e6xVar;
        Object value;
        function1.getClass();
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, (p73) function1.invoke(U4())));
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (p73) this.c.getValue();
    }
}
