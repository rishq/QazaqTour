package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t7w {
    public final dkg a;
    public final byte b;
    public final float c;
    public final List d;
    public final List e;
    public final float f;
    public final hb1 g = cn3.a(0.0f);
    public final Matrix h = new Matrix();
    public final LinearGradient i;
    public final o71 j;
    public final o71 k;

    /* JADX WARN: Multi-variable type inference failed */
    public t7w(dkg dkgVar, int i, float f, List list, List list2, float f2) {
        this.a = dkgVar;
        this.b = i;
        this.c = f;
        this.d = list;
        this.e = list2;
        this.f = f2;
        LinearGradient linearGradientA = yg8.a(hzg.b((-f2) / 2.0f, 0.0f), hzg.b(f2 / 2.0f, 0.0f), list, list2, 0);
        this.i = linearGradientA;
        o71 o71VarJ = jq6.j();
        o71VarJ.a.setAntiAlias(true);
        o71VarJ.m(0);
        o71VarJ.d(i);
        o71VarJ.i(linearGradientA);
        this.j = o71VarJ;
        this.k = jq6.j();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!t7w.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        t7w t7wVar = (t7w) obj;
        return this.a.equals(t7wVar.a) && this.b == t7wVar.b && this.c == t7wVar.c && Intrinsics.f(this.d, t7wVar.d) && Intrinsics.f(this.e, t7wVar.e) && this.f == t7wVar.f;
    }

    public final int hashCode() {
        int iB = fbu.b(h18.b(d6e.a(this.b, this.a.hashCode() * 31, 31), this.c, 31), 31, this.d);
        List list = this.e;
        return Float.hashCode(this.f) + ((iB + (list != null ? list.hashCode() : 0)) * 31);
    }
}
