package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qgb implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ ugb c;

    public /* synthetic */ qgb(ugb ugbVar) {
        this.c = ugbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ugb ugbVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    if (ugbVar != null) {
                        if (ugbVar instanceof tgb) {
                            wceVar.F0(1868854357);
                            mx8 mx8Var = zfx.a;
                            o7l o7lVarW = phw.w(ut3.G0(yg8.n(l7l.b, py8.d.d(wceVar), pwt.a(50)), 24.0f, 4.0f), 3);
                            mok mokVarC = rj3.c(jy9.c, false);
                            int iHashCode = Long.hashCode(wceVar.T);
                            q2q q2qVarP = wceVar.p();
                            o7l o7lVarF = e78.F(wceVar, o7lVarW);
                            jk5.j0.getClass();
                            vuh vuhVar = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(vuhVar);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, mokVarC, ik5.g);
                            h7z.f(wceVar, q2qVarP, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF, ik5.d);
                            tgb tgbVar = (tgb) ugbVar;
                            vlf.u.I(dpy.f(uq50.c0(R.string.photo_exhibit_position, new Object[]{Integer.valueOf(tgbVar.a), Integer.valueOf(tgbVar.b)}, wceVar)), null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                            wceVar.w(true);
                            wceVar.w(false);
                        } else if (ugbVar instanceof sgb) {
                            wceVar.F0(1869782900);
                            wceVar.w(false);
                        }
                    }
                    throw yjx.p(wceVar, 753020287, false);
                }
                wceVar.w0();
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                rgb.b(ugbVar, (rk5) obj, p45.i0(7));
                return Unit.a;
        }
    }

    public /* synthetic */ qgb(ugb ugbVar, int i) {
        this.c = ugbVar;
    }
}
