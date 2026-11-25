package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x04 extends unh implements Function0 {
    public final /* synthetic */ boolean h;
    public final /* synthetic */ e14 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x04(boolean z, e14 e14Var) {
        super(0);
        this.h = z;
        this.i = e14Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.h;
        e14 e14Var = this.i;
        if (z) {
            e14Var.cancel();
        }
        e14Var.l();
        e14Var.m();
        return Unit.a;
    }
}
