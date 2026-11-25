package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class owa {
    public final String a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final Map e;

    public owa(String str, Map map, Map map2, Map map3, Map map4) {
        str.getClass();
        this.a = str;
        this.b = map;
        this.c = map2;
        this.d = map3;
        this.e = map4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof owa)) {
            return false;
        }
        owa owaVar = (owa) obj;
        return Intrinsics.f(this.a, owaVar.a) && Intrinsics.f(this.b, owaVar.b) && Intrinsics.f(this.c, owaVar.c) && Intrinsics.f(this.d, owaVar.d) && Intrinsics.f(this.e, owaVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.c;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map map3 = this.d;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map map4 = this.e;
        return iHashCode4 + (map4 != null ? map4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Event(eventType=");
        sb.append(this.a);
        sb.append(", eventProperties=");
        sb.append(this.b);
        sb.append(", userProperties=");
        sb.append(this.c);
        sb.append(", groups=");
        sb.append(this.d);
        sb.append(", groupProperties=");
        return fbu.m(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
