package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cxt implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;

    public /* synthetic */ cxt(o7l o7lVar, int i) {
        this.b = (byte) 8;
        o29 o29Var = o29.d;
        this.c = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
        byte b = this.b;
        o7l o7lVar = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                c8j.o(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                gfj.C(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                tsi.u(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 3:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    reg regVarB0 = jq6.b0(wceVar, R.drawable.qazaqtour_wordmark_neon_24);
                    zfx.b.getClass();
                    oo3.g(regVarB0, null, phw.g(o7lVar, y29.E), null, wceVar, 48, SyslogConstants.LOG_CLOCK);
                } else {
                    wceVar.w0();
                }
                break;
            case 4:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    mx8 mx8Var = zfx.a;
                    wy8 wy8Var = wy8.d;
                    long jD = wy8Var.d(wceVar2);
                    owt owtVar = pwt.a;
                    o7l o7lVarM = uq50.m(o7lVar, 2.0f, jD, owtVar);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarM);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    hct hctVar = hct.k;
                    ka3 ka3Var = jy9.g;
                    fk3 fk3Var = fk3.a;
                    l7l l7lVar = l7l.b;
                    hctVar.g(0, 0, wceVar2, fk3Var.a(l7lVar, ka3Var), f29.d);
                    zfx.b.getClass();
                    rj3.a(yg8.n(hzg.i(phw.n(ut3.F0(l7lVar, y29.A), y29.J), owtVar), wy8Var.d(wceVar2), bb20.k), wceVar2, 0);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                shj.K(o7lVar, (rk5) obj, p45.i0(7));
                break;
            case 6:
                ((Integer) obj2).getClass();
                r2j.s(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                r2j.c(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 8:
                o29 o29Var = o29.d;
                ((Integer) obj2).getClass();
                qri.u(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 9:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    bx9 bx9Var = biw.a;
                    vlf.c.s(false, szr.K(-274176906, wceVar3, new cxt(o7lVar, (byte) 10)), wceVar3, 48, 1);
                } else {
                    wceVar3.w0();
                }
                break;
            case 10:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    jiz.a(o7lVar, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                break;
            case 11:
                ((Integer) obj2).getClass();
                rzi.t(o7lVar, (rk5) obj, p45.i0(7));
                break;
            case 12:
                ((Integer) obj2).getClass();
                baj.K(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                iaj.L(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 14:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    lwi.b(this.c, null, kf60.j, wceVar5, 384, 2);
                } else {
                    wceVar5.w0();
                }
                break;
            case 15:
                ((Integer) obj2).getClass();
                lwi.c(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                egj.Q(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                c8j.v(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                c8j.t(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                fz10.i(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                fz10.k(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                k220.a(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                k220.d(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                q2j.C(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                q2j.a(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                q2j.B(o7lVar, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                q2j.d(o7lVar, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ cxt(o7l o7lVar, byte b) {
        this.b = b;
        this.c = o7lVar;
    }

    public /* synthetic */ cxt(o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = o7lVar;
    }
}
