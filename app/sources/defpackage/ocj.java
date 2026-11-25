package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ocj implements iat, g9c {
    public static final ko40 f = uwm.I(20, new pv5());
    public final t6x b = new t6x();
    public iat c;
    public boolean d;
    public boolean e;

    public final synchronized void a() {
        this.b.a();
        if (!this.d) {
            throw new IllegalStateException("Already unlocked");
        }
        this.d = false;
        if (this.e) {
            c();
        }
    }

    @Override // defpackage.g9c
    public final t6x b() {
        return this.b;
    }

    @Override // defpackage.iat
    public final synchronized void c() {
        this.b.a();
        this.e = true;
        if (!this.d) {
            this.c.c();
            this.c = null;
            f.a(this);
        }
    }

    @Override // defpackage.iat
    public final Class d() {
        return this.c.d();
    }

    @Override // defpackage.iat
    public final Object get() {
        return this.c.get();
    }

    @Override // defpackage.iat
    public final int getSize() {
        return this.c.getSize();
    }
}
