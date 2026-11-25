package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class hq5 {
    static {
        wra entries = to5.getEntries();
        int iA = rjk.a(jz4.q(10, entries));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : entries) {
            to5 to5Var = (to5) obj;
            linkedHashMap.put(new jl4(to5Var.name(), d0f.Y0(to5Var)), obj);
        }
    }

    public static final void a(i5t i5tVar, Function1 function1, Function0 function0, Function0 function2, rk5 rk5Var, int i, int i2) {
        Function0 function3;
        int i3;
        Function0 function4;
        Function0 function5;
        i5tVar.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-474900866);
        int i4 = (wceVar.h(i5tVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar.j(function0) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            function3 = function2;
        } else {
            function3 = function2;
            i3 = i4 | (wceVar.j(function3) ? 2048 : 1024);
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            pk5 pk5Var = qk5.a;
            if (i5 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new nj5((byte) 4);
                    wceVar.R0(objO0);
                }
                function5 = (Function0) objO0;
            } else {
                function5 = function3;
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(phw.d(l7lVar, 1.0f), y29.G);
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
            y05 y05Var = y05.a;
            o7l o7lVarB = y05Var.b(1.0f, l7lVar, true);
            j42 j42Var = new j42(y29.H, false, null);
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new nb4(i5tVar, function1, (byte) 14);
                wceVar.R0(objO1);
            }
            p45.d(o7lVarB, null, null, j42Var, null, null, false, null, (Function1) objO1, wceVar, 0, 494);
            wceVar = wceVar;
            if (i5tVar.f) {
                wceVar.F0(1061430604);
                e3o.u.f(new bpy(R.string.report_conditions_toast_error), function5, null, c39.LONG, null, null, null, null, null, null, null, false, wceVar, ((i3 >> 6) & SyslogConstants.LOG_ALERT) | 3072, 0, 4084);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(1061659322);
                wceVar.w(false);
            }
            j740.b(y05Var, i5tVar.i, y05Var.a(l7lVar, jy9.p), bpa.f(null, 3), bpa.g(null, 3), null, szr.K(1737827184, wceVar, new kn(function0, (byte) 3)), wceVar, 1600518, 16);
            wceVar.w(true);
            function4 = function5;
        } else {
            wceVar.w0();
            function4 = function3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gq5((byte) 0, i, i2, i5tVar, function1, function0, function4);
        }
    }
}
