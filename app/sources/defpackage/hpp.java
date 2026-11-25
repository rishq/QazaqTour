package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hpp implements x1j {
    public final long a;
    public final j98 b;
    public final byte c;
    public final a8x d;
    public final gpp e;
    public volatile Object f;

    public hpp(zdk zdkVar) {
        this.d = new a8x((d98) zdkVar.b);
        this.b = (j98) zdkVar.c;
        this.c = (byte) 4;
        this.e = (gpp) zdkVar.d;
        this.a = yzi.c.getAndIncrement();
    }

    @Override // defpackage.x1j
    public final void a() {
        this.d.c = 0L;
        f98 f98Var = new f98(this.d, this.b);
        try {
            f98Var.b.e(f98Var.c);
            f98Var.e = true;
            Uri uri = this.d.b.getUri();
            uri.getClass();
            this.f = this.e.d(uri, f98Var);
        } finally {
            va20.h(f98Var);
        }
    }

    @Override // defpackage.x1j
    public final void b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hpp(d98 d98Var, j98 j98Var, int i, gpp gppVar) {
        this.d = new a8x(d98Var);
        this.b = j98Var;
        this.c = i;
        this.e = gppVar;
        this.a = yzi.c.getAndIncrement();
    }
}
