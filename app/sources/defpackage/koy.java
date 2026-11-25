package defpackage;

import android.content.Context;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class koy {
    public static int a(Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    public static String b(int i) {
        switch (i) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
            case 9:
            case 11:
            case 12:
            default:
                return rr4.q(new StringBuilder(String.valueOf(i).length() + 21), "unknown status code: ", i);
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 10:
                return "DEVELOPER_ERROR";
            case 13:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case 15:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case 18:
                return "DEAD_CLIENT";
            case 19:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case 21:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case 22:
                return "RECONNECTION_TIMED_OUT";
        }
    }

    public static boolean c(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static final int d(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final ioy e(ioy ioyVar, huh huhVar) {
        nvw nvwVar = ioyVar.a;
        wly wlyVar = ovw.d;
        wly wlyVar2 = nvwVar.a;
        if (wlyVar2.equals(jy9.I)) {
            wlyVar2 = ovw.d;
        }
        wly wlyVar3 = wlyVar2;
        long j = nvwVar.b;
        soy[] soyVarArr = qoy.b;
        if ((j & 1095216660480L) == 0) {
            j = ovw.a;
        }
        long j2 = j;
        grd grdVar = nvwVar.c;
        if (grdVar == null) {
            grdVar = grd.h;
        }
        grd grdVar2 = grdVar;
        crd crdVar = nvwVar.d;
        crd crdVar2 = new crd(crdVar != null ? crdVar.a : 0);
        drd drdVar = nvwVar.e;
        drd drdVar2 = new drd(drdVar != null ? drdVar.a : 65535);
        gqd gqdVar = nvwVar.f;
        if (gqdVar == null) {
            gqdVar = gqd.b;
        }
        gqd gqdVar2 = gqdVar;
        String str = nvwVar.g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j3 = nvwVar.h;
        if ((j3 & 1095216660480L) == 0) {
            j3 = ovw.b;
        }
        long j4 = j3;
        s73 s73Var = nvwVar.i;
        float f = s73Var != null ? s73Var.a : 0.0f;
        s73 s73Var2 = new s73(Float.isNaN(f) ? 0.0f : f);
        xly xlyVar = nvwVar.j;
        if (xlyVar == null) {
            xlyVar = xly.c;
        }
        xly xlyVar2 = xlyVar;
        w7j w7jVarL = nvwVar.k;
        if (w7jVarL == null) {
            w7j w7jVar = w7j.d;
            w7jVarL = gfq.a.l();
        }
        w7j w7jVar2 = w7jVarL;
        long j5 = nvwVar.l;
        if (j5 == 16) {
            j5 = ovw.c;
        }
        long j6 = j5;
        ujy ujyVar = nvwVar.m;
        if (ujyVar == null) {
            ujyVar = ujy.b;
        }
        ujy ujyVar2 = ujyVar;
        fwv fwvVar = nvwVar.n;
        if (fwvVar == null) {
            fwvVar = fwv.d;
        }
        fwv fwvVar2 = fwvVar;
        vbh vbhVar = nvwVar.o;
        if (vbhVar == null) {
            vbhVar = cyc.g;
        }
        nvw nvwVar2 = new nvw(wlyVar3, j2, grdVar2, crdVar2, drdVar2, gqdVar2, str2, j4, s73Var2, xlyVar2, w7jVar2, j6, ujyVar2, fwvVar2, null, vbhVar);
        n2p n2pVar = ioyVar.b;
        int i = o2p.b;
        int i2 = n2pVar.a;
        int i3 = 5;
        if (i2 == 0) {
            i2 = 5;
        }
        int i4 = n2pVar.b;
        if (i4 == 3) {
            int i5 = joy.a[huhVar.ordinal()];
            if (i5 == 1) {
                i3 = 4;
            } else if (i5 != 2) {
                k530.a();
                return null;
            }
            i4 = i3;
        } else if (i4 == 0) {
            int i6 = joy.a[huhVar.ordinal()];
            if (i6 == 1) {
                i4 = 1;
            } else {
                if (i6 != 2) {
                    k530.a();
                    return null;
                }
                i4 = 2;
            }
        }
        long j7 = n2pVar.c;
        if ((j7 & 1095216660480L) == 0) {
            j7 = o2p.a;
        }
        yly ylyVar = n2pVar.d;
        if (ylyVar == null) {
            ylyVar = yly.c;
        }
        kfq kfqVar = n2pVar.e;
        tbi tbiVar = n2pVar.f;
        int i7 = n2pVar.g;
        if (i7 == 0) {
            i7 = r9i.b;
        }
        int i8 = n2pVar.h;
        if (i8 == 0) {
            i8 = 1;
        }
        nny nnyVar = n2pVar.i;
        if (nnyVar == null) {
            nnyVar = nny.c;
        }
        return new ioy(nvwVar2, new n2p(i2, i4, j7, ylyVar, kfqVar, tbiVar, i7, i8, nnyVar), ioyVar.c);
    }
}
