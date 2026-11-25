package defpackage;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nwl extends z5x {
    public final qtg p;
    public final hj q;

    public nwl(qtg qtgVar) {
        super(qtgVar, mwl.b, new swu("Initializing"), 1000);
        this.p = qtgVar;
        int i = 1;
        this.q = new hj(qtgVar.d, new hsk(i, new wul(new mth(2, this, nwl.class, "onScreenLoad", "onScreenLoad(JLjava/lang/String;)V", 0, (byte) 1)), wul.class, "onEvent", "onEvent(Lio/embrace/android/embracesdk/internal/instrumentation/navigation/NavigationEvent;)V", 0, (byte) 4), qtgVar.l);
    }

    @Override // defpackage.z5x, defpackage.e98
    public final void f() {
        super.f();
        qtg qtgVar = this.p;
        qtgVar.l.getClass();
        Application application = qtgVar.f;
        hj hjVar = this.q;
        application.registerActivityLifecycleCallbacks(hjVar);
        qtgVar.k.a(hjVar);
    }
}
