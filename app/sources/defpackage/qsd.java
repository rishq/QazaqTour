package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qsd {
    public static final qsd a = new qsd();

    public final void a(pl40 pl40Var, ztd ztdVar, q5z q5zVar, rk5 rk5Var, int i) {
        wce wceVar;
        ztd ztdVar2;
        q5z q5zVar2;
        ztd ztdVar3;
        q5z q5zVar3;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(509009855);
        byte b = 2;
        int i2 = i | (wceVar2.j(pl40Var) ? 4 : 2) | SyslogConstants.LOG_LOCAL2;
        byte b2 = 1;
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar2.y0();
            int i3 = i & 1;
            pk5 pk5Var = qk5.a;
            if (i3 == 0 || wceVar2.R()) {
                wceVar2.G0(1890788296);
                ol20 ol20VarA = r7j.a(wceVar2);
                if (ol20VarA == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                juf jufVarA = z0v.A(ol20VarA, wceVar2);
                wceVar2.G0(1729797275);
                wceVar = wceVar2;
                bl20 bl20VarK0 = x9j.k0(ztd.class, ol20VarA, null, jufVarA, ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b, wceVar);
                wceVar.w(false);
                wceVar.w(false);
                ztdVar3 = (ztd) bl20VarK0;
                boolean z = (i2 & 14) == 4 || wceVar.j(pl40Var);
                Object objO0 = wceVar.o0();
                if (z || objO0 == pk5Var) {
                    objO0 = new vrd(pl40Var, b2);
                    wceVar.R0(objO0);
                }
                Function1 function1 = (Function1) objO0;
                ol20 ol20VarA2 = r7j.a(wceVar);
                if (ol20VarA2 == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                uos uosVar = tos.a;
                ceh cehVarB = uosVar.b(q5z.class);
                swf swfVar = new swf((byte) 1);
                swfVar.w(uosVar.b(q5z.class), function1);
                q5zVar3 = (q5z) s9j.A(ol20VarA2, cehVarB, null, swfVar.x(), ol20VarA2 instanceof ijf ? ((ijf) ol20VarA2).getDefaultViewModelCreationExtras() : fw6.b);
            } else {
                wceVar2.w0();
                ztdVar3 = ztdVar;
                q5zVar3 = q5zVar;
                wceVar = wceVar2;
            }
            wceVar.x();
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(ztdVar3) | wceVar.j(q5zVar3);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new b6a((Object) ztdVar3, (Object) q5zVar3, (byte) 29);
                wceVar.R0(objO1);
            }
            d0f.i(unit, null, (Function1) objO1, wceVar, 6);
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Activity activity = (Activity) wceVar.n(s3j.a);
            o8v o8vVar = (o8v) pl40Var.e;
            boolean zJ2 = wceVar.j(ztdVar3);
            Object objO2 = wceVar.o0();
            if (zJ2 || objO2 == pk5Var) {
                objO2 = new ojd(ztdVar3, b);
                wceVar.R0(objO2);
            }
            p8v p8vVarT = f6j.T(o8vVar, ztdVar3, (Function1) objO2, wceVar, 72);
            k8 k8VarZ = sao.z(context);
            mn3 mn3Var = nn3.Companion;
            mn3Var.getClass();
            nn3 nn3VarA = mn3.a();
            nn3 nn3Var = nn3.Prod;
            boolean z2 = !(nn3VarA == nn3Var);
            mn3Var.getClass();
            ztd ztdVar4 = ztdVar3;
            q5z q5zVar4 = q5zVar3;
            b39.a(k8VarZ, false, new phy(z2, !(mn3.a() == nn3Var)), szr.K(103336009, wceVar, new msd(q5zVar4, ztdVar4, p8vVarT, activity, pl40Var)), wceVar, 3072, 2);
            ztdVar2 = ztdVar4;
            q5zVar2 = q5zVar4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            ztdVar2 = ztdVar;
            q5zVar2 = q5zVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) this, (Object) pl40Var, (Object) ztdVar2, (Object) q5zVar2, i, (byte) 19);
        }
    }
}
