package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pe20 implements m7v {
    public static final pe20 a = new pe20();
    public static final f3z b = f3z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.braze_logo;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Braze & Other Vendors Toolbox", "Trigger Immediate Mocked Braze IAM", "Trigger Delayed Mocked Braze IAM", "Trigger Braze Canvas - Cheer", "Trigger Braze Canvas - Check-In", "Survey Platform", "Trigger Love Dialog");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(xe20 xe20Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1057912819);
        int i2 = (wceVar.j(xe20Var) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if ((i2 & 14) != 4 && !wceVar.j(xe20Var)) {
                z = false;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new f820(1, xe20Var, xe20.class, "onAction", "onAction(Lcom/alltrails/debug/drawer/toolboxes/vendors/VendorsToolboxViewModel$Action;)V", 0, (byte) 1);
                wceVar.R0(objO0);
            }
            q2j.b((Function1) ((dfh) objO0), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(this, xe20Var, i, (byte) 24);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Braze & Other Vendors Toolbox";
    }
}
