package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ni5 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ni5(gh5 gh5Var, int i) {
        this.b = (byte) 2;
        this.d = gh5Var;
        this.c = i;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        byte b2 = 18;
        Object obj4 = this.d;
        int i = this.c;
        byte b3 = 0;
        switch (b) {
            case 0:
                oeg oegVar = (oeg) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    int i2 = ((i + 25) / 50) * 50;
                    int i3 = i2 < 1 ? 1 : i2;
                    if (i2 < 1) {
                        i2 = 1;
                    }
                    ycg ycgVar = new ycg(i3, i2);
                    List list = leg.b;
                    Object objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new oi5(b3);
                        wceVar.R0(objO0);
                    }
                    xcg xcgVarA = ycgVar.a(list, (Function1) objO0);
                    o7l o7lVarG = phw.g(l7lVar, 2000.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarG);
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
                    vlfVar.y(new apy(d6e.l("Given ", i, i, "x")), null, null, null, null, null, null, 0, 0, null, wceVar, 0, 0, 1022);
                    vlfVar.y(new apy("yields " + ycgVar), null, null, null, null, null, null, 0, 0, null, wceVar, 0, 0, 1022);
                    vlfVar.y(new apy("yields " + xcgVarA), null, null, null, null, null, null, 0, 0, null, wceVar, 0, 0, 1022);
                    mri.o(oegVar, ycgVar, "Sized image", new e0g(jy9.p), null, new o1r(b2), wceVar, 384, 48);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                gl7 gl7Var = (gl7) obj4;
                jdu jduVar = (jdu) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                jduVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(jduVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    e78.b(shj.V(i, wceVar2, 0), phw.n(l7lVar, 24.0f), false, Integer.MAX_VALUE, null, wceVar2, 1572912, 0, 4194236);
                    vlf vlfVar2 = vlf.u;
                    o7l o7lVarA = jduVar.a(1.0f, l7lVar, true);
                    zfx.b.getClass();
                    vlfVar2.I(gl7Var.d, ut3.J0(o7lVarA, y29.C, 0.0f, 0.0f, 0.0f, 14), null, m29.d, null, 2, 4, null, null, null, wceVar2, 1769472, 0, 916);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                gh5 gh5Var = (gh5) obj4;
                exh exhVar = (exh) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(exhVar) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    gh5Var.invoke(exhVar, Integer.valueOf(i), wceVar3, Integer.valueOf(iIntValue3 & 14));
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                o7l o7lVar = (o7l) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((o7l) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    oo3.h(cn3.o0(i, wceVar4, 0), null, o7lVar, null, ofj.g, 0.0f, null, wceVar4, 24632, SyslogConstants.LOG_AUDIT);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ni5(int i, Object obj, byte b) {
        this.b = b;
        this.c = i;
        this.d = obj;
    }
}
