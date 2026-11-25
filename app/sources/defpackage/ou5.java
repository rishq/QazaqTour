package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ou5 implements y3e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ wu5 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ xp3 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ o7l g;

    public /* synthetic */ ou5(wu5 wu5Var, boolean z, xp3 xp3Var, Function0 function0, o7l o7lVar) {
        this.c = wu5Var;
        this.d = z;
        this.e = xp3Var;
        this.f = function0;
        this.g = o7lVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        od1 od1Var = (od1) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                od1Var.getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    o2o.j(this.c.getText(), this.d, this.f, this.e, this.g, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                od1Var.getClass();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, l7l.b);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    wu5 wu5Var = this.c;
                    o2o.m(wu5Var.getText(), wu5Var, this.d, this.e, this.f, this.g, wceVar2, 0);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ou5(wu5 wu5Var, boolean z, Function0 function0, xp3 xp3Var, o7l o7lVar) {
        this.c = wu5Var;
        this.d = z;
        this.f = function0;
        this.e = xp3Var;
        this.g = o7lVar;
    }
}
