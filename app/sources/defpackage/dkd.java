package defpackage;

import com.alltrails.alltrails.ui.trail.flyovers.ui.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dkd implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b c;

    public /* synthetic */ dkd(b bVar, byte b) {
        this.b = b;
        this.c = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Double distanceTotal;
        byte b = this.b;
        gld gldVar = gld.a;
        b bVar = this.c;
        switch (b) {
            case 0:
                mr4 mr4VarG = a930.G(bVar);
                ijc ijcVar = bVar.k;
                ijcVar.getClass();
                ijc.f(ijcVar, mr4VarG, gldVar);
                bVar.K6(mr4VarG, false);
                break;
            case 1:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                cck mapSummaryStats = b40Var.getMapSummaryStats();
                n3l n3lVar = new n3l((mapSummaryStats == null || (distanceTotal = mapSummaryStats.getDistanceTotal()) == null) ? 0.0d : distanceTotal.doubleValue());
                b bVar2 = this.c;
                ln1.f0(a930.G(bVar2), null, null, new z1c((Object) bVar2, (Object) b40Var, (Object) n3lVar, (Continuation) null, (byte) 9), 3);
                break;
            default:
                mr4 mr4VarG2 = a930.G(bVar);
                ijc ijcVar2 = bVar.k;
                ijcVar2.getClass();
                ijc.f(ijcVar2, mr4VarG2, gldVar);
                bVar.K6(mr4VarG2, false);
                break;
        }
        return Unit.a;
    }
}
