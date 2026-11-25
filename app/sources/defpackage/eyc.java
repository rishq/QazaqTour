package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Leyc;", "Lw7l;", "Ljyc;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class eyc extends w7l {
    public final tg9 c;
    public final float d;
    public final String e;

    public eyc(tg9 tg9Var, float f, String str) {
        this.c = tg9Var;
        this.d = f;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyc)) {
            return false;
        }
        eyc eycVar = (eyc) obj;
        return this.c == eycVar.c && this.d == eycVar.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        jyc jycVar = new jyc();
        jycVar.p = this.c;
        jycVar.q = this.d;
        return jycVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c(this.e);
        logVar.b().c(Float.valueOf(this.d), "fraction");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        jyc jycVar = (jyc) n7lVar;
        jycVar.p = this.c;
        jycVar.q = this.d;
    }
}
