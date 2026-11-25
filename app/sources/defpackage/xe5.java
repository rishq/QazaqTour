package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xe5 extends ddw {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public /* synthetic */ xe5(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj3;
        this.e = obj2;
    }

    @Override // defpackage.ddw
    public final void k(hfw hfwVar) {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((xd5) obj).i(new fzq((Object) this, (Object) hfwVar, false, (byte) 4));
                break;
            default:
                ((ddw) obj).j(new k930((ddw) this, hfwVar, (byte) 21));
                break;
        }
    }
}
