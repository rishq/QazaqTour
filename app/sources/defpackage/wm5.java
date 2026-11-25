package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wm5 implements ec20 {
    public final Function1 a;

    public wm5(Function1 function1) {
        this.a = function1;
    }

    @Override // defpackage.ec20
    public final Object a(q2q q2qVar) {
        return this.a.invoke(q2qVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wm5) && this.a.equals(((wm5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
