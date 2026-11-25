package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dq6 {
    public final lxc a;

    public dq6(lxc lxcVar) {
        this.a = lxcVar;
    }

    public final void a(su2 su2Var) {
        lxc lxcVar = this.a;
        HashSet<rut> hashSet = su2Var.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, hashSet));
        for (rut rutVar : hashSet) {
            arrayList.add(sut.b(rutVar.d(), rutVar.b(), rutVar.c(), rutVar.f(), rutVar.e()));
        }
        synchronized (((lb1) lxcVar.f)) {
            try {
                if (((lb1) lxcVar.f).p(arrayList)) {
                    ((jr6) ((ko40) lxcVar.c).d).b(new z21(lxcVar, ((lb1) lxcVar.f).m(), (byte) 24));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Updated Crashlytics Rollout State", null);
        }
    }
}
