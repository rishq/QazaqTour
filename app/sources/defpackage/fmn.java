package defpackage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fmn {
    public final File a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final xln e;
    public final u9w f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final Integer k;
    public final boolean l;

    public fmn(File file, boolean z, boolean z2, boolean z3, xln xlnVar, u9w u9wVar, boolean z4, boolean z5, boolean z6, boolean z7, Integer num, boolean z8) {
        this.a = file;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = xlnVar;
        this.f = u9wVar;
        this.g = z4;
        this.h = z5;
        this.i = z6;
        this.j = z7;
        this.k = num;
        this.l = z8;
    }

    public static fmn a(fmn fmnVar, File file, boolean z, xln xlnVar, u9w u9wVar, boolean z2, boolean z3, boolean z4, boolean z5, Integer num, int i) {
        File file2 = (i & 1) != 0 ? fmnVar.a : file;
        boolean z6 = (i & 2) != 0 ? fmnVar.b : true;
        boolean z7 = (i & 4) != 0 ? fmnVar.c : true;
        fmnVar.getClass();
        boolean z8 = (i & 16) != 0 ? fmnVar.d : z;
        xln xlnVar2 = (i & 32) != 0 ? fmnVar.e : xlnVar;
        u9w u9wVar2 = (i & 64) != 0 ? fmnVar.f : u9wVar;
        boolean z9 = (i & 128) != 0 ? fmnVar.g : z2;
        boolean z10 = (i & 256) != 0 ? fmnVar.h : z3;
        boolean z11 = (i & 512) != 0 ? fmnVar.i : z4;
        boolean z12 = (i & 1024) != 0 ? fmnVar.j : z5;
        Integer num2 = (i & 2048) != 0 ? fmnVar.k : num;
        boolean z13 = (i & 4096) != 0 ? fmnVar.l : false;
        fmnVar.getClass();
        return new fmn(file2, z6, z7, z8, xlnVar2, u9wVar2, z9, z10, z11, z12, num2, z13);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fmn)) {
            return false;
        }
        fmn fmnVar = (fmn) obj;
        return Intrinsics.f(this.a, fmnVar.a) && this.b == fmnVar.b && this.c == fmnVar.c && this.d == fmnVar.d && Intrinsics.f(this.e, fmnVar.e) && Intrinsics.f(this.f, fmnVar.f) && this.g == fmnVar.g && this.h == fmnVar.h && this.i == fmnVar.i && this.j == fmnVar.j && Intrinsics.f(this.k, fmnVar.k) && this.l == fmnVar.l;
    }

    public final int hashCode() {
        File file = this.a;
        int iB = jg3.b(jg3.b(jg3.b(jg3.b((file == null ? 0 : file.hashCode()) * 31, 31, this.b), 31, this.c), 31, false), 31, this.d);
        xln xlnVar = this.e;
        int iHashCode = (iB + (xlnVar == null ? 0 : xlnVar.hashCode())) * 31;
        u9w u9wVar = this.f;
        int iB2 = jg3.b(jg3.b(jg3.b(jg3.b((iHashCode + (u9wVar == null ? 0 : u9wVar.hashCode())) * 31, 31, this.g), 31, this.h), 31, this.i), 31, this.j);
        Integer num = this.k;
        return Boolean.hashCode(this.l) + ((iB2 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ObservationCameraViewState(latestPicture=");
        sb.append(this.a);
        sb.append(", shouldAnimateLatestPicture=");
        sb.append(this.b);
        sb.append(", shouldShowPermissionDialog=");
        cy3.r(", shouldShowUpsellOnCameraTap=false, shouldShowModal=", ", modalToShow=", sb, this.c, this.d);
        sb.append(this.e);
        sb.append(", onboardingToShow=");
        sb.append(this.f);
        sb.append(", isOfflineMode=");
        cy3.r(", isFirstTimeOpeningCamera=", ", isShutterProcessing=", sb, this.g, this.h);
        cy3.r(", shouldShowOnboardingBadge=", ", countLocalOnly=", sb, this.i, this.j);
        sb.append(this.k);
        sb.append(", isCameraAvailable=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
