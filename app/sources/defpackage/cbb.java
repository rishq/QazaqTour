package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cbb implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uab c;

    public /* synthetic */ cbb(uab uabVar, byte b) {
        this.b = b;
        this.c = uabVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ((s6w) obj).getClass();
        switch (b) {
            case 0:
                this.c.A1();
                break;
            default:
                this.c.A1();
                break;
        }
        return Unit.a;
    }
}
