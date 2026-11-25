package defpackage;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class nwa {
    public final JSONObject a;
    public final String b;
    public final String c;

    public nwa(JSONObject jSONObject, String str, String str2) {
        this.a = jSONObject;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nwa)) {
            return false;
        }
        nwa nwaVar = (nwa) obj;
        return Intrinsics.f(this.a, nwaVar.a) && Intrinsics.f(this.b, nwaVar.b) && Intrinsics.f(this.c, nwaVar.c);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.a;
        int iHashCode = (jSONObject != null ? jSONObject.hashCode() : 0) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Event(userData=");
        sb.append(this.a);
        sb.append(", chatterTranscript=");
        sb.append(this.b);
        sb.append(", eventName=");
        return u.p(sb, this.c, ")");
    }
}
