package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hr7 {
    public static ir7 a(String str) {
        Object next;
        Iterator<E> it = ir7.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((ir7) next).getKey(), str));
        ir7 ir7Var = (ir7) next;
        return ir7Var == null ? ir7.Unknown : ir7Var;
    }
}
