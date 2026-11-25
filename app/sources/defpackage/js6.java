package defpackage;

import java.time.LocalDate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class js6 implements ps6 {
    public final LocalDate a;

    public js6(LocalDate localDate) {
        localDate.getClass();
        this.a = localDate;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof js6) && Intrinsics.f(this.a, ((js6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DateChanged(value=" + this.a + ")";
    }
}
