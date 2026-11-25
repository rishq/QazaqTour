package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import androidx.startup.AppInitializer;
import defpackage.j7i;
import defpackage.k530;
import defpackage.klg;
import defpackage.uar;
import defpackage.var;
import defpackage.x7i;
import defpackage.y7i;
import defpackage.y9a;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lklg;", "Ll8i;", "<init>", "()V", "lifecycle-process"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProcessLifecycleInitializer implements klg {
    @Override // defpackage.klg
    public final Object create(Context context) {
        context.getClass();
        AppInitializer appInitializerD = AppInitializer.d(context);
        appInitializerD.getClass();
        if (!appInitializerD.b.contains(ProcessLifecycleInitializer.class)) {
            k530.f("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!y7i.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new x7i());
        }
        var varVar = var.j;
        varVar.getClass();
        varVar.f = new Handler();
        varVar.g.f(j7i.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new uar(varVar));
        return varVar;
    }

    @Override // defpackage.klg
    public final List dependencies() {
        return y9a.b;
    }
}
