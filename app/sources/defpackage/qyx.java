package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.location.zzac;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qyx implements iys, kx9 {
    public static final /* synthetic */ qyx c = new qyx(7);
    public final /* synthetic */ byte b;

    public /* synthetic */ qyx(byte b) {
        this.b = b;
    }

    public static vie d(vie vieVar, double d, double d2) {
        vieVar.getClass();
        double d3 = d / 6371009.0d;
        double radians = Math.toRadians(d2);
        double radians2 = Math.toRadians(vieVar.b);
        double radians3 = Math.toRadians(vieVar.c);
        double dCos = Math.cos(d3);
        double dSin = Math.sin(d3);
        double dSin2 = Math.sin(radians2);
        double dCos2 = dSin * Math.cos(radians2);
        double dCos3 = (Math.cos(radians) * dCos2) + (dCos * dSin2);
        return new vie(qwr.b(Math.asin(dCos3)), qwr.b(radians3 + Math.atan2(Math.sin(radians) * dCos2, dCos - (dSin2 * dCos3))), (n3l) null);
    }

    public long a() {
        switch (this.b) {
            case 4:
                return SystemClock.elapsedRealtime();
            default:
                return System.currentTimeMillis();
        }
    }

    @Override // defpackage.kx9
    public int b(Context context, String str, boolean z) {
        return nx9.d(context, str, z);
    }

    @Override // defpackage.kx9
    public int c(Context context, String str) {
        return nx9.a(context, str);
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        ((zg50) mh1Var).c(new zzac(false, null), heyVar);
    }

    public String toString() {
        switch (this.b) {
            case 6:
                return "NULL_VALUE";
            default:
                return super.toString();
        }
    }
}
