package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mp1 implements q6a {
    public static final mp1 b = new mp1(0);
    public static final mp1 c = new mp1(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ mp1(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.q6a
    public final String getKey() {
        switch (this.a) {
            case 0:
                return "emb.termination_cause";
            default:
                return "emb.private";
        }
    }

    @Override // defpackage.q6a
    public final String getValue() {
        switch (this.a) {
            case 0:
                return "crash";
            default:
                return "true";
        }
    }
}
