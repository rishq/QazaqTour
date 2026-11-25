package androidx.compose.foundation;

import defpackage.cq4;
import defpackage.jg3;
import defpackage.lgl;
import defpackage.log;
import defpackage.n7l;
import defpackage.put;
import defpackage.w7l;
import defpackage.xig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ClickableElement;", "Lw7l;", "Lcq4;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ClickableElement extends w7l {
    public final lgl c;
    public final xig d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final put h;
    public final Function0 i;

    public ClickableElement(lgl lglVar, xig xigVar, boolean z, boolean z2, String str, put putVar, Function0 function0) {
        this.c = lglVar;
        this.d = xigVar;
        this.e = z;
        this.f = z2;
        this.g = str;
        this.h = putVar;
        this.i = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return Intrinsics.f(this.c, clickableElement.c) && Intrinsics.f(this.d, clickableElement.d) && this.e == clickableElement.e && this.f == clickableElement.f && Intrinsics.f(this.g, clickableElement.g) && Intrinsics.f(this.h, clickableElement.h) && this.i == clickableElement.i;
    }

    public final int hashCode() {
        lgl lglVar = this.c;
        int iHashCode = (lglVar != null ? lglVar.hashCode() : 0) * 31;
        xig xigVar = this.d;
        int iB = jg3.b(jg3.b((iHashCode + (xigVar != null ? xigVar.hashCode() : 0)) * 31, 31, this.e), 31, this.f);
        String str = this.g;
        int iHashCode2 = (iB + (str != null ? str.hashCode() : 0)) * 31;
        put putVar = this.h;
        return this.i.hashCode() + ((iHashCode2 + (putVar != null ? Integer.hashCode(putVar.a) : 0)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new cq4(this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("clickable");
        logVar.b().c(Boolean.valueOf(this.f), "enabled");
        logVar.b().c(this.i, "onClick");
        logVar.b().c(this.g, "onClickLabel");
        logVar.b().c(this.h, "role");
        logVar.b().c(this.c, "interactionSource");
        logVar.b().c(this.d, "indicationNodeFactory");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((cq4) n7lVar).q1(this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }
}
