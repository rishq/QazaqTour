package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b2z implements m7v {
    public static final b2z a = new b2z();
    public static final a3z b = a3z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_mobile;
    }

    @Override // defpackage.m7v
    public final List c() {
        vei veiVarB = a.b();
        veiVarB.add("ToolboxDenali");
        veiVarB.add("Denali");
        veiVarB.add("DenaliComponent");
        veiVarB.add("Show Denali Overlay");
        for (ww8 ww8Var : xw8.a) {
            veiVarB.add(ww8Var.getTitle());
            veiVarB.addAll(ww8Var.b());
        }
        return a.a(veiVarB);
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(220658435);
        int i2 = i & 1;
        if (wceVar.t0(i2, i2 != 0)) {
            dol dolVarP = ghj.P(new vwl[0], wceVar);
            a2z a2zVar = a2z.INSTANCE;
            boolean zJ = wceVar.j(dolVarP);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new sj2(dolVarP, (byte) 7);
                wceVar.R0(objO0);
            }
            p45.h(dolVarP, a2zVar, null, null, null, null, null, null, null, (Function1) objO0, wceVar, 48, 2044);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(this, i, (byte) 21);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "ToolboxDenali";
    }
}
