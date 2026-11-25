package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fct implements Serializable {
    public final Throwable b;

    public fct(Throwable th) {
        th.getClass();
        this.b = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fct) {
            return Intrinsics.f(this.b, ((fct) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
