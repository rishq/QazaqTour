package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bx1 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ky1 c;

    public /* synthetic */ bx1(ky1 ky1Var, byte b) {
        this.b = b;
        this.c = ky1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ky1 ky1Var = this.c;
        switch (b) {
            case 0:
                return new ax1(ky1Var.s, ky1Var.t, ky1Var.v);
            default:
                ky1Var.D6(ft1.a);
                return Unit.a;
        }
    }
}
