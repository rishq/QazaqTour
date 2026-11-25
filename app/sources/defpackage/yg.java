package defpackage;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yg implements zg {
    public final String a;
    public final String b;

    public yg(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.zg
    public final Object a(Context context) {
        context.getClass();
        pcg pcgVar = new pcg(context);
        pcgVar.c = this.a;
        String str = this.b;
        pcgVar.g = str;
        pcgVar.d(str);
        return pcgVar.a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yg)) {
            return false;
        }
        yg ygVar = (yg) obj;
        return Intrinsics.f(this.a, ygVar.a) && Intrinsics.f(this.b, ygVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.k("Remote(url=", this.a, ", cacheKey=", this.b, ")");
    }
}
