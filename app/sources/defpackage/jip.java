package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jip implements m7v {
    public static final jip a = new jip();
    public static final v2z b = v2z.INSTANCE;
    public static final List c = iz4.j("park", "passport", "park stamp");

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_national_park;
    }

    @Override // defpackage.m7v
    public final List c() {
        return c;
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(nip nipVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-400688538);
        int i2 = (wceVar.j(nipVar) ? 4 : 2) | i;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            chg.y.C(new apy("Park Passport Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-463656157, wceVar, new ggm(nipVar, hvo.u(nipVar.f, wceVar, 0), (ozq) wceVar.n(l1z.a), (byte) 9)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gip(this, nipVar, i, b2);
        }
    }

    public final void f(tfg tfgVar, Function2 function2, Integer num, rk5 rk5Var, int i) {
        e1i e1iVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1536912572);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16) | (wceVar.h(num) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = isg.y(h.b, wceVar);
                wceVar.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            hpw hpwVarW = oy2.W(e1iVarA, wceVar, 0);
            zfx.b.getClass();
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            boolean zJ = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(to6Var) | wceVar.h(e1iVarA) | ((i2 & 896) == 256);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                e1iVar = e1iVarA;
                objO1 = new gk(tfgVar, function2, to6Var, e1iVar, num, (byte) 12);
                wceVar.R0(objO1);
            } else {
                e1iVar = e1iVarA;
            }
            p45.f(null, e1iVar, null, j42Var, null, hpwVarW, false, null, (Function1) objO1, wceVar, 0, 429);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) this, (Object) tfgVar, (Object) function2, (Object) num, i, (byte) 10);
        }
    }

    public final void g(nip nipVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1854124767);
        int i2 = (wceVar.j(nipVar) ? 4 : 2) | i;
        byte b2 = 0;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            int i3 = i2 & 14;
            if (i3 != 4 && !wceVar.j(nipVar)) {
                z = false;
            }
            boolean zJ = wceVar.j(context) | z;
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new xko((Object) nipVar, (Object) context, (Continuation) null, (byte) 16);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, nipVar, (Function2) objO0);
            e(nipVar, wceVar, i3 | 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gip(this, nipVar, i, b2);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Park Passport Toolbox";
    }
}
