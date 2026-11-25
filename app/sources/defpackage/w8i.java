package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class w8i extends Service implements l8i {
    public final c9j b = new c9j(this);

    @Override // defpackage.l8i
    public final m7i getLifecycle() {
        return (p8i) this.b.c;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        intent.getClass();
        c9j c9jVar = this.b;
        c9jVar.getClass();
        c9jVar.s(j7i.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        c9j c9jVar = this.b;
        c9jVar.getClass();
        c9jVar.s(j7i.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        c9j c9jVar = this.b;
        c9jVar.getClass();
        c9jVar.s(j7i.ON_STOP);
        c9jVar.s(j7i.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        c9j c9jVar = this.b;
        c9jVar.getClass();
        c9jVar.s(j7i.ON_START);
        super.onStart(intent, i);
    }
}
