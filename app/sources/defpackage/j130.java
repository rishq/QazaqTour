package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j130 extends oi1 {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j130(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // defpackage.pi1
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !k130.b("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = h130.a;
                if (k130.c.b()) {
                    return m130.a.getStatics().isMultiProcessEnabled();
                }
                throw k130.a();
            default:
                if (k130.b("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
