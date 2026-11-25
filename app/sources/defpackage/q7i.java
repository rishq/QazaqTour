package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.google.android.gms.common.api.internal.zza;
import com.google.android.gms.common.api.internal.zzd;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class q7i {
    public final g8i b;

    public q7i(g8i g8iVar) {
        this.b = g8iVar;
    }

    public static g8i b(Activity activity) {
        zzd zzdVar;
        cn1.y(activity, "Activity must not be null");
        if (!(activity instanceof q)) {
            return zza.a(activity);
        }
        q qVar = (q) activity;
        WeakHashMap weakHashMap = zzd.c;
        y supportFragmentManager = qVar.getSupportFragmentManager();
        WeakHashMap weakHashMap2 = zzd.c;
        WeakReference weakReference = (WeakReference) weakHashMap2.get(qVar);
        if (weakReference != null && (zzdVar = (zzd) weakReference.get()) != null) {
            return zzdVar;
        }
        try {
            zzd zzdVar2 = (zzd) supportFragmentManager.F("SLifecycleFragmentImpl");
            if (zzdVar2 == null || zzdVar2.isRemoving()) {
                zzdVar2 = new zzd();
                a aVar = new a(supportFragmentManager);
                aVar.j(0, zzdVar2, "SLifecycleFragmentImpl", 1);
                aVar.h(true, true);
            }
            weakHashMap2.put(qVar, new WeakReference(zzdVar2));
            return zzdVar2;
        } catch (ClassCastException e) {
            i1f.n("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
            return null;
        }
    }

    public final Activity a() {
        Activity activityG = this.b.G();
        cn1.x(activityG);
        return activityG;
    }

    public abstract void i();

    public void e() {
    }

    public void f() {
    }

    public void h() {
    }

    public void d(Bundle bundle) {
    }

    public void g(Bundle bundle) {
    }

    public void c(int i, int i2, Intent intent) {
    }
}
