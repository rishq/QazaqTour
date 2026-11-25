package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class t4l {
    public static final PointF a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int c(int i) {
        return Math.max(0, Math.min(255, i));
    }

    public static int d(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        int i4 = i % i2;
        if (!((i ^ i2) >= 0) && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static void e(vwv vwvVar, Path path) {
        Path path2;
        path.reset();
        PointF pointF = vwvVar.b;
        ArrayList arrayList = vwvVar.a;
        path.moveTo(pointF.x, pointF.y);
        float f = pointF.x;
        float f2 = pointF.y;
        PointF pointF2 = a;
        pointF2.set(f, f2);
        int i = 0;
        while (i < arrayList.size()) {
            vz6 vz6Var = (vz6) arrayList.get(i);
            PointF pointF3 = vz6Var.a;
            PointF pointF4 = vz6Var.b;
            PointF pointF5 = vz6Var.c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (vwvVar.c) {
            path3.close();
        }
    }

    public static float f(float f, float f2, float f3) {
        return u.a(f2, f, f3, f);
    }

    public static void g(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2, shh shhVar) {
        if (qhhVar.a(i, shhVar.getName())) {
            String name = shhVar.getName();
            qhh qhhVar3 = new qhh(qhhVar2);
            qhhVar3.a.add(name);
            qhh qhhVar4 = new qhh(qhhVar3);
            qhhVar4.b = shhVar;
            arrayList.add(qhhVar4);
        }
    }
}
