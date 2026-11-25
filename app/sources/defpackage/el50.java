package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class el50 implements om50 {
    public static String c;
    public final /* synthetic */ byte a;
    public final pp40 b;

    public el50(Context context, pp40 pp40Var) {
        this.a = (byte) 3;
        this.b = pp40Var;
    }

    @Override // defpackage.om50
    public final int b() {
        switch (this.a) {
            case 0:
                return 55;
            case 1:
                return 20;
            case 2:
                return 24;
            case 3:
                return 27;
            case 4:
                return 45;
            default:
                return 51;
        }
    }

    @Override // defpackage.om50
    public final lpi g() {
        byte b = this.a;
        pp40 pp40Var = this.b;
        switch (b) {
            case 0:
                return pp40Var.b(new pa40((byte) 2));
            case 1:
                return pp40Var.b(new pa40((byte) 3));
            case 2:
                return pp40Var.b(new pa40((byte) 4));
            case 3:
                return pp40Var.b(new pa40(this));
            case 4:
                return pp40Var.b(new pa40((byte) 6));
            default:
                return pp40Var.b(new pa40((byte) 7));
        }
    }

    public /* synthetic */ el50(pp40 pp40Var, byte b) {
        this.a = b;
        this.b = pp40Var;
    }
}
