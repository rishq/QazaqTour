package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class adq implements m7v {
    public static final adq a = new adq();
    public static final x2z b = x2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_place_trail;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Pin", "Trail pin", "Show trail pin position targets", "Crosshair");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2071117291);
        int i2 = i & 1;
        byte b2 = 1;
        if (wceVar.t0(i2, i2 != 0)) {
            a3j.a(wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(this, i, b2);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Pin Toolbox";
    }
}
