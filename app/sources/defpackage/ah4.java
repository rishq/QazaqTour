package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ah4 {
    public final ka3 a;
    public final Function1 b;
    public final u2d c;
    public final boolean d;

    public ah4(ka3 ka3Var, u2d u2dVar, Function1 function1, boolean z) {
        this.a = ka3Var;
        this.b = function1;
        this.c = u2dVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah4)) {
            return false;
        }
        ah4 ah4Var = (ah4) obj;
        return this.a.equals(ah4Var.a) && this.b.equals(ah4Var.b) && Intrinsics.f(this.c, ah4Var.c) && this.d == ah4Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChangeSize(alignment=");
        sb.append(this.a);
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", animationSpec=");
        sb.append(this.c);
        sb.append(", clip=");
        return fbu.n(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
