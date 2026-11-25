package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jbt {
    public n6t a;
    public aor b;
    public String d;
    public iif e;
    public pbt g;
    public kbt h;
    public kbt i;
    public kbt j;
    public long k;
    public long l;
    public oza m;
    public int c = -1;
    public lb1 f = new lb1((byte) 4);

    public static void b(String str, kbt kbtVar) {
        if (kbtVar != null) {
            if (kbtVar.h != null) {
                wg3.l(str.concat(".body != null"));
                return;
            }
            if (kbtVar.i != null) {
                wg3.l(str.concat(".networkResponse != null"));
            } else if (kbtVar.j != null) {
                wg3.l(str.concat(".cacheResponse != null"));
            } else {
                if (kbtVar.k == null) {
                    return;
                }
                wg3.l(str.concat(".priorResponse != null"));
            }
        }
    }

    public final kbt a() {
        int i = this.c;
        if (i < 0) {
            qfu.f(this.c, "code < 0: ");
            return null;
        }
        n6t n6tVar = this.a;
        if (n6tVar == null) {
            k530.f("request == null");
            return null;
        }
        aor aorVar = this.b;
        if (aorVar == null) {
            k530.f("protocol == null");
            return null;
        }
        String str = this.d;
        if (str != null) {
            return new kbt(n6tVar, aorVar, str, i, this.e, this.f.k(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        k530.f("message == null");
        return null;
    }
}
