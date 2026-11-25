package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zr9 extends CharacterStyle implements UpdateAppearance {
    public final vbh b;

    public zr9(vbh vbhVar) {
        this.b = vbhVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            cyc cycVar = cyc.g;
            vbh vbhVar = this.b;
            if (Intrinsics.f(vbhVar, cycVar)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(vbhVar instanceof tdx)) {
                k530.a();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            tdx tdxVar = (tdx) vbhVar;
            textPaint.setStrokeWidth(tdxVar.g);
            textPaint.setStrokeMiter(tdxVar.h);
            int i = tdxVar.j;
            if (i == 0) {
                join = Paint.Join.MITER;
            } else if (i == 1) {
                join = Paint.Join.ROUND;
            } else {
                join = i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
            }
            textPaint.setStrokeJoin(join);
            int i2 = tdxVar.i;
            if (i2 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i2 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
            }
            textPaint.setStrokeCap(cap);
            w71 w71Var = tdxVar.k;
            textPaint.setPathEffect(w71Var != null ? w71Var.a : null);
        }
    }
}
