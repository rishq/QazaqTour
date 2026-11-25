package defpackage;

import androidx.compose.foundation.b;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ifr {
    public static final owt a = pwt.b(16.0f);

    public static final void a(jfr jfrVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        Pair pair;
        jfrVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-506538438);
        int i2 = i | (wceVar.j(jfrVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (jfrVar.c) {
                wceVar.F0(-2066309050);
                mx8 mx8Var = zfx.a;
                pair = new Pair(new vz4(cz8.d.d(wceVar)), l29.d);
                wceVar.w(false);
            } else {
                wceVar.F0(-2066205758);
                mx8 mx8Var2 = zfx.a;
                pair = new Pair(new vz4(dz8.d.d(wceVar)), o29.d);
                wceVar.w(false);
            }
            Pair pair2 = pair;
            long j = ((vz4) pair2.b).a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar);
            }
            g42 g42Var = al6.d;
            owt owtVar = a;
            o7l o7lVarF0 = ut3.F0(b.b(hzg.i(uq50.m(o7lVar, 2.0f, j, owtVar), owtVar), (lgl) objO0, null, false, null, new put(0), function0, 12), 24.0f);
            x05 x05VarA = v05.a(g42Var, jy9.o, wceVar, 6);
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
            vlf vlfVar = vlf.u;
            cpy cpyVar = jfrVar.a;
            uiy uiyVar = uiy.Size100;
            xfx xfxVar = (xfx) pair2.c;
            vlfVar.I(cpyVar, null, null, xfxVar, uiyVar, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
            pjf.l(jfrVar.b, riy.Size400, viy.Size100, xfxVar, null, wceVar, 432, 16);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q(jfrVar, function0, o7lVar, i, (byte) 11);
        }
    }
}
