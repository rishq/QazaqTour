package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ta50 {
    public final String e;
    public final sa50 f;
    public final ArrayList b = new ArrayList();
    public boolean c = false;
    public boolean d = false;
    public final mp60 a = g470.A.g.d();

    public ta50(String str, sa50 sa50Var) {
        this.e = str;
        this.f = sa50Var;
    }

    public final synchronized void a(String str, String str2) {
        if (((Boolean) qb40.d.c.a(xa40.Y1)).booleanValue()) {
            HashMap mapE = e();
            mapE.put("action", "adapter_init_finished");
            mapE.put("ancn", str);
            mapE.put("rqe", str2);
            this.b.add(mapE);
        }
    }

    public final synchronized void b(String str) {
        if (((Boolean) qb40.d.c.a(xa40.Y1)).booleanValue()) {
            HashMap mapE = e();
            mapE.put("action", "adapter_init_started");
            mapE.put("ancn", str);
            this.b.add(mapE);
        }
    }

    public final synchronized void c(String str) {
        if (((Boolean) qb40.d.c.a(xa40.Y1)).booleanValue()) {
            HashMap mapE = e();
            mapE.put("action", "adapter_init_finished");
            mapE.put("ancn", str);
            this.b.add(mapE);
        }
    }

    public final synchronized void d() {
        if (((Boolean) qb40.d.c.a(xa40.Y1)).booleanValue() && !this.c) {
            HashMap mapE = e();
            mapE.put("action", "init_started");
            this.b.add(mapE);
            this.c = true;
        }
    }

    public final HashMap e() {
        sa50 sa50Var = this.f;
        sa50Var.getClass();
        HashMap map = new HashMap(sa50Var.a);
        g470.A.getClass();
        map.put("tms", Long.toString(SystemClock.elapsedRealtime(), 10));
        map.put("tid", this.a.k() ? "" : this.e);
        return map;
    }
}
