package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rsi implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q3j b;

    public /* synthetic */ rsi(q3j q3jVar, byte b) {
        this.a = b;
        this.b = q3jVar;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        byte b = this.a;
        q3j q3jVar = this.b;
        switch (b) {
            case 0:
                q3jVar.release();
                break;
            default:
                q3jVar.release();
                break;
        }
    }
}
