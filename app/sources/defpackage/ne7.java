package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ne7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ gh5 d;

    public /* synthetic */ ne7(boolean z, gh5 gh5Var, int i) {
        this.b = (byte) 0;
        this.c = z;
        this.d = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        gh5 gh5Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                uf30.c(z, gh5Var, (rk5) obj, p45.i0(49));
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bor borVar = b39.a;
                    sw8 sw8Var = (sw8) wceVar.n(borVar);
                    hp8 hp8Var = sw8Var.a;
                    bor borVar2 = b39.c;
                    i39 i39Var = (i39) wceVar.n(borVar2);
                    bx9 bx9Var = x7w.b;
                    w7w w7wVar = (w7w) wceVar.n(bx9Var);
                    boolean zH = wceVar.h(hp8Var);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        t05 t05Var = new t05(((vz4) hp8Var.get("colorGreen900")).a, ((vz4) hp8Var.get("colorTextDark")).a, ((vz4) hp8Var.get("colorGreen300")).a, ((vz4) hp8Var.get("colorGreen700")).a, ((vz4) hp8Var.get("colorBackgroundPrimary")).a, ((vz4) hp8Var.get("colorBackgroundSecondary")).a, ((vz4) hp8Var.get("colorTextError")).a, ((vz4) hp8Var.get("colorNeutral400")).a, ((vz4) hp8Var.get("colorNeutral600")).a, ((vz4) hp8Var.get("colorInteractivePrimary")).a, ((vz4) hp8Var.get("colorNeutral600")).a, ((vz4) hp8Var.get("colorBackgroundErrorWeak")).a, !z);
                        wceVar.R0(t05Var);
                        objO0 = t05Var;
                    }
                    t05 t05Var2 = (t05) objO0;
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = h39.d;
                        wceVar.R0(objO1);
                    }
                    gqd gqdVar = (gqd) objO1;
                    boolean zH2 = wceVar.h(i39Var);
                    Object objO2 = wceVar.o0();
                    if (zH2 || objO2 == pk5Var) {
                        ioy ioyVar = i39Var.g;
                        ioy ioyVar2 = i39Var.f;
                        ioy ioyVar3 = i39Var.e;
                        ioy ioyVar4 = i39Var.d;
                        ioy ioyVar5 = i39Var.c;
                        ioy ioyVar6 = i39Var.b;
                        ioy ioyVar7 = i39Var.s;
                        ioy ioyVar8 = i39Var.r;
                        q510 q510Var = new q510(gqdVar, ioyVar, ioyVar2, ioyVar3, ioyVar4, ioyVar5, ioyVar6, ioyVar7, ioyVar8, i39Var.n, i39Var.m, ioyVar7, i39Var.j, ioyVar8);
                        wceVar.R0(q510Var);
                        objO2 = q510Var;
                    }
                    isg.c(new cor[]{borVar.a(sw8Var), borVar2.a(i39Var), bx9Var.a(w7wVar)}, szr.K(-532174570, wceVar, new x87(t05Var2, (q510) objO2, gh5Var, (byte) 8)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    waj.b(z, wceVar2, 0);
                    gh5Var.invoke(wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ne7(boolean z, gh5 gh5Var, byte b) {
        this.b = b;
        this.c = z;
        this.d = gh5Var;
    }
}
