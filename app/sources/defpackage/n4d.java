package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n4d {
    public final a3d a;
    public final ltv b;

    public n4d(a3d a3dVar, ltv ltvVar, CoroutineContext coroutineContext, esv esvVar) {
        a3dVar.getClass();
        ltvVar.getClass();
        coroutineContext.getClass();
        esvVar.getClass();
        this.a = a3dVar;
        this.b = ltvVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions SDK.");
        a3dVar.a();
        Context applicationContext = a3dVar.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(itv.b);
            ln1.f0(al6.J(coroutineContext), null, null, new ik2(this, coroutineContext, esvVar, null, (byte) 1), 3);
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + CoreConstants.DOT);
        }
    }
}
