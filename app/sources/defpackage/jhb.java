package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jhb implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ofy c;

    public /* synthetic */ jhb(ofy ofyVar, byte b) {
        this.b = b;
        this.c = ofyVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        ofy ofyVar = this.c;
        switch (b) {
            case 0:
                mj3 mj3Var = (mj3) obj;
                mj3Var.getClass();
                daz dazVar = eaz.V0;
                nfy[] nfyVarArr = {s2l.u};
                dazVar.getClass();
                caz cazVar = new caz("ExploreFragment", nfyVarArr);
                ofyVar.f(cazVar);
                try {
                    tfj.k(new laz(ofyVar, cazVar).d, "ExploreFragment", "Error getting features from geometryJson", mj3Var.a, null, null, 24);
                    ofyVar.c(cazVar);
                    return Unit.a;
                } catch (Exception e) {
                    ofyVar.e(cazVar);
                    throw e;
                }
            case 1:
                ((gj9) obj).getClass();
                ofyVar.f(tmf.ExploreHeatmapUserDwellDuration);
                return new ik(ofyVar, (byte) 11);
            default:
                fhm fhmVar = (fhm) obj;
                fhmVar.getClass();
                tfj.h(ofyVar.a(), "NavigatorMessageProducerConsumer", "Could not deliver message " + fhmVar, null, null, null, 28);
                return Unit.a;
        }
    }
}
