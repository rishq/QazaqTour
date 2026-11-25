package defpackage;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vk9 implements mc20 {
    public static final vk9 b = new vk9();
    public static final fzq c = fzq.O("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // defpackage.mc20
    public final Object n(mah mahVar, float f) {
        tk9 tk9Var = tk9.CENTER;
        mahVar.b();
        String strM = null;
        float fI = 0.0f;
        float fI2 = 0.0f;
        float fI3 = 0.0f;
        float fI4 = 0.0f;
        int iJ = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zH = true;
        String strM2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (mahVar.g()) {
            switch (mahVar.r(c)) {
                case 0:
                    strM = mahVar.m();
                    break;
                case 1:
                    strM2 = mahVar.m();
                    break;
                case 2:
                    fI = (float) mahVar.i();
                    break;
                case 3:
                    int iJ2 = mahVar.j();
                    tk9 tk9Var2 = tk9.CENTER;
                    tk9Var = (iJ2 <= tk9Var2.ordinal() && iJ2 >= 0) ? tk9.values()[iJ2] : tk9Var2;
                    break;
                case 4:
                    iJ = mahVar.j();
                    break;
                case 5:
                    fI2 = (float) mahVar.i();
                    break;
                case 6:
                    fI3 = (float) mahVar.i();
                    break;
                case 7:
                    iA = xah.a(mahVar);
                    break;
                case 8:
                    iA2 = xah.a(mahVar);
                    break;
                case 9:
                    fI4 = (float) mahVar.i();
                    break;
                case 10:
                    zH = mahVar.h();
                    break;
                case 11:
                    mahVar.a();
                    pointF = new PointF(((float) mahVar.i()) * f, ((float) mahVar.i()) * f);
                    mahVar.c();
                    break;
                case 12:
                    mahVar.a();
                    pointF2 = new PointF(((float) mahVar.i()) * f, ((float) mahVar.i()) * f);
                    mahVar.c();
                    break;
                default:
                    mahVar.w();
                    mahVar.y();
                    break;
            }
        }
        mahVar.e();
        uk9 uk9Var = new uk9();
        uk9Var.a = strM;
        uk9Var.b = strM2;
        uk9Var.c = fI;
        uk9Var.d = tk9Var;
        uk9Var.e = iJ;
        uk9Var.f = fI2;
        uk9Var.g = fI3;
        uk9Var.h = iA;
        uk9Var.i = iA2;
        uk9Var.j = fI4;
        uk9Var.k = zH;
        uk9Var.l = pointF;
        uk9Var.m = pointF2;
        return uk9Var;
    }
}
