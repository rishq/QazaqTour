package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Le3i;", "Lw7l;", "Lf3i;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class e3i extends w7l {
    public final t61 c;
    public final x5i d;
    public final lly e;

    public e3i(t61 t61Var, x5i x5iVar, lly llyVar) {
        this.c = t61Var;
        this.d = x5iVar;
        this.e = llyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e3i) {
            e3i e3iVar = (e3i) obj;
            return Intrinsics.f(this.c, e3iVar.c) && this.d == e3iVar.d && this.e == e3iVar.e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new f3i(this.c, this.d, this.e);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) throws Throwable {
        f3i f3iVar = (f3i) n7lVar;
        if (f3iVar.o) {
            f3iVar.p.b();
            f3iVar.p.k(f3iVar);
        }
        t61 t61Var = this.c;
        f3iVar.p = t61Var;
        if (f3iVar.o) {
            if (t61Var.a != null) {
                jmg.c("Expected textInputModifierNode to be null");
            }
            t61Var.a = f3iVar;
        }
        f3iVar.q = this.d;
        f3iVar.r = this.e;
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.c + ", legacyTextFieldState=" + this.d + ", textFieldSelectionManager=" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
    }
}
