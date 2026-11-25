package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class weo {
    public final Object a;

    public weo(Object obj) {
        this.a = obj;
    }

    public Object a() {
        Object obj = this.a;
        oo3.x(obj instanceof veo);
        return ((veo) obj).a;
    }

    public void b(long j) {
        ((veo) this.a).b = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof weo)) {
            return false;
        }
        return this.a.equals(((weo) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public void c(int i) {
    }

    public void d(long j) {
    }
}
