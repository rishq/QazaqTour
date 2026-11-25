package defpackage;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzt;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nj50 implements a250 {
    public final AtomicReference b = new AtomicReference();

    @Override // defpackage.a250
    public final void b(zzt zztVar) {
        Object obj = this.b.get();
        if (obj == null) {
            return;
        }
        try {
            ((na50) obj).p3(zztVar);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }
}
