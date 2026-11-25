package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a5z implements m7v {
    public static final a5z a = new a5z();
    public static final b3z b = b3z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_coll_top_picks;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Tooltip toolbox", "Clear All Tooltip Preferences", "Clear Live Share Intro tooltip", "Clear Tagalong Tooltip");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(h5z h5zVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(936320530);
        byte b2 = 4;
        int i2 = (wceVar.j(h5zVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            r2j.o(h5zVar, wceVar, (i2 & 14) | 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(this, h5zVar, i, b2);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Tooltip Toolbox";
    }
}
