package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o6l {
    public static final ArrayDeque b = new ArrayDeque(0);
    public Object a;

    public static o6l a(Object obj) {
        o6l o6lVar;
        ArrayDeque arrayDeque = b;
        synchronized (arrayDeque) {
            o6lVar = (o6l) arrayDeque.poll();
        }
        if (o6lVar == null) {
            o6lVar = new o6l();
        }
        o6lVar.a = obj;
        return o6lVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof o6l) && this.a.equals(((o6l) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
