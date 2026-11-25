package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class fz3 {
    public static final fz3 a = new fz3();

    public void a(ebg ebgVar, vz3 vz3Var) {
        int i;
        y74 y74Var = (y74) ebgVar.b(mq10.X0, null);
        ebo eboVar = ebo.d;
        er2 er2Var = y74.i;
        HashSet hashSet = new HashSet();
        zgl zglVarJ = zgl.j();
        ArrayList arrayList = new ArrayList();
        yhl yhlVarA = yhl.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        ebo eboVarI = ebo.i(zglVarJ);
        ArrayList arrayList3 = new ArrayList(arrayList);
        f6y f6yVar = f6y.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = yhlVarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        new y74(arrayList2, eboVarI, -1, false, arrayList3, false, new f6y(arrayMap), null);
        if (y74Var != null) {
            int i2 = y74Var.c;
            vz3Var.a(y74Var.e);
            eboVar = y74Var.b;
            i = i2;
        } else {
            i = -1;
        }
        vz3Var.e = zgl.k(eboVar);
        vz3Var.a = ((Integer) ebgVar.b(d04.e, Integer.valueOf(i))).intValue();
        vz3Var.b(new x74((CameraCaptureSession.CaptureCallback) ebgVar.b(d04.i, new ez3())));
        vz3Var.c(mpd.k(ebgVar).e());
    }
}
