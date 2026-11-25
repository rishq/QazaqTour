package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fp6 {
    private final String isoCode;
    private final int localId;
    private final String name;

    public fp6(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.localId = i;
        this.name = str;
        this.isoCode = str2;
    }

    public static /* synthetic */ fp6 copy$default(fp6 fp6Var, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = fp6Var.localId;
        }
        if ((i2 & 2) != 0) {
            str = fp6Var.name;
        }
        if ((i2 & 4) != 0) {
            str2 = fp6Var.isoCode;
        }
        return fp6Var.copy(i, str, str2);
    }

    public final int component1() {
        return this.localId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.isoCode;
    }

    public final fp6 copy(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        return new fp6(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fp6)) {
            return false;
        }
        fp6 fp6Var = (fp6) obj;
        return this.localId == fp6Var.localId && Intrinsics.f(this.name, fp6Var.name) && Intrinsics.f(this.isoCode, fp6Var.isoCode);
    }

    public final String getIsoCode() {
        return this.isoCode;
    }

    public final int getLocalId() {
        return this.localId;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.isoCode.hashCode() + fbu.a(Integer.hashCode(this.localId) * 31, 31, this.name);
    }

    public String toString() {
        int i = this.localId;
        String str = this.name;
        return u.p(yjx.m(i, "Country(localId=", ", name=", str, ", isoCode="), this.isoCode, ")");
    }

    public /* synthetic */ fp6(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, str, str2);
    }
}
