package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class er implements ww8 {
    public static final er a = new er();
    public static final List b = iz4.j("AdaptiveSheet", "Sheet", "BottomSheet", "Nav3", "Dock");

    @Override // defpackage.ww8
    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(597230736);
        int i2 = i & 1;
        byte b2 = 0;
        if (wceVar.t0(i2, i2 != 0)) {
            khg.a(wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dr(this, i, b2);
        }
    }

    @Override // defpackage.ww8
    public final List b() {
        return b;
    }

    @Override // defpackage.ww8
    public final String getId() {
        return "adaptive-sheet";
    }

    @Override // defpackage.ww8
    public final String getTitle() {
        return "Adaptive Sheet";
    }
}
