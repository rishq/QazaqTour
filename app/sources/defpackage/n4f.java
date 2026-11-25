package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ln4f;", "Lw7l;", "Lhcw;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class n4f extends w7l {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final long h;
    public final rwv i;
    public final boolean j;
    public final long k;
    public final long l;
    public final int m;

    public n4f(float f, float f2, float f3, float f4, float f5, long j, rwv rwvVar, boolean z, long j2, long j3, int i) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = j;
        this.i = rwvVar;
        this.j = z;
        this.k = j2;
        this.l = j3;
        this.m = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n4f)) {
            return false;
        }
        n4f n4fVar = (n4f) obj;
        if (Float.compare(this.c, n4fVar.c) != 0 || Float.compare(this.d, n4fVar.d) != 0 || Float.compare(this.e, n4fVar.e) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.f, n4fVar.f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.g, n4fVar.g) != 0 || Float.compare(8.0f, 8.0f) != 0 || !fo00.a(this.h, n4fVar.h) || !Intrinsics.f(this.i, n4fVar.i) || this.j != n4fVar.j) {
            return false;
        }
        long j = n4fVar.k;
        int i = vz4.k;
        return l610.a(this.k, j) && l610.a(this.l, n4fVar.l) && this.m == n4fVar.m;
    }

    public final int hashCode() {
        int iB = h18.b(h18.b(h18.b(h18.b(h18.b(h18.b(h18.b(h18.b(h18.b(Float.hashCode(this.c) * 31, this.d, 31), this.e, 31), 0.0f, 31), 0.0f, 31), this.f, 31), 0.0f, 31), 0.0f, 31), this.g, 31), 8.0f, 31);
        int i = fo00.c;
        int iB2 = jg3.b((this.i.hashCode() + u.b(iB, 31, this.h)) * 31, 961, this.j);
        int i2 = vz4.k;
        k610 k610Var = l610.c;
        return d6e.a(3, d6e.a(this.m, u.b(u.b(iB2, 31, this.k), 31, this.l), 31), 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        hcw hcwVar = new hcw();
        hcwVar.p = this.c;
        hcwVar.q = this.d;
        hcwVar.r = this.e;
        hcwVar.s = this.f;
        hcwVar.t = this.g;
        hcwVar.u = 8.0f;
        hcwVar.v = this.h;
        hcwVar.w = this.i;
        hcwVar.x = this.j;
        hcwVar.y = this.k;
        hcwVar.z = this.l;
        hcwVar.A = this.m;
        hcwVar.B = (byte) 3;
        hcwVar.C = new y31(hcwVar, (byte) 18);
        return hcwVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("graphicsLayer");
        logVar.b().c(Float.valueOf(this.c), "scaleX");
        logVar.b().c(Float.valueOf(this.d), "scaleY");
        logVar.b().c(Float.valueOf(this.e), "alpha");
        v52 v52VarB = logVar.b();
        Float fValueOf = Float.valueOf(0.0f);
        v52VarB.c(fValueOf, "translationX");
        logVar.b().c(fValueOf, "translationY");
        logVar.b().c(Float.valueOf(this.f), "shadowElevation");
        logVar.b().c(fValueOf, "rotationX");
        logVar.b().c(fValueOf, "rotationY");
        logVar.b().c(Float.valueOf(this.g), "rotationZ");
        logVar.b().c(Float.valueOf(8.0f), "cameraDistance");
        logVar.b().c(new fo00(this.h), "transformOrigin");
        logVar.b().c(this.i, "shape");
        logVar.b().c(Boolean.valueOf(this.j), "clip");
        logVar.b().c(null, "renderEffect");
        logVar.b().c(new vz4(this.k), "ambientShadowColor");
        logVar.b().c(new vz4(this.l), "spotShadowColor");
        logVar.b().c(new ul5(this.m), "compositingStrategy");
        logVar.b().c(new de3(), "blendMode");
        logVar.b().c(null, "colorFilter");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        w4n w4nVar;
        hcw hcwVar = (hcw) n7lVar;
        hcwVar.p = this.c;
        hcwVar.q = this.d;
        hcwVar.r = this.e;
        hcwVar.s = this.f;
        hcwVar.t = this.g;
        hcwVar.u = 8.0f;
        hcwVar.v = this.h;
        hcwVar.w = this.i;
        hcwVar.x = this.j;
        hcwVar.y = this.k;
        hcwVar.z = this.l;
        hcwVar.A = this.m;
        hcwVar.B = (byte) 3;
        y31 y31Var = hcwVar.C;
        if (hcwVar.b.o && (w4nVar = ln1.w0(hcwVar, 2).q) != null) {
            w4nVar.H1(y31Var, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.c);
        sb.append(", scaleY=");
        sb.append(this.d);
        sb.append(", alpha=");
        sb.append(this.e);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.f);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb.append(this.g);
        sb.append(", cameraDistance=8.0, transformOrigin=");
        sb.append((Object) fo00.b(this.h));
        sb.append(", shape=");
        sb.append(this.i);
        sb.append(", clip=");
        sb.append(this.j);
        sb.append(", renderEffect=null, ambientShadowColor=");
        coi.u(sb, ", spotShadowColor=", this.k);
        coi.u(sb, ", compositingStrategy=", this.l);
        sb.append((Object) ul5.a(this.m));
        sb.append(", blendMode=");
        sb.append((Object) de3.a(3));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }
}
