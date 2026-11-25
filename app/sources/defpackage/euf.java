package defpackage;

import io.ktor.sse.ServerSentEventKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class euf {
    public final long a;
    public final String b;
    public final String c;
    public final String d;

    public euf(long j, String str, String str2, String str3) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final String a() {
        String strB0 = CollectionsKt.b0(w52.v(new String[]{this.b, this.c}), ServerSentEventKt.SPACE, null, null, null, 62);
        if (StringsKt.T(strB0)) {
            strB0 = null;
        }
        return (strB0 == null && (strB0 = this.d) == null) ? String.valueOf(this.a) : strB0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof euf)) {
            return false;
        }
        euf eufVar = (euf) obj;
        return w30.b(this.a, eufVar.a) && Intrinsics.f(this.b, eufVar.b) && Intrinsics.f(this.c, eufVar.c) && Intrinsics.f(this.d, eufVar.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return rr4.r(rr4.w("HikeTogetherUser(id=", w30.c(this.a), ", firstName=", this.b, ", lastName="), this.c, ", slug=", this.d, ")");
    }
}
