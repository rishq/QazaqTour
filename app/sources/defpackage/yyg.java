package defpackage;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lyyg;", "Lw7l;", "Lzyg;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class yyg extends w7l {
    public final czg c;

    public yyg(czg czgVar) {
        this.c = czgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        yyg yygVar = obj instanceof yyg ? (yyg) obj : null;
        return yygVar != null && this.c == yygVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.c.hashCode() * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        zyg zygVar = new zyg((byte) 0);
        zygVar.q = this.c;
        zygVar.r = true;
        return zygVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        Unit unit = Unit.a;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        zyg zygVar = (zyg) n7lVar;
        zygVar.q = this.c;
        zygVar.r = true;
    }
}
