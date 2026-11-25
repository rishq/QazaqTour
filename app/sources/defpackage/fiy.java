package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fiy extends isg {
    public final /* synthetic */ a3j k;
    public final /* synthetic */ hiy l;

    public fiy(hiy hiyVar, a3j a3jVar) {
        this.l = hiyVar;
        this.k = a3jVar;
    }

    @Override // defpackage.isg
    public final void Q(int i) {
        this.l.m = true;
        this.k.D(i);
    }

    @Override // defpackage.isg
    public final void R(Typeface typeface) {
        hiy hiyVar = this.l;
        Typeface typefaceCreate = Typeface.create(typeface, hiyVar.c);
        hiyVar.n = typefaceCreate;
        hiyVar.m = true;
        this.k.E(typefaceCreate, false);
    }
}
