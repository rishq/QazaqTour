package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z640 extends qq40 {
    public final /* synthetic */ byte a = 1;

    /* JADX WARN: Illegal instructions before constructor call */
    public z640(Context context, Looper looper, i33 i33Var, j33 j33Var) {
        int i = rm40.a;
        Context applicationContext = context.getApplicationContext();
        super(123, i33Var, j33Var, applicationContext == null ? context : applicationContext, looper);
    }

    public boolean b() {
        return ((Boolean) qb40.d.c.a(xa40.P1)).booleanValue() && coj.w(tj60.a, getAvailableFeatures());
    }

    @Override // defpackage.m33
    public final IInterface createServiceInterface(IBinder iBinder) {
        switch (this.a) {
            case 0:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
                return iInterfaceQueryLocalInterface instanceof b740 ? (b740) iInterfaceQueryLocalInterface : new b740(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService", (byte) 3);
            case 1:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
                return iInterfaceQueryLocalInterface2 instanceof hg40 ? (hg40) iInterfaceQueryLocalInterface2 : new hg40(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService", (byte) 3);
            default:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface3 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
                return iInterfaceQueryLocalInterface3 instanceof cm40 ? (cm40) iInterfaceQueryLocalInterface3 : new bm40(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService", (byte) 3);
        }
    }

    @Override // defpackage.m33
    public Feature[] getApiFeatures() {
        switch (this.a) {
            case 0:
                return tj60.b;
            default:
                return super.getApiFeatures();
        }
    }

    @Override // defpackage.m33
    public int getMinApkVersion() {
        switch (this.a) {
            case 2:
                long jLongValue = ((Long) mc40.a.e()).longValue();
                return jLongValue < 0 ? a.GOOGLE_PLAY_SERVICES_VERSION_CODE : (int) jLongValue;
            default:
                return super.getMinApkVersion();
        }
    }

    @Override // defpackage.m33
    public final String getServiceDescriptor() {
        switch (this.a) {
            case 0:
                return "com.google.android.gms.ads.internal.cache.ICacheService";
            case 1:
                return "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService";
            default:
                return "com.google.android.gms.ads.internal.request.IAdRequestService";
        }
    }

    @Override // defpackage.m33
    public final String getStartServiceAction() {
        switch (this.a) {
            case 0:
                return "com.google.android.gms.ads.service.CACHE";
            case 1:
                return "com.google.android.gms.ads.service.HTTP";
            default:
                return "com.google.android.gms.ads.service.START";
        }
    }

    public /* synthetic */ z640(int i, i33 i33Var, j33 j33Var, Context context, Looper looper) {
        super(i, i33Var, j33Var, context, looper);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z640(Context context, Looper looper, jd50 jd50Var, jd50 jd50Var2) {
        int i = rm40.a;
        Context applicationContext = context.getApplicationContext();
        super(8, jd50Var, jd50Var2, applicationContext == null ? context : applicationContext, looper);
    }
}
