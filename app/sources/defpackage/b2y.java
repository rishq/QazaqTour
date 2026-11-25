package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b2y implements m7v {
    public static final b2y a = new b2y();
    public static final z2z b = z2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_repeat;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Sync", "Trigger Sync", "Offline Sync");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(j2y j2yVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(892699969);
        int i2 = (wceVar.j(j2yVar) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o2y o2yVar = (o2y) ut3.d0(j2yVar.e, wceVar, 0).getValue();
            if ((i2 & 14) != 4 && !wceVar.j(j2yVar)) {
                z = false;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new ylx(1, j2yVar, j2y.class, "onAction", "onAction(Lcom/alltrails/debug/drawer/toolboxes/sync/SyncToolboxViewModel$Action;)V", 0, (byte) 6);
                wceVar.R0(objO0);
            }
            baj.d(o2yVar, (Function1) ((dfh) objO0), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(this, j2yVar, i, (byte) 19);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Sync Toolbox";
    }
}
