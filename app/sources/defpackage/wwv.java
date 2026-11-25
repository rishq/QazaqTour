package defpackage;

import android.graphics.PointF;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wwv implements mc20 {
    public static final wwv b = new wwv();
    public static final fzq c = fzq.O("c", "v", IntegerTokenConverter.CONVERTER_KEY, "o");

    @Override // defpackage.mc20
    public final Object n(mah mahVar, float f) {
        if (mahVar.o() == lah.BEGIN_ARRAY) {
            mahVar.a();
        }
        mahVar.b();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zH = false;
        while (mahVar.g()) {
            int iR = mahVar.r(c);
            if (iR == 0) {
                zH = mahVar.h();
            } else if (iR == 1) {
                arrayListC = xah.c(mahVar, f);
            } else if (iR == 2) {
                arrayListC2 = xah.c(mahVar, f);
            } else if (iR != 3) {
                mahVar.w();
                mahVar.y();
            } else {
                arrayListC3 = xah.c(mahVar, f);
            }
        }
        mahVar.e();
        if (mahVar.o() == lah.END_ARRAY) {
            mahVar.c();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            k530.l("Shape data was missing information.");
            return null;
        }
        if (arrayListC.isEmpty()) {
            return new vwv(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = (PointF) arrayListC.get(i);
            int i2 = i - 1;
            arrayList.add(new vz6(t4l.a((PointF) arrayListC.get(i2), (PointF) arrayListC3.get(i2)), t4l.a(pointF2, (PointF) arrayListC2.get(i)), pointF2));
        }
        if (zH) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i3 = size - 1;
            arrayList.add(new vz6(t4l.a((PointF) arrayListC.get(i3), (PointF) arrayListC3.get(i3)), t4l.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new vwv(pointF, zH, arrayList);
    }
}
