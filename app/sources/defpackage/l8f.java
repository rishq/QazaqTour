package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l8f extends c4h {
    public final hpr a;

    public l8f(hpr hprVar) {
        hprVar.getClass();
        this.a = hprVar;
    }

    @Override // defpackage.c4h
    public final void clearView(RecyclerView recyclerView, h hVar) {
        recyclerView.getClass();
        hVar.getClass();
        super.clearView(recyclerView, hVar);
        this.a.g(r2t.a);
    }

    @Override // defpackage.c4h
    public final boolean onMove(RecyclerView recyclerView, h hVar, h hVar2) {
        recyclerView.getClass();
        hVar.getClass();
        this.a.g(new s2t(hVar.getAdapterPosition(), hVar2.getAdapterPosition()));
        return true;
    }
}
