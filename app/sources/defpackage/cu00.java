package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cu00 {
    public final String a;
    public final String b;
    public final Instant c;

    public cu00(String str, String str2, Instant instant) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu00)) {
            return false;
        }
        cu00 cu00Var = (cu00) obj;
        return Intrinsics.f(this.a, cu00Var.a) && Intrinsics.f(this.b, cu00Var.b) && Intrinsics.f(this.c, cu00Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Instant instant = this.c;
        return iHashCode2 + (instant != null ? instant.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TripAssistantHistoryItem(taskId=", this.a, ", tripName=", this.b, ", createdAt=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
