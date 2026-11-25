package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w4c {
    public final String a;
    public final String b;
    public final String c;
    public final Map d;

    public w4c(String str, String str2, String str3, Map map) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w4c)) {
            return false;
        }
        w4c w4cVar = (w4c) obj;
        return Intrinsics.f(this.a, w4cVar.a) && Intrinsics.f(this.b, w4cVar.b) && Intrinsics.f(this.c, w4cVar.c) && Intrinsics.f(this.d, w4cVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map map = this.d;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exposure(flagKey=");
        sb.append(this.a);
        sb.append(", variant=");
        sb.append(this.b);
        sb.append(", experimentKey=");
        sb.append(this.c);
        sb.append(", metadata=");
        return fbu.m(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
