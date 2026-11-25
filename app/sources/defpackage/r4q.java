package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r4q implements u4q {
    public final long a;
    public final String b;
    public final String c;
    public final Uri d;
    public final boolean e;
    public final boolean f;

    public r4q(long j, String str, String str2, Uri uri, boolean z, boolean z2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = uri;
        this.e = z;
        this.f = z2;
    }

    public static r4q a(r4q r4qVar, String str, Uri uri, boolean z, boolean z2, int i) {
        long j = r4qVar.a;
        if ((i & 2) != 0) {
            str = r4qVar.b;
        }
        String str2 = str;
        String str3 = r4qVar.c;
        if ((i & 8) != 0) {
            uri = r4qVar.d;
        }
        Uri uri2 = uri;
        if ((i & 16) != 0) {
            z = r4qVar.e;
        }
        boolean z3 = z;
        if ((i & 32) != 0) {
            z2 = r4qVar.f;
        }
        r4qVar.getClass();
        str2.getClass();
        return new r4q(j, str2, str3, uri2, z3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r4q) {
            r4q r4qVar = (r4q) obj;
            if (this.a == r4qVar.a && Intrinsics.f(this.b, r4qVar.b) && this.c.equals(r4qVar.c) && Intrinsics.f(this.d, r4qVar.d) && this.e == r4qVar.e && this.f == r4qVar.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        Uri uri = this.d;
        return Boolean.hashCode(this.f) + jg3.b((iA + (uri == null ? 0 : uri.hashCode())) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Edit(petId=", x3q.a(this.a), ", name=", this.b, ", photoUrl=");
        sbW.append(this.c);
        sbW.append(", photoUri=");
        sbW.append(this.d);
        sbW.append(", isSubmitting=");
        return rr4.m(", isDeleting=", ")", sbW, this.e, this.f);
    }
}
