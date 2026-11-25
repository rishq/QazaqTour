package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0d implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d0d(Object obj, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        boolean z = this.c;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                p2a p2aVar = (p2a) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    int i = z ? R.string.reviews_search_filter_show_less_activities_button : R.string.reviews_search_filter_show_more_activities_button;
                    egc egcVar = egc.p;
                    zfx.b.getClass();
                    egcVar.k(new xoy(i), uiy.Size200, ut3.J0(l7l.b, 0.0f, y29.D, 0.0f, 0.0f, 13), null, l29.d, null, null, null, false, p2aVar, 0, 0, wceVar, 48, 0, 3560);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ugh ughVar = (ugh) obj4;
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar2 = (wce) ((rk5) obj2);
                wceVar2.F0(2139791918);
                w5x w5xVarB = ub1.b(z ? 1.0f : 0.0f, z ? uq50.o0(9000, 0, wx9.d, 2) : uq50.a0(), "ken burns effect", wceVar2, 3072, 20);
                boolean zH = wceVar2.h(w5xVarB);
                Object objO0 = wceVar2.o0();
                byte b2 = 20;
                if (zH || objO0 == pk5Var) {
                    objO0 = new rd1(w5xVarB, b2);
                    wceVar2.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                function0.getClass();
                o7l o7lVarZ = ln1.Z(o7lVar, new uxd(function0, ughVar, b2));
                wceVar2.w(false);
                return o7lVarZ;
            case 2:
                ith ithVar = (ith) obj4;
                jdu jduVar = (jdu) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                jduVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(jduVar) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    hj30.u(ithVar.j(), yg8.Q(jduVar.b(l7lVar, jy9.l), z, new ti5((byte) 21), wceVar3, 0), wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                y3v y3vVar = (y3v) obj4;
                ek3 ek3Var = (ek3) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ek3Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(ek3Var) ? 4 : 2;
                }
                wce wceVar4 = (wce) rk5Var3;
                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    x5v.b(ek3Var, y3vVar, z, wceVar4, iIntValue3 & 14);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                o7l o7lVar2 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar2.getClass();
                wce wceVar5 = (wce) ((rk5) obj2);
                wceVar5.F0(836364118);
                Function0 function1 = (Function0) wceVar5.n(biw.a);
                long j = ((ufx) obj4).a(wceVar5, 0).a;
                boolean zI = wceVar5.i(z);
                Object objO1 = wceVar5.o0();
                if (zI || objO1 == pk5Var) {
                    objO1 = pqw.b(new qu5(z, function1, (byte) 6));
                    wceVar5.R0(objO1);
                }
                w5x w5xVar = (w5x) objO1;
                boolean zG = wceVar5.g(j) | wceVar5.h(w5xVar);
                Object objO2 = wceVar5.o0();
                if (zG || objO2 == pk5Var) {
                    objO2 = new u5l(j, w5xVar, (byte) 1);
                    wceVar5.R0(objO2);
                }
                o7l o7lVarX = yg8.x(o7lVar2, (Function1) objO2);
                wceVar5.w(false);
                return o7lVarX;
            default:
                cpy cpyVar = (cpy) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar6 = (wce) rk5Var4;
                if (wceVar6.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar6, 48);
                    int iHashCode = Long.hashCode(wceVar6.T);
                    q2q q2qVarP = wceVar6.p();
                    o7l o7lVarF = e78.F(wceVar6, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, iduVarA, ik5.g);
                    h7z.f(wceVar6, q2qVarP, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF, ik5.d);
                    vlf.u.I(cpyVar, null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                    if (z) {
                        wceVar6.F0(1055681411);
                        ofj ofjVar = ofj.p;
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        ofjVar.o(bx8.t, null, null, m8g.Small, null, wceVar6, 3120, 20);
                        wceVar6.w(false);
                    } else {
                        wceVar6.F0(1055908207);
                        wceVar6.w(false);
                    }
                    wceVar6.w(true);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ d0d(boolean z, Object obj, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
    }
}
