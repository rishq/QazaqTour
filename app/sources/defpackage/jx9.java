package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jx9 implements ec20 {
    public final uhl a;

    public jx9(uhl uhlVar) {
        this.a = uhlVar;
    }

    @Override // defpackage.ec20
    public final Object a(q2q q2qVar) {
        return ((nqw) this.a).getValue();
    }

    public final uhl b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jx9) && this.a == ((jx9) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
