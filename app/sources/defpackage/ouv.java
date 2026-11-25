package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ouv extends g3 implements b3 {
    @Override // defpackage.g3, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b instanceof o2;
    }

    public final boolean m(Object obj) {
        if (obj == null) {
            obj = g3.h;
        }
        if (!g3.g.G(this, null, obj)) {
            return false;
        }
        g3.d(this, false);
        return true;
    }
}
