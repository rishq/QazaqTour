package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rxn implements m7v {
    public static final rxn a = new rxn();
    public static final t2z b = t2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_plant_id;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Plant ID Debug Toolbox", "Plant ID XP Variant", "Scans", "Total scans:", "Delete all scans");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(myn mynVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(958979393);
        int i2 = (wceVar.j(mynVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            isi.B(mynVar, wceVar, (i2 & 14) | 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(this, mynVar, i, (byte) 21);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Plant ID Toolbox";
    }
}
