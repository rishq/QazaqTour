package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tsa {
    public final int a;
    public final int b;
    public final long c;
    public final pl40 d;
    public final String e;
    public final s93 f;
    public final boolean g;
    public final boolean h;

    public tsa(int i, int i2, long j, pl40 pl40Var, String str, s93 s93Var, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = pl40Var;
        this.e = str;
        this.f = s93Var;
        this.g = z;
        this.h = z2;
    }

    public final s93 a() {
        return this.f;
    }

    public final boolean b() {
        return this.g;
    }

    public final boolean c() {
        return this.h;
    }

    public final long d() {
        return this.c;
    }

    public final int e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tsa) {
            tsa tsaVar = (tsa) obj;
            if (this.a == tsaVar.a && this.b == tsaVar.b && this.c == tsaVar.c && this.d == tsaVar.d && this.e.equals(tsaVar.e) && Intrinsics.f(this.f, tsaVar.f) && this.g == tsaVar.g && this.h == tsaVar.h) {
                return true;
            }
        }
        return false;
    }

    public final pl40 f() {
        return this.d;
    }

    public final String g() {
        return this.e;
    }

    public final int hashCode() {
        int iA = fbu.a((this.d.hashCode() + u.b(d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c)) * 31, 31, this.e);
        s93 s93Var = this.f;
        return Boolean.hashCode(this.h) + jg3.b((iA + (s93Var == null ? 0 : s93Var.hashCode())) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "DeviceInfo(playApiVersion=", ", playApiStatus=", ", memoryFree=");
        sbS.append(this.c);
        sbS.append(", powerState=");
        sbS.append(this.d);
        sbS.append(", providerStatuses=");
        sbS.append(this.e);
        sbS.append(", batteryState=");
        sbS.append(this.f);
        hza.k(", connectivityNetwork=", ", connectivityWifiPresent=", sbS, this.g, this.h);
        sbS.append(")");
        return sbS.toString();
    }
}
