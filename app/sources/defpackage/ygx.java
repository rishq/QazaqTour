package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ygx implements y3e {
    public final /* synthetic */ a4e b;
    public final /* synthetic */ a4e c;
    public final /* synthetic */ a4e d;

    public ygx(a4e a4eVar, a4e a4eVar2, a4e a4eVar3) {
        this.b = a4eVar;
        this.c = a4eVar2;
        this.d = a4eVar3;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        l72 l72Var;
        boolean z;
        wce wceVar;
        a4e a4eVar;
        wce wceVar2;
        a4e a4eVar2;
        wce wceVar3;
        a4e a4eVar3;
        f2s f2sVar = (f2s) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= ((wce) rk5Var).h(f2sVar) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18) {
            wce wceVar4 = (wce) rk5Var;
            if (wceVar4.W()) {
                wceVar4.w0();
            } else {
                l72Var = (l72) ((nqw) f2sVar.b.r).getValue();
                z = true;
                if (l72Var instanceof j72) {
                    wceVar3 = (wce) rk5Var;
                    wceVar3.G0(1739512213);
                    a4eVar3 = this.b;
                    if (a4eVar3 != null) {
                        a4eVar3.invoke(f2sVar, l72Var, wceVar3, Integer.valueOf((iIntValue & 14) | 64));
                        Unit unit = Unit.a;
                        z = false;
                    }
                    wceVar3.w(false);
                } else if (l72Var instanceof k72) {
                    wceVar2 = (wce) rk5Var;
                    wceVar2.G0(1739605461);
                    a4eVar2 = this.c;
                    if (a4eVar2 != null) {
                        a4eVar2.invoke(f2sVar, l72Var, wceVar2, Integer.valueOf((iIntValue & 14) | 64));
                        Unit unit2 = Unit.a;
                        z = false;
                    }
                    wceVar2.w(false);
                } else if (l72Var instanceof i72) {
                    wceVar = (wce) rk5Var;
                    wceVar.G0(1739696601);
                    a4eVar = this.d;
                    if (a4eVar != null) {
                        a4eVar.invoke(f2sVar, l72Var, wceVar, Integer.valueOf((iIntValue & 14) | 64));
                        Unit unit3 = Unit.a;
                        z = false;
                    }
                    wceVar.w(false);
                } else {
                    if (l72Var instanceof h72) {
                        wce wceVar5 = (wce) rk5Var;
                        wceVar5.G0(-82435959);
                        wceVar5.w(false);
                        k530.a();
                        return null;
                    }
                    wce wceVar6 = (wce) rk5Var;
                    wceVar6.G0(1739782316);
                    wceVar6.w(false);
                }
                if (z) {
                    aij.m(f2sVar, null, null, null, null, null, 0.0f, false, rk5Var, iIntValue & 14, 255);
                }
            }
        } else {
            l72Var = (l72) ((nqw) f2sVar.b.r).getValue();
            z = true;
            if (l72Var instanceof j72) {
                wceVar3 = (wce) rk5Var;
                wceVar3.G0(1739512213);
                a4eVar3 = this.b;
                if (a4eVar3 != null) {
                    a4eVar3.invoke(f2sVar, l72Var, wceVar3, Integer.valueOf((iIntValue & 14) | 64));
                    Unit unit4 = Unit.a;
                    z = false;
                }
                wceVar3.w(false);
            } else if (l72Var instanceof k72) {
                wceVar2 = (wce) rk5Var;
                wceVar2.G0(1739605461);
                a4eVar2 = this.c;
                if (a4eVar2 != null) {
                    a4eVar2.invoke(f2sVar, l72Var, wceVar2, Integer.valueOf((iIntValue & 14) | 64));
                    Unit unit5 = Unit.a;
                    z = false;
                }
                wceVar2.w(false);
            } else if (l72Var instanceof i72) {
                wceVar = (wce) rk5Var;
                wceVar.G0(1739696601);
                a4eVar = this.d;
                if (a4eVar != null) {
                    a4eVar.invoke(f2sVar, l72Var, wceVar, Integer.valueOf((iIntValue & 14) | 64));
                    Unit unit6 = Unit.a;
                    z = false;
                }
                wceVar.w(false);
            } else {
                if (l72Var instanceof h72) {
                    wce wceVar7 = (wce) rk5Var;
                    wceVar7.G0(-82435959);
                    wceVar7.w(false);
                    k530.a();
                    return null;
                }
                wce wceVar8 = (wce) rk5Var;
                wceVar8.G0(1739782316);
                wceVar8.w(false);
            }
            if (z) {
                aij.m(f2sVar, null, null, null, null, null, 0.0f, false, rk5Var, iIntValue & 14, 255);
            }
        }
        return Unit.a;
    }
}
