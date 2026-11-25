package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c01 implements m7v {
    public static final c01 a = new c01();
    public static final d2z b = d2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_chart_line;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Analytics", "Analytics list", "Show Analytics Overlay", "Events", "Event log", "Amplitude");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(n01 n01Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-4036147);
        int i2 = (wceVar.j(n01Var) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            p01 p01Var = (p01) ut3.d0(n01Var.d, wceVar, 0).getValue();
            if ((i2 & 14) != 4 && !wceVar.j(n01Var)) {
                z = false;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new z0(1, n01Var, n01.class, "onAction", "onAction(Lcom/alltrails/debug/drawer/toolboxes/analytics/AnalyticsToolboxViewModel$Action;)V", 0, (byte) 6);
                wceVar.R0(objO0);
            }
            u84.f(p01Var, (Function1) ((dfh) objO0), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(this, n01Var, i, (byte) 10);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Analytics Toolbox";
    }
}
