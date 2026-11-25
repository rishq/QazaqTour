package defpackage;

import android.content.Context;
import android.util.ArrayMap;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h04 implements pq10 {
    public final vi9 b;

    public h04(Context context) {
        this.b = vi9.b(context);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x011d A[LOOP:1: B:19:0x0117->B:21:0x011d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0145  */
    /* JADX WARN: Code duplicated, block: B:25:0x0148  */
    /* JADX WARN: Code duplicated, block: B:28:0x0151  */
    /* JADX WARN: Code duplicated, block: B:33:0x0177  */
    @Override // defpackage.pq10
    public final lq5 a(oq10 oq10Var, int i) {
        int i2;
        ArrayMap arrayMap;
        Object obj;
        zgl zglVarJ = zgl.j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        zgl zglVarJ2 = zgl.j();
        ArrayList arrayList = new ArrayList();
        yhl yhlVarA = yhl.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int iW = iyi.w(oq10Var, i);
        er2 er2Var = mq10.W0;
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        ebo eboVarI = ebo.i(zglVarJ2);
        ArrayList arrayList10 = new ArrayList(arrayList);
        f6y f6yVar = f6y.b;
        ArrayMap arrayMap2 = new ArrayMap();
        for (String str : yhlVarA.a.keySet()) {
            arrayMap2.put(str, yhlVarA.a.get(str));
            arrayList6 = arrayList6;
        }
        zglVarJ.n(er2Var, new gqv(arrayList5, arrayList6, arrayList7, arrayList8, new y74(arrayList9, eboVarI, iW, false, arrayList10, false, new f6y(arrayMap2), null), null, null, 0, null));
        zglVarJ.n(mq10.Y0, g04.a);
        HashSet hashSet2 = new HashSet();
        zgl zglVarJ3 = zgl.j();
        ArrayList arrayList11 = new ArrayList();
        yhl yhlVarA2 = yhl.a();
        int i3 = cgy.a[oq10Var.ordinal()];
        int i4 = 2;
        if (i3 != 1) {
            if (i3 == 2 && lb9.a.d(PreviewUnderExposureQuirk.class) == null) {
                i4 = 3;
            } else {
                i2 = 1;
            }
            er2 er2Var2 = mq10.X0;
            ArrayList arrayList12 = new ArrayList(hashSet2);
            ebo eboVarI2 = ebo.i(zglVarJ3);
            ArrayList arrayList13 = new ArrayList(arrayList11);
            f6y f6yVar2 = f6y.b;
            arrayMap = new ArrayMap();
            for (String str2 : yhlVarA2.a.keySet()) {
                arrayMap.put(str2, yhlVarA2.a.get(str2));
            }
            zglVarJ.n(er2Var2, new y74(arrayList12, eboVarI2, i2, false, arrayList13, false, new f6y(arrayMap), null));
            er2 er2Var3 = mq10.Z0;
            if (oq10Var == oq10.IMAGE_CAPTURE) {
                obj = hbg.b;
            } else {
                obj = fz3.a;
            }
            zglVarJ.n(er2Var3, obj);
            if (oq10Var == oq10.PREVIEW) {
                zglVarJ.n(dcg.H0, this.b.e());
            }
            zglVarJ.n(dcg.C0, Integer.valueOf(this.b.c(true).getRotation()));
            if (oq10Var != oq10.VIDEO_CAPTURE || oq10Var == oq10.STREAM_SHARING) {
                zglVarJ.n(mq10.e1, Boolean.TRUE);
            }
            return ebo.i(zglVarJ);
        }
        if (i == 2) {
            i4 = 5;
        }
        i2 = i4;
        er2 er2Var4 = mq10.X0;
        ArrayList arrayList14 = new ArrayList(hashSet2);
        ebo eboVarI3 = ebo.i(zglVarJ3);
        ArrayList arrayList15 = new ArrayList(arrayList11);
        f6y f6yVar3 = f6y.b;
        arrayMap = new ArrayMap();
        while (r4.hasNext()) {
            arrayMap.put(str2, yhlVarA2.a.get(str2));
        }
        zglVarJ.n(er2Var4, new y74(arrayList14, eboVarI3, i2, false, arrayList15, false, new f6y(arrayMap), null));
        er2 er2Var5 = mq10.Z0;
        if (oq10Var == oq10.IMAGE_CAPTURE) {
            obj = hbg.b;
        } else {
            obj = fz3.a;
        }
        zglVarJ.n(er2Var5, obj);
        if (oq10Var == oq10.PREVIEW) {
            zglVarJ.n(dcg.H0, this.b.e());
        }
        zglVarJ.n(dcg.C0, Integer.valueOf(this.b.c(true).getRotation()));
        if (oq10Var != oq10.VIDEO_CAPTURE) {
            zglVarJ.n(mq10.e1, Boolean.TRUE);
        } else {
            zglVarJ.n(mq10.e1, Boolean.TRUE);
        }
        return ebo.i(zglVarJ);
    }
}
