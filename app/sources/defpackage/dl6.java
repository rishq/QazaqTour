package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dl6 {
    public static final long r;
    public final long a;
    public final double b;
    public final long c;
    public final long d;
    public final long e;
    public final double f;
    public final String g;
    public final wu9 h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final int m;
    public final boolean n;
    public final ggz o;
    public final boolean p;
    public final boolean q;

    static {
        vu9 vu9Var = wu9.c;
        r = bb20.G0(0, cv9.SECONDS);
    }

    public dl6(long j, double d, long j2, long j3, long j4, double d2, String str, wu9 wu9Var, boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5, ggz ggzVar, boolean z6, boolean z7) {
        this.a = j;
        this.b = d;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = d2;
        this.g = str;
        this.h = wu9Var;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = z4;
        this.m = i;
        this.n = z5;
        this.o = ggzVar;
        this.p = z6;
        this.q = z7;
    }

    public static dl6 a(dl6 dl6Var, long j, double d, long j2, long j3, long j4, double d2, String str, wu9 wu9Var, boolean z, boolean z2, boolean z3, boolean z4, ggz ggzVar, boolean z5, boolean z6, int i) {
        dl6Var.getClass();
        long j5 = (i & 2) != 0 ? dl6Var.a : j;
        double d3 = (i & 4) != 0 ? dl6Var.b : d;
        long j6 = (i & 8) != 0 ? dl6Var.c : j2;
        long j7 = (i & 16) != 0 ? dl6Var.d : j3;
        long j8 = (i & 32) != 0 ? dl6Var.e : j4;
        double d4 = (i & 64) != 0 ? dl6Var.f : d2;
        String str2 = (i & 128) != 0 ? dl6Var.g : str;
        wu9 wu9Var2 = (i & 256) != 0 ? dl6Var.h : wu9Var;
        boolean z7 = (i & 512) != 0 ? dl6Var.i : z;
        boolean z8 = (i & 1024) != 0 ? dl6Var.j : z2;
        boolean z9 = (i & 2048) != 0 ? dl6Var.k : false;
        boolean z10 = (i & 4096) != 0 ? dl6Var.l : z3;
        int i2 = (i & 8192) != 0 ? dl6Var.m : R.string.waypoint_added;
        boolean z11 = (i & 16384) != 0 ? dl6Var.n : z4;
        ggz ggzVar2 = (32768 & i) != 0 ? dl6Var.o : ggzVar;
        boolean z12 = (65536 & i) != 0 ? dl6Var.p : z5;
        boolean z13 = (i & 131072) != 0 ? dl6Var.q : z6;
        dl6Var.getClass();
        dl6Var.getClass();
        str2.getClass();
        return new dl6(j5, d3, j6, j7, j8, d4, str2, wu9Var2, z7, z8, z9, z10, i2, z11, ggzVar2, z12, z13);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dl6) {
            dl6 dl6Var = (dl6) obj;
            if (wu9.d(this.a, dl6Var.a) && Double.compare(this.b, dl6Var.b) == 0 && this.c == dl6Var.c && this.d == dl6Var.d && wu9.d(this.e, dl6Var.e) && Double.compare(this.f, dl6Var.f) == 0 && this.g.equals(dl6Var.g) && Intrinsics.f(this.h, dl6Var.h) && this.i == dl6Var.i && this.j == dl6Var.j && this.k == dl6Var.k && this.l == dl6Var.l && this.m == dl6Var.m && this.n == dl6Var.n && Intrinsics.f(this.o, dl6Var.o) && this.p == dl6Var.p && this.q == dl6Var.q) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(0) * 31;
        vu9 vu9Var = wu9.c;
        int iA = fbu.a(jg3.a(this.f, u.b(u.b(u.b(jg3.a(this.b, u.b(iHashCode, 31, this.a), 31), 31, this.c), 31, this.d), 31, this.e), 31), 31, this.g);
        wu9 wu9Var = this.h;
        int iB = jg3.b(d6e.a(this.m, jg3.b(jg3.b(jg3.b(jg3.b((iA + (wu9Var == null ? 0 : Long.hashCode(wu9Var.b))) * 31, 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31), 31, this.n);
        ggz ggzVar = this.o;
        return Boolean.hashCode(true) + jg3.b(jg3.b((iB + (ggzVar != null ? ggzVar.hashCode() : 0)) * 31, 31, this.p), 31, this.q);
    }

    public final String toString() {
        String strR = wu9.r(this.a);
        String strR2 = wu9.r(this.e);
        String strA = o3l.a(this.f);
        StringBuilder sb = new StringBuilder("ControlsBottomSheetViewState(pauseProgress=0, displayTime=");
        sb.append(strR);
        sb.append(", distance=");
        sb.append(this.b);
        u.B(this.c, ", elevationGain=", ", elevationLoss=", sb);
        jg3.j(this.d, ", pace=", strR2, sb);
        rr4.B(sb, ", speedAverage=", strA, ", etr=", this.g);
        sb.append(", etrRaw=");
        sb.append(this.h);
        sb.append(", isMetric=");
        sb.append(this.i);
        hza.k(", showStartButton=", ", showPauseProgress=", sb, this.j, this.k);
        sb.append(", showPauseButton=");
        sb.append(this.l);
        sb.append(", confirmationTextResId=");
        sb.append(this.m);
        sb.append(", isShowingConfirmation=");
        sb.append(this.n);
        sb.append(", selectedActivity=");
        sb.append(this.o);
        hza.k(", isPaused=", ", isRecording=", sb, this.p, this.q);
        sb.append(", statsExpanded=true)");
        return sb.toString();
    }
}
