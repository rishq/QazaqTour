package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Luvh;", "Lw7l;", "Lvvh;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class uvh extends w7l {
    public final float c;
    public final boolean d;

    public uvh(float f, boolean z) {
        this.c = f;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        uvh uvhVar = obj instanceof uvh ? (uvh) obj : null;
        return uvhVar != null && this.c == uvhVar.c && this.d == uvhVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        vvh vvhVar = new vvh();
        vvhVar.p = this.c;
        vvhVar.q = this.d;
        return vvhVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("weight");
        float f = this.c;
        logVar.d(Float.valueOf(f));
        logVar.b().c(Float.valueOf(f), "weight");
        logVar.b().c(Boolean.valueOf(this.d), "fill");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        vvh vvhVar = (vvh) n7lVar;
        vvhVar.p = this.c;
        vvhVar.q = this.d;
    }
}
