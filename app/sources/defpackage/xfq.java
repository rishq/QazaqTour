package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xfq {
    public final kfq a;

    public xfq(boolean z) {
        this(null, new kfq(z));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xfq) {
            return Intrinsics.f(this.a, ((xfq) obj).a) && Intrinsics.f(null, null);
        }
        return false;
    }

    public final int hashCode() {
        int i = 0 * 31;
        kfq kfqVar = this.a;
        return i + (kfqVar != null ? kfqVar.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + ((Object) null) + ", paragraphSyle=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public xfq(hzg hzgVar, kfq kfqVar) {
        this.a = kfqVar;
    }
}
