package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dz6 extends e78 {
    public final ja3 d;

    public dz6(ja3 ja3Var) {
        this.d = ja3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dz6) && Intrinsics.f(this.d, ((dz6) obj).d);
    }

    @Override // defpackage.e78
    public final int f(int i, int i2, huh huhVar, jdq jdqVar, int i3) {
        return this.d.a(i2, i);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
