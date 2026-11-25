package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c9o extends ihl {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c9o(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.b = b;
    }

    @Override // defpackage.zfh
    public final Object get() {
        switch (this.b) {
            case 0:
                return Boolean.valueOf(((d9o) this.receiver).k);
            default:
                return Boolean.valueOf(((c2s) this.receiver).c);
        }
    }
}
