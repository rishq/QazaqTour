package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pag {
    public final Object a;

    public /* synthetic */ pag(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pag) {
            return Intrinsics.f(this.a, ((pag) obj).a);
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
        return cy3.l("Pending(value=", this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
