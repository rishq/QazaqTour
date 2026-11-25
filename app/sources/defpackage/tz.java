package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tz {
    public static uz a(String str) {
        Object next;
        Iterator<E> it = uz.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(((uz) next).getUid(), str)) {
                return (uz) next;
            }
        }
        next = null;
        return (uz) next;
    }
}
