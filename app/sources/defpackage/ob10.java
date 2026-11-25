package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ob10 implements u6l {
    public static final ob10 b = new ob10(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ob10(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.u6l
    public final s6l a(Object obj, int i, int i2, bbo bboVar) {
        switch (this.a) {
            case 0:
                return new s6l(new jgn(obj), new dr3(obj, (byte) 1));
            case 1:
                File file = (File) obj;
                return new s6l(new jgn(file), new dr3(file, (byte) 0));
            default:
                return null;
        }
    }

    @Override // defpackage.u6l
    public final boolean b(Object obj) {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }
}
