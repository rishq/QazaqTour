package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ppr extends npr {
    public final z8j g;
    public boolean h;

    public ppr(z8j z8jVar) {
        super(hzg.c);
        this.g = z8jVar;
        this.h = true;
    }

    @Override // defpackage.npr
    public final void c(Object obj, float f) {
        double dDoubleValue = ((Number) obj).doubleValue();
        if (this.h) {
            t9j t9jVar = this.d;
            if (t9jVar != null) {
                t9jVar.i(dDoubleValue);
            }
            this.g.a();
        }
    }
}
