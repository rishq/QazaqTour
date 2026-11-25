package defpackage;

import android.os.Build;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wp1 {
    public final String a;
    public final cdj b;
    public final q21 c;

    public wp1(String str, cdj cdjVar, q21 q21Var) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        cdjVar.getClass();
        this.a = str;
        this.b = cdjVar;
        this.c = q21Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wp1)) {
            return false;
        }
        wp1 wp1Var = (wp1) obj;
        if (!Intrinsics.f(this.a, wp1Var.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!Intrinsics.f(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return Intrinsics.f(str2, str2) && this.b == wp1Var.b && this.c.equals(wp1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + fbu.a((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 47594044) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=2.0.6, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + this.b + ", androidAppInfo=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
