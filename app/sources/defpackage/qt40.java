package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class qt40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ st40 c;

    public /* synthetic */ qt40(st40 st40Var, byte b) {
        this.b = b;
        this.c = st40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        st40 st40Var = this.c;
        switch (b) {
            case 0:
                super/*android.webkit.WebView*/.loadUrl("about:blank");
                break;
            default:
                super/*android.webkit.WebView*/.destroy();
                break;
        }
    }
}
