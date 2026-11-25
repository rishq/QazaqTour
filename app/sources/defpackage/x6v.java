package defpackage;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x6v implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SearchView c;

    public /* synthetic */ x6v(SearchView searchView, byte b) {
        this.b = b;
        this.c = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        SearchView searchView = this.c;
        switch (b) {
            case 0:
                searchView.s();
                break;
            default:
                j47 j47Var = searchView.Q;
                if (j47Var instanceof spx) {
                    j47Var.c(null);
                }
                break;
        }
    }
}
