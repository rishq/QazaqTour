package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lu00 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ iu00 c;

    public /* synthetic */ lu00(iu00 iu00Var, byte b) {
        this.b = b;
        this.c = iu00Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        iu00 iu00Var = this.c;
        switch (b) {
            case 0:
                iu00Var.P1(dw00.Destination);
                break;
            case 1:
                iu00Var.P1(dw00.TimeOfYear);
                break;
            default:
                iu00Var.P1(dw00.Details);
                break;
        }
        return Unit.a;
    }
}
