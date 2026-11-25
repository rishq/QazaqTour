package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sfx implements ufx {
    public final ufx b;
    public final float c;

    public sfx(ufx ufxVar, float f) {
        this.b = ufxVar;
        this.c = f;
    }

    @Override // defpackage.bbt
    public final vz4 a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(159288136);
        long jC = vz4.c(this.b.a(wceVar, 0).a, this.c);
        wceVar.w(false);
        return new vz4(jC);
    }

    @Override // defpackage.cbt
    public final g05 b(Context context) {
        context.getClass();
        return new g05(r05.d(this.b.b(context).b, gmk.b(this.c * 255.0f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sfx)) {
            return false;
        }
        sfx sfxVar = (sfx) obj;
        return this.b.equals(sfxVar.b) && Float.compare(this.c, sfxVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "AlphaColor(base=" + this.b + ", alpha=" + this.c + ")";
    }
}
