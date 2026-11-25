package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ao10 implements m7v {
    public static final ao10 a = new ao10();
    public static final d3z b = d3z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_chart_line;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Upsell", "Modular");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(el20 el20Var, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1681359137);
        int i2 = (wceVar.j(el20Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            go10.f(el20Var, function1, function2, wceVar, i2 & 1022);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cmz(this, el20Var, function1, function2, i, (byte) 6);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Upsell Toolbox";
    }
}
