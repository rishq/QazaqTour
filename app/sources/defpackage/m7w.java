package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m7w {
    public final w7w a;
    public final t7w b;
    public final e6x c;

    public m7w(w7w w7wVar, t7w t7wVar, zis zisVar) {
        t7wVar.getClass();
        this.a = w7wVar;
        this.b = t7wVar;
        this.c = al6.O(zisVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m7w.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        m7w m7wVar = (m7w) obj;
        return this.a.equals(m7wVar.a) && Intrinsics.f(this.b, m7wVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
