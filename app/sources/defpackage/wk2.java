package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wk2 implements m7v {
    public static final wk2 a = new wk2();
    public static final f2z b = f2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_lock;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Auth", "Authentication");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(al2 al2Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(32988481);
        int i2 = (wceVar.j(al2Var) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zk2 zk2Var = (zk2) ut3.d0(al2Var.f, wceVar, 0).getValue();
            if ((i2 & 14) != 4 && !wceVar.j(al2Var)) {
                z = false;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new z0(1, al2Var, al2.class, "onAction", "onAction$feature_debugdrawer(Lcom/alltrails/debug/drawer/toolboxes/auth/AuthToolboxViewModel$Action;)V", 0, (byte) 19);
                wceVar.R0(objO0);
            }
            p510.G(zk2Var, (Function1) ((dfh) objO0), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(this, al2Var, i, (byte) 25);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Auth Toolbox";
    }
}
