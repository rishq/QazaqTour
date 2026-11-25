package defpackage;

import com.alltrails.alltrails.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c9e {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final cpy m;
    public final boolean n;

    public c9e(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        cpy apyVar;
        d6e.z(str, str2, str5, str9);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        if (str7 == null || StringsKt.T(str7) || str8 == null || StringsKt.T(str8)) {
            apyVar = (str7 == null || StringsKt.T(str7)) ? null : new apy(str7);
        } else {
            apyVar = new uoy(R.string.user_name_first_last, (cpy[]) Arrays.copyOf(new cpy[]{new apy(str7), new apy(str8)}, 2));
        }
        this.m = apyVar;
        this.n = str11 != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c9e)) {
            return false;
        }
        c9e c9eVar = (c9e) obj;
        return Intrinsics.f(this.a, c9eVar.a) && Intrinsics.f(this.b, c9eVar.b) && Intrinsics.f(this.c, c9eVar.c) && Intrinsics.f(this.d, c9eVar.d) && Intrinsics.f(this.e, c9eVar.e) && Intrinsics.f(this.f, c9eVar.f) && Intrinsics.f(this.g, c9eVar.g) && Intrinsics.f(this.h, c9eVar.h) && Intrinsics.f(this.i, c9eVar.i) && Intrinsics.f(this.j, c9eVar.j) && Intrinsics.f(this.k, c9eVar.k) && Intrinsics.f(this.l, c9eVar.l);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iA2 = fbu.a((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        int iHashCode2 = (iA2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iA3 = fbu.a((iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.i);
        String str6 = this.j;
        int iHashCode4 = (iA3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode5 = (iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.l;
        return iHashCode5 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("GalleryPhotoViewState(url=", this.a, ", thumbnailUrl=", this.b, ", thumbHash=");
        rr4.B(sbW, this.c, ", userProfileUrl=", this.d, ", date=");
        rr4.B(sbW, this.e, ", caption=", this.f, ", userFirstName=");
        rr4.B(sbW, this.g, ", userLastName=", this.h, ", photoId=");
        rr4.B(sbW, this.i, ", userId=", this.j, ", trailSlug=");
        return rr4.r(sbW, this.k, ", trailId=", this.l, ")");
    }
}
