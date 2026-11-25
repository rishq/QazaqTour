package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class giy extends a3j {
    public final /* synthetic */ Context b;
    public final /* synthetic */ TextPaint c;
    public final /* synthetic */ a3j d;
    public final /* synthetic */ hiy e;

    public giy(hiy hiyVar, Context context, TextPaint textPaint, a3j a3jVar) {
        this.e = hiyVar;
        this.b = context;
        this.c = textPaint;
        this.d = a3jVar;
    }

    @Override // defpackage.a3j
    public final void D(int i) {
        this.d.D(i);
    }

    @Override // defpackage.a3j
    public final void E(Typeface typeface, boolean z) {
        this.e.g(this.b, this.c, typeface);
        this.d.E(typeface, z);
    }
}
