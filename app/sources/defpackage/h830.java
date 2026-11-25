package defpackage;

import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h830 extends Binder {
    public final un8 b;

    public h830(un8 un8Var) {
        this.b = un8Var;
    }

    public final void a(i830 i830Var) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        noa.access$000((noa) this.b.c, i830Var.a).addOnCompleteListener(new lz1((byte) 1), new o6s(i830Var, (byte) 19));
    }
}
