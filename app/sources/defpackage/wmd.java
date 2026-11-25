package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lwmd;", "Lw7l;", "Lymd;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class wmd extends w7l {
    public final vmd c;

    public wmd(vmd vmdVar) {
        this.c = vmdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wmd) && Intrinsics.f(this.c, ((wmd) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        ymd ymdVar = new ymd();
        ymdVar.p = this.c;
        return ymdVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("focusRequester");
        logVar.b().c(this.c, "focusRequester");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ymd ymdVar = (ymd) n7lVar;
        ymdVar.p.a.l(ymdVar);
        vmd vmdVar = this.c;
        ymdVar.p = vmdVar;
        vmdVar.a.c(ymdVar);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
