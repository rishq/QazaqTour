package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vk implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ apy c;

    public /* synthetic */ vk(apy apyVar) {
        this.c = apyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    o7l o7lVarE = phw.e(l7l.b, 1.0f);
                    tiy tiyVar = tiy.Size200;
                    mx8 mx8Var = zfx.a;
                    vlfVar.C(this.c, tiyVar, o7lVarE, null, null, l29.d, 0, 0, null, wceVar, 432, 0, 984);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ghj.w(this.c, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ vk(apy apyVar, int i) {
        this.c = apyVar;
    }
}
