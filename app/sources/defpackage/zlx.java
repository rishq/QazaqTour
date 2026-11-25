package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.feature.subscription.mgmt.ui.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zlx {
    public static final zlx a = new zlx();

    public final void a(eh4 eh4Var, Function1 function1, ftg ftgVar, Function1 function2, yj yjVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-504634067);
        int i2 = (wceVar.h(eh4Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(ftgVar) : wceVar.j(ftgVar) ? 256 : 128;
        }
        int i3 = i2 | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(yjVar) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Activity activity = (Activity) wceVar.n(s3j.a);
            boolean zJ = ((i3 & 896) == 256 || ((i3 & 512) != 0 && wceVar.j(ftgVar))) | wceVar.j(context) | ((i3 & 7168) == 2048) | wceVar.j(activity) | wceVar.j(yjVar) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                b bVar = new b(ftgVar, context, function2, activity, function1, yjVar, null);
                wceVar.R0(bVar);
                objO0 = bVar;
            }
            v5g.i(eh4Var, (Function2) objO0, wceVar, i3 & 14);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr(this, eh4Var, function1, ftgVar, function2, yjVar, i, (byte) 16);
        }
    }

    public final void b(ftg ftgVar, Function1 function1, nmx nmxVar, j2t j2tVar, rk5 rk5Var, int i) {
        wce wceVar;
        nmx nmxVar2;
        eh4 eh4Var;
        Window window;
        function1.getClass();
        nmxVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-910696954);
        int i2 = i | (wceVar2.h(ftgVar) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.j(nmxVar) ? 256 : 128) | (wceVar2.j(j2tVar) ? 2048 : 1024);
        boolean z = true;
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Unit unit = Unit.a;
            int i3 = i2 & 896;
            boolean zJ = wceVar2.j(j2tVar) | (i3 == 256 || wceVar2.j(nmxVar));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new h7x(j2tVar, nmxVar, null, (byte) 3);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, unit, (Function2) objO0);
            boolean z2 = i3 == 256 || wceVar2.j(nmxVar);
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new mlx(nmxVar, (byte) 1);
                wceVar2.R0(objO1);
            }
            d0f.i(unit, null, (Function1) objO1, wceVar2, 6);
            boolean z3 = i3 == 256 || wceVar2.j(nmxVar);
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new mlx(nmxVar, (byte) 2);
                wceVar2.R0(objO2);
            }
            yj yjVarV = q2j.V((Function1) objO2, wceVar2, 0);
            eh4 eh4Var2 = nmxVar.p;
            if (i3 != 256 && !wceVar2.j(nmxVar)) {
                z = false;
            }
            Object objO3 = wceVar2.o0();
            if (z || objO3 == pk5Var) {
                eh4Var = eh4Var2;
                esu esuVar = new esu(1, nmxVar, nmx.class, "onAction", "onAction(Lcom/alltrails/feature/subscription/mgmt/ui/SubscriptionManagementAction;)V", 0, (byte) 29);
                wceVar2.R0(esuVar);
                objO3 = esuVar;
            } else {
                eh4Var = eh4Var2;
            }
            nmxVar2 = nmxVar;
            a(eh4Var, function1, ftgVar, (Function1) ((dfh) objO3), yjVarV, wceVar2, (i2 & SyslogConstants.LOG_ALERT) | ((i2 << 6) & 896) | 196608);
            wceVar = wceVar2;
            if (Build.VERSION.SDK_INT >= 29) {
                wceVar.F0(993591981);
                Activity activity = (Activity) wceVar.n(s3j.a);
                if (activity != null && (window = activity.getWindow()) != null) {
                    window.setNavigationBarContrastEnforced(false);
                }
                wceVar.w(false);
            } else {
                wceVar.F0(736627740);
                wceVar.w(false);
            }
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(932514876, wceVar, new r1x(nmxVar2, (byte) 8)), wceVar, 3072, 6);
        } else {
            wceVar = wceVar2;
            nmxVar2 = nmxVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlx(this, ftgVar, function1, nmxVar2, j2tVar, i, (byte) 0);
        }
    }
}
