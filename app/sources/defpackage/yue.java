package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yue implements zue {
    public final String a;
    public final jt7 b;
    public final int c;

    public yue(String str, jt7 jt7Var, int i) {
        str.getClass();
        this.a = str;
        this.b = jt7Var;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yue)) {
            return false;
        }
        yue yueVar = (yue) obj;
        return Intrinsics.f(this.a, yueVar.a) && this.b == yueVar.b && this.c == yueVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(imageUrl=");
        sb.append(this.a);
        sb.append(", routeStaticImageType=");
        sb.append(this.b);
        sb.append(", photoCount=");
        return d6e.q(sb, ")", this.c);
    }
}
