package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class erx implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ erx(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 7;
        Object obj3 = this.c;
        l7l l7lVar = l7l.b;
        Object obj4 = this.d;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Number) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarA = exh.a((exh) obj3, l7lVar, null, 7);
                    mrx mrxVar = (mrx) obj4;
                    brx brxVar = (brx) obj5;
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarA);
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
                    vlf vlfVar = vlf.u;
                    bpy bpyVar = new bpy(R.string.activity_overview_challenges);
                    riy riyVar = riy.Size200;
                    zfx.b.getClass();
                    float f = y29.G;
                    vlfVar.y(bpyVar, ut3.I0(l7lVar, f, f, f, y29.D), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
                    pjf.e(((irx) mrxVar).a.a, brxVar.d, brxVar.e, null, wceVar, 0);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                Function1 function1 = (Function1) obj5;
                fb10 fb10Var = (fb10) obj4;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarD = ut3.H0(l7lVar, 0.0f, y29.C, 1).d(new e0g(jy9.p));
                    ny20 ny20Var = new ny20(((zn5) obj3).c, fb10Var.getOverlayType());
                    boolean zH = wceVar2.h(function1) | wceVar2.h(fb10Var);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new x4w(function1, fb10Var, b2);
                        wceVar2.R0(objO0);
                    }
                    szi.A(ny20Var, (Function0) objO0, o7lVarD, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
