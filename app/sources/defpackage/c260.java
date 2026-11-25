package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c260 extends u060 implements Serializable {
    public final transient Map e;
    public transient int f;
    public final transient ph40 g;

    public c260(Map map, ph40 ph40Var) {
        oz50.i(map.isEmpty());
        this.e = map;
        this.g = ph40Var;
    }

    public final void b() {
        Map map = this.e;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f = 0;
    }
}
