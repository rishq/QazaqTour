package defpackage;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jc3 implements abt {
    public final Resources b;

    public jc3(Resources resources, byte b) {
        switch (b) {
            case 1:
                resources.getClass();
                this.b = resources;
                break;
            default:
                this.b = resources;
                break;
        }
    }

    public y50 a(String str) {
        str.getClass();
        if (str.equals("qazaqtour")) {
            str = "qazaqtourv2_vector";
        }
        String strB = bty.b(this.b, str);
        if (strB == null || strB.length() == 0) {
            y50.Companion.getClass();
            return y50.h;
        }
        y50.Companion.getClass();
        y50 y50VarB = k50.b(str);
        return y50VarB == null ? y50.h : y50VarB;
    }

    @Override // defpackage.abt
    public iat g(iat iatVar, bbo bboVar) {
        if (iatVar == null) {
            return null;
        }
        return new yc3(this.b, iatVar);
    }
}
