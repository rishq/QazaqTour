package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bc6 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ re6 c;

    public /* synthetic */ bc6(re6 re6Var, byte b) {
        this.b = b;
        this.c = re6Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        byte b = this.b;
        re6 re6Var = this.c;
        switch (b) {
            case 0:
                re6Var.P6();
                return Unit.a;
            case 1:
                e6x e6xVar = re6Var.T;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, lg6.a((lg6) value, null, null, true, false, false, false, null, null, false, 4091)));
                hpr hprVar = re6Var.Y;
                Unit unit = Unit.a;
                hprVar.g(unit);
                return unit;
            case 2:
                return (qhx) re6Var.A.get();
            default:
                return (s2i) re6Var.B.get();
        }
    }
}
