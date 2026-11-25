package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lno4;", "Lw7l;", "Lan6;", "Lxhv;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class no4 extends w7l implements xhv {
    public final Function1 c;

    public no4(Function1 function1) {
        this.c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof no4) {
            return this.c == ((no4) obj).c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.xhv
    public final whv j() {
        whv whvVar = new whv();
        whvVar.d = false;
        whvVar.e = true;
        this.c.invoke(whvVar);
        return whvVar;
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new an6(false, true, this.c);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "clearAndSetSemantics";
        yhv.a(logVar, j());
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((an6) n7lVar).r = this.c;
    }
}
