package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yk20 extends View {
    public static final x13 l = new x13((byte) 3);
    public final ur9 b;
    public final n74 c;
    public final m74 d;
    public boolean e;
    public Outline f;
    public boolean g;
    public j39 h;
    public huh i;
    public Function1 j;
    public m4f k;

    public yk20(ur9 ur9Var, n74 n74Var, m74 m74Var) {
        super(ur9Var.getContext());
        this.b = ur9Var;
        this.c = n74Var;
        this.d = m74Var;
        setOutlineProvider(l);
        this.g = true;
        this.h = e78.b;
        this.i = huh.Ltr;
        o4f.a.getClass();
        this.j = zoa.y;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        n74 n74Var = this.c;
        d31 d31Var = n74Var.a;
        Canvas canvas2 = d31Var.a;
        d31Var.a = canvas;
        j39 j39Var = this.h;
        huh huhVar = this.i;
        float width = getWidth();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        m4f m4fVar = this.k;
        Function1 function1 = this.j;
        m74 m74Var = this.d;
        j39 j39VarM = m74Var.c.m();
        rt60 rt60Var = m74Var.c;
        huh huhVarN = rt60Var.n();
        k74 k74VarK = rt60Var.k();
        long jO = rt60Var.o();
        m4f m4fVar2 = (m4f) rt60Var.c;
        rt60Var.I(j39Var);
        rt60Var.J(huhVar);
        rt60Var.G(d31Var);
        rt60Var.K(jFloatToRawIntBits);
        rt60Var.c = m4fVar;
        d31Var.q();
        try {
            function1.invoke(m74Var);
            d31Var.i();
            rt60Var.I(j39VarM);
            rt60Var.J(huhVarN);
            rt60Var.G(k74VarK);
            rt60Var.K(jO);
            rt60Var.c = m4fVar2;
            n74Var.a.a = canvas2;
            this.e = false;
        } catch (Throwable th) {
            d31Var.i();
            rt60Var.I(j39VarM);
            rt60Var.J(huhVarN);
            rt60Var.G(k74VarK);
            rt60Var.K(jO);
            rt60Var.c = m4fVar2;
            throw th;
        }
    }

    public final boolean getCanUseCompositingLayer$ui_graphics() {
        return this.g;
    }

    public final n74 getCanvasHolder() {
        return this.c;
    }

    public final View getOwnerView() {
        return this.b;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.g;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.e) {
            return;
        }
        this.e = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics(boolean z) {
        if (this.g != z) {
            this.g = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.e = z;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
