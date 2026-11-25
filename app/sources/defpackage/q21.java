package defpackage;

import android.os.Build;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q21 {
    public final String a;
    public final String b;
    public final String c;
    public final nar d;
    public final ArrayList e;

    public q21(String str, String str2, String str3, nar narVar, ArrayList arrayList) {
        d6e.z(str, str2, str3, Build.MANUFACTURER);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = narVar;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q21)) {
            return false;
        }
        q21 q21Var = (q21) obj;
        if (!Intrinsics.f(this.a, q21Var.a) || !Intrinsics.f(this.b, q21Var.b) || !Intrinsics.f(this.c, q21Var.c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return Intrinsics.f(str, str) && this.d.equals(q21Var.d) && this.e.equals(q21Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
