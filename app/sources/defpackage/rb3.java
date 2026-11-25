package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rb3 implements ServiceConnection {
    public final /* synthetic */ sb3 b;
    public final /* synthetic */ bgu c;

    public rb3(sb3 sb3Var, bgu bguVar) {
        this.b = sb3Var;
        this.c = bguVar;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        super.onBindingDied(componentName);
        tfj.b(this.b.a.a(), "BindToRunningServiceUseCase", "Service binding died", null, 12);
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        super.onNullBinding(componentName);
        tfj.b(this.b.a.a(), "BindToRunningServiceUseCase", "Service binding was null", null, 12);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        tfj.c(this.b.a.a(), "BindToRunningServiceUseCase", "Service bound successfully", null, 12);
        if (iBinder != null) {
            ect ectVar = gct.c;
            this.c.resumeWith(new Pair(iBinder, this));
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        tfj.b(this.b.a.a(), "BindToRunningServiceUseCase", "Service disconnected", null, 12);
    }
}
