package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yfx implements ufx, wfx, vfx, xfx {
    public final long b;

    public yfx(long j) {
        this.b = j;
    }

    @Override // defpackage.bbt
    public final vz4 a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-483288073);
        long jC = uq50.c(this.b);
        wceVar.w(false);
        return new vz4(jC);
    }

    @Override // defpackage.cbt
    public final g05 b(Context context) {
        context.getClass();
        return new g05((int) this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yfx) && this.b == ((yfx) obj).b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return d6e.j(this.b, "CustomArgb(argb=", ")");
    }
}
