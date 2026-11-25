package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lbzh;", "Lw7l;", "Lczh;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class bzh extends w7l {
    public final fzh c;

    public bzh(fzh fzhVar) {
        this.c = fzhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bzh) && this.c == ((bzh) obj).c;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        czh czhVar = new czh();
        czhVar.p = this.c;
        return czhVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "DisplayingDisappearingItemsElement";
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        czh czhVar = (czh) n7lVar;
        fzh fzhVar = czhVar.p;
        fzh fzhVar2 = this.c;
        if (Intrinsics.f(fzhVar, fzhVar2) || !czhVar.b.o) {
            return;
        }
        czhVar.p.h();
        fzhVar2.j = czhVar;
        czhVar.p = fzhVar2;
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
