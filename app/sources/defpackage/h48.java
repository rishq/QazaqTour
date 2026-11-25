package defpackage;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class h48 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        cn3.C(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        ComponentCallbacks2 componentCallbacks2 = (Application) context.getApplicationContext();
        if (!(componentCallbacks2 instanceof ejf)) {
            k530.m(d6e.o(componentCallbacks2.getClass().getCanonicalName(), " does not implement ", ejf.class.getCanonicalName()));
            return;
        }
        ejf ejfVar = (ejf) componentCallbacks2;
        p61 p61VarAndroidInjector = ejfVar.androidInjector();
        cn3.B(p61VarAndroidInjector, "%s.androidInjector() returned null", ejfVar.getClass());
        p61VarAndroidInjector.t(this);
    }
}
