package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ebo implements lq5 {
    public static final p c;
    public static final ebo d;
    public final TreeMap b;

    static {
        p pVar = new p((byte) 23);
        c = pVar;
        d = new ebo(new TreeMap(pVar));
    }

    public ebo(TreeMap treeMap) {
        this.b = treeMap;
    }

    public static ebo i(lq5 lq5Var) {
        if (ebo.class.equals(lq5Var.getClass())) {
            return (ebo) lq5Var;
        }
        TreeMap treeMap = new TreeMap(c);
        for (er2 er2Var : lq5Var.c()) {
            Set<jq5> setD = lq5Var.d(er2Var);
            ArrayMap arrayMap = new ArrayMap();
            for (jq5 jq5Var : setD) {
                arrayMap.put(jq5Var, lq5Var.h(er2Var, jq5Var));
            }
            treeMap.put(er2Var, arrayMap);
        }
        return new ebo(treeMap);
    }

    @Override // defpackage.lq5
    public final void a(e30 e30Var) {
        for (Map.Entry entry : this.b.tailMap(new er2("camera2.captureRequest.option.", Void.class, null)).entrySet()) {
            if (!((er2) entry.getKey()).a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            er2 er2Var = (er2) entry.getKey();
            mpd mpdVar = (mpd) e30Var.c;
            lq5 lq5Var = (lq5) e30Var.d;
            ((zgl) mpdVar.c).l(er2Var, lq5Var.f(er2Var), lq5Var.g(er2Var));
        }
    }

    @Override // defpackage.lq5
    public final Object b(er2 er2Var, Object obj) {
        Map map = (Map) this.b.get(er2Var);
        return map == null ? obj : map.get((jq5) Collections.min(map.keySet()));
    }

    @Override // defpackage.lq5
    public final Set c() {
        return Collections.unmodifiableSet(this.b.keySet());
    }

    @Override // defpackage.lq5
    public final Set d(er2 er2Var) {
        Map map = (Map) this.b.get(er2Var);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.lq5
    public final boolean e(er2 er2Var) {
        return this.b.containsKey(er2Var);
    }

    @Override // defpackage.lq5
    public final jq5 f(er2 er2Var) {
        Map map = (Map) this.b.get(er2Var);
        if (map != null) {
            return (jq5) Collections.min(map.keySet());
        }
        i1f.i(er2Var, "Option does not exist: ");
        return null;
    }

    @Override // defpackage.lq5
    public final Object g(er2 er2Var) {
        Map map = (Map) this.b.get(er2Var);
        if (map != null) {
            return map.get((jq5) Collections.min(map.keySet()));
        }
        i1f.i(er2Var, "Option does not exist: ");
        return null;
    }

    @Override // defpackage.lq5
    public final Object h(er2 er2Var, jq5 jq5Var) {
        Map map = (Map) this.b.get(er2Var);
        if (map == null) {
            i1f.i(er2Var, "Option does not exist: ");
            return null;
        }
        if (map.containsKey(jq5Var)) {
            return map.get(jq5Var);
        }
        ea20.i("Option does not exist: ", er2Var, " with priority=", jq5Var);
        return null;
    }
}
