package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pf3 {
    public final rwv a;

    public /* synthetic */ pf3(ejs ejsVar) {
        this.a = ejsVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pf3) {
            return Intrinsics.f(this.a, ((pf3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        rwv rwvVar = this.a;
        if (rwvVar == null) {
            return 0;
        }
        return rwvVar.hashCode();
    }

    public final String toString() {
        return "BlurredEdgeTreatment(shape=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
