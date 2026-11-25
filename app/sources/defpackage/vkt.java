package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vkt {
    public final CharSequence a;
    public final CharSequence b;
    public final String c;
    public final String d;
    public final boolean e;
    public final b610 f;
    public final boolean g;
    public final CharSequence h;
    public final String i;
    public final int j;
    public final int k;
    public final int l;

    public vkt(CharSequence charSequence, CharSequence charSequence2, String str, String str2, boolean z, b610 b610Var, boolean z2) {
        int i;
        b610Var.getClass();
        this.a = charSequence;
        this.b = charSequence2;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = b610Var;
        this.g = z2;
        int[] iArr = ukt.a;
        int i2 = iArr[b610Var.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                k530.a();
                throw null;
            }
            charSequence = charSequence2;
        }
        this.h = charSequence;
        int i3 = iArr[b610Var.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                k530.a();
                throw null;
            }
            str = str2;
        }
        this.i = str;
        this.j = z0v.R(z);
        this.k = z0v.R(z2);
        int i4 = iArr[b610Var.ordinal()];
        if (i4 == 1) {
            i = R.drawable.ic_denali_translation;
        } else {
            if (i4 != 2) {
                k530.a();
                throw null;
            }
            i = R.drawable.ic_denali_translation_subtle;
        }
        this.l = i;
    }

    public static vkt a(vkt vktVar, String str, CharSequence charSequence, String str2, b610 b610Var, boolean z, int i) {
        CharSequence charSequence2 = str;
        if ((i & 1) != 0) {
            charSequence2 = vktVar.a;
        }
        CharSequence charSequence3 = charSequence2;
        if ((i & 2) != 0) {
            charSequence = vktVar.b;
        }
        CharSequence charSequence4 = charSequence;
        if ((i & 8) != 0) {
            str2 = vktVar.c;
        }
        String str3 = str2;
        String str4 = vktVar.d;
        boolean z2 = vktVar.e;
        if ((i & 64) != 0) {
            b610Var = vktVar.f;
        }
        b610 b610Var2 = b610Var;
        if ((i & 128) != 0) {
            z = vktVar.g;
        }
        b610Var2.getClass();
        return new vkt(charSequence3, charSequence4, str3, str4, z2, b610Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vkt)) {
            return false;
        }
        vkt vktVar = (vkt) obj;
        return this.a.equals(vktVar.a) && Intrinsics.f(this.b, vktVar.b) && this.c.equals(vktVar.c) && this.d.equals(vktVar.d) && this.e == vktVar.e && this.f == vktVar.f && this.g == vktVar.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        CharSequence charSequence = this.b;
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + jg3.b(fbu.a(fbu.a((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 961, 31, this.c), 31, this.d), 31, this.e)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewItemCommentState(commentOriginal=");
        sb.append((Object) this.a);
        sb.append(", commentTranslated=");
        sb.append((Object) this.b);
        sb.append(", commentHtml=null, replyOriginalText=");
        rr4.B(sb, this.c, ", replyTranslatedText=", this.d, ", isTranslatable=");
        sb.append(this.e);
        sb.append(", translationMode=");
        sb.append(this.f);
        sb.append(", isLoading=");
        return u.m(")", sb, this.g);
    }
}
