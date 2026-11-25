package defpackage;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzey;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pu40 implements sl60 {
    public final iu40 a;

    public pu40(iu40 iu40Var) {
        this.a = iu40Var;
    }

    @Override // defpackage.wl60
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String g() {
        zzey liteSdkVersion;
        h150 h150Var = (h150) mq50.G(this.a.a()).d;
        if (h150Var != null) {
            try {
                liteSdkVersion = h150Var.getLiteSdkVersion();
            } catch (RemoteException unused) {
                liteSdkVersion = null;
            }
        } else {
            liteSdkVersion = null;
        }
        if (liteSdkVersion != null) {
            return liteSdkVersion.d;
        }
        return null;
    }
}
