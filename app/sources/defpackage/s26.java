package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s26 {
    public static final s26 e;
    public static final s26 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        zl4 zl4Var = zl4.r;
        zl4 zl4Var2 = zl4.s;
        zl4 zl4Var3 = zl4.t;
        zl4 zl4Var4 = zl4.l;
        zl4 zl4Var5 = zl4.n;
        zl4 zl4Var6 = zl4.m;
        zl4 zl4Var7 = zl4.o;
        zl4 zl4Var8 = zl4.q;
        zl4 zl4Var9 = zl4.p;
        zl4[] zl4VarArr = {zl4Var, zl4Var2, zl4Var3, zl4Var4, zl4Var5, zl4Var6, zl4Var7, zl4Var8, zl4Var9};
        zl4[] zl4VarArr2 = {zl4Var, zl4Var2, zl4Var3, zl4Var4, zl4Var5, zl4Var6, zl4Var7, zl4Var8, zl4Var9, zl4.j, zl4.k, zl4.h, zl4.i, zl4.f, zl4.g, zl4.e};
        b51 b51Var = new b51();
        b51Var.b((zl4[]) Arrays.copyOf(zl4VarArr, 9));
        zvy zvyVar = zvy.TLS_1_3;
        zvy zvyVar2 = zvy.TLS_1_2;
        b51Var.e(zvyVar, zvyVar2);
        b51Var.b = true;
        b51Var.a();
        b51 b51Var2 = new b51();
        b51Var2.b((zl4[]) Arrays.copyOf(zl4VarArr2, 16));
        b51Var2.e(zvyVar, zvyVar2);
        b51Var2.b = true;
        e = b51Var2.a();
        b51 b51Var3 = new b51();
        b51Var3.b((zl4[]) Arrays.copyOf(zl4VarArr2, 16));
        b51Var3.e(zvyVar, zvyVar2, zvy.TLS_1_1, zvy.TLS_1_0);
        b51Var3.b = true;
        b51Var3.a();
        f = new s26(false, false, null, null);
    }

    public s26(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(zl4.b.t(str));
        }
        return CollectionsKt.M0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            iml imlVar = iml.b;
            imlVar.getClass();
            if (!ua20.j(strArr, enabledProtocols, imlVar)) {
                return false;
            }
        }
        String[] strArr2 = this.c;
        return strArr2 == null || ua20.j(strArr2, sSLSocket.getEnabledCipherSuites(), zl4.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            zvy.Companion.getClass();
            arrayList.add(yvy.a(str));
        }
        return CollectionsKt.M0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s26)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        s26 s26Var = (s26) obj;
        boolean z = s26Var.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, s26Var.c) && Arrays.equals(this.d, s26Var.d) && this.b == s26Var.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(Objects.toString(a(), "[all enabled]"));
        sb.append(", tlsVersions=");
        sb.append(Objects.toString(c(), "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        return fbu.n(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
