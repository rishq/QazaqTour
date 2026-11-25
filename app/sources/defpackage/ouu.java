package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ouu extends dvl {
    public final nuu a;

    public ouu(nuu nuuVar) {
        this.a = nuuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ouu.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.f(this.a, ((ouu) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SceneInfo(scene=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
