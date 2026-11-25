package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class nel {
    public static final void a(e7v e7vVar, b9f b9fVar, int i, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        o7l o7lVar2;
        e7vVar.getClass();
        b9fVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-224329381);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.j(e7vVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(b9fVar) : wceVar2.j(b9fVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.f(i) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarJ0 = ut3.J0(yg8.n(o7lVarE, ry8.d.e(wceVar2), bb20.k), 0.0f, 16.0f, 0.0f, 24.0f, 5);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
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
            vlf.u.J(dpy.e(R.string.guide_search_highlight_header_text, dpy.f(e7vVar.b)), ut3.J0(l7lVar, 24.0f, 0.0f, 0.0f, 0.0f, 14), null, l29.d, null, 0, 0, null, null, null, wceVar2, 48, 1012);
            cso csoVarN = ut3.N(24.0f, 16.0f, 24.0f, 0.0f, 8);
            j42 j42Var = new j42(12.0f, true, new b31((byte) 25));
            boolean zJ = wceVar2.j(e7vVar) | ((i4 & SyslogConstants.LOG_ALERT) == 32 || ((i4 & 64) != 0 && wceVar2.j(b9fVar))) | ((i4 & 896) == 256);
            Object objO0 = wceVar2.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new mbf(e7vVar, b9fVar, i, (byte) 4);
                wceVar2.R0(objO0);
            }
            p45.f(null, null, csoVarN, j42Var, null, null, false, null, (Function1) objO0, wceVar2, 24576, 491);
            wceVar = wceVar2;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nw2((byte) 5, i, i2, o7lVar2, (Object) e7vVar, (Object) b9fVar);
        }
    }
}
