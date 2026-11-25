package defpackage;

import java.io.BufferedInputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g3o extends t6t {
    public final lju a;

    public g3o(lju ljuVar) {
        this.a = ljuVar;
    }

    @Override // defpackage.t6t
    /* JADX INFO: renamed from: contentType */
    public final usk getContentType() {
        return h3o.f;
    }

    @Override // defpackage.t6t
    public final void writeTo(xm3 xm3Var) {
        j1s j1sVar = new j1s(t3o.b((BufferedInputStream) this.a.c));
        try {
            xm3Var.f1(j1sVar);
            j1sVar.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(j1sVar, th);
                throw th2;
            }
        }
    }
}
