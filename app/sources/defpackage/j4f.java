package defpackage;

import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j4f extends v5g {
    public final CharSequence s;
    public final TextPaint t;

    public j4f(CharSequence charSequence, TextPaint textPaint) {
        this.s = charSequence;
        this.t = textPaint;
    }

    @Override // defpackage.v5g
    public final int W(int i) {
        CharSequence charSequence = this.s;
        return this.t.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }

    @Override // defpackage.v5g
    public final int Z(int i) {
        CharSequence charSequence = this.s;
        return this.t.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }
}
