package defpackage;

import com.qazaqtour.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pgb implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ mgb c;
    public final /* synthetic */ zgb d;

    public /* synthetic */ pgb(mgb mgbVar, zgb zgbVar) {
        this.c = mgbVar;
        this.d = zgbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        zgb zgbVar = this.d;
        mgb mgbVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarW = phw.w(l7lVar, 3);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarW);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    ygb ygbVar = zgbVar.a;
                    wgb wgbVar = zgbVar.c;
                    if (ygbVar.d) {
                        wceVar.F0(1993208239);
                        float f = xbg.a;
                        gsv.k.u(((kxs) mgbVar).a, null, wgbVar.a, wgbVar.b, wceVar, 0, 2);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1993564584);
                        ofj ofjVar = ofj.q;
                        boolean z = ygbVar.b;
                        boolean z2 = ygbVar.a;
                        wrr wrrVar = ((kxs) mgbVar).a;
                        kxs kxsVar = (kxs) mgbVar;
                        ofjVar.F(z, z2, wrrVar, kxsVar.b, kxsVar.c, null, wgbVar.a, wgbVar.b, wceVar, 0, 32);
                        wceVar = wceVar;
                        wceVar.w(false);
                    }
                    wce wceVar2 = wceVar;
                    q2j.F(iz4.j(Tooltip.Explore.HeatMap.INSTANCE, Tooltip.Explore.NewMapLayers.INSTANCE), fk3.a.a(l7lVar, jy9.g), ygbVar.c, wceVar2, 6, 0);
                    wceVar2.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    evg.g.P(zgbVar.b.b, 0, wceVar3, null, ((kxs) mgbVar).d);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pgb(zgb zgbVar, mgb mgbVar) {
        this.d = zgbVar;
        this.c = mgbVar;
    }
}
