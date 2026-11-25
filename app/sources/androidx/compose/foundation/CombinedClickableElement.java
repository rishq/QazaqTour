package androidx.compose.foundation;

import defpackage.cn3;
import defpackage.g15;
import defpackage.jg3;
import defpackage.lgl;
import defpackage.log;
import defpackage.n7l;
import defpackage.v52;
import defpackage.w7l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/CombinedClickableElement;", "Lw7l;", "Lg15;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CombinedClickableElement extends w7l {
    public final lgl c;
    public final boolean d;
    public final String e;
    public final Function0 f;
    public final String g;
    public final Function0 h;

    public CombinedClickableElement(lgl lglVar, String str, String str2, Function0 function0, Function0 function1, boolean z) {
        this.c = lglVar;
        this.d = z;
        this.e = str;
        this.f = function0;
        this.g = str2;
        this.h = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CombinedClickableElement.class != obj.getClass()) {
            return false;
        }
        CombinedClickableElement combinedClickableElement = (CombinedClickableElement) obj;
        return Intrinsics.f(this.c, combinedClickableElement.c) && this.d == combinedClickableElement.d && Intrinsics.f(this.e, combinedClickableElement.e) && this.f == combinedClickableElement.f && Intrinsics.f(this.g, combinedClickableElement.g) && this.h == combinedClickableElement.h;
    }

    public final int hashCode() {
        lgl lglVar = this.c;
        int iB = jg3.b(jg3.b((lglVar != null ? lglVar.hashCode() : 0) * 961, 31, this.d), 31, true);
        String str = this.e;
        int iHashCode = (this.f.hashCode() + ((iB + (str != null ? str.hashCode() : 0)) * 961)) * 31;
        String str2 = this.g;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Function0 function0 = this.h;
        return Boolean.hashCode(true) + ((iHashCode2 + (function0 != null ? function0.hashCode() : 0)) * 961);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        boolean z = this.d;
        return new g15(this.c, this.g, this.e, this.f, this.h, z);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "combinedClickable";
        v52 v52Var = logVar.c;
        v52Var.c(null, "indicationNodeFactory");
        v52Var.c(this.c, "interactionSource");
        Boolean bool = Boolean.TRUE;
        v52Var.c(bool, "enabled");
        v52Var.c(this.e, "onClickLabel");
        v52Var.c(null, "role");
        v52Var.c(this.f, "onClick");
        v52Var.c(null, "onDoubleClick");
        v52Var.c(this.h, "onLongClick");
        v52Var.c(this.g, "onLongClickLabel");
        v52Var.c(bool, "hapticFeedbackEnabled");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        boolean z;
        g15 g15Var = (g15) n7lVar;
        g15Var.O = true;
        String str = g15Var.M;
        String str2 = this.g;
        if (!Intrinsics.f(str, str2)) {
            g15Var.M = str2;
            cn3.a0(g15Var);
        }
        boolean z2 = g15Var.N == null;
        Function0 function0 = this.h;
        if (z2 != (function0 == null)) {
            g15Var.g1();
            cn3.a0(g15Var);
            z = true;
        } else {
            z = false;
        }
        g15Var.N = function0;
        boolean z3 = !g15Var.w ? true : z;
        g15Var.q1(this.c, null, this.d, true, this.e, null, this.f);
        if (z3) {
            g15Var.r1(false);
            g15Var.r1(true);
        }
    }
}
