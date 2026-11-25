package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ftr {
    public final Class a;
    public final Class b;

    public ftr(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static ftr a(Class cls) {
        return new ftr(etr.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ftr.class != obj.getClass()) {
            return false;
        }
        ftr ftrVar = (ftr) obj;
        if (this.b.equals(ftrVar.b)) {
            return this.a.equals(ftrVar.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == etr.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + ServerSentEventKt.SPACE + cls.getName();
    }
}
