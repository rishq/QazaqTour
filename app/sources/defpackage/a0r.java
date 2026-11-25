package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a0r extends kks {
    public final RecyclerView g;
    public final jks h;
    public final h73 i;

    public a0r(RecyclerView recyclerView) {
        super(recyclerView);
        this.h = this.f;
        this.i = new h73(this, (byte) 7);
        this.g = recyclerView;
    }

    @Override // defpackage.kks
    public final m7 j() {
        return this.i;
    }
}
