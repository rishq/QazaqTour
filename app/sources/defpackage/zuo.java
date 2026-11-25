package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zuo implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ p8v c;
    public final /* synthetic */ svo d;

    public /* synthetic */ zuo(byte b, svo svoVar, p8v p8vVar) {
        this.b = b;
        this.c = p8vVar;
        this.d = svoVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        svo svoVar = this.d;
        p8v p8vVar = this.c;
        switch (b) {
            case 0:
                p8vVar.a(hvo.E(svoVar, ((pvo) svoVar).b));
                break;
            case 1:
                p8vVar.a(hvo.E(svoVar, ((kvo) svoVar).e));
                break;
            case 2:
                p8vVar.a(hvo.E(svoVar, ((lvo) svoVar).c));
                break;
            default:
                p8vVar.a(hvo.E(svoVar, ((rvo) svoVar).c));
                break;
        }
        return Unit.a;
    }
}
