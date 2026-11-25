package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ci50 {
    public final vl8 a;
    public final tnt b;
    public final it50 c;
    public final LinkedHashMap d = new LinkedHashMap();
    public final boolean e = ((Boolean) qb40.d.c.a(xa40.v6)).booleanValue();
    public final rg50 f;
    public boolean g;
    public long h;
    public long i;

    public ci50(vl8 vl8Var, tnt tntVar, rg50 rg50Var, it50 it50Var) {
        this.a = vl8Var;
        this.b = tntVar;
        this.f = rg50Var;
        this.c = it50Var;
    }

    public final synchronized void a(zp50 zp50Var, fp50 fp50Var, lpi lpiVar, ht50 ht50Var) {
        hp50 hp50Var = (hp50) zp50Var.b.d;
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = fp50Var.w;
        if (str != null) {
            this.d.put(fp50Var, new bi50(str, fp50Var.f0, 9, 0L, null));
            ai50 ai50Var = new ai50(this, jElapsedRealtime, hp50Var, fp50Var, str, ht50Var, zp50Var);
            lpiVar.k(new d660(lpiVar, ai50Var, (byte) 0), qp40.g);
        }
    }

    public final synchronized String b() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                bi50 bi50Var = (bi50) ((Map.Entry) it.next()).getValue();
                if (bi50Var.c != Integer.MAX_VALUE) {
                    arrayList.add(bi50Var.toString());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return TextUtils.join("_", arrayList);
    }

    public final synchronized void c(List list) {
        this.a.getClass();
        this.i = SystemClock.elapsedRealtime();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fp50 fp50Var = (fp50) it.next();
            if (!TextUtils.isEmpty(fp50Var.w)) {
                this.d.put(fp50Var, new bi50(fp50Var.w, fp50Var.f0, Integer.MAX_VALUE, 0L, null));
            }
        }
    }

    public final synchronized void d(fp50 fp50Var) {
        bi50 bi50Var = (bi50) this.d.get(fp50Var);
        if (bi50Var == null || this.g) {
            return;
        }
        bi50Var.c = 8;
    }
}
