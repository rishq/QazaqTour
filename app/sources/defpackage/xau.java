package defpackage;

import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xau implements y3e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ abu c;
    public final /* synthetic */ lf7 d;

    public /* synthetic */ xau(lf7 lf7Var, abu abuVar) {
        this.d = lf7Var;
        this.c = abuVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        p6w p6wVar;
        p6w p6wVar2;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        lf7 lf7Var = this.d;
        abu abuVar = this.c;
        p6w p6wVar3 = n6w.b;
        switch (b) {
            case 0:
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(ik3Var) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    wceVar.A0(1302341303, new fp9(ik3Var.b()));
                    egc egcVar = egc.w;
                    f7w f7wVar = f7w.MidExpanded;
                    Map mapE = sjk.e(new Pair(f7wVar, p6wVar3), new Pair(f7w.Expanded, k6w.b));
                    gh5 gh5VarK = szr.K(1472615008, wceVar, new xau(abuVar, lf7Var));
                    boolean zH = wceVar.h(lf7Var);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new aj7(lf7Var, (byte) 6);
                        wceVar.R0(objO0);
                    }
                    egcVar.j(null, gh5VarK, mapE, false, f7wVar, null, null, (Function1) objO0, null, null, null, null, null, wceVar, 25520, 0, 8041);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(s6wVar) : ((wce) rk5Var2).j(s6wVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    cbu cbuVar = ((zau) abuVar).a;
                    h7w h7wVar = (h7w) s6wVar.f.get(s6wVar.g().a);
                    if (h7wVar == null || (p6wVar = h7wVar.c) == null) {
                        p6wVar = p6wVar3;
                    }
                    float fA = p6wVar.a(s6wVar.e(), wceVar2);
                    h7w h7wVar2 = (h7w) s6wVar.f.get(s6wVar.g().b);
                    if (h7wVar2 != null && (p6wVar2 = h7wVar2.c) != null) {
                        p6wVar3 = p6wVar2;
                    }
                    float fMin = Math.min(fA, p6wVar3.a(s6wVar.e(), wceVar2));
                    float fC = s6wVar.c();
                    Float fValueOf = Float.valueOf(fC);
                    if (Float.isNaN(fC)) {
                        fValueOf = null;
                    }
                    float fFloatValue = (fValueOf != null ? fValueOf.floatValue() : 0.0f) - fMin;
                    float fQ0 = ((j39) wceVar2.n(lm5.h)).q0(fFloatValue >= 0.0f ? fFloatValue : 0.0f);
                    WeakHashMap weakHashMap = p530.x;
                    shj.t(cbuVar, lf7Var, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar2).e, wceVar2).a() + fQ0, 7), wceVar2, 0);
                    boolean zH2 = wceVar2.h(lf7Var);
                    Object objO1 = wceVar2.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new mu7(lf7Var, (byte) 1);
                        wceVar2.R0(objO1);
                    }
                    yg8.b(0, 1, wceVar2, (Function0) objO1, false);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xau(abu abuVar, lf7 lf7Var) {
        this.c = abuVar;
        this.d = lf7Var;
    }
}
