package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yao {
    public final Object a;

    public yao(Object obj) {
        if (obj != null) {
            this.a = obj;
        } else {
            k530.j("value for optional is empty.");
            throw null;
        }
    }

    public final Object a() {
        Object obj = this.a;
        if (obj != null) {
            return obj;
        }
        wg3.r("No value present");
        return null;
    }

    public final boolean b() {
        return this.a != null;
    }

    public yao() {
        this.a = null;
    }
}
