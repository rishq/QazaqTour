package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xlq {
    public static ylq a(String str) {
        Object next;
        Iterator<E> it = ylq.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((ylq) next).getValue(), str));
        ylq ylqVar = (ylq) next;
        return ylqVar == null ? ylq.Other : ylqVar;
    }
}
