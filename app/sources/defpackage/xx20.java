package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xx20 {
    public static yx20 a(String str) {
        Object next;
        Iterator<E> it = yx20.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((yx20) next).getValue(), str));
        yx20 yx20Var = (yx20) next;
        return yx20Var == null ? yx20.DAY_SUNNY : yx20Var;
    }
}
