package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tzr {
    public final ubd a;
    public final ubd b;

    public tzr(ubd ubdVar, ubd ubdVar2) {
        ubdVar2.getClass();
        this.a = ubdVar;
        this.b = ubdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tzr)) {
            return false;
        }
        tzr tzrVar = (tzr) obj;
        return this.a.equals(tzrVar.a) && Intrinsics.f(this.b, tzrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ray(origin=" + this.a + ", direction=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
