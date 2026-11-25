package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ji8 {
    public final xi8 a;
    public final Map b;
    public final LinkedHashMap c;
    public final hk8 d;

    public ji8(xi8 xi8Var, Map map, LinkedHashMap linkedHashMap, hk8 hk8Var) {
        map.getClass();
        hk8Var.getClass();
        this.a = xi8Var;
        this.b = map;
        this.c = linkedHashMap;
        this.d = hk8Var;
    }

    public final Long a(String str) {
        String strB = b(str);
        if (strB != null) {
            return StringsKt.p0(10, strB);
        }
        return null;
    }

    public final String b(String str) {
        str.getClass();
        String str2 = (String) this.b.get(str);
        return str2 == null ? (String) this.c.get(str) : str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji8)) {
            return false;
        }
        ji8 ji8Var = (ji8) obj;
        return this.a.equals(ji8Var.a) && Intrinsics.f(this.b, ji8Var.b) && this.c.equals(ji8Var.c) && Intrinsics.f(this.d, ji8Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + yjx.a(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "DeepLinkMatch(path=" + this.a + ", pathValues=" + this.b + ", parameters=" + this.c + ", originalUri=" + this.d + ")";
    }
}
