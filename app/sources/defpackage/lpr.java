package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lpr extends npr {
    public final a9j g;
    public int h;
    public int i;

    public lpr(a9j a9jVar) {
        super(hzg.c);
        this.g = a9jVar;
        this.h = -16776961;
        this.i = -16776961;
    }

    @Override // defpackage.npr
    public final void c(Object obj, float f) {
        double dDoubleValue = ((Number) obj).doubleValue();
        if (!this.e) {
            t9j t9jVar = this.d;
            if (t9jVar != null) {
                t9jVar.v(0.0f);
                return;
            }
            return;
        }
        float f2 = (float) dDoubleValue;
        float f3 = 0.0f < f2 ? f2 : 0.0f;
        t9j t9jVar2 = this.d;
        if (t9jVar2 != null) {
            t9jVar2.v(f3);
        }
        t9j t9jVar3 = this.d;
        if (t9jVar3 != null) {
            t9jVar3.l(this.h, this.i);
        }
        this.g.a();
    }
}
