package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sh4 {
    public static final rh4 b = new rh4();
    public final Object a;

    public /* synthetic */ sh4(Object obj) {
        this.a = obj;
    }

    public static final Throwable a(Object obj) {
        qh4 qh4Var = obj instanceof qh4 ? (qh4) obj : null;
        if (qh4Var != null) {
            return qh4Var.a;
        }
        return null;
    }

    public static final Object b(Object obj) {
        if (obj instanceof rh4) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sh4) {
            return Intrinsics.f(this.a, ((sh4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        return obj instanceof qh4 ? ((qh4) obj).toString() : cy3.l("Value(", obj, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
