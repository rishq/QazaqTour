package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gqy implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bpy c;
    public final /* synthetic */ mm2 d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ gqy(bpy bpyVar, mm2 mm2Var, Function0 function0, byte b) {
        this.b = b;
        this.c = bpyVar;
        this.d = mm2Var;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        bpy bpyVar = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarF0 = ut3.F0(l7lVar, 24.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    mbj.f(wceVar, 0);
                    mbj.N(bpyVar, wceVar, 0);
                    shj.f(this.d, this.e, null, false, wceVar, 0, 12);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarH0 = ut3.H0(l7lVar, 32.0f, 0.0f, 2);
                    mx8 mx8Var = zfx.a;
                    eo1.h(o7lVarH0, pwt.b(16.0f), py8.d.d(wceVar2), 0L, null, 0.0f, szr.K(952493524, wceVar2, new gqy(bpyVar, this.d, this.e, b2)), wceVar2, 1572870, 56);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
