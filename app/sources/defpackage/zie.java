package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zie {
    public static aje a(char c) {
        Object next;
        Iterator<E> it = aje.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((aje) next).getChar() == Character.toUpperCase(c)) {
                return (aje) next;
            }
        }
        next = null;
        return (aje) next;
    }
}
