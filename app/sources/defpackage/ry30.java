package defpackage;

import android.os.ParcelFileDescriptor;
import android.util.Base64;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.internal.ads.zzduh;
import com.google.android.gms.internal.ads.zzeez;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ry30 implements g560 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ry30(byte b) {
        this.a = b;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) throws IOException {
        zzeez zzeezVar;
        String str = null;
        byte b = 1;
        switch (this.a) {
            case 0:
                return (lpi) ((nv40) obj).b.g();
            case 1:
                Throwable th = (Throwable) obj;
                if (((Boolean) qb40.d.c.a(xa40.ba)).booleanValue()) {
                    g470.A.g.i("GetTopicsApiWithRecordObservationActionHandlerUnsampled", th);
                } else {
                    g470.A.g.g("GetTopicsApiWithRecordObservationActionHandler", th);
                }
                m160 m160Var = o160.c;
                return ha50.e(new mxe(g260.f));
            case 2:
                zvz.O("Error during loading assets.", (Exception) obj);
                return f660.c;
            case 3:
                Throwable cause = (ExecutionException) obj;
                if (cause.getCause() != null) {
                    cause = cause.getCause();
                }
                return ha50.d(cause);
            case 4:
                return ha50.d(new zzduh(5));
            case 5:
                Exception exc = (Exception) obj;
                g470.A.g.g("PreloadedLoader.getTypeTwoAdResponseString", exc);
                if (exc instanceof TimeoutException) {
                    zzeezVar = new zzeez(1, "Timed out waiting for ad response.");
                } else if (exc instanceof zzeez) {
                    zzeezVar = (zzeez) exc;
                } else {
                    zzeezVar = new zzeez(1, exc.getMessage() == null ? "Fetch failed." : exc.getMessage());
                }
                return ha50.d(zzeezVar);
            case 6:
                return f660.c;
            case 7:
                return ha50.e(((qd50) obj).a);
            case 8:
                Throwable cause2 = (ExecutionException) obj;
                if (cause2.getCause() != null) {
                    cause2 = cause2.getCause();
                }
                return ha50.d(cause2);
            case 9:
                ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
                qp40.a.execute(new z250((InputStream) obj, parcelFileDescriptorArrCreatePipe[1], (byte) 9));
                return ha50.e(parcelFileDescriptor);
            case 10:
                return ha50.e(new gk50((String) obj, b));
            case 11:
                return ((Throwable) obj) instanceof TimeoutException ? ha50.e(new gk50(Integer.toString(17), b)) : ha50.e(new gk50(str, b));
            case 12:
                AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
                return appSetIdInfo == null ? ha50.e(new sk50(null, -1, (byte) 0)) : ha50.e(new sk50(appSetIdInfo.getId(), appSetIdInfo.b, (byte) 0));
            case 13:
                mxe mxeVar = (mxe) obj;
                if (mxeVar == null) {
                    return ha50.e(new sk50("", 1, (byte) 2));
                }
                hj60 hj60VarZ = ij60.z();
                for (w6z w6zVar : mxeVar.a) {
                    fj60 fj60VarZ = gj60.z();
                    int i = w6zVar.c;
                    fj60VarZ.d();
                    ((gj60) fj60VarZ.c).zzc = i;
                    long j = w6zVar.b;
                    fj60VarZ.d();
                    ((gj60) fj60VarZ.c).zzd = j;
                    long j2 = w6zVar.a;
                    fj60VarZ.d();
                    ((gj60) fj60VarZ.c).zze = j2;
                    gj60 gj60Var = (gj60) fj60VarZ.c();
                    hj60VarZ.d();
                    ij60.A((ij60) hj60VarZ.c, gj60Var);
                }
                return ha50.e(new sk50(Base64.encodeToString(((ij60) hj60VarZ.c()).c(), 1), 1, (byte) 2));
            case 14:
                AppSetIdInfo appSetIdInfo2 = (AppSetIdInfo) obj;
                return appSetIdInfo2 == null ? ha50.e(new sk50(null, -1, (byte) 3)) : ha50.e(new sk50(appSetIdInfo2.getId(), appSetIdInfo2.b, (byte) 3));
            case 15:
                return f660.c;
            default:
                return ha50.e("");
        }
    }
}
