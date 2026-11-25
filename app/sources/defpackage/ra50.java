package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ra50 implements xr50 {
    public final ia50 c;
    public final vl8 d;
    public final HashMap b = new HashMap();
    public final HashMap e = new HashMap();

    public ra50(ia50 ia50Var, Set set, vl8 vl8Var) {
        this.c = ia50Var;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            qa50 qa50Var = (qa50) it.next();
            this.e.put(qa50Var.c, qa50Var);
        }
        this.d = vl8Var;
    }

    @Override // defpackage.xr50
    public final void a(ur50 ur50Var, String str) {
        HashMap map = this.b;
        if (map.containsKey(ur50Var)) {
            this.d.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Long) map.get(ur50Var)).longValue();
            String strValueOf = String.valueOf(str);
            this.c.a.put("task.".concat(strValueOf), "s.".concat(String.valueOf(Long.toString(jElapsedRealtime))));
        }
        if (this.e.containsKey(ur50Var)) {
            c(ur50Var, true);
        }
    }

    @Override // defpackage.xr50
    public final void b(ur50 ur50Var, String str, Throwable th) {
        HashMap map = this.b;
        if (map.containsKey(ur50Var)) {
            this.d.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Long) map.get(ur50Var)).longValue();
            String strValueOf = String.valueOf(str);
            this.c.a.put("task.".concat(strValueOf), "f.".concat(String.valueOf(Long.toString(jElapsedRealtime))));
        }
        if (this.e.containsKey(ur50Var)) {
            c(ur50Var, false);
        }
    }

    public final void c(ur50 ur50Var, boolean z) {
        qa50 qa50Var = (qa50) this.e.get(ur50Var);
        if (qa50Var == null) {
            return;
        }
        String str = true != z ? "f." : "s.";
        ur50 ur50Var2 = qa50Var.b;
        HashMap map = this.b;
        if (map.containsKey(ur50Var2)) {
            this.d.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Long) map.get(ur50Var2)).longValue();
            this.c.a.put("label.".concat(qa50Var.a), d6e.i(jElapsedRealtime, str));
        }
    }

    @Override // defpackage.xr50
    public final void l(ur50 ur50Var, String str) {
        this.d.getClass();
        this.b.put(ur50Var, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    @Override // defpackage.xr50
    public final void g(String str) {
    }
}
