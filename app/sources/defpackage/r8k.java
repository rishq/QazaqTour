package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r8k implements r96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ihn c;

    public /* synthetic */ r8k(ihn ihnVar, byte b) {
        this.b = b;
        this.c = ihnVar;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) {
        byte b = this.b;
        ihn ihnVar = this.c;
        switch (b) {
            case 0:
                ihnVar.c((a8k) obj);
                break;
            case 1:
                ihnVar.b((Throwable) obj);
                break;
            default:
                Throwable th = (Throwable) obj;
                y.b("TrailPhotoWorker", "Error creating photo", th);
                ihnVar.b(th);
                break;
        }
    }
}
