package defpackage;

import java.time.LocalTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ns6 implements ps6 {
    public final LocalTime a;

    public ns6(LocalTime localTime) {
        localTime.getClass();
        this.a = localTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ns6) && Intrinsics.f(this.a, ((ns6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TimeChanged(value=" + this.a + ")";
    }
}
