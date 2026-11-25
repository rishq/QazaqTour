package defpackage;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s0z implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Toolbar c;

    public /* synthetic */ s0z(Toolbar toolbar, byte b) {
        this.b = b;
        this.c = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Toolbar toolbar = this.c;
        switch (b) {
            case 0:
                v0z v0zVar = toolbar.N;
                ozk ozkVar = v0zVar == null ? null : v0zVar.c;
                if (ozkVar != null) {
                    ozkVar.collapseActionView();
                }
                break;
            default:
                toolbar.m();
                break;
        }
    }
}
