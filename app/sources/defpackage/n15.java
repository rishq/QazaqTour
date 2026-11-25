package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class n15 extends jwa {
    public final ArrayList a;
    public int b;

    public n15(List list) {
        this();
        this.a.addAll(list);
        this.b = this.a.size();
    }

    public n15() {
        this.b = 0;
        this.a = new ArrayList();
    }
}
