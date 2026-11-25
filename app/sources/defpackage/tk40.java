package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tk40 extends NativeAd {
    public final le40 a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();

    public tk40(le40 le40Var) {
        this.a = le40Var;
        try {
            List listF0 = le40Var.f0();
            if (listF0 != null) {
                for (Object obj : listF0) {
                    hd40 hd40VarB4 = obj instanceof IBinder ? yc40.b4((IBinder) obj) : null;
                    if (hd40VarB4 != null) {
                        this.b.add(new sk40(hd40VarB4));
                    }
                }
            }
        } catch (RemoteException e) {
            zvz.U("", e);
        }
        try {
            List listI = this.a.I();
            if (listI != null) {
                for (Object obj2 : listI) {
                    s550 s550VarB4 = obj2 instanceof IBinder ? yn50.b4((IBinder) obj2) : null;
                    if (s550VarB4 != null) {
                        this.c.add(new x860(s550VarB4));
                    }
                }
            }
        } catch (RemoteException e2) {
            zvz.U("", e2);
        }
        try {
            hd40 hd40VarA = this.a.a();
            if (hd40VarA != null) {
                new sk40(hd40VarA);
            }
        } catch (RemoteException e3) {
            zvz.U("", e3);
        }
        try {
            if (this.a.e() != null) {
                new jkh(this.a.e());
            }
        } catch (RemoteException e4) {
            zvz.U("", e4);
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final String a() {
        try {
            return this.a.u();
        } catch (RemoteException e) {
            zvz.U("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final String b() {
        try {
            return this.a.q();
        } catch (RemoteException e) {
            zvz.U("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final qbt c() {
        vd50 vd50VarF;
        try {
            vd50VarF = this.a.f();
        } catch (RemoteException e) {
            zvz.U("", e);
            vd50VarF = null;
        }
        if (vd50VarF != null) {
            return new qbt(vd50VarF);
        }
        return null;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final /* bridge */ /* synthetic */ h7g d() {
        try {
            return this.a.o();
        } catch (RemoteException e) {
            zvz.U("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void recordEvent(Bundle bundle) {
        try {
            this.a.R2(bundle);
        } catch (RemoteException e) {
            zvz.U("Failed to record native event", e);
        }
    }
}
