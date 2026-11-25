package defpackage;

import java.time.LocalDate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e1q implements f1q {
    public final LocalDate a;
    public final boolean b;

    public e1q(LocalDate localDate, boolean z) {
        localDate.getClass();
        this.a = localDate;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1q)) {
            return false;
        }
        e1q e1qVar = (e1q) obj;
        return Intrinsics.f(this.a, e1qVar.a) && this.b == e1qVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Day(date=" + this.a + ", isSelectable=" + this.b + ")";
    }
}
