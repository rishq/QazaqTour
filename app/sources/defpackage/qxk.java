package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qxk implements sxk {
    public final Uri a;
    public final hi6 b;
    public final d2w c;
    public final String d;

    public qxk(Uri uri, hi6 hi6Var, d2w d2wVar, String str) {
        uri.getClass();
        hi6Var.getClass();
        d2wVar.getClass();
        this.a = uri;
        this.b = hi6Var;
        this.c = d2wVar;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qxk)) {
            return false;
        }
        qxk qxkVar = (qxk) obj;
        return Intrinsics.f(this.a, qxkVar.a) && this.b == qxkVar.b && this.c == qxkVar.c && Intrinsics.f(this.d, qxkVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ShareUri(uri=" + this.a + ", contentType=" + this.b + ", shareProvider=" + this.c + ", body=" + this.d + ")";
    }
}
