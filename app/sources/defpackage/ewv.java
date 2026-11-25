package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ewv extends CharacterStyle implements UpdateAppearance {
    public final dwv b;
    public final float c;
    public final uhl d = b.d(new bhw(9205357640488583168L), vlf.t);
    public final k49 e = pqw.b(new lju(this, 23));

    public ewv(dwv dwvVar, float f) {
        this.b = dwvVar;
        this.c = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        yqk.D(textPaint, this.c);
        textPaint.setShader((Shader) this.e.getValue());
    }
}
