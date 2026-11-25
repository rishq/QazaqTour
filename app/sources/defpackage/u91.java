package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u91 extends TextPaint {
    public o71 a;
    public ujy b;
    public byte c;
    public fwv d;
    public vz4 e;
    public yl3 f;
    public k49 g;
    public bhw h;
    public vbh i;

    public final o71 a() {
        o71 o71Var = this.a;
        if (o71Var != null) {
            return o71Var;
        }
        o71 o71Var2 = new o71(this);
        this.a = o71Var2;
        return o71Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (i == this.c) {
            return;
        }
        a().d(i);
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    public final void c(final yl3 yl3Var, final long j, float f) {
        if (yl3Var == null) {
            this.g = null;
            this.f = null;
            this.h = null;
            setShader(null);
            return;
        }
        if (yl3Var instanceof wrw) {
            d(d3j.P(((wrw) yl3Var).a, f));
            return;
        }
        if (!(yl3Var instanceof dwv)) {
            k530.a();
            return;
        }
        if (Intrinsics.f(this.f, yl3Var)) {
            bhw bhwVar = this.h;
            if (!(bhwVar == null ? false : bhw.b(bhwVar.a, j))) {
                if (j != 9205357640488583168L) {
                    this.f = yl3Var;
                    this.h = new bhw(j);
                    this.g = pqw.b(new Function0() { // from class: t91
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ((dwv) yl3Var).b(j);
                        }
                    });
                }
            }
        } else if (j != 9205357640488583168L) {
            this.f = yl3Var;
            this.h = new bhw(j);
            this.g = pqw.b(new Function0() { // from class: t91
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ((dwv) yl3Var).b(j);
                }
            });
        }
        o71 o71VarA = a();
        k49 k49Var = this.g;
        o71VarA.i(k49Var != null ? (Shader) k49Var.getValue() : null);
        this.e = null;
        yqk.D(this, f);
    }

    public final void d(long j) {
        vz4 vz4Var = this.e;
        if ((vz4Var == null ? false : l610.a(vz4Var.a, j)) || j == 16) {
            return;
        }
        this.e = new vz4(j);
        setColor(uq50.g0(j));
        this.g = null;
        this.f = null;
        this.h = null;
        setShader(null);
    }

    public final void e(vbh vbhVar) {
        if (vbhVar == null || Intrinsics.f(this.i, vbhVar)) {
            return;
        }
        this.i = vbhVar;
        if (vbhVar.equals(cyc.g)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(vbhVar instanceof tdx)) {
            k530.a();
            return;
        }
        a().m(1);
        tdx tdxVar = (tdx) vbhVar;
        a().l(tdxVar.g);
        o71 o71VarA = a();
        o71VarA.a.setStrokeMiter(tdxVar.h);
        a().k(tdxVar.j);
        a().j(tdxVar.i);
        a().h(tdxVar.k);
    }

    public final void f(fwv fwvVar) {
        if (fwvVar == null || Intrinsics.f(this.d, fwvVar)) {
            return;
        }
        this.d = fwvVar;
        if (fwvVar.equals(fwv.d)) {
            clearShadowLayer();
            return;
        }
        fwv fwvVar2 = this.d;
        float f = fwvVar2.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (fwvVar2.b >> 32)), Float.intBitsToFloat((int) (this.d.b & 4294967295L)), uq50.g0(this.d.a));
    }

    public final void g(ujy ujyVar) {
        if (ujyVar == null || Intrinsics.f(this.b, ujyVar)) {
            return;
        }
        this.b = ujyVar;
        int i = ujyVar.a;
        setUnderlineText((i | 1) == i);
        int i2 = this.b.a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
