package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pen {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final float f;
    public final float g;

    public /* synthetic */ pen(int i, String str, String str2, String str3, float f, float f2, int i2) {
        this(i, str, str2, (i2 & 8) != 0 ? "" : str3, "", (i2 & 32) != 0 ? 0.0f : f, (i2 & 64) != 0 ? 0.0f : f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pen)) {
            return false;
        }
        pen penVar = (pen) obj;
        return this.a == penVar.a && Intrinsics.f(this.b, penVar.b) && Intrinsics.f(this.c, penVar.c) && Intrinsics.f(this.d, penVar.d) && Intrinsics.f(this.e, penVar.e) && Float.compare(this.f, penVar.f) == 0 && Float.compare(this.g, penVar.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + h18.b(fbu.a(fbu.a(fbu.a(fbu.a(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), this.f, 31);
    }

    public final String toString() {
        StringBuilder sbM = yjx.m(this.a, "NullStateModel(iconResourceId=", ", title=", this.b, ", message=");
        rr4.B(sbM, this.c, ", mainButtonText=", this.d, ", secondaryButtonText=");
        sbM.append(this.e);
        sbM.append(", topSpacingMargin=");
        sbM.append(this.f);
        sbM.append(", bottomSpacingMargin=");
        return cy3.g(this.g, ")", sbM);
    }

    public pen(int i, String str, String str2, String str3, String str4, float f, float f2) {
        d6e.z(str, str2, str3, str4);
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.g = f2;
    }
}
