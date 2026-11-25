package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class agn implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bgn c;

    public /* synthetic */ agn(bgn bgnVar, byte b) {
        this.b = b;
        this.c = bgnVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.b;
        bgn bgnVar = this.c;
        switch (b) {
            case 0:
                return bgnVar.a.a();
            case 1:
                return bgnVar.a.a();
            default:
                return Boolean.valueOf(bgnVar.e != null);
        }
    }
}
