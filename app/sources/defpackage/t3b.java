package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t3b {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final ArrayList e;
    public final int f;

    public t3b(String str, String str2, String str3, String str4, ArrayList arrayList, int i) {
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = arrayList;
        this.f = i;
    }

    public final nfx a() {
        List list = djk.a;
        String str = this.b;
        String strM0 = StringsKt.m0('/', str, "");
        String strI0 = StringsKt.i0('/', str, "");
        if (StringsKt.T(strM0) || StringsKt.T(strI0)) {
            return null;
        }
        return new nfx(strM0, strI0);
    }

    public final boolean b() {
        return !this.e.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t3b)) {
            return false;
        }
        t3b t3bVar = (t3b) obj;
        return this.a.equals(t3bVar.a) && this.b.equals(t3bVar.b) && Intrinsics.f(this.c, t3bVar.c) && Intrinsics.f(this.d, t3bVar.d) && this.e.equals(t3bVar.e) && this.f == t3bVar.f;
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Integer.hashCode(this.f) + jwo.c(this.e, fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Expectation(layerUid=", this.a, ", expectedOwnerAndId=", this.b, ", defaultOwnerAndId=");
        rr4.B(sbW, this.c, ", expectedCacheFileName=", this.d, ", cachedFileNames=");
        sbW.append(this.e);
        sbW.append(", stylePackCount=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
