package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mu7 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lf7 c;

    public /* synthetic */ mu7(lf7 lf7Var, byte b) {
        this.b = b;
        this.c = lf7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        lf7 lf7Var = this.c;
        switch (b) {
            case 0:
                lf7Var.A4();
                break;
            default:
                lf7Var.q4();
                break;
        }
        return Unit.a;
    }
}
