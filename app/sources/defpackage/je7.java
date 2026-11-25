package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class je7 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ i77 c;

    public /* synthetic */ je7(i77 i77Var, byte b) {
        this.b = b;
        this.c = i77Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        i77 i77Var = this.c;
        switch (b) {
            case 0:
                i77Var.b.b(new w((byte) 6));
                break;
            default:
                i77Var.b.b(new w((byte) 8));
                break;
        }
        return Unit.a;
    }
}
