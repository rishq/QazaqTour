package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yyb implements m7v {
    public static final yyb a = new yyb();
    public static final m2z b = m2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_search;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Show Explore location toast on next launch", "Most recent Explore search");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(ezb ezbVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2034914803);
        int i2 = (wceVar.j(ezbVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o2o.d((gzb) ut3.d0(ezbVar.c, wceVar, 0).getValue(), wceVar, 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(this, ezbVar, i, (byte) 28);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Explore Toolbox";
    }
}
