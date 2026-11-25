package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class khu {
    public static final jhu Companion = new jhu();
    public final String a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public /* synthetic */ khu(int i, String str, long j, String str2, String str3, String str4, String str5, String str6) {
        if (127 != (i & ModuleDescriptor.MODULE_VERSION)) {
            waj.j0(i, ModuleDescriptor.MODULE_VERSION, ihu.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof khu)) {
            return false;
        }
        khu khuVar = (khu) obj;
        return Intrinsics.f(this.a, khuVar.a) && this.b == khuVar.b && Intrinsics.f(this.c, khuVar.c) && Intrinsics.f(this.d, khuVar.d) && Intrinsics.f(this.e, khuVar.e) && Intrinsics.f(this.f, khuVar.f) && Intrinsics.f(this.g, khuVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(fbu.a(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        String str = this.g;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "SaveEventRequest(title=", this.a, ", mapId=");
        rr4.B(sbT, ", mapType=", this.c, ", scheduledDate=", this.d);
        rr4.B(sbT, ", scheduledTime=", this.e, ", timeZone=", this.f);
        return u.q(sbT, ", notes=", this.g, ")");
    }

    public khu(long j, String str, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }
}
