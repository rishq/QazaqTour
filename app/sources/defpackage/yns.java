package defpackage;

import java.lang.reflect.Type;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class yns implements c5h {
    @Override // defpackage.c5h
    public ans a(evd evdVar) {
        Object next;
        evdVar.getClass();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(zms.a(vbh.E(vbh.A(((ans) next).a))).a(), evdVar)) {
                return (ans) next;
            }
        }
        next = null;
        return (ans) next;
    }

    public abstract Type b();

    public final boolean equals(Object obj) {
        return (obj instanceof yns) && Intrinsics.f(b(), ((yns) obj).b());
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
