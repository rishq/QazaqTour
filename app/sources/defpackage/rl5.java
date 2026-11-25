package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rl5 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ eaz c;
    public final /* synthetic */ ruw d;
    public final /* synthetic */ hvw e;

    public /* synthetic */ rl5(eaz eazVar, ruw ruwVar, hvw hvwVar, byte b) {
        this.b = b;
        this.c = eazVar;
        this.d = ruwVar;
        this.e = hvwVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        hvw hvwVar = this.e;
        ruw ruwVar = this.d;
        eaz eazVar = this.c;
        ofy ofyVar = (ofy) obj;
        switch (b) {
            case 0:
                ofyVar.getClass();
                ofyVar.o().n(eazVar, ruwVar, hvwVar);
                break;
            default:
                ofyVar.getClass();
                ofyVar.o().y(eazVar, ruwVar, hvwVar);
                break;
        }
        return Unit.a;
    }
}
