package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y94 implements ww8 {
    public static final y94 a = new y94();
    public static final List b = iz4.j("Card", "Vertical", "FShape", "Template");

    @Override // defpackage.ww8
    public final void a(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2073440042);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            chg.y.C(new apy("Card"), null, 0.0f, 0.0f, null, null, false, null, u8o.j, wceVar, 905969664, 254);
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

    public final void c(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1999031229);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            mx8 mx8Var = zfx.a;
            vlfVar.J(apyVar, null, null, f29.d, null, 0, 0, null, null, null, wceVar, 0, 1014);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(this, str, i, (byte) 3);
        }
    }

    public final void d(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-565219801);
        int i2 = i & 1;
        if (wceVar.t0(i2, i2 != 0)) {
            bx9 bx9Var = t94.a;
            ss4.f.g(aa4.a, null, na4.Md, oa4.Ghost, null, null, u8o.k, wceVar, 12586374, 114);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(this, i, (byte) 12);
        }
    }

    @Override // defpackage.ww8
    public final String getId() {
        return "card";
    }

    @Override // defpackage.ww8
    public final String getTitle() {
        return "Card";
    }
}
