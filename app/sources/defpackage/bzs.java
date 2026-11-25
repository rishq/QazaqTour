package defpackage;

import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bzs implements ly2 {
    public static final AtomicReference a = new AtomicReference();

    @Override // defpackage.ly2
    public final void a(boolean z) {
        Random random = czs.j;
        synchronized (czs.class) {
            Iterator it = czs.k.values().iterator();
            while (it.hasNext()) {
                ((g4d) it.next()).d(z);
            }
        }
    }
}
