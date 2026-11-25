package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gct implements Serializable {
    public static final ect c = new ect(null);
    public final Object b;

    public /* synthetic */ gct(Object obj) {
        this.b = obj;
    }

    public static final /* synthetic */ gct a(Object obj) {
        return new gct(obj);
    }

    public static final Throwable b(Object obj) {
        if (obj instanceof fct) {
            return ((fct) obj).b;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gct) {
            return Intrinsics.f(this.b, ((gct) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.b;
        return obj instanceof fct ? ((fct) obj).toString() : cy3.l("Success(", obj, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
