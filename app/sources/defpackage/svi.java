package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class svi implements v13 {
    public final ZonedDateTime b;

    public svi(ZonedDateTime zonedDateTime) {
        zonedDateTime.getClass();
        this.b = zonedDateTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof svi) && Intrinsics.f(this.b, ((svi) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "FetchSunsetTimeSuccess(sunsetTime=" + this.b + ")";
    }
}
