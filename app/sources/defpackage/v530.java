package defpackage;

import android.graphics.Rect;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v530 {
    public final fj3 a;
    public final float b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v530(Rect rect, float f) {
        this(new fj3(rect), f);
        rect.getClass();
    }

    public final Rect a() {
        fj3 fj3Var = this.a;
        fj3Var.getClass();
        return new Rect(fj3Var.a, fj3Var.b, fj3Var.c, fj3Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!v530.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        v530 v530Var = (v530) obj;
        return Intrinsics.f(this.a, v530Var.a) && this.b == v530Var.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WindowMetrics(_bounds=");
        sb.append(this.a);
        sb.append(", density=");
        return cy3.m(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public v530(fj3 fj3Var, float f) {
        this.a = fj3Var;
        this.b = f;
    }
}
