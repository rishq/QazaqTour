package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pml implements Function2 {
    public final /* synthetic */ eju b;
    public final /* synthetic */ gh5 c;

    public pml(eju ejuVar, gh5 gh5Var) {
        this.b = ejuVar;
        this.c = gh5Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            wce wceVar = (wce) rk5Var;
            if (wceVar.W()) {
                wceVar.w0();
            } else {
                a930.h(this.b, this.c, rk5Var, 0);
            }
        } else {
            a930.h(this.b, this.c, rk5Var, 0);
        }
        return Unit.a;
    }
}
