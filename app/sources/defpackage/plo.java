package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class plo {
    public static qlo a(String str) {
        Object next;
        Iterator<E> it = qlo.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(((qlo) next).key(), str)) {
                return (qlo) next;
            }
        }
        next = null;
        return (qlo) next;
    }

    public static List b() {
        return qlo.e;
    }

    public static Set c() {
        return qlo.h;
    }
}
