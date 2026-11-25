package defpackage;

import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k4f extends v5g {
    public final BreakIterator s;

    public k4f(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.s = characterInstance;
    }

    @Override // defpackage.v5g
    public final int W(int i) {
        return this.s.following(i);
    }

    @Override // defpackage.v5g
    public final int Z(int i) {
        return this.s.preceding(i);
    }
}
