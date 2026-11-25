package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a3d {
    public static final Object k = new Object();
    public static final j52 l = new j52(0);
    public final Context a;
    public final String b;
    public final t3d c;
    public final bh5 d;
    public final yvh g;
    public final Cfor h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public a3d(Context context, String str, t3d t3dVar) {
        ?? arrayList;
        byte b = 0;
        this.a = context;
        cn1.u(str);
        this.b = str;
        this.c = t3dVar;
        yu2 yu2Var = FirebaseInitProvider.b;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new qg5((String) it.next(), b));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        z810 z810Var = z810.INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        byte b2 = 1;
        arrayList3.add(new qg5(new FirebaseCommonRegistrar(), b2));
        arrayList3.add(new qg5(new ExecutorsRegistrar(), b2));
        arrayList4.add(yf5.c(context, Context.class, new Class[0]));
        arrayList4.add(yf5.c(this, a3d.class, new Class[0]));
        arrayList4.add(yf5.c(t3dVar, t3d.class, new Class[0]));
        ug5 ug5Var = new ug5();
        if (jiz.h(context) && FirebaseInitProvider.c.get()) {
            arrayList4.add(yf5.c(yu2Var, yu2.class, new Class[0]));
        }
        bh5 bh5Var = new bh5(z810Var, arrayList3, arrayList4, ug5Var);
        this.d = bh5Var;
        Trace.endSection();
        this.g = new yvh(new ah5(this, context, (byte) 2));
        this.h = bh5Var.e(hn8.class);
        x2d x2dVar = new x2d(this);
        a();
        if (this.e.get()) {
            my2.f.b.get();
        }
        this.i.add(x2dVar);
        Trace.endSection();
    }

    public static a3d c() {
        a3d a3dVar;
        synchronized (k) {
            try {
                a3dVar = (a3d) l.get("[DEFAULT]");
                if (a3dVar == null) {
                    StringBuilder sb = new StringBuilder("Default FirebaseApp is not initialized in this process ");
                    String processName = isg.i;
                    if (processName == null) {
                        processName = Application.getProcessName();
                        isg.i = processName;
                    }
                    sb.append(processName);
                    sb.append(". Make sure to call FirebaseApp.initializeApp(Context) first.");
                    throw new IllegalStateException(sb.toString());
                }
                ((hn8) a3dVar.h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return a3dVar;
    }

    public static a3d f(Context context) {
        synchronized (k) {
            try {
                if (l.containsKey("[DEFAULT]")) {
                    return c();
                }
                t3d t3dVarA = t3d.a(context);
                if (t3dVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return g(context, t3dVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static a3d g(Context context, t3d t3dVar) {
        a3d a3dVar;
        AtomicReference atomicReference = y2d.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = y2d.a;
            if (atomicReference2.get() == null) {
                y2d y2dVar = new y2d();
                do {
                    if (atomicReference2.compareAndSet(null, y2dVar)) {
                        my2.b(application);
                        my2.f.a(y2dVar);
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            j52 j52Var = l;
            cn1.z("FirebaseApp name [DEFAULT] already exists!", !j52Var.containsKey("[DEFAULT]"));
            cn1.y(context, "Application context cannot be null.");
            a3dVar = new a3d(context, "[DEFAULT]", t3dVar);
            j52Var.put("[DEFAULT]", a3dVar);
        }
        a3dVar.e();
        return a3dVar;
    }

    public final void a() {
        cn1.z("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.get(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append(Marker.ANY_NON_NULL_MARKER);
        a();
        byte[] bytes2 = this.c.b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final void e() {
        HashMap map;
        if (!jiz.h(this.a)) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(this.b);
            Log.i("FirebaseApp", sb.toString());
            z2d.a(this.a);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(this.b);
        Log.i("FirebaseApp", sb2.toString());
        bh5 bh5Var = this.d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.b);
        AtomicReference atomicReference = bh5Var.f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference.compareAndSet(null, boolValueOf)) {
            if (atomicReference.get() != null) {
                ((hn8) this.h.get()).b();
            }
        }
        synchronized (bh5Var) {
            map = new HashMap(bh5Var.a);
        }
        bh5Var.g(map, zEquals);
        ((hn8) this.h.get()).b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a3d)) {
            return false;
        }
        a3d a3dVar = (a3d) obj;
        a3dVar.a();
        return this.b.equals(a3dVar.b);
    }

    public final boolean h() {
        boolean z;
        a();
        d78 d78Var = (d78) this.g.get();
        synchronized (d78Var) {
            z = d78Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        unm unmVar = new unm(this);
        unmVar.b(this.b, "name");
        unmVar.b(this.c, "options");
        return unmVar.toString();
    }
}
