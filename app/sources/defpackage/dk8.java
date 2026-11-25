package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dk8 implements m7v {
    public static final dk8 a = new dk8();
    public static final List b = iz4.j("Deeplink", "Deeplink Toolbox", "Universal Links");
    public static final String c = "Deeplink Toolbox";
    public static final int d = R.drawable.ic_denali_link;
    public static final j2z e = j2z.INSTANCE;

    @Override // defpackage.m7v
    public final boolean a() {
        return false;
    }

    @Override // defpackage.m7v
    public final int b() {
        return d;
    }

    @Override // defpackage.m7v
    public final List c() {
        return b;
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return e;
    }

    public final void e(File file, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1905715708);
        int i2 = (wceVar.j(file) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            chg.y.C(new apy("Deeplink toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-876166369, wceVar, new uu1(file, (byte) 16)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(this, file, i, (byte) 8);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return c;
    }
}
