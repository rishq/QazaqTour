package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x25 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;

    public /* synthetic */ x25(byte b, int i, boolean z) {
        this.b = b;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        int i = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, 16.0f, 1);
                    x05 x05VarA = v05.a(new j42(12.0f, false, null), jy9.o, wceVar, 6);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
                    wceVar.F0(1203000273);
                    for (int i2 = 0; i2 < i; i2++) {
                        bx9 bx9Var = biw.a;
                        jy9.G.w(6, wceVar, phw.g(phw.e(l7lVar, 1.0f), 16.0f), false);
                    }
                    wceVar.w(false);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                nh60.d(i, (rk5) obj, p45.i0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                sao.v(i, (rk5) obj, p45.i0(1));
                break;
            case 3:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    vlf.u.I(new bpy(i), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                } else {
                    wceVar2.w0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                mwr.v(i, (rk5) obj, p45.i0(1));
                break;
            case 5:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.illustration_denali_shroom, wceVar3, 0), uq50.d0(wceVar3, i), null, null, null, 0.0f, null, wceVar3, 8, 124);
                } else {
                    wceVar3.w0();
                }
                break;
            case 6:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(1 & iIntValue4, (iIntValue4 & 3) != 2)) {
                    oo3.h(cn3.o0(i, wceVar4, 0), null, phw.d(l7lVar, 1.0f), null, ofj.g, 0.0f, null, wceVar4, 25016, SyslogConstants.LOG_AUDIT);
                } else {
                    wceVar4.w0();
                }
                break;
            case 7:
                ((Integer) obj2).getClass();
                xfj.a(i, (rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                d8j.o((rk5) obj, p45.i0(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                s9j.f((rk5) obj, p45.i0(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                h1q.a((rk5) obj, p45.i0(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                lwi.j((rk5) obj, p45.i0(i | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                lwi.e((rk5) obj, p45.i0(i | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                uhj.a(i, (rk5) obj, p45.i0(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                s2j.D((rk5) obj, p45.i0(i | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                s2j.C((rk5) obj, p45.i0(i | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                r2j.x((rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                r2j.w((rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ x25(int i, byte b) {
        this.b = b;
        this.c = i;
    }

    public /* synthetic */ x25(int i, int i2, byte b) {
        this.b = b;
        this.c = i;
    }
}
