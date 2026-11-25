package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class so5 {
    public static to5 a(String str) {
        Object next;
        str.getClass();
        Iterator<E> it = to5.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(((to5) next).getAttributeUid(), str)) {
                return (to5) next;
            }
        }
        next = null;
        return (to5) next;
    }
}
