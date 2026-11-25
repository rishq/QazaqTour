package defpackage;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraUpdateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ly3 implements jwg {
    public final r34 b;
    public final Object a = new Object();
    public HashMap d = new HashMap();
    public HashSet e = new HashSet();
    public final ArrayList f = new ArrayList();
    public boolean g = false;
    public final ArrayList c = new ArrayList();

    public ly3(r34 r34Var) {
        this.b = r34Var;
        try {
            a(Arrays.asList(r34Var.c()));
        } catch (CameraAccessExceptionCompat | CameraUpdateException e) {
            chj.G("Camera2CameraCoordinator", "Failed to get concurrent camera ids", e);
        }
    }

    @Override // defpackage.jwg
    public final void a(List list) throws CameraUpdateException {
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        try {
            for (Set set : this.b.a.x()) {
                if (list.containsAll(set)) {
                    ArrayList arrayList = new ArrayList(set);
                    if (arrayList.size() >= 2) {
                        String str = (String) arrayList.get(0);
                        String str2 = (String) arrayList.get(1);
                        try {
                            if (khg.t0(this.b, str) && khg.t0(this.b, str2)) {
                                hashSet.add(new HashSet(Arrays.asList(str, str2)));
                                if (!map.containsKey(str)) {
                                    map.put(str, new ArrayList());
                                }
                                ((List) map.get(str)).add(str2);
                                if (!map.containsKey(str2)) {
                                    map.put(str2, new ArrayList());
                                }
                                ((List) map.get(str2)).add(str);
                            }
                        } catch (InitializationException unused) {
                            chj.D("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str + ") is not backward compatible");
                        }
                    }
                }
            }
            synchronized (this.a) {
                this.d = map;
                this.e = hashSet;
                chj.D("Camera2CameraCoordinator", "Updated concurrent camera map: " + this.d);
            }
        } catch (CameraAccessExceptionCompat e) {
            throw new CameraUpdateException("Failed to retrieve concurrent camera id info.", e);
        }
    }

    public final int b() {
        boolean z;
        synchronized (this.a) {
            z = this.g;
        }
        return z ? 1 : 0;
    }

    public final String c(String str) {
        synchronized (this.a) {
            try {
                if (!this.d.containsKey(str)) {
                    return null;
                }
                List<String> list = (List) this.d.get(str);
                if (list == null) {
                    return null;
                }
                for (String str2 : list) {
                    Iterator it = this.f.iterator();
                    while (it.hasNext()) {
                        i34 i34VarN = ((i34) it.next()).n();
                        oo3.w("CameraInfo doesn't contain Camera2 implementation.", i34VarN instanceof cz3);
                        if (str2.equals(((cz3) ((cz3) i34VarN).c.c).a)) {
                            return str2;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
