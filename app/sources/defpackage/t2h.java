package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t2h implements ho8 {
    public final /* synthetic */ byte b;
    public final Object c;

    public t2h(qim qimVar) {
        this.b = (byte) 1;
        qimVar.getClass();
        this.c = qimVar;
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((a4y) obj).b();
                break;
            case 1:
                ((qim) obj).a.m(null, Boolean.FALSE);
                break;
            default:
                ((ia30) obj).a();
                break;
        }
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        byte b = this.b;
        Object obj = this.c;
        l8iVar.getClass();
        switch (b) {
            case 0:
                ((a4y) obj).c();
                break;
            case 1:
                ((qim) obj).a.m(null, Boolean.TRUE);
                break;
            default:
                ((ia30) obj).c();
                break;
        }
    }

    public /* synthetic */ t2h(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
