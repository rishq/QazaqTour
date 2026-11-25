package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import defpackage.dtx;
import defpackage.etx;
import defpackage.gtx;
import defpackage.itx;
import defpackage.tur;
import defpackage.yjx;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements tur {
    public static final dtx a;
    public static final dtx b;
    public static final HashSet c;
    public static final HashSet d;

    static {
        dtx dtxVar = new dtx();
        gtx gtxVar = gtx.YUV;
        etx etxVar = etx.VGA;
        dtxVar.a(itx.a(gtxVar, etxVar));
        gtx gtxVar2 = gtx.PRIV;
        etx etxVar2 = etx.PREVIEW;
        dtxVar.a(itx.a(gtxVar2, etxVar2));
        etx etxVar3 = etx.MAXIMUM;
        dtxVar.a(itx.a(gtxVar, etxVar3));
        a = dtxVar;
        dtx dtxVar2 = new dtx();
        yjx.t(gtxVar2, etxVar2, dtxVar2, gtxVar2, etxVar);
        dtxVar2.a(itx.a(gtxVar, etxVar3));
        b = dtxVar2;
        c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"));
        d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"));
    }

    public static boolean b() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator it = d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
