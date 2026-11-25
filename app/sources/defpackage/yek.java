package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yek implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sfk c;
    public final /* synthetic */ long d;

    public /* synthetic */ yek(sfk sfkVar, long j, byte b) {
        this.b = b;
        this.c = sfkVar;
        this.d = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.b;
        long j = this.d;
        sfk sfkVar = this.c;
        switch (b) {
            case 0:
                return ((v78) sfkVar.s).s(j, true);
            default:
                return ((v78) sfkVar.s).s(j, false);
        }
    }
}
