package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zp1 implements vvg {
    public static final zp1 b = new zp1(0);
    public static final zp1 c = new zp1(1);
    public static final zp1 d = new zp1(2);
    public static final zp1 e = new zp1(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ zp1(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.vvg
    public final boolean a(int i) {
        switch (this.a) {
            case 0:
                return aq1.forNumber(i) != null;
            case 1:
                return mym.forNumber(i) != null;
            case 2:
                return nym.forNumber(i) != null;
            default:
                return htv.forNumber(i) != null;
        }
    }
}
