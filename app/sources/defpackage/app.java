package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class app {
    public final String a;
    public final String b;
    public final int c;
    public final List d;
    public final Integer e;
    public final Integer f;

    public app(String str, String str2, int i, List list, Integer num, Integer num2) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = list;
        this.e = num;
        this.f = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof app)) {
            return false;
        }
        app appVar = (app) obj;
        return Intrinsics.f(this.a, appVar.a) && Intrinsics.f(this.b, appVar.b) && this.c == appVar.c && Intrinsics.f(this.d, appVar.d) && Intrinsics.f(this.e, appVar.e) && Intrinsics.f(this.f, appVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = fbu.b(d6e.a(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.d);
        Integer num = this.e;
        int iHashCode2 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ParsedSourceLayer(sourceLayer=", this.a, ", sourceKey=", this.b, ", layerCount=");
        sbW.append(this.c);
        sbW.append(", layerTypes=");
        sbW.append(this.d);
        sbW.append(", minZoom=");
        sbW.append(this.e);
        sbW.append(", maxZoom=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
