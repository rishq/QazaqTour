package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dhx extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ehx i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dhx(ehx ehxVar, byte b) {
        super(2);
        this.h = b;
        this.i = ehxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        ehx ehxVar = this.i;
        switch (b) {
            case 0:
                ehxVar.a().c = (wl5) obj2;
                break;
            case 1:
                pvh pvhVarA = ehxVar.a();
                ((bvh) obj).g0(new mvh(pvhVarA, (Function2) obj2, pvhVarA.q));
                break;
            default:
                bvh bvhVar = (bvh) obj;
                jhx jhxVar = ehxVar.a;
                pvh pvhVar = bvhVar.I;
                if (pvhVar == null) {
                    pvhVar = new pvh(bvhVar, jhxVar);
                    bvhVar.I = pvhVar;
                }
                ehxVar.b = pvhVar;
                ehxVar.a().i();
                pvh pvhVarA2 = ehxVar.a();
                if (pvhVarA2.d != jhxVar) {
                    pvhVarA2.d = jhxVar;
                    pvhVarA2.j(false);
                    bvh.X(pvhVarA2.b, false, 7);
                }
                break;
        }
        return Unit.a;
    }
}
