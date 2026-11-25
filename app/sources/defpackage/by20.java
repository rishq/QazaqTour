package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class by20 {
    public static cy20 a(String str) {
        Object next;
        str.getClass();
        Iterator<E> it = cy20.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(((cy20) next).getValue(), str)) {
                return (cy20) next;
            }
        }
        next = null;
        return (cy20) next;
    }
}
