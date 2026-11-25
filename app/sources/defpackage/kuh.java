package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkuh;", "Lw7l;", "Lluh;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class kuh extends w7l {
    public final Object c;

    public kuh(Object obj) {
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kuh) && Intrinsics.f(this.c, ((kuh) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        luh luhVar = new luh();
        luhVar.p = this.c;
        return luhVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("layoutId");
        logVar.d(this.c);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((luh) n7lVar).p = this.c;
    }

    public final String toString() {
        return coi.k(new StringBuilder("LayoutIdElement(layoutId="), this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
