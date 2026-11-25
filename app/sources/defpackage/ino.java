package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ino {
    public final fa00 a;
    public final ZonedDateTime b;
    public final qlo c;

    public ino(fa00 fa00Var, ZonedDateTime zonedDateTime, qlo qloVar) {
        zonedDateTime.getClass();
        this.a = fa00Var;
        this.b = zonedDateTime;
        this.c = qloVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ino)) {
            return false;
        }
        ino inoVar = (ino) obj;
        return Intrinsics.f(this.a, inoVar.a) && Intrinsics.f(this.b, inoVar.b) && this.c == inoVar.c;
    }

    public final int hashCode() {
        fa00 fa00Var = this.a;
        int iHashCode = (this.b.hashCode() + ((fa00Var == null ? 0 : Long.hashCode(fa00Var.a)) * 31)) * 31;
        qlo qloVar = this.c;
        return iHashCode + (qloVar != null ? qloVar.hashCode() : 0);
    }

    public final String toString() {
        return "WeatherSheetViewStateWrapper(trailId=" + this.a + ", selectedTime=" + this.b + ", appliedOverlay=" + this.c + ")";
    }
}
