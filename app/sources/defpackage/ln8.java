package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ln8 {
    public final ewf a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ mn8 d;

    public ln8(mn8 mn8Var, ewf ewfVar, boolean z) {
        this.d = mn8Var;
        this.a = ewfVar;
        HashMap map = new HashMap();
        oc10 it = ewfVar.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) ewfVar.b.get(str);
            uri.getClass();
            map.put(uri, new kn8(this.d, uri, str));
        }
        this.b = map;
        this.c = z;
    }

    public final boolean a(Uri uri, long j, String str) {
        Uri uri2;
        HashMap map = this.b;
        ln1.F(map.containsKey(uri));
        kn8 kn8Var = (kn8) map.get(uri);
        kn8Var.getClass();
        kn8Var.j = SystemClock.elapsedRealtime() + j;
        mn8 mn8Var = this.d;
        ivf ivfVar = mn8Var.n;
        if ((!(ivfVar != null && ivfVar.c && str == null) && f(str, false)) || !((uri2 = mn8Var.s) == null || uri.equals(uri2))) {
            return true;
        }
        sfg sfgVar = mn8Var.o;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < sfgVar.size(); i++) {
            Uri uriB = ((ewf) sfgVar.get(i)).b();
            ln8 ln8Var = (ln8) mn8Var.e.get(uriB);
            ln8Var.getClass();
            if (!ln8Var.c(uriB, jElapsedRealtime)) {
                mn8Var.s = uriB;
                ln8Var.d(uriB, mn8Var.e(uriB));
                return true;
            }
        }
        return false;
    }

    public final uvf b(Uri uri) {
        HashMap map = this.b;
        ln1.F(map.containsKey(uri));
        kn8 kn8Var = (kn8) map.get(uri);
        kn8Var.getClass();
        return kn8Var.f;
    }

    public final boolean c(Uri uri, long j) {
        HashMap map = this.b;
        ln1.F(map.containsKey(uri));
        kn8 kn8Var = (kn8) map.get(uri);
        kn8Var.getClass();
        return j <= kn8Var.j;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap map = this.b;
        ln1.F(map.containsKey(uri));
        kn8 kn8Var = (kn8) map.get(uri);
        kn8Var.getClass();
        kn8Var.d(uri2);
    }

    public final void e(boolean z, Uri uri) {
        HashMap map = this.b;
        ln1.F(map.containsKey(uri));
        kn8 kn8Var = (kn8) map.get(uri);
        kn8Var.getClass();
        kn8Var.d(z ? kn8Var.a() : kn8Var.b);
    }

    public final boolean f(String str, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ewf ewfVar = this.a;
        HashMap map = this.b;
        if (str == null) {
            Iterator it = map.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                kn8 kn8Var = (kn8) it.next();
                if (!kn8Var.c.contains(ewfVar.d) && jElapsedRealtime > kn8Var.j) {
                    str = (String) kn8Var.c.iterator().next();
                    break;
                }
            }
        } else {
            for (kn8 kn8Var2 : map.values()) {
                if (kn8Var2.c.contains(str)) {
                    kn8Var2.j = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri uriB = ewfVar.b();
        ln1.F(ewfVar.b.containsKey(str));
        ewfVar.d = str;
        Uri uriB2 = ewfVar.b();
        mn8 mn8Var = this.d;
        if (uriB.equals(mn8Var.s)) {
            mn8Var.j(z, uriB2);
        }
        kn8 kn8Var3 = (kn8) map.get(uriB);
        kn8Var3.getClass();
        kn8 kn8Var4 = (kn8) map.get(uriB2);
        kn8Var4.getClass();
        kn8Var4.m = kn8Var3.m;
        kn8Var3.m = false;
        return true;
    }
}
