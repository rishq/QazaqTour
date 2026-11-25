package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class wac {
    public static final float a = y29.C;

    static {
        List listJ = iz4.j("This week", "Sep 29 - Oct 5", "Oct 6 - Oct 12", "Oct 13 - Oct 19");
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        int i = 0;
        for (Object obj : listJ) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            String strF = fbu.f(i, "picker-week-");
            apy apyVarF = dpy.f((String) obj);
            vu9 vu9Var = wu9.c;
            long jG0 = bb20.G0(i * 7, cv9.DAYS);
            int i3 = xty.b;
            arrayList.add(new vnd(strF, apyVarF, jG0));
            i = i2;
        }
        isg.c0(arrayList);
    }

    public static final void a(tfg tfgVar, int i, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(152353525);
        int i3 = (wceVar.h(tfgVar) ? 4 : 2) | i2 | (wceVar.f(i) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mok mokVarC = rj3.c(jy9.f, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            wceVar.F0(-895341420);
            Iterator it = tfgVar.b.iterator();
            while (it.hasNext()) {
                cpy cpyVar = ((vnd) it.next()).b;
                o7l o7lVarK = a930.k(l7lVar, 0.0f);
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new rjb((byte) 20);
                    wceVar.R0(objO0);
                }
                b(cpyVar, yhv.b(o7lVarK, (Function1) objO0), wceVar, 0, 0);
            }
            wceVar.w(false);
            b(((vnd) tfgVar.b.get(i)).b, null, wceVar, 0, 2);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vac(tfgVar, i, i2);
        }
    }

    public static final void b(cpy cpyVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-729220265);
        int i4 = i | (wceVar.h(cpyVar) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
        } else {
            i3 = i4 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVar3 = i5 != 0 ? l7l.b : o7lVar;
            int i6 = i3;
            vlf vlfVar = vlf.u;
            viy viyVar = viy.Size150;
            mx8 mx8Var = zfx.a;
            vlfVar.J(cpyVar, o7lVar3, null, f29.d, viyVar, 0, 1, null, null, null, wceVar, (i6 & 14) | 1597440 | (i6 & SyslogConstants.LOG_ALERT), 932);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 5, i, i2, cpyVar, o7lVar2);
        }
    }

    public static final void c(iac iacVar, Function1 function1, rk5 rk5Var, int i) {
        tfg tfgVar = iacVar.a;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-200329317);
        int i2 = 32;
        int i3 = (wceVar.h(iacVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ki7(uhlVar, (byte) 17);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            int i4 = ok6.a;
            nk6 nk6Var = nk6.a;
            wceVar.F0(757067947);
            int size = tfgVar.b.size();
            ArrayList arrayList = new ArrayList(size);
            int i5 = 0;
            while (i5 < size) {
                cpy cpyVar = ((vnd) tfgVar.b.get(i5)).b;
                mx8 mx8Var = mx8.a;
                bx8 bx8Var = bx8.t;
                if (i5 != iacVar.b()) {
                    bx8Var = null;
                }
                bx8 bx8Var2 = bx8Var;
                boolean zF = ((i3 & SyslogConstants.LOG_ALERT) == i2) | wceVar.f(i5);
                Object objO2 = wceVar.o0();
                if (zF || objO2 == pk5Var) {
                    objO2 = new ura(function0, function1, i5, (byte) 1);
                    wceVar.R0(objO2);
                }
                arrayList.add(new bk6(cpyVar, null, null, null, null, null, bx8Var2, null, (Function0) objO2, 446));
                i5++;
                i2 = 32;
            }
            wceVar.w(false);
            nk6Var.a(isg.G(new dk6(0, isg.c0(arrayList))), null, null, new hzk(a), uhlVar, function0, szr.K(-173042581, wceVar, new x87(iacVar, uhlVar, function1, (byte) 24)), wceVar, 1794048, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new aac(iacVar, function1, i, (byte) 1);
        }
    }

    public static final void d(iac iacVar, boolean z, Function0 function0, rk5 rk5Var, int i) {
        bx8 bx8Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(446190828);
        int i2 = i | (wceVar.h(iacVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarC = androidx.compose.foundation.b.c(l7l.b, false, iacVar.d.c(wceVar, 0), new put(0), function0, 9);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            a(iacVar.a, iacVar.b(), wceVar, 0);
            ofj ofjVar = ofj.p;
            if (z) {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                bx8Var = bx8.A;
            } else {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                bx8Var = bx8.x;
            }
            ofjVar.o(bx8Var, null, null, m8g.Small, f29.d, wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy(iacVar, z, function0, i, HttpConstants.CR);
        }
    }
}
