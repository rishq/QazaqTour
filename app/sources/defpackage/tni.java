package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tni implements wb {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tni(wni wniVar, lvw lvwVar, long j) {
        this.d = wniVar;
        this.e = lvwVar;
        this.c = j;
    }

    @Override // defpackage.wb
    public final void run() {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                wni wniVar = (wni) obj2;
                lvw lvwVar = (lvw) obj;
                boolean z = wniVar.u && wniVar.v > 0;
                long j = wniVar.v;
                lvwVar.g(Boolean.valueOf(z), "lists_advanced_timestamp");
                if (z) {
                    kvw kvwVar = lvwVar.d;
                    yni.b.getClass();
                    tfj.b(kvwVar, xni.b, d6e.i(j, "Updating last sync timestamp to "), null, 12);
                }
                if (z) {
                    wniVar.p.Q(this.c, wniVar.v, "lists");
                }
                ((nni) wniVar.n).d();
                break;
            default:
                v1k v1kVar = (v1k) obj2;
                ogk ogkVar = (ogk) obj;
                tfj.b(v1kVar.E, "MapLayerDownloadWorker", "onComplete: update completed (" + this.c + ", " + ogkVar + ")", null, 12);
                v1kVar.Y(new d1k(ogkVar.a, ogkVar.b));
                break;
        }
    }

    public /* synthetic */ tni(v1k v1kVar, long j, ogk ogkVar) {
        this.d = v1kVar;
        this.c = j;
        this.e = ogkVar;
    }
}
