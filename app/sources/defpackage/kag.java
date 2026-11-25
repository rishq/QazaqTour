package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kag {
    public final String a;
    public final String b;
    public final Map c;

    /* JADX WARN: Illegal instructions before constructor call */
    public kag(String str, String str2, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this(str, str2, aaaVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kag)) {
            return false;
        }
        kag kagVar = (kag) obj;
        return Intrinsics.f(this.a, kagVar.a) && Intrinsics.f(this.b, kagVar.b) && Intrinsics.f(this.c, kagVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Identity(userId=");
        sb.append((Object) this.a);
        sb.append(", deviceId=");
        sb.append((Object) this.b);
        sb.append(", userProperties=");
        return fbu.m(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public kag(String str, String str2, Map map) {
        map.getClass();
        this.a = str;
        this.b = str2;
        this.c = map;
    }
}
