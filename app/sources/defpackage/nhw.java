package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lnhw;", "Lw7l;", "Lqhw;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class nhw extends w7l {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final boolean g;
    public final Function1 h;

    public nhw(float f, float f2, float f3, float f4, int i, boolean z) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nhw)) {
            return false;
        }
        nhw nhwVar = (nhw) obj;
        return fp9.b(this.c, nhwVar.c) && fp9.b(this.d, nhwVar.d) && fp9.b(this.e, nhwVar.e) && fp9.b(this.f, nhwVar.f) && this.g == nhwVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + h18.b(h18.b(h18.b(Float.hashCode(this.c) * 31, this.d, 31), this.e, 31), this.f, 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        qhw qhwVar = new qhw();
        qhwVar.p = this.c;
        qhwVar.q = this.d;
        qhwVar.r = this.e;
        qhwVar.s = this.f;
        qhwVar.t = this.g;
        return qhwVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        this.h.invoke(logVar);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        qhw qhwVar = (qhw) n7lVar;
        qhwVar.p = this.c;
        qhwVar.q = this.d;
        qhwVar.r = this.e;
        qhwVar.s = this.f;
        qhwVar.t = this.g;
    }

    public nhw(float f, float f2, float f3, float f4, boolean z) {
        ja1 ja1Var = ja1.B;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = z;
        this.h = ja1Var;
    }
}
