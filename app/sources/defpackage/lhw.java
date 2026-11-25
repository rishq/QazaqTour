package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lhw implements gvq {
    public final lnj a;
    public int b;
    public Bitmap.Config c;

    public lhw(lnj lnjVar) {
        this.a = lnjVar;
    }

    @Override // defpackage.gvq
    public final void a() {
        this.a.w1(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lhw) {
            lhw lhwVar = (lhw) obj;
            if (this.b == lhwVar.b && ta20.y(this.c, lhwVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 31;
        Bitmap.Config config = this.c;
        return i + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return mhw.c(this.b, this.c);
    }
}
