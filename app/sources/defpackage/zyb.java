package defpackage;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zyb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gzb c;

    public /* synthetic */ zyb(gzb gzbVar) {
        this.b = (byte) 1;
        this.c = gzbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        byte b = this.b;
        gzb gzbVar = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                o2o.d(gzbVar, (rk5) obj, p45.i0(9));
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                vlf vlfVar = vlf.u;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zfx.b.getClass();
                    x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7l.b);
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
                    if (gzbVar.j.isEmpty()) {
                        z = true;
                        vlfVar.I(jg3.d(wceVar, -1907107435, "None"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                        wceVar.w(false);
                    } else {
                        z = true;
                        wceVar.F0(-1907004980);
                        Iterator it = gzbVar.j.iterator();
                        while (it.hasNext()) {
                            vlfVar.I(dpy.f((String) it.next()), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                        }
                        wceVar.w(false);
                    }
                    wceVar.w(z);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                o2o.k(gzbVar, (rk5) obj, p45.i0(9));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ zyb(gzb gzbVar, int i, byte b) {
        this.b = b;
        this.c = gzbVar;
    }
}
