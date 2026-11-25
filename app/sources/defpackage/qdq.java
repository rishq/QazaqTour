package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qdq extends ie9 {
    public final /* synthetic */ lwo a;
    public final /* synthetic */ lwo b;
    public final /* synthetic */ zvz c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public qdq(lwo lwoVar, lwo lwoVar2, zvz zvzVar, int i, int i2) {
        this.a = lwoVar;
        this.b = lwoVar2;
        this.c = zvzVar;
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.ie9
    public final boolean areContentsTheSame(int i, int i2) {
        Object objC = this.a.c(i);
        Object objC2 = this.b.c(i2);
        if (objC == objC2) {
            return true;
        }
        return this.c.x(objC, objC2);
    }

    @Override // defpackage.ie9
    public final boolean areItemsTheSame(int i, int i2) {
        Object objC = this.a.c(i);
        Object objC2 = this.b.c(i2);
        if (objC == objC2) {
            return true;
        }
        return this.c.y(objC, objC2);
    }

    @Override // defpackage.ie9
    public final Object getChangePayload(int i, int i2) {
        if (this.a.c(i) == this.b.c(i2)) {
            return Boolean.TRUE;
        }
        this.c.getClass();
        return null;
    }

    @Override // defpackage.ie9
    public final int getNewListSize() {
        return this.e;
    }

    @Override // defpackage.ie9
    public final int getOldListSize() {
        return this.d;
    }
}
