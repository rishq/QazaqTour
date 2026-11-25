package defpackage;

import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j440 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ k440 c;

    public /* synthetic */ j440(k440 k440Var, byte b) {
        this.b = b;
        this.c = k440Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                k440 k440Var = this.c;
                try {
                    if (k440Var.f == null && k440Var.g) {
                        nw nwVar = new nw(k440Var.a, 30000L, false);
                        nwVar.d(true);
                        k440Var.f = nwVar;
                        break;
                    }
                } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException unused) {
                    k440Var.f = null;
                    return;
                }
                break;
            default:
                xa40.a(this.c.a);
                break;
        }
    }
}
