package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n6l extends yy3 {
    @Override // defpackage.yy3
    public final void h(Object obj, Object obj2) {
        o6l o6lVar = (o6l) obj;
        o6lVar.getClass();
        ArrayDeque arrayDeque = o6l.b;
        synchronized (arrayDeque) {
            arrayDeque.offer(o6lVar);
        }
    }
}
