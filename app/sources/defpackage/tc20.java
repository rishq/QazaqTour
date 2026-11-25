package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tc20 {
    public final String a;
    public final Object b;
    public final String c;
    public final String d;
    public final Map e;

    public tc20(String str, Object obj, String str2, String str3, Map map) {
        this.a = str;
        this.b = obj;
        this.c = str2;
        this.d = str3;
        this.e = map;
    }

    public final boolean a() {
        return this.d == null && this.a == null && this.b == null && this.c == null && this.e == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc20)) {
            return false;
        }
        tc20 tc20Var = (tc20) obj;
        return Intrinsics.f(this.a, tc20Var.a) && Intrinsics.f(this.b, tc20Var.b) && Intrinsics.f(this.c, tc20Var.c) && Intrinsics.f(this.d, tc20Var.d) && Intrinsics.f(this.e, tc20Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.b;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map map = this.e;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Variant(value=");
        sb.append(this.a);
        sb.append(", payload=");
        sb.append(this.b);
        sb.append(", expKey=");
        sb.append(this.c);
        sb.append(", key=");
        sb.append(this.d);
        sb.append(", metadata=");
        return fbu.m(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public /* synthetic */ tc20() {
        this(null, null, null, null, null);
    }
}
