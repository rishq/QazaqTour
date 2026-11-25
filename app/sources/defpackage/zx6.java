package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zx6 {
    public static ay6 a(tfg tfgVar, tfg tfgVar2) {
        Object next;
        Object objPrevious;
        double[][] dArr;
        double[][] dArr2;
        puq puqVar = new puq(tfgVar, false, ouq.CROP_RECORDING_ORIGINAL_ROUTE_LINE, null, 10);
        puq puqVar2 = new puq(tfgVar2, false, ouq.CROP_RECORDING_NEW_ROUTE_LINE, null, 10);
        List list = tfgVar2.b;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((cuq) next).a.length == 0);
        cuq cuqVar = (cuq) next;
        double[] dArr3 = (cuqVar == null || (dArr2 = cuqVar.a) == null) ? null : (double[]) w52.x(dArr2);
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((cuq) objPrevious).a.length == 0);
        cuq cuqVar2 = (cuq) objPrevious;
        double[] dArr4 = (cuqVar2 == null || (dArr = cuqVar2.a) == null) ? null : (double[]) w52.K(dArr);
        return new ay6(isg.c0(w52.v(new b1u[]{dArr4 != null ? new y0u(new vie(dArr4[fg9.LATITUDE.ordinal()], dArr4[fg9.LONGITUDE.ordinal()], (n3l) null)) : null, dArr3 != null ? new a1u(new vie(dArr3[fg9.LATITUDE.ordinal()], dArr3[fg9.LONGITUDE.ordinal()], (n3l) null)) : null})), puqVar, puqVar2);
    }
}
