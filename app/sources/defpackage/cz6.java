package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cz6 extends e78 {
    public final yy d;

    public cz6(ia3 ia3Var) {
        this.d = ia3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cz6) && Intrinsics.f(this.d, ((cz6) obj).d);
    }

    @Override // defpackage.e78
    public final int f(int i, int i2, huh huhVar, jdq jdqVar, int i3) {
        return ((ia3) this.d).a(i2, i, huhVar);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
