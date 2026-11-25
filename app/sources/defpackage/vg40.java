package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.gms.wearable.internal.zzbu;
import com.google.android.gms.wearable.internal.zzho;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vg40 extends x470 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ AbstractSafeParcelable m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg40(n1f n1fVar, PutDataRequest putDataRequest) {
        super(n1fVar);
        this.m = putDataRequest;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ ict b(Status status) {
        switch (this.l) {
            case 0:
                return status;
            default:
                return new v150(status, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01d1  */
    @Override // defpackage.n33
    public final void h(mh1 mh1Var) throws Throwable {
        File file;
        File fileA;
        byte b = this.l;
        byte b2 = 0;
        AbstractSafeParcelable abstractSafeParcelable = this.m;
        switch (b) {
            case 0:
                String str = ((zzbu) abstractSafeParcelable).b;
                tz50 tz50Var = (tz50) ((jq60) mh1Var).getService();
                qo60 qo60Var = new qo60(this, b2);
                Parcel parcelE1 = tz50Var.E1();
                int i = vq40.a;
                parcelE1.writeStrongBinder(qo60Var);
                parcelE1.writeString(str);
                tz50Var.i1(32, parcelE1);
                return;
            default:
                jq60 jq60Var = (jq60) mh1Var;
                PutDataRequest putDataRequest = (PutDataRequest) abstractSafeParcelable;
                jq60Var.getClass();
                Map mapE0 = putDataRequest.e0();
                Uri uri = putDataRequest.b;
                Iterator it = mapE0.entrySet().iterator();
                while (it.hasNext()) {
                    Asset asset = (Asset) ((Map.Entry) it.next()).getValue();
                    if (asset.b == null && asset.c == null && asset.d == null && asset.e == null) {
                        k530.l(u.j("Put for ", String.valueOf(uri), " contains invalid asset: ", String.valueOf(asset)));
                        return;
                    }
                }
                cn1.y(uri, "uri must not be null");
                PutDataRequest putDataRequest2 = new PutDataRequest(uri, new Bundle(), null, PutDataRequest.f);
                putDataRequest2.d = putDataRequest.d;
                if (putDataRequest.e == 0) {
                    putDataRequest2.e = 0L;
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : putDataRequest.e0().entrySet()) {
                    Asset asset2 = (Asset) entry.getValue();
                    byte[] bArr = asset2.b;
                    ParcelFileDescriptor parcelFileDescriptor = asset2.d;
                    Uri uri2 = asset2.e;
                    if (bArr != null) {
                        try {
                            ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                            if (Log.isLoggable("WearableClient", 3)) {
                                String strValueOf = String.valueOf(asset2);
                                String strValueOf2 = String.valueOf(parcelFileDescriptorArrCreatePipe[b2]);
                                String strValueOf3 = String.valueOf(parcelFileDescriptorArrCreatePipe[1]);
                                StringBuilder sbW = rr4.w("processAssets: replacing data with FD in asset: ", strValueOf, " read:", strValueOf2, " write:");
                                sbW.append(strValueOf3);
                                Log.d("WearableClient", sbW.toString());
                            }
                            String str2 = (String) entry.getKey();
                            ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptorArrCreatePipe[b2];
                            cn1.x(parcelFileDescriptor2);
                            putDataRequest2.n0(str2, new Asset(null, null, parcelFileDescriptor2, null));
                            FutureTask futureTask = new FutureTask(new y240(parcelFileDescriptorArrCreatePipe[1], asset2.b, (byte) 15));
                            arrayList.add(futureTask);
                            jq60Var.a.submit(futureTask);
                        } catch (IOException e) {
                            i1f.n("Unable to create ParcelFileDescriptor for asset in request: ".concat(String.valueOf(putDataRequest)), e);
                            return;
                        }
                    } else {
                        b2 = b2;
                        if (uri2 != null) {
                            try {
                                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = jq60Var.getContext().getContentResolver().openFileDescriptor(uri2, "r");
                                cn1.x(parcelFileDescriptorOpenFileDescriptor);
                                putDataRequest2.n0((String) entry.getKey(), new Asset(null, null, parcelFileDescriptorOpenFileDescriptor, null));
                            } catch (FileNotFoundException unused) {
                                new dp60(this, arrayList).n3(new zzho(4005, null));
                                Log.w("WearableClient", "Couldn't resolve asset URI: ".concat(String.valueOf(uri2)));
                                return;
                            }
                        } else if (parcelFileDescriptor != null) {
                            try {
                                fileA = gz50.a(parcelFileDescriptor, (File) jq60Var.m.b());
                                try {
                                    try {
                                        ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(fileA, 268435456);
                                        cn1.x(parcelFileDescriptorOpen);
                                        putDataRequest2.n0((String) entry.getKey(), new Asset(null, null, parcelFileDescriptorOpen, null));
                                        if (fileA != null) {
                                            fileA.delete();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        file = fileA;
                                        if (file != null) {
                                            file.delete();
                                        }
                                        throw th;
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    Log.w("WearableClient", "DataItem asset copy failed", e);
                                    new dp60(this, arrayList).n3(new zzho(4005, null));
                                    Log.w("WearableClient", "Couldn't asset from a file descriptor: " + String.valueOf(parcelFileDescriptor));
                                    if (fileA != null) {
                                        fileA.delete();
                                        return;
                                    }
                                    return;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                fileA = null;
                            } catch (Throwable th2) {
                                th = th2;
                                file = null;
                                if (file != null) {
                                    file.delete();
                                }
                                throw th;
                            }
                        } else {
                            putDataRequest2.n0((String) entry.getKey(), asset2);
                        }
                    }
                    b2 = b2;
                }
                tz50 tz50Var2 = (tz50) jq60Var.getService();
                dp60 dp60Var = new dp60(this, arrayList);
                Parcel parcelE2 = tz50Var2.E1();
                int i2 = vq40.a;
                parcelE2.writeStrongBinder(dp60Var);
                vq40.c(parcelE2, putDataRequest2);
                tz50Var2.i1(6, parcelE2);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg40(zzbu zzbuVar, n1f n1fVar) {
        super(n1fVar);
        this.m = zzbuVar;
    }
}
