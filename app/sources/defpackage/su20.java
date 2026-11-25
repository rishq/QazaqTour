package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class su20 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final b610 f;
    public final boolean g;
    public final String h;
    public final int i;
    public final String j;
    public final int k;
    public final int l;
    public final boolean m;
    public final int n;
    public final int o;

    public su20(String str, String str2, String str3, String str4, boolean z, b610 b610Var, boolean z2) {
        int i;
        b610Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = b610Var;
        this.g = z2;
        int[] iArr = ru20.a;
        int i2 = iArr[b610Var.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                k530.a();
                throw null;
            }
            str = str2;
        }
        this.h = str;
        int i3 = 4;
        this.i = !z2 ? 0 : 4;
        int i4 = iArr[b610Var.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                k530.a();
                throw null;
            }
            str3 = str4;
        }
        this.j = str3;
        if (!q6c.r(str3)) {
            i3 = 8;
        } else if (!z2) {
            i3 = 0;
        }
        this.k = i3;
        this.l = z0v.R(z);
        this.m = !z2;
        this.n = z0v.R(z2);
        int i5 = iArr[b610Var.ordinal()];
        if (i5 == 1) {
            i = R.drawable.ic_denali_translation;
        } else {
            if (i5 != 2) {
                k530.a();
                throw null;
            }
            i = R.drawable.ic_denali_translation_subtle;
        }
        this.o = i;
    }

    public static su20 a(su20 su20Var, String str, String str2, String str3, String str4, b610 b610Var, boolean z, int i) {
        if ((i & 1) != 0) {
            str = su20Var.a;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = su20Var.b;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = su20Var.c;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = su20Var.d;
        }
        String str8 = str4;
        boolean z2 = su20Var.e;
        if ((i & 32) != 0) {
            b610Var = su20Var.f;
        }
        b610 b610Var2 = b610Var;
        if ((i & 64) != 0) {
            z = su20Var.g;
        }
        b610Var2.getClass();
        return new su20(str5, str6, str7, str8, z2, b610Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su20)) {
            return false;
        }
        su20 su20Var = (su20) obj;
        return this.a.equals(su20Var.a) && Intrinsics.f(this.b, su20Var.b) && Intrinsics.f(this.c, su20Var.c) && Intrinsics.f(this.d, su20Var.d) && this.e == su20Var.e && this.f == su20Var.f && this.g == su20Var.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + jg3.b((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.e)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("WaypointTextViewState(titleOriginal=", this.a, ", titleTranslated=", this.b, ", descriptionOriginal=");
        rr4.B(sbW, this.c, ", descriptionTranslated=", this.d, ", isTranslatable=");
        sbW.append(this.e);
        sbW.append(", translationMode=");
        sbW.append(this.f);
        sbW.append(", isLoading=");
        return u.m(")", sbW, this.g);
    }
}
