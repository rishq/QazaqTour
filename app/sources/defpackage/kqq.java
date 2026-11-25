package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kqq {
    public static lqq a(String str) {
        Object next;
        str.getClass();
        Iterator<E> it = lqq.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((lqq) next).getValue(), str));
        lqq lqqVar = (lqq) next;
        return lqqVar == null ? lqq.Other : lqqVar;
    }
}
