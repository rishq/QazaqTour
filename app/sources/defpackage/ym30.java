package defpackage;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ym30 {
    public final Map a;
    public final Map b;

    public ym30() {
        this.a = Collections.synchronizedMap(new WeakHashMap());
        this.b = Collections.synchronizedMap(new WeakHashMap());
    }

    public void a(BasePendingResult basePendingResult, boolean z) {
        this.a.put(basePendingResult, Boolean.valueOf(z));
        basePendingResult.a(new jp30(this, basePendingResult));
    }

    public void b(hey heyVar, boolean z) {
        this.b.put(heyVar, Boolean.valueOf(z));
        heyVar.a.addOnCompleteListener(new f000(this, heyVar, false, (byte) 6));
    }

    public boolean c() {
        return (this.a.isEmpty() && this.b.isEmpty()) ? false : true;
    }

    public void d() {
        f(false, o1f.q);
    }

    public void e(int i, String str) {
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        f(true, new Status(20, sb.toString(), null, null));
    }

    public void f(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        Map map3 = this.a;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = this.b;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).c(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((hey) entry2.getKey()).c(new ApiException(status));
            }
        }
    }

    public ym30(Map map, Map map2) {
        this.a = map;
        this.b = map2;
    }
}
