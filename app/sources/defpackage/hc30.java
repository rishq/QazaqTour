package defpackage;

import androidx.compose.foundation.b;
import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class hc30 {
    public static final owt a;

    static {
        mx8 mx8Var = zfx.a;
        zfx.b.getClass();
        a = pwt.b(y29.m);
    }

    public static final void a(kc30 kc30Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1785644234);
        int i2 = i | (wceVar.h(kc30Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            owt owtVar = a;
            o7l o7lVarC = b.c(yg8.n(hzg.i(o7lVarE, owtVar), ((tfx) kc30Var.f).a(wceVar, 0).a, owtVar), false, null, null, function0, 15);
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(o7lVarC, y29.G);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            String str = (szr.D(wceVar) ? kc30Var.e : kc30Var.d).a;
            b2p b2pVarO0 = cn3.o0(R.drawable.qazaqtour_logo_color_48, wceVar, 0);
            l7l l7lVar = l7l.b;
            p45.b(str, null, phw.n(l7lVar, 70.0f), null, b2pVarO0, null, null, null, wceVar, 33200, 0, 65512);
            float f = y29.E;
            e78.d(wceVar, phw.g(l7lVar, f));
            vlf vlfVar = vlf.u;
            apy apyVar = kc30Var.a;
            riy riyVar = riy.Size300;
            tbi tbiVar = tbi.d;
            tbi tbiVarA = tbi.a(tbiVar);
            Boolean bool = Boolean.FALSE;
            vlfVar.y(apyVar, null, null, null, riyVar, null, tbiVarA, 0, 0, bool, wceVar, 805330944, 0, 430);
            e78.d(wceVar, phw.g(l7lVar, y29.A));
            vlfVar.I(kc30Var.b, null, null, o29.d, uiy.Size100, 0, 0, null, bool, tbi.a(tbiVar), wceVar, 100687872, 0, 230);
            e78.d(wceVar, phw.g(l7lVar, f));
            jy9.r.E(kc30Var.c, null, function0, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 3120, 4080);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iu20(kc30Var, function0, o7lVar, i, (byte) 4);
        }
    }
}
