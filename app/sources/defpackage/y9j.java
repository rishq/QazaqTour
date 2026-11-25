package defpackage;

import android.location.LocationManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class y9j {
    public static final WeakHashMap a = new WeakHashMap();

    public static void a(LocationManager locationManager, v9j v9jVar) {
        WeakHashMap weakHashMap = a;
        synchronized (weakHashMap) {
            try {
                Iterator it = weakHashMap.values().iterator();
                while (it.hasNext()) {
                    fbu.u(((WeakReference) it.next()).get());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        locationManager.removeUpdates(v9jVar);
    }

    public static void b(LocationManager locationManager, String str, yaj yajVar, v9j v9jVar, Looper looper) {
        if (Build.VERSION.SDK_INT >= 31) {
            t41.o(locationManager, str, yajVar.c(), mwr.C(new Handler(looper)), v9jVar);
        } else {
            if (x9j.j0(locationManager, str, yajVar, v9jVar, looper)) {
                return;
            }
            locationManager.requestLocationUpdates(str, yajVar.a(), yajVar.b(), v9jVar, looper);
        }
    }
}
