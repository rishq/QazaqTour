package defpackage;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r3y {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public r3y() {
        String str;
        String strValueOf;
        String str2;
        String str3 = "";
        String str4 = Build.VERSION.BASE_OS;
        str4.getClass();
        try {
            str = Build.VERSION.RELEASE;
            str.getClass();
        } catch (Throwable unused) {
            str = "";
        }
        try {
            strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        } catch (Throwable unused2) {
            strValueOf = "";
        }
        try {
            str2 = Build.MANUFACTURER;
            str2.getClass();
        } catch (Throwable unused3) {
            str2 = "";
        }
        try {
            String str5 = Build.MODEL;
            str5.getClass();
            str3 = str5;
        } catch (Throwable unused4) {
        }
        strValueOf.getClass();
        this.a = "android";
        this.b = "linux";
        this.c = str4;
        this.d = str;
        this.e = strValueOf;
        this.f = str2;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3y)) {
            return false;
        }
        r3y r3yVar = (r3y) obj;
        return Intrinsics.f(this.a, r3yVar.a) && Intrinsics.f(this.b, r3yVar.b) && Intrinsics.f(this.c, r3yVar.c) && Intrinsics.f(this.d, r3yVar.d) && Intrinsics.f(this.e, r3yVar.e) && Intrinsics.f(this.f, r3yVar.f) && Intrinsics.f(this.g, r3yVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SystemInfo(osName=", this.a, ", osType=", this.b, ", osBuild=");
        rr4.B(sbW, this.c, ", osVersion=", this.d, ", androidOsApiLevel=");
        rr4.B(sbW, this.e, ", deviceManufacturer=", this.f, ", deviceModel=");
        return u.p(sbW, this.g, ")");
    }
}
