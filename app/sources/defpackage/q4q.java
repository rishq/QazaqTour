package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q4q implements u4q {
    public final String a;
    public final Uri b;
    public final boolean c;
    public final boolean d;

    public q4q(String str, Uri uri, boolean z, boolean z2) {
        this.a = str;
        this.b = uri;
        this.c = z;
        this.d = z2;
    }

    public static q4q a(q4q q4qVar, String str, Uri uri, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            str = q4qVar.a;
        }
        if ((i & 2) != 0) {
            uri = q4qVar.b;
        }
        if ((i & 4) != 0) {
            z = q4qVar.c;
        }
        if ((i & 8) != 0) {
            z2 = q4qVar.d;
        }
        q4qVar.getClass();
        str.getClass();
        return new q4q(str, uri, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4q)) {
            return false;
        }
        q4q q4qVar = (q4q) obj;
        return Intrinsics.f(this.a, q4qVar.a) && Intrinsics.f(this.b, q4qVar.b) && this.c == q4qVar.c && this.d == q4qVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Boolean.hashCode(this.d) + jg3.b((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Create(name=");
        sb.append(this.a);
        sb.append(", photoUri=");
        sb.append(this.b);
        sb.append(", isSubmitting=");
        return rr4.m(", showNameAndPhotoError=", ")", sb, this.c, this.d);
    }

    public /* synthetic */ q4q() {
        this("", null, false, false);
    }
}
