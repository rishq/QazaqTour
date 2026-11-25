package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class xah {
    public static final fzq a = fzq.O("x", "y");

    public static int a(mah mahVar) {
        mahVar.a();
        int i = (int) (mahVar.i() * 255.0d);
        int i2 = (int) (mahVar.i() * 255.0d);
        int i3 = (int) (mahVar.i() * 255.0d);
        while (mahVar.g()) {
            mahVar.y();
        }
        mahVar.c();
        return Color.argb(255, i, i2, i3);
    }

    public static PointF b(mah mahVar, float f) {
        int i = wah.a[mahVar.o().ordinal()];
        if (i == 1) {
            float fI = (float) mahVar.i();
            float fI2 = (float) mahVar.i();
            while (mahVar.g()) {
                mahVar.y();
            }
            return new PointF(fI * f, fI2 * f);
        }
        if (i == 2) {
            mahVar.a();
            float fI3 = (float) mahVar.i();
            float fI4 = (float) mahVar.i();
            while (mahVar.o() != lah.END_ARRAY) {
                mahVar.y();
            }
            mahVar.c();
            return new PointF(fI3 * f, fI4 * f);
        }
        if (i != 3) {
            k530.i(mahVar.o(), "Unknown point starts with ");
            return null;
        }
        mahVar.b();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (mahVar.g()) {
            int iR = mahVar.r(a);
            if (iR == 0) {
                fD = d(mahVar);
            } else if (iR != 1) {
                mahVar.w();
                mahVar.y();
            } else {
                fD2 = d(mahVar);
            }
        }
        mahVar.e();
        return new PointF(fD * f, fD2 * f);
    }

    public static ArrayList c(mah mahVar, float f) {
        ArrayList arrayList = new ArrayList();
        mahVar.a();
        while (mahVar.o() == lah.BEGIN_ARRAY) {
            mahVar.a();
            arrayList.add(b(mahVar, f));
            mahVar.c();
        }
        mahVar.c();
        return arrayList;
    }

    public static float d(mah mahVar) {
        lah lahVarO = mahVar.o();
        int i = wah.a[lahVarO.ordinal()];
        if (i == 1) {
            return (float) mahVar.i();
        }
        if (i != 2) {
            i1f.i(lahVarO, "Unknown value for token of type ");
            return 0.0f;
        }
        mahVar.a();
        float fI = (float) mahVar.i();
        while (mahVar.g()) {
            mahVar.y();
        }
        mahVar.c();
        return fI;
    }
}
