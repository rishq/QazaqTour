package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z5c {
    public static final z5c b = new z5c(0);
    public final Map a;

    public z5c(z5c z5cVar) {
        if (z5cVar == b) {
            this.a = Collections.EMPTY_MAP;
        } else {
            this.a = Collections.unmodifiableMap(z5cVar.a);
        }
    }

    public final void a(uhe uheVar) {
        this.a.put(new w5c(uheVar.d.b, uheVar.a), uheVar);
    }

    public z5c() {
        this.a = new HashMap();
    }

    public z5c(int i) {
        this.a = Collections.EMPTY_MAP;
    }
}
