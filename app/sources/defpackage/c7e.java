package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class c7e implements f8j {
    public static final b7e Companion = new b7e();
    public static final xvh[] i = {myh.a(f2i.PUBLICATION, new bwc(17)), null, null, null, null, null, null, null};
    public final f8j a;
    public final double b;
    public final double c;
    public final double d;
    public final Double e;
    public final Double f;
    public final Double g;
    public final Double h;

    public /* synthetic */ c7e(int i2, f8j f8jVar, double d, double d2, double d3, Double d4, Double d5, Double d6, Double d7) {
        if (15 != (i2 & 15)) {
            waj.j0(i2, 15, a7e.a.getDescriptor());
            throw null;
        }
        this.a = f8jVar;
        this.b = d;
        this.c = d2;
        this.d = d3;
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = d4;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = d5;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = d6;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = d7;
        }
    }

    @Override // defpackage.f8j
    public final double a() {
        return this.a.a();
    }

    @Override // defpackage.f8j
    public final id20 c() {
        return this.a.c();
    }

    @Override // defpackage.f8j
    public final double d() {
        return this.a.d();
    }

    @Override // defpackage.f8j
    public final j8j e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7e)) {
            return false;
        }
        c7e c7eVar = (c7e) obj;
        return Intrinsics.f(c7eVar.a.e(), this.a.e()) && c7eVar.b == this.b && c7eVar.c == this.c && c7eVar.d == this.d && Intrinsics.c(c7eVar.e, this.e) && Intrinsics.c(c7eVar.f, this.f) && Intrinsics.c(c7eVar.g, this.g) && Intrinsics.c(c7eVar.h, this.h);
    }

    @Override // defpackage.f8j
    public final double f() {
        return this.a.f();
    }

    public final int hashCode() {
        Object[] array = w52.v(new Object[]{this.a.e(), Double.valueOf(this.b), Double.valueOf(this.c), Double.valueOf(this.d), this.e, this.f, this.g, this.h}).toArray(new Object[0]);
        return b0f.v(Arrays.copyOf(array, array.length));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GPSLocation(location=");
        sb.append(this.a);
        sb.append(", timestamp=");
        sb.append(this.b);
        jg3.o(sb, ", horizontalAccuracy=", this.c, ", verticalAccuracy=");
        sb.append(this.d);
        sb.append(", speed=");
        sb.append(this.e);
        sb.append(", speedAccuracy=");
        sb.append(this.f);
        sb.append(", course=");
        sb.append(this.g);
        sb.append(", courseAccuracy=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public c7e(j8j j8jVar, double d, double d2, double d3, Double d4, Double d5, Double d6, Double d7) {
        this.a = j8jVar;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = d4;
        this.f = d5;
        this.g = d6;
        this.h = d7;
    }
}
