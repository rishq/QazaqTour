package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class fn60 implements lk60 {
    public static final j52 b = new j52(0);

    public static synchronized void a() {
        Iterator it = ((g52) b.values()).iterator();
        if (it.hasNext()) {
            ((fn60) it.next()).getClass();
            throw null;
        }
        b.clear();
    }
}
