package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t05 {
    public final uhl a;
    public final uhl b;
    public final uhl c;
    public final uhl d;
    public final uhl e;
    public final uhl f;
    public final uhl g;
    public final uhl h;
    public final uhl i;
    public final uhl j;
    public final uhl k;
    public final uhl l;
    public final uhl m;

    public t05(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, boolean z) {
        vz4 vz4Var = new vz4(j);
        vlf vlfVar = vlf.t;
        this.a = b.d(vz4Var, vlfVar);
        this.b = b.d(new vz4(j2), vlfVar);
        this.c = b.d(new vz4(j3), vlfVar);
        this.d = b.d(new vz4(j4), vlfVar);
        this.e = b.d(new vz4(j5), vlfVar);
        this.f = b.d(new vz4(j6), vlfVar);
        this.g = b.d(new vz4(j7), vlfVar);
        this.h = b.d(new vz4(j8), vlfVar);
        this.i = b.d(new vz4(j9), vlfVar);
        this.j = b.d(new vz4(j10), vlfVar);
        this.k = b.d(new vz4(j11), vlfVar);
        this.l = b.d(new vz4(j12), vlfVar);
        this.m = b.d(Boolean.valueOf(z), vlfVar);
    }

    public final long a() {
        return ((vz4) ((nqw) this.e).getValue()).a;
    }

    public final long b() {
        return ((vz4) ((nqw) this.g).getValue()).a;
    }

    public final long c() {
        return ((vz4) ((nqw) this.k).getValue()).a;
    }

    public final long d() {
        return ((vz4) ((nqw) this.a).getValue()).a;
    }

    public final long e() {
        return ((vz4) ((nqw) this.c).getValue()).a;
    }

    public final long f() {
        return ((vz4) ((nqw) this.f).getValue()).a;
    }

    public final boolean g() {
        return ((Boolean) ((nqw) this.m).getValue()).booleanValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Colors(primary=");
        sb.append((Object) vz4.i(d()));
        sb.append(", primaryVariant=");
        sb.append((Object) vz4.i(((vz4) ((nqw) this.b).getValue()).a));
        sb.append(", secondary=");
        sb.append((Object) vz4.i(e()));
        sb.append(", secondaryVariant=");
        sb.append((Object) vz4.i(((vz4) ((nqw) this.d).getValue()).a));
        sb.append(", background=");
        sb.append((Object) vz4.i(a()));
        sb.append(", surface=");
        sb.append((Object) vz4.i(f()));
        sb.append(", error=");
        sb.append((Object) vz4.i(b()));
        sb.append(", onPrimary=");
        coi.u(sb, ", onSecondary=", ((vz4) ((nqw) this.h).getValue()).a);
        coi.u(sb, ", onBackground=", ((vz4) ((nqw) this.i).getValue()).a);
        sb.append((Object) vz4.i(((vz4) ((nqw) this.j).getValue()).a));
        sb.append(", onSurface=");
        sb.append((Object) vz4.i(c()));
        sb.append(", onError=");
        sb.append((Object) vz4.i(((vz4) ((nqw) this.l).getValue()).a));
        sb.append(", isLight=");
        sb.append(g());
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
