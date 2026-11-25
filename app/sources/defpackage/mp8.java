package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mp8 implements zrx {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mp8(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.zrx
    public final Object get() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                try {
                    return (zqk) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    bwm.r(e);
                    return null;
                }
            case 1:
                return (np8) obj;
            default:
                return (qo8) obj;
        }
    }
}
