package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y2d implements ly2 {
    public static final AtomicReference a = new AtomicReference();

    @Override // defpackage.ly2
    public final void a(boolean z) {
        synchronized (a3d.k) {
            try {
                for (a3d a3dVar : new ArrayList(a3d.l.values())) {
                    if (a3dVar.e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        Iterator it = a3dVar.i.iterator();
                        while (it.hasNext()) {
                            a3d a3dVar2 = ((x2d) it.next()).a;
                            if (!z) {
                                ((hn8) a3dVar2.h.get()).b();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
