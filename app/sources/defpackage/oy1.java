package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oy1 implements m7v {
    public static final oy1 a = new oy1();
    public static final e2z b = e2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_place_mountain;
    }

    @Override // defpackage.m7v
    public final List c() {
        return a.c("Start AR POI Download");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(qy1 qy1Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1960389921);
        int i2 = (wceVar.j(qy1Var) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if ((i2 & 14) != 4 && !wceVar.j(qy1Var)) {
                z = false;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new z0(1, qy1Var, qy1.class, "onAction", "onAction(Lcom/qazaqtour/debug/drawer/toolboxes/arfinder/ArFinderToolboxViewModel$Action;)V", 0, (byte) 15);
                wceVar.R0(objO0);
            }
            ml6.c((Function1) ((dfh) objO0), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(this, qy1Var, i, (byte) 21);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Ar Finder Toolbox";
    }
}
