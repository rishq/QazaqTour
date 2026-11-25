package defpackage;

import android.content.Context;
import android.os.Build;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.CameraUpdateException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b04 implements jwg {
    public final Object a;
    public final HashMap b;
    public final w2l c;
    public final r34 d;
    public final Context e;

    public b04(Context context, Object obj, LinkedHashSet linkedHashSet) throws CameraUnavailableException {
        w2l w2lVar = new w2l((byte) 28);
        this.a = new Object();
        this.b = new HashMap();
        this.c = w2lVar;
        this.e = context;
        if (obj instanceof r34) {
            this.d = (r34) obj;
        } else {
            coj.D();
            this.d = r34.a(context);
        }
        try {
            a(new ArrayList(linkedHashSet));
        } catch (CameraUpdateException e) {
            if (!(e.getCause() instanceof CameraUnavailableException)) {
                throw new CameraUnavailableException(e);
            }
            throw ((CameraUnavailableException) e.getCause());
        }
    }

    @Override // defpackage.jwg
    public final void a(List list) throws CameraUpdateException {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.b.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, b(str));
            }
            synchronized (this.a) {
                try {
                    HashMap map2 = new HashMap();
                    for (String str2 : (ArrayList) list) {
                        if (this.b.containsKey(str2)) {
                            map2.put(str2, (zsx) this.b.get(str2));
                        } else {
                            map2.put(str2, (zsx) map.get(str2));
                        }
                    }
                    this.b.clear();
                    this.b.putAll(map2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (CameraUnavailableException | RuntimeException e) {
            throw new CameraUpdateException("Failed to create SupportedSurfaceCombination", e);
        }
    }

    public final zsx b(String str) {
        return new zsx(this.e, str, this.d, this.c, Build.VERSION.SDK_INT >= 35 ? new yfc(this.e, str, this.d) : ufc.p0);
    }
}
