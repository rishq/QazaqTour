package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gb40 extends fw7 {
    public final AtomicBoolean c = new AtomicBoolean(false);
    public Context d;
    public pa50 e;
    public gw7 f;
    public ew7 g;

    @Override // defpackage.fw7
    public final void a(ComponentName componentName, ew7 ew7Var) {
        this.g = ew7Var;
        try {
            ((k6g) ew7Var.a).C2();
        } catch (RemoteException unused) {
        }
        this.f = ew7Var.c(new fb40(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.g = null;
        this.f = null;
    }
}
