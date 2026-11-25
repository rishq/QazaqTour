package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Parcelable;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorActivity;
import com.qazaqtour.shared.poi.ui.PoiSelectionSource$Navigator$DeepLink;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vo5 implements p61, e3l, vfy, g {
    public vo5(cdo cdoVar, i710 i710Var) {
        cdoVar.getClass();
        i710Var.getClass();
    }

    public static b1u a(ArrayList arrayList, vie vieVar) {
        return (Intrinsics.f(vieVar, CollectionsKt.U(arrayList)) || Intrinsics.f(vieVar, CollectionsKt.d0(arrayList))) ? new x0u(vieVar) : new w0u(vieVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0185  */
    public static void b(Context context) {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        jhg jhgVar;
        Class cls;
        jhg jhgVar2;
        Object objS0;
        Object objS1;
        jhg jhgVar3 = jhg.g;
        if (qp6.a.contains(jhg.class)) {
            atomicBoolean = null;
        } else {
            try {
                atomicBoolean = jhg.h;
            } catch (Throwable th) {
                qp6.a(jhg.class, th);
                atomicBoolean = null;
            }
        }
        if (!atomicBoolean.get()) {
            Class clsK0 = khg.k0("com.android.billingclient.api.SkuDetailsParams");
            Class clsK1 = khg.k0("com.android.billingclient.api.SkuDetailsParams$Builder");
            if (clsK0 != null && clsK1 != null) {
                Method methodP0 = khg.p0(clsK0, "newBuilder", new Class[0]);
                Method methodP1 = khg.p0(clsK1, "setType", String.class);
                Method methodP2 = khg.p0(clsK1, "setSkusList", List.class);
                Method methodP3 = khg.p0(clsK1, "build", new Class[0]);
                if (methodP0 != null && methodP1 != null && methodP2 != null && methodP3 != null) {
                    jhg jhgVar4 = new jhg(clsK0, clsK1, methodP0, methodP1, methodP2, methodP3);
                    if (!qp6.a.contains(jhg.class)) {
                        try {
                            jhg.g = jhgVar4;
                        } catch (Throwable th2) {
                            qp6.a(jhg.class, th2);
                        }
                    }
                }
            }
            if (qp6.a.contains(jhg.class)) {
                atomicBoolean2 = null;
            } else {
                try {
                    atomicBoolean2 = jhg.h;
                } catch (Throwable th3) {
                    qp6.a(jhg.class, th3);
                    atomicBoolean2 = null;
                }
            }
            atomicBoolean2.set(true);
            if (qp6.a.contains(jhg.class)) {
                jhgVar = null;
            } else {
                try {
                    jhgVar = jhg.g;
                } catch (Throwable th4) {
                    qp6.a(jhg.class, th4);
                    jhgVar = null;
                }
            }
        } else if (qp6.a.contains(jhg.class)) {
            jhgVar = null;
        } else {
            try {
                jhgVar = jhg.g;
            } catch (Throwable th5) {
                qp6.a(jhg.class, th5);
                jhgVar = null;
            }
        }
        jhg jhgVar5 = jhgVar;
        if (jhgVar5 == null) {
            return;
        }
        Class clsK2 = khg.k0("com.android.billingclient.api.BillingClient");
        Class clsK3 = khg.k0("com.android.billingclient.api.Purchase");
        Class clsK4 = khg.k0("com.android.billingclient.api.Purchase$PurchasesResult");
        Class clsK5 = khg.k0("com.android.billingclient.api.SkuDetails");
        Class clsK6 = khg.k0("com.android.billingclient.api.PurchaseHistoryRecord");
        Class clsK7 = khg.k0("com.android.billingclient.api.SkuDetailsResponseListener");
        Class clsK8 = khg.k0("com.android.billingclient.api.PurchaseHistoryResponseListener");
        if (clsK2 == null || clsK4 == null || clsK3 == null || clsK5 == null || clsK7 == null || clsK6 == null || clsK8 == null) {
            return;
        }
        Method methodP4 = khg.p0(clsK2, "queryPurchases", String.class);
        Method methodP5 = khg.p0(clsK4, "getPurchasesList", new Class[0]);
        Method methodP6 = khg.p0(clsK3, "getOriginalJson", new Class[0]);
        Method methodP7 = khg.p0(clsK5, "getOriginalJson", new Class[0]);
        Method methodP8 = khg.p0(clsK6, "getOriginalJson", new Class[0]);
        if (qp6.a.contains(jhgVar5)) {
            cls = null;
        } else {
            try {
                cls = jhgVar5.a;
            } catch (Throwable th6) {
                qp6.a(jhgVar5, th6);
                cls = null;
            }
        }
        Method methodP9 = khg.p0(clsK2, "querySkuDetailsAsync", cls, clsK7);
        Method methodP10 = khg.p0(clsK2, "queryPurchaseHistoryAsync", String.class, clsK8);
        if (methodP4 == null || methodP5 == null || methodP6 == null || methodP7 == null || methodP8 == null || methodP9 == null || methodP10 == null) {
            return;
        }
        Class clsK9 = khg.k0("com.android.billingclient.api.BillingClient$Builder");
        Class clsK10 = khg.k0("com.android.billingclient.api.PurchasesUpdatedListener");
        if (clsK9 == null || clsK10 == null) {
            jhgVar2 = jhgVar5;
            objS0 = null;
        } else {
            Method methodP11 = khg.p0(clsK2, "newBuilder", Context.class);
            Method methodP12 = khg.p0(clsK9, "enablePendingPurchases", new Class[0]);
            Method methodP13 = khg.p0(clsK9, "setListener", clsK10);
            Method methodP14 = khg.p0(clsK9, "build", new Class[0]);
            if (methodP11 == null || methodP12 == null || methodP13 == null || methodP14 == null) {
                jhgVar2 = jhgVar5;
            } else {
                Object objS2 = khg.s0(clsK2, null, methodP11, context);
                if (objS2 == null) {
                    jhgVar2 = jhgVar5;
                    objS0 = null;
                } else {
                    jhgVar2 = jhgVar5;
                    Object objNewProxyInstance = Proxy.newProxyInstance(clsK10.getClassLoader(), new Class[]{clsK10}, new dhg((byte) 1));
                    objNewProxyInstance.getClass();
                    Object objS3 = khg.s0(clsK9, objS2, methodP13, objNewProxyInstance);
                    if (objS3 != null && (objS1 = khg.s0(clsK9, objS3, methodP12, new Object[0])) != null) {
                        objS0 = khg.s0(clsK9, objS1, methodP14, new Object[0]);
                    }
                }
            }
            objS0 = null;
        }
        if (objS0 == null) {
            return;
        }
        fhg fhgVar = new fhg(context, objS0, clsK2, clsK4, clsK3, clsK5, clsK6, clsK7, clsK8, methodP4, methodP5, methodP6, methodP7, methodP8, methodP9, methodP10, jhgVar2);
        if (!qp6.a.contains(fhg.class)) {
            try {
                fhg.u = fhgVar;
            } catch (Throwable th7) {
                qp6.a(fhg.class, th7);
            }
        }
        fhg fhgVarA = fhg.a();
        if (fhgVarA == null) {
            k530.j("null cannot be cast to non-null type com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper");
        } else {
            if (qp6.a.contains(fhg.class)) {
                return;
            }
            try {
                fhgVarA.g();
            } catch (Throwable th8) {
                qp6.a(fhg.class, th8);
            }
        }
    }

    public static String c(t0k t0kVar) {
        t0kVar.getClass();
        return t0kVar.name();
    }

    public static Intent d(Context context, boolean z) {
        Intent intent = new Intent(context, (Class<?>) NavigatorActivity.class);
        intent.putExtra("actionExtendLiveShareDialog", !z);
        intent.putExtra("actionExtendLiveShare", z);
        intent.setFlags(131072);
        return intent;
    }

    public static Intent e(Context context, f0m f0mVar, mm0 mm0Var, qlo qloVar, Long l, PoiSelectionSource$Navigator$DeepLink poiSelectionSource$Navigator$DeepLink, String str, d50 d50Var, int i) {
        int i2 = NavigatorActivity.K;
        Object obj = f0mVar;
        if ((i & 2) != 0) {
            obj = null;
        }
        if ((i & 4) != 0) {
            mm0Var = mm0.Unknown;
        }
        if ((i & 8) != 0) {
            qloVar = null;
        }
        if ((i & 16) != 0) {
            l = null;
        }
        if ((i & 32) != 0) {
            poiSelectionSource$Navigator$DeepLink = null;
        }
        if ((i & 64) != 0) {
            str = null;
        }
        if ((i & 128) != 0) {
            d50Var = null;
        }
        context.getClass();
        mm0Var.getClass();
        Intent intent = new Intent(context, (Class<?>) NavigatorActivity.class);
        intent.putExtra("RECORDER_ACTION", obj instanceof Parcelable ? (Parcelable) obj : null);
        intent.putExtra("poiId", l);
        intent.putExtra("poiSource", poiSelectionSource$Navigator$DeepLink);
        intent.putExtra("entryPoint", mm0Var.ordinal());
        if (qloVar != null) {
            intent.putExtra("overlayType", qloVar.ordinal());
        }
        intent.putExtra("TOOLTIP_ID", str);
        intent.putExtra("waypointRemoteId", d50Var != null ? Long.valueOf(d50Var.a) : null);
        intent.setFlags(131072);
        return intent;
    }

    public static tfg f(ArrayList arrayList) {
        ArrayList arrayList2;
        int i = 0;
        if (Intrinsics.f(CollectionsKt.U(arrayList), CollectionsKt.d0(arrayList))) {
            arrayList2 = new ArrayList(jz4.q(10, arrayList));
            for (Object obj : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    iz4.p();
                    throw null;
                }
                vie vieVar = (vie) obj;
                arrayList2.add(i == 0 ? new w0u(vieVar) : i == arrayList.size() + (-1) ? new z0u(vieVar) : a(arrayList, vieVar));
                i = i2;
            }
        } else {
            arrayList2 = new ArrayList(jz4.q(10, arrayList));
            for (Object obj2 : arrayList) {
                int i3 = i + 1;
                if (i < 0) {
                    iz4.p();
                    throw null;
                }
                vie vieVar2 = (vie) obj2;
                arrayList2.add(i == 0 ? new a1u(vieVar2) : i == arrayList.size() + (-1) ? new y0u(vieVar2) : a(arrayList, vieVar2));
                i = i3;
            }
        }
        return isg.c0(arrayList2);
    }

    public static Set i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList2, x2j.k0(((cuq) it.next()).a));
        }
        return CollectionsKt.Q0(arrayList2);
    }

    public static t0k j(String str) {
        str.getClass();
        return t0k.valueOf(str);
    }

    @Override // defpackage.e3l
    public d3l build() {
        return qp8.a;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public File h(File file, File file2, int i, int i2) {
        int i3;
        File file3;
        Matrix matrixR0;
        Throwable th;
        Bitmap bitmapCreateBitmap;
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(absolutePath, options);
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        String str = options.outMimeType;
        StringBuilder sbS = d6e.s(i5, i4, "input dimensions: ", " x ", " (");
        sbS.append(str);
        sbS.append(")");
        y.e("PhotoCompressor", sbS.toString());
        Integer numValueOf = Integer.valueOf(i5);
        Integer numValueOf2 = Integer.valueOf(i4);
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        if (iIntValue <= iIntValue2) {
            i3 = 1;
            while (true) {
                if (iIntValue2 / i3 < i && iIntValue / i3 < i2) {
                    break;
                }
                i3 *= 2;
            }
        } else {
            i3 = 1;
            while (true) {
                if (iIntValue2 / i3 < i2 && iIntValue / i3 < i) {
                    break;
                }
                i3 *= 2;
            }
        }
        y.e("PhotoCompressor", "sampleSize : " + i3 + ServerSentEventKt.SPACE);
        if (file2 == null) {
            file3 = new File(file.getParent() + File.separatorChar + byc.j(file) + "-compressed.jpg");
        } else {
            file3 = file2;
        }
        boolean z2 = false;
        try {
            try {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = false;
                options2.inSampleSize = i3;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options2);
                if (bitmapDecodeFile == null) {
                    y.c("PhotoCompressor", "Bitmap decode is null: " + file.getAbsolutePath(), true);
                } else {
                    try {
                        matrixR0 = gjk.R0(new k1b(file.getAbsolutePath()));
                    } catch (IOException e) {
                        y.b("PhotoCompressor", "Failed to read EXIF data: " + file.getAbsolutePath(), e);
                        matrixR0 = null;
                    }
                    if (matrixR0 != null && (bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrixR0, true)) != null) {
                        bitmapDecodeFile = bitmapCreateBitmap;
                    }
                    File parentFile = file3.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        try {
                            if (bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream)) {
                                fileOutputStream.flush();
                                try {
                                    y.e("PhotoCompressor", "image output dimensions: " + bitmapDecodeFile.getWidth() + " x " + bitmapDecodeFile.getHeight());
                                    y.e("PhotoCompressor", "image output file size: " + file3.length() + " bytes");
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        vbh.o(fileOutputStream, th);
                                        throw th3;
                                    }
                                }
                            } else {
                                y.c("PhotoCompressor", "Failed to compress and write file: " + file3.getAbsolutePath(), true);
                                z = false;
                            }
                            Unit unit = Unit.a;
                            fileOutputStream.close();
                            z2 = z;
                        } catch (Throwable th4) {
                            th = th4;
                            z = false;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        z2 = z;
                        y.b("PhotoCompressor", "IO error in scaleAndSaveFile: " + file.getAbsolutePath(), e);
                        if (z2) {
                            return file3;
                        }
                        return null;
                    } catch (OutOfMemoryError e3) {
                        e = e3;
                        z2 = z;
                        y.b("PhotoCompressor", "Out of memory in scaleAndSaveFile: " + file.getAbsolutePath(), e);
                        if (z2) {
                            return file3;
                        }
                        return null;
                    }
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (OutOfMemoryError e5) {
            e = e5;
        }
        if (z2) {
            return file3;
        }
        return null;
    }

    @Override // defpackage.p61
    public void t(Object obj) {
    }

    public /* synthetic */ vo5() {
    }

    public vo5(gjk gjkVar) {
    }
}
