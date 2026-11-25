package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ygk {
    public static final byte i;
    public final String a;
    public final int b;
    public final t7g c;
    public final lg3 d;
    public final lg3 e;
    public final List f;
    public final h9g g;
    public final ml9 h;

    static {
        ml9 ml9Var = ml9.b;
        i = (byte) 8;
    }

    public ygk(String str, int i2, t7g t7gVar, lg3 lg3Var, lg3 lg3Var2, List list, h9g h9gVar, ml9 ml9Var) {
        str.getClass();
        t7gVar.getClass();
        list.getClass();
        h9gVar.getClass();
        this.a = str;
        this.b = i2;
        this.c = t7gVar;
        this.d = lg3Var;
        this.e = lg3Var2;
        this.f = list;
        this.g = h9gVar;
        this.h = ml9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ygk)) {
            return false;
        }
        ygk ygkVar = (ygk) obj;
        return Intrinsics.f(this.a, ygkVar.a) && this.b == ygkVar.b && Intrinsics.f(this.c, ygkVar.c) && this.d.equals(ygkVar.d) && this.e.equals(ygkVar.e) && Intrinsics.f(this.f, ygkVar.f) && Intrinsics.f(this.g, ygkVar.g) && this.h.equals(ygkVar.h);
    }

    public final int hashCode() {
        return (this.h.a.hashCode() + ((this.g.a.hashCode() + fbu.b((this.e.a.hashCode() + ((this.d.a.hashCode() + ((this.c.a.hashCode() + d6e.a(this.b, this.a.hashCode() * 31, 31)) * 31)) * 31)) * 31, 31, this.f)) * 31)) * 31;
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.b, "MapboxIconProperties(imageId=", this.a, ", imageResId=", ", iconAnchor=");
        sbS.append(this.c);
        sbS.append(", iconAllowOverlap=");
        sbS.append(this.d);
        sbS.append(", iconIgnorePlacement=");
        sbS.append(this.e);
        sbS.append(", iconOffset=");
        sbS.append(this.f);
        sbS.append(", iconTextFit=");
        sbS.append(this.g);
        sbS.append(", iconTextFitPadding=");
        sbS.append(this.h);
        sbS.append(", iconSize=null)");
        return sbS.toString();
    }
}
