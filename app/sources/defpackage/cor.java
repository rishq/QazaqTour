package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cor {
    public final bor a;
    public final boolean b;
    public final oqw c;
    public final boolean d;
    public final Object e;
    public boolean f = true;

    public cor(bor borVar, Object obj, boolean z, oqw oqwVar, boolean z2) {
        this.a = borVar;
        this.b = z;
        this.c = oqwVar;
        this.d = z2;
        this.e = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.e;
        if (obj != null) {
            return obj;
        }
        wk5.b("Unexpected form of a provided value");
        lr6.f();
        return null;
    }
}
