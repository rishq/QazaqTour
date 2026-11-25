package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dae implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nml c;

    public /* synthetic */ dae(nml nmlVar, byte b) {
        this.b = b;
        this.c = nmlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        nml nmlVar = this.c;
        switch (b) {
            case 0:
                nmlVar.a().b("CurrentPhotoIndex");
                return Unit.a;
            case 1:
                ivf ivfVar = nmlVar.i;
                if (!ivfVar.c) {
                    k530.f("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                    return null;
                }
                if (((p8i) ivfVar.k).d == k7i.DESTROYED) {
                    k530.f("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                    return null;
                }
                s0f s0fVarE = dbu.e((nml) ivfVar.d, (il20) ((v2y) ivfVar.n).getValue(), 4);
                return ((oml) euw.m((euw) s0fVarE.c, tos.a.b(oml.class))).c;
            default:
                nmlVar.a().b("CurrentPhotoIndex");
                return Unit.a;
        }
    }
}
