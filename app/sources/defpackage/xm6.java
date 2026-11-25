package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xm6 {
    public final String a;
    public final Uri b;

    public xm6(Uri uri, String str) {
        str.getClass();
        uri.getClass();
        this.a = str;
        this.b = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xm6)) {
            return false;
        }
        xm6 xm6Var = (xm6) obj;
        return Intrinsics.f(this.a, xm6Var.a) && Intrinsics.f(this.b, xm6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CopyingVideoPick(clientUid=" + this.a + ", sourceUri=" + this.b + ")";
    }
}
