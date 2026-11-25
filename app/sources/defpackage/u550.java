package defpackage;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class u550 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ x550 c;

    public /* synthetic */ u550(x550 x550Var, byte b) {
        this.b = b;
        this.c = x550Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ee40 ee40Var = null;
        x550 x550Var = this.c;
        switch (b) {
            case 0:
                b650 b650Var = x550Var.k;
                try {
                    h650 h650Var = x550Var.o;
                    int iG = b650Var.g();
                    if (iG == 1) {
                        xd40 xd40Var = h650Var.a;
                        if (xd40Var != null) {
                            x550Var.k();
                            g850 g850Var = (g850) x550Var.p.g();
                            Parcel parcelL0 = xd40Var.l0();
                            m540.e(parcelL0, g850Var);
                            xd40Var.E1(1, parcelL0);
                            return;
                        }
                        return;
                    }
                    if (iG == 2) {
                        wd40 wd40Var = h650Var.b;
                        if (wd40Var != null) {
                            x550Var.k();
                            e850 e850Var = (e850) x550Var.q.g();
                            Parcel parcelL1 = wd40Var.l0();
                            m540.e(parcelL1, e850Var);
                            wd40Var.E1(1, parcelL1);
                            return;
                        }
                        return;
                    }
                    if (iG == 3) {
                        String strA = b650Var.a();
                        if (strA != null) {
                            ee40Var = (ee40) h650Var.f.get(strA);
                        }
                        if (ee40Var != null) {
                            if (b650Var.m() != null) {
                                x550Var.r("Google", true);
                            }
                            ee40Var.b3((vd40) x550Var.t.g());
                            return;
                        }
                        return;
                    }
                    if (iG == 6) {
                        ie40 ie40Var = h650Var.c;
                        if (ie40Var != null) {
                            x550Var.k();
                            ie40Var.T3((le40) x550Var.r.g());
                            return;
                        }
                        return;
                    }
                    if (iG != 7) {
                        zvz.T("Wrong native template id!");
                        return;
                    }
                    ah40 ah40Var = h650Var.e;
                    if (ah40Var != null) {
                        d850 d850Var = (d850) x550Var.s.g();
                        zg40 zg40Var = (zg40) ah40Var;
                        Parcel parcelL2 = zg40Var.l0();
                        m540.e(parcelL2, d850Var);
                        zg40Var.E1(1, parcelL2);
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    zvz.U("RemoteException when notifyAdLoad is called", e);
                    return;
                }
            default:
                x550Var.l.j();
                b650 b650Var2 = x550Var.k;
                synchronized (b650Var2) {
                    try {
                        gt40 gt40Var = b650Var2.i;
                        if (gt40Var != null) {
                            gt40Var.destroy();
                            b650Var2.i = null;
                        }
                        gt40 gt40Var2 = b650Var2.j;
                        if (gt40Var2 != null) {
                            gt40Var2.destroy();
                            b650Var2.j = null;
                        }
                        gt40 gt40Var3 = b650Var2.k;
                        if (gt40Var3 != null) {
                            gt40Var3.destroy();
                            b650Var2.k = null;
                        }
                        lpi lpiVar = b650Var2.m;
                        if (lpiVar != null) {
                            lpiVar.cancel(false);
                            b650Var2.m = null;
                        }
                        sp40 sp40Var = b650Var2.n;
                        if (sp40Var != null) {
                            sp40Var.cancel(false);
                            b650Var2.n = null;
                        }
                        b650Var2.l = null;
                        b650Var2.v.clear();
                        b650Var2.w.clear();
                        b650Var2.b = null;
                        b650Var2.c = null;
                        b650Var2.d = null;
                        b650Var2.e = null;
                        b650Var2.h = null;
                        b650Var2.o = null;
                        b650Var2.p = null;
                        b650Var2.q = null;
                        b650Var2.s = null;
                        b650Var2.t = null;
                        b650Var2.u = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
