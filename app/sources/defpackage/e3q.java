package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e3q extends chl {
    public final d3q f;
    public Object g;
    public boolean h;
    public int i;

    /* JADX WARN: Illegal instructions before constructor call */
    public e3q(d3q d3qVar) {
        Object obj = d3qVar.c;
        t2q t2qVar = d3qVar.e;
        super(obj, t2qVar);
        this.f = d3qVar;
        this.i = t2qVar.f;
    }

    @Override // defpackage.chl, java.util.Iterator
    public final Object next() {
        if (this.f.e.f != this.i) {
            b31.c();
            return null;
        }
        Object next = super.next();
        this.g = next;
        this.h = true;
        return next;
    }

    @Override // defpackage.chl, java.util.Iterator
    public final void remove() {
        if (!this.h) {
            ea20.q();
            return;
        }
        Object obj = this.g;
        d3q d3qVar = this.f;
        p310.a(d3qVar).remove(obj);
        this.g = null;
        this.h = false;
        this.i = d3qVar.e.f;
        this.c--;
    }
}
