package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j51 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ fe9 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j51(fe9 fe9Var, byte b) {
        super(1);
        this.h = b;
        this.i = fe9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        fe9 fe9Var = this.i;
        switch (b) {
            case 0:
                fe9Var.show();
                return new ik(fe9Var, (byte) 2);
            default:
                if (fe9Var.g.a) {
                    fe9Var.f.invoke();
                }
                return Unit.a;
        }
    }
}
