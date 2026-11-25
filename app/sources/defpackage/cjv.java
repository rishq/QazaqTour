package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cjv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nz5 c;
    public final /* synthetic */ vjv d;

    public /* synthetic */ cjv(nz5 nz5Var, vjv vjvVar, byte b) {
        this.b = b;
        this.c = nz5Var;
        this.d = vjvVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object value2;
        byte b = this.b;
        vjv vjvVar = this.d;
        nz5 nz5Var = this.c;
        switch (b) {
            case 0:
                e6x e6xVar = nz5Var.t;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, oz5.a((oz5) value, null, null, r3r.DEFAULT, null, 11)));
                vjvVar.C6();
                break;
            default:
                e6x e6xVar2 = nz5Var.t;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, oz5.a((oz5) value2, null, null, r3r.DEFAULT, null, 11)));
                vjvVar.C6();
                break;
        }
        return Unit.a;
    }
}
