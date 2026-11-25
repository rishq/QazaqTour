package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class irk implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lrk c;
    public final /* synthetic */ Pair d;
    public final /* synthetic */ yzi e;
    public final /* synthetic */ jqk f;

    public /* synthetic */ irk(lrk lrkVar, Pair pair, yzi yziVar, jqk jqkVar, byte b) {
        this.b = b;
        this.c = lrkVar;
        this.d = pair;
        this.e = yziVar;
        this.f = jqkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        jqk jqkVar = this.f;
        yzi yziVar = this.e;
        Pair pair = this.d;
        lrk lrkVar = this.c;
        switch (b) {
            case 0:
                ((cl8) lrkVar.c.k).j(((Integer) pair.first).intValue(), (ark) pair.second, yziVar, jqkVar);
                break;
            default:
                ((cl8) lrkVar.c.k).m(((Integer) pair.first).intValue(), (ark) pair.second, yziVar, jqkVar);
                break;
        }
    }
}
