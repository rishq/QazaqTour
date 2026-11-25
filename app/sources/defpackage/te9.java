package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class te9 {
    public static xe9 a(Integer num) {
        Object next;
        Iterator<E> it = xe9.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            int serverValue = ((xe9) next).getServerValue();
            if (num != null && serverValue == num.intValue()) {
                return (xe9) next;
            }
        }
        next = null;
        return (xe9) next;
    }
}
