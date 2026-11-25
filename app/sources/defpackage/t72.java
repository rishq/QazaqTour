package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t72 {
    public static final c71 h = new c71((byte) 1);
    public final xi50 a;
    public final i550 b;
    public ArrayList e;
    public int g;
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public List f = Collections.EMPTY_LIST;
    public final c71 c = h;

    public t72(xi50 xi50Var, i550 i550Var) {
        this.a = xi50Var;
        this.b = i550Var;
    }

    public final void a() {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            br20 br20Var = ((iei) it.next()).a;
        }
    }
}
