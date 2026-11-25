package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l1q {
    public final ozq a;

    public l1q(ozq ozqVar, byte b) {
        ozqVar.getClass();
        switch (b) {
            case 1:
                this.a = ozqVar;
                break;
            case 2:
                this.a = ozqVar;
                break;
            default:
                this.a = ozqVar;
                break;
        }
    }

    public m1q a() {
        Object next;
        String str = (String) this.a.a(d2q.b, "Disabled", kzq.Apply);
        Iterator<E> it = m1q.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((m1q) next).name(), str));
        m1q m1qVar = (m1q) next;
        return m1qVar == null ? m1q.Disabled : m1qVar;
    }
}
