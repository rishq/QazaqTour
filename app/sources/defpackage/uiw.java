package defpackage;

import androidx.compose.runtime.b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uiw implements ww8 {
    public static final uiw a = new uiw();
    public static final List b = iz4.j("Slider", "SingleRange", "DualRange", "RangeSlider");

    @Override // defpackage.ww8
    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(402838602);
        int i2 = (wceVar.h(this) ? 4 : 2) | i;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.a(0.0f);
                wceVar.R0(objO0);
            }
            fqw fqwVar = (fqw) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(new or4(0.0f, 0.0f), vlf.t);
                wceVar.R0(objO1);
            }
            chg.y.C(new apy("Slider"), null, 0.0f, 0.0f, null, null, false, null, szr.K(1772196487, wceVar, new x9w(fqwVar, (uhl) objO1, b2)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(this, i, (byte) 21);
        }
    }

    @Override // defpackage.ww8
    public final List b() {
        return b;
    }

    @Override // defpackage.ww8
    public final String getId() {
        return "slider";
    }

    @Override // defpackage.ww8
    public final String getTitle() {
        return "Slider";
    }
}
