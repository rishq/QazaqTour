package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nbz {
    public static final String toEncodedPolyline(List<? extends lbz> list) {
        list.getClass();
        double[][] pointArray = toPointArray(list);
        fg9 fg9Var = fg9.LATITUDE;
        fg9 fg9Var2 = fg9.LONGITUDE;
        fg9 fg9Var3 = fg9.ELEVATION;
        fg9 fg9Var4 = fg9.TIMESTAMP;
        fg9 fg9Var5 = fg9.HACCURACY;
        List listJ = iz4.j(fg9Var, fg9Var2, fg9Var3, fg9Var4, fg9Var5, fg9Var5);
        Double dValueOf = Double.valueOf(100000.0d);
        return vzd.m(new cuq(pointArray, new guq(listJ, iz4.j(dValueOf, dValueOf, dValueOf, Double.valueOf(100.0d), dValueOf, dValueOf))));
    }

    public static final double[][] toPointArray(Iterable<? extends lbz> iterable) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
        for (lbz lbzVar : iterable) {
            arrayList.add(new double[]{lbzVar.getLatitude(), lbzVar.getLongitude(), lbzVar.getAltitude(), lbzVar.getTime() != 0 ? lbzVar.getTime() / 1000.0d : 0.0d, lbzVar.getAccuracy(), lbzVar.getAccuracy()});
        }
        return (double[][]) arrayList.toArray(new double[0][]);
    }
}
