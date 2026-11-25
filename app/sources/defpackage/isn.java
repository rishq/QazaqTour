package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class isn implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ htn c;

    public /* synthetic */ isn(htn htnVar, byte b) {
        this.b = b;
        this.c = htnVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object objA;
        byte b = this.b;
        byte b2 = 0;
        Continuation continuation = null;
        htn htnVar = this.c;
        switch (b) {
            case 0:
                e6x e6xVar = htnVar.w;
                do {
                    value = e6xVar.getValue();
                    objA = (ztn) value;
                    if (objA instanceof ytn) {
                        objA = ytn.a((ytn) objA, null, null, false, false, false, 511);
                    }
                } while (!e6xVar.k(value, objA));
                break;
            case 1:
                ln1.f0(a930.G(htnVar), null, null, new zsn(htnVar, continuation, b2), 3);
                break;
            default:
                htnVar.getClass();
                ln1.f0(a930.G(htnVar), null, null, new ysn(htnVar, continuation, b2), 3);
                break;
        }
        return Unit.a;
    }
}
