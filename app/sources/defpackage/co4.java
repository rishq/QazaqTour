package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class co4 {
    public final String a;
    public final vie b;
    public final ArrayList c;

    public co4(String str, vie vieVar, ArrayList arrayList) {
        str.getClass();
        this.a = str;
        this.b = vieVar;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof co4)) {
            return false;
        }
        co4 co4Var = (co4) obj;
        return Intrinsics.f(this.a, co4Var.a) && this.b.equals(co4Var.b) && this.c.equals(co4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jwo.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String strH = sm30.H(this.a);
        StringBuilder sb = new StringBuilder("Parent(title=");
        sb.append(strH);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", childCanonicalIds=");
        return jwo.k(")", sb, this.c);
    }
}
