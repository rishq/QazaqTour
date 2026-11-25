package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.hardware.camera2.CameraCaptureSession;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Parcel;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import ch.qos.logback.classic.Level;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.google.android.gms.common.GoogleApiAvailability;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mpd implements xjc, gsy, x3o, c5c, yzg, rn8, vfy, t5e, x88 {
    public static final fr3 d = new fr3(1);
    public static final String[] e = {"_data"};
    public final /* synthetic */ byte b;
    public Object c;

    /* JADX WARN: Code duplicated, block: B:13:0x0028 A[PHI: r11
  0x0028: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:5:0x0019, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    public mpd(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        int i2 = 4;
        this.b = (byte) 4;
        int length = fArr.length - 1;
        kz1[][] kz1VarArr = new kz1[length][];
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i5 < length) {
            int i6 = iArr[i5];
            int i7 = 3;
            if (i6 == 0) {
                i = i7;
            } else if (i6 == 1) {
                i3 = 1;
                i = i3;
            } else {
                if (i6 != 2) {
                    if (i6 == 3) {
                        if (i3 != 1) {
                            i3 = 1;
                        }
                        i = i3;
                    } else if (i6 != i2) {
                        i7 = 5;
                        if (i6 != 5) {
                            i = i4;
                        } else {
                            i = i7;
                        }
                    } else {
                        i = i2;
                    }
                }
                i3 = 2;
                i = i3;
            }
            float[] fArr3 = fArr2[i5];
            int i8 = i5 + 1;
            float[] fArr4 = fArr2[i8];
            float f = fArr[i5];
            float f2 = fArr[i8];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            kz1[] kz1VarArr2 = new kz1[length2];
            int i9 = 0;
            while (i9 < length2) {
                int i10 = i9 * 2;
                int i11 = i9;
                int i12 = i10 + 1;
                kz1VarArr2[i11] = new kz1(i, f, f2, fArr3[i10], fArr3[i12], fArr4[i10], fArr4[i12]);
                i9 = i11 + 1;
            }
            kz1VarArr[i5] = kz1VarArr2;
            i5 = i8;
            i4 = i;
            i2 = 4;
        }
        this.c = kz1VarArr;
    }

    public static void d(ZipOutputStream zipOutputStream, File file, File file2) throws IOException {
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        List<File> listP = w52.P(fileArrListFiles, new gp6((byte) 20));
        if (listP.isEmpty()) {
            zipOutputStream.putNextEntry(new ZipEntry(c.r(file.toPath().relativize(file2.toPath()).toString(), File.separatorChar, '/').concat("/")));
            zipOutputStream.closeEntry();
            return;
        }
        for (File file3 : listP) {
            if (file3.isDirectory()) {
                d(zipOutputStream, file, file3);
            } else {
                zipOutputStream.putNextEntry(new ZipEntry(c.r(file.toPath().relativize(file3.toPath()).toString(), File.separatorChar, '/')));
                FileInputStream fileInputStream = new FileInputStream(file3);
                try {
                    jq6.u(fileInputStream, zipOutputStream);
                    fileInputStream.close();
                    zipOutputStream.closeEntry();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        }
    }

    public static mpd k(lq5 lq5Var) {
        mpd mpdVar = new mpd((byte) 8);
        lq5Var.a(new e30((Object) mpdVar, (Object) lq5Var, (byte) 5));
        return mpdVar;
    }

    public static vei x(int i, List list) {
        vei veiVarB = a.b();
        int i2 = i + 1;
        List listS = x2j.S(((vr7) list.get(i - 1)).b().c(), ((vr7) list.get(i2)).b().c());
        tr7 tr7Var = vr7.a;
        b1u b1uVarB = ((vr7) list.get(i2)).b();
        ur7 ur7Var = ur7.FreeDraw;
        tr7Var.getClass();
        veiVarB.add(new d7u(i2, tr7.a(b1uVarB, listS, ur7Var)));
        veiVarB.add(new b7u(i));
        return a.a(veiVarB);
    }

    @Override // defpackage.rn8
    public int F(int i, byte[] bArr) {
        ByteBuffer byteBuffer = (ByteBuffer) this.c;
        int iMin = Math.min(i, byteBuffer.remaining());
        if (iMin == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        m73 m73Var = (m73) this.c;
        m73Var.h = i530Var.a();
        m73Var.i = i530Var.b();
        m73Var.j = i530Var.c();
        m73Var.m();
        return i530Var;
    }

    @Override // defpackage.rn8
    public short T() throws DefaultImageHeaderParser$Reader$EndOfFileException {
        ByteBuffer byteBuffer = (ByteBuffer) this.c;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    @Override // defpackage.x88
    public Object a() {
        ijs ijsVar = (ijs) this.c;
        ijsVar.reset();
        return ijsVar;
    }

    @Override // defpackage.gsy
    public Cursor b(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.c).query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, e, "kind = 1 AND video_id = ?", new String[]{lastPathSegment}, null);
    }

    @Override // defpackage.x88
    public void c() {
        ((ijs) this.c).b();
    }

    public owm e() {
        return new owm((Object) ebo.i((zgl) this.c), (byte) 11);
    }

    public long f() {
        int i = vz4.k;
        long j = ((Parcel) this.c).readLong();
        long j2 = 63 & j;
        if (j2 >= 16) {
            j = (j & (-64)) | (j2 + 1);
        }
        k610 k610Var = l610.c;
        return j;
    }

    @Override // defpackage.vfy
    public void g(eaz eazVar, ruw ruwVar, ivw ivwVar) {
        eazVar.getClass();
        ruwVar.getClass();
        if ((ivwVar instanceof tz0) || (ivwVar instanceof jvw)) {
            return;
        }
        f8a f8aVar = (f8a) this.c;
        f8aVar.r(eazVar, new gd8((Object) ivwVar, (Object) f8aVar, (Object) eazVar, (byte) 8));
    }

    @Override // defpackage.xjc
    public void h(View view) {
        view.getClass();
        npd npdVar = (npd) this.c;
        yjc yjcVar = npdVar.f.f;
        yjcVar.getClass();
    }

    @Override // defpackage.xjc
    public void i(View view) {
        view.getClass();
    }

    public long j() {
        long j;
        Parcel parcel = (Parcel) this.c;
        byte b = parcel.readByte();
        if (b == 1) {
            j = 4294967296L;
        } else {
            j = b == 2 ? 8589934592L : 0L;
        }
        return soy.a(j, 0L) ? qoy.c : roy.l(j, parcel.readFloat());
    }

    public tsa l(Context context) {
        Object fctVar;
        s0o s0oVar = (s0o) this.c;
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        googleApiAvailability.getClass();
        int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(context);
        Object systemService = context.getSystemService("location");
        systemService.getClass();
        LocationManager locationManager = (LocationManager) systemService;
        List<String> allProviders = locationManager.getAllProviders();
        allProviders.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : allProviders) {
            arrayList.add(String.format(Locale.US, "%s: %s", Arrays.copyOf(new Object[]{str, Boolean.valueOf(locationManager.isProviderEnabled(str))}, 2)));
        }
        try {
            ect ectVar = gct.c;
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                fctVar = new s93((((double) intentRegisterReceiver.getIntExtra("level", -1)) / ((double) intentRegisterReceiver.getIntExtra("scale", -1))) * 100.0d, intExtra == 2 || intExtra == 5);
            } else {
                fctVar = null;
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        return new tsa(GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE, iIsGooglePlayServicesAvailable, Runtime.getRuntime().freeMemory(), new pl40(context), CollectionsKt.b0(arrayList, null, null, null, null, 63), gct.b(fctVar) == null ? (s93) fctVar : null, s0oVar.isConnected(), s0oVar.a());
    }

    public HashMap m(Context context) {
        HashMap map = new HashMap();
        tsa tsaVarL = l(context);
        map.put("play_api_version", String.valueOf(tsaVarL.a));
        map.put("play_api_status", String.valueOf(tsaVarL.b));
        map.put("memory_free", String.valueOf(tsaVarL.c));
        pl40 pl40Var = tsaVarL.d;
        map.put("power_saving_mode", String.valueOf((Boolean) pl40Var.c));
        Boolean bool = (Boolean) pl40Var.d;
        if (bool != null) {
            map.put("battery_optimization_ignored", String.valueOf(bool.booleanValue()));
        }
        Boolean bool2 = (Boolean) pl40Var.e;
        if (bool2 != null) {
            map.put("device_idle_mode", String.valueOf(bool2.booleanValue()));
        }
        Object systemService = context.getSystemService("location");
        systemService.getClass();
        LocationManager locationManager = (LocationManager) systemService;
        List<String> allProviders = locationManager.getAllProviders();
        allProviders.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : allProviders) {
            arrayList.add(String.format(Locale.US, "%s: %s", Arrays.copyOf(new Object[]{str, Boolean.valueOf(locationManager.isProviderEnabled(str))}, 2)));
        }
        map.put("provider_statuses", tsaVarL.e);
        s93 s93Var = tsaVarL.f;
        if (s93Var != null) {
            map.put("battery_charging", String.valueOf(s93Var.b));
            map.put("battery_level", String.valueOf(s93Var.a));
        } else {
            map.put("battery_level", "-1");
        }
        map.put("connectivity_network", String.valueOf(tsaVarL.g));
        map.put("connectivity_wifi", String.valueOf(tsaVarL.h));
        return map;
    }

    @Override // defpackage.vfy
    public void n(eaz eazVar, ruw ruwVar, hvw hvwVar) {
        eazVar.getClass();
        ruwVar.getClass();
        f8a f8aVar = (f8a) this.c;
        String id = eazVar.getId();
        id.getClass();
        ne20 ne20Var = (ne20) f8aVar.f;
        v7a v7aVarM = ne20Var.m(id);
        if (v7aVarM != null) {
            String str = hvwVar.a;
            str.getClass();
            String strK = ne20Var.k(eazVar, str);
            ne20Var.p(strK, v7aVarM);
            tfj.i(f8aVar.e, "EmbracePerformanceLogger", u.j("(", eazVar.getId(), ") Mark Start: ", strK), null, 12);
        }
    }

    @Override // defpackage.rn8
    public int o() {
        return T() | (T() << 8);
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        ((tw3) this.c).b(th);
    }

    @Override // defpackage.t5e
    public void onSuccess(Object obj) {
        tw3 tw3Var = (tw3) this.c;
        try {
            tw3Var.a(obj);
        } catch (Throwable th) {
            tw3Var.b(th);
        }
    }

    public void p(float f, float[] fArr) {
        kz1[][] kz1VarArr = (kz1[][]) this.c;
        int length = kz1VarArr.length - 1;
        int i = 0;
        float f2 = kz1VarArr[0][0].a;
        float f3 = kz1VarArr[length][0].b;
        int length2 = fArr.length;
        if (f < f2 || f > f3) {
            if (f > f3) {
                f2 = f3;
            } else {
                length = 0;
            }
            float f4 = f - f2;
            int i2 = 0;
            while (i < length2 - 1) {
                kz1 kz1Var = kz1VarArr[length][i2];
                boolean z = kz1Var.p;
                float f5 = kz1Var.r;
                float f6 = kz1Var.q;
                if (z) {
                    float f7 = kz1Var.a;
                    float f8 = kz1Var.k;
                    float f9 = kz1Var.c;
                    fArr[i] = (f6 * f4) + u.a(kz1Var.e, f9, (f2 - f7) * f8, f9);
                    float f10 = kz1Var.d;
                    fArr[i + 1] = (f5 * f4) + u.a(kz1Var.f, f10, (f2 - f7) * f8, f10);
                } else {
                    kz1Var.c(f2);
                    fArr[i] = (kz1Var.a() * f4) + (kz1Var.n * kz1Var.h) + f6;
                    fArr[i + 1] = (kz1Var.b() * f4) + (kz1Var.o * kz1Var.i) + f5;
                }
                i += 2;
                i2++;
            }
            return;
        }
        boolean z2 = false;
        for (kz1[] kz1VarArr2 : kz1VarArr) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < length2 - 1) {
                kz1 kz1Var2 = kz1VarArr2[i4];
                if (f <= kz1Var2.b) {
                    if (kz1Var2.p) {
                        float f11 = kz1Var2.a;
                        float f12 = kz1Var2.k;
                        float f13 = kz1Var2.c;
                        fArr[i3] = u.a(kz1Var2.e, f13, (f - f11) * f12, f13);
                        float f14 = (f - f11) * f12;
                        float f15 = kz1Var2.d;
                        fArr[i3 + 1] = u.a(kz1Var2.f, f15, f14, f15);
                    } else {
                        kz1Var2.c(f);
                        fArr[i3] = (kz1Var2.n * kz1Var2.h) + kz1Var2.q;
                        fArr[i3 + 1] = (kz1Var2.o * kz1Var2.i) + kz1Var2.r;
                    }
                    z2 = true;
                }
                i3 += 2;
                i4++;
            }
            if (z2) {
                return;
            }
        }
    }

    public void q(float f, float[] fArr) {
        kz1[][] kz1VarArr = (kz1[][]) this.c;
        float f2 = kz1VarArr[0][0].a;
        float f3 = kz1VarArr[kz1VarArr.length - 1][0].b;
        if (f < f2) {
            f = f2;
        }
        if (f <= f3) {
            f3 = f;
        }
        int length = fArr.length;
        boolean z = false;
        for (kz1[] kz1VarArr2 : kz1VarArr) {
            int i = 0;
            int i2 = 0;
            while (i < length - 1) {
                kz1 kz1Var = kz1VarArr2[i2];
                if (f3 <= kz1Var.b) {
                    if (kz1Var.p) {
                        fArr[i] = kz1Var.q;
                        fArr[i + 1] = kz1Var.r;
                    } else {
                        kz1Var.c(f3);
                        fArr[i] = kz1Var.a();
                        fArr[i + 1] = kz1Var.b();
                    }
                    z = true;
                }
                i += 2;
                i2++;
            }
            if (z) {
                return;
            }
        }
    }

    @Override // defpackage.c5c
    public zgl r() {
        throw null;
    }

    @Override // defpackage.yzg
    public void s() {
        mgl mglVar;
        mtk mtkVar;
        switch (this.b) {
            case 10:
                qt6 qt6Var = (qt6) this.c;
                String strR = x9j.R(qt6Var.t);
                ws6 ws6Var = qt6Var.D;
                if (ws6Var != null && (mglVar = ws6Var.i) != null) {
                    mglVar.k(strR);
                    break;
                }
                break;
            case 16:
                fz9 fz9Var = (fz9) this.c;
                String strR2 = x9j.R(fz9Var.v);
                i60 i60Var = fz9Var.y;
                if (i60Var != null) {
                    ((mgl) i60Var.f).k(strR2);
                }
                break;
            default:
                eyd eydVar = (eyd) this.c;
                String strR3 = x9j.R(eydVar.G);
                pfs pfsVar = eydVar.C;
                if (pfsVar != null && (mtkVar = pfsVar.i) != null) {
                    mtkVar.k(strR3);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.rn8
    public long skip(long j) {
        ByteBuffer byteBuffer = (ByteBuffer) this.c;
        int iMin = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0207  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01f9 -> B:73:0x0200). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0207 -> B:75:0x0218). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object t(int r11, defpackage.yk6 r12, defpackage.pau r13, java.util.List r14) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mpd.t(int, yk6, pau, java.util.List):java.lang.Object");
    }

    public boolean u(d40 d40Var) {
        c50 c50Var;
        if (d40Var == null || (c50Var = d40Var.i) == null) {
            return false;
        }
        ws10 ws10Var = ((s9) this.c).a.k;
        ws10Var.getClass();
        return ws10Var.p() == c50Var.c;
    }

    public void v() {
        dbg dbgVar = (dbg) this.c;
        synchronized (dbgVar.r) {
            try {
                Integer num = (Integer) dbgVar.r.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != dbgVar.E()) {
                    dbgVar.H();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(int i, yk6 yk6Var, pau pauVar, List list) {
        cve cveVar;
        vr7 vr7Var;
        int i2;
        if (yk6Var instanceof cve) {
            cveVar = (cve) yk6Var;
            int i3 = cveVar.n;
            if ((i3 & Level.ALL_INT) != 0) {
                cveVar.n = i3 - Level.ALL_INT;
            } else {
                cveVar = new cve(this, yk6Var);
            }
        } else {
            cveVar = new cve(this, yk6Var);
        }
        Object obj = cveVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = cveVar.n;
        if (i4 == 0) {
            hzg.W(obj);
            int i5 = i + 1;
            vr7 vr7Var2 = (vr7) list.get(i - 1);
            zxm zxmVar = (zxm) this.c;
            vie vieVarC = vr7Var2.b().c();
            vie vieVarC2 = ((vr7) list.get(i5)).b().c();
            cveVar.h = list;
            cveVar.i = vr7Var2;
            cveVar.j = i;
            cveVar.k = i5;
            cveVar.n = 1;
            Object objZ = zxmVar.z(vieVarC, vieVarC2, pauVar, cveVar);
            if (objZ == vo6Var) {
                return vo6Var;
            }
            vr7Var = vr7Var2;
            obj = objZ;
            i2 = i5;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = cveVar.k;
            i = cveVar.j;
            vr7Var = cveVar.i;
            list = cveVar.h;
            hzg.W(obj);
        }
        fnw fnwVar = (fnw) obj;
        if (fnwVar == null) {
            return n7u.c;
        }
        hnw hnwVar = fnwVar.a;
        List list2 = hnwVar.a;
        vei veiVarB = a.b();
        if (!Intrinsics.f(vr7Var.b().c(), CollectionsKt.U(list2))) {
            veiVarB.addAll(x2j.S(vr7Var.b().c(), (vie) CollectionsKt.U(list2)));
        }
        veiVarB.addAll(list2);
        vei veiVarA = a.a(veiVarB);
        tr7 tr7Var = vr7.a;
        b1u b1uVarB = ((vr7) list.get(i2)).b();
        ur7 ur7Var = ur7.SmartTap;
        tr7Var.getClass();
        return new n7u(iz4.j(new d7u(i2, tr7.a(b1uVarB, veiVarA, ur7Var)), new b7u(i)), hnwVar.b);
    }

    @Override // defpackage.vfy
    public void y(eaz eazVar, ruw ruwVar, hvw hvwVar) {
        eazVar.getClass();
        ruwVar.getClass();
        f8a f8aVar = (f8a) this.c;
        tfj tfjVar = f8aVar.e;
        String str = hvwVar.a;
        str.getClass();
        ne20 ne20Var = (ne20) f8aVar.f;
        String strK = ne20Var.k(eazVar, str);
        v7a v7aVarM = ne20Var.m(strK);
        if (v7aVarM != null) {
            j740.V(v7aVarM, null, null, 3);
            tfj.i(tfjVar, "EmbracePerformanceLogger", u.j("(", eazVar.getId(), ") Mark End  : ", strK), null, 12);
        } else if (((fvw) f8aVar.h).b.get() >= 500) {
            tfj.i(tfjVar, "EmbracePerformanceLogger", u.k("(", eazVar.getId(), ") Mark End  : ", strK, " - skipped, span quota exhausted"), null, 12);
        } else {
            tfj.k(tfjVar, "EmbracePerformanceLogger", u.k("(", eazVar.getId(), ") Mark End  : ", strK, " - Span not found"), null, null, null, 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public Object z(lvw lvwVar, File file, File file2, yk6 yk6Var) throws Throwable {
        lc2 lc2Var;
        String str;
        lvw lvwVar2;
        Object obj;
        if (yk6Var instanceof lc2) {
            lc2Var = (lc2) yk6Var;
            int i = lc2Var.m;
            if ((i & Level.ALL_INT) != 0) {
                lc2Var.m = i - Level.ALL_INT;
            } else {
                lc2Var = new lc2(this, yk6Var);
            }
        } else {
            lc2Var = new lc2(this, yk6Var);
        }
        Object objK0 = lc2Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lc2Var.m;
        Object obj2 = null;
        if (i2 == 0) {
            hzg.W(objK0);
            ofy ofyVar = lvwVar.a;
            eaz eazVar = lvwVar.b;
            str = "logExport.atzip_write";
            ruw ruwVar = new ruw("logExport.atzip_write", lvwVar.c);
            lvw lvwVar3 = new lvw(ofyVar, eazVar, ruwVar);
            phd.r("logExport.atzip_write", lvwVar.a.o(), eazVar, ruwVar);
            try {
                io6 io6Var = (io6) this.c;
                try {
                    mc2 mc2Var = new mc2(file2, file, lvwVar3, this, null, (byte) 0);
                    lc2Var.h = lvwVar;
                    lc2Var.i = "logExport.atzip_write";
                    lc2Var.j = lvwVar3;
                    lc2Var.m = 1;
                    objK0 = ln1.K0(io6Var, mc2Var, lc2Var);
                    if (objK0 == vo6Var) {
                        return vo6Var;
                    }
                    lvwVar2 = lvwVar3;
                    obj = ((gct) objK0).b;
                    if (obj instanceof fct) {
                        obj2 = obj;
                    }
                    File file3 = (File) obj2;
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                    return file3;
                } catch (Throwable th) {
                    th = th;
                    lvwVar2 = lvwVar3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar2 = lc2Var.j;
            String str2 = lc2Var.i;
            lvw lvwVar4 = lc2Var.h;
            try {
                hzg.W(objK0);
                str = str2;
                lvwVar = lvwVar4;
                try {
                    obj = ((gct) objK0).b;
                    if (obj instanceof fct) {
                        obj2 = obj;
                    }
                    File file4 = (File) obj2;
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                    return file4;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                str = str2;
                lvwVar = lvwVar4;
            }
        }
        phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
        throw th;
    }

    public mpd(tv8 tv8Var) {
        this.b = (byte) 14;
        tv8Var.getClass();
        this.c = tv8Var;
    }

    public mpd(tbb tbbVar) {
        this.b = (byte) 19;
        tbbVar.getClass();
        this.c = tbbVar;
    }

    public mpd(byte b) {
        this.b = b;
        switch (b) {
            case 8:
                this.c = zgl.j();
                break;
            case 9:
                exr exrVar = exr.INSTANCE;
                exrVar.getClass();
                this.c = exrVar;
                ta20.Q("00000000000000000000000000000000");
                ta20.Q("0000000000000000");
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                break;
            default:
                this.c = new HashMap();
                break;
        }
    }

    public mpd(s0o s0oVar) {
        this.b = (byte) 18;
        s0oVar.getClass();
        this.c = s0oVar;
    }

    public mpd(io6 io6Var) {
        this.b = (byte) 5;
        io6Var.getClass();
        this.c = io6Var;
    }

    public mpd(s9 s9Var) {
        this.b = (byte) 28;
        s9Var.getClass();
        this.c = s9Var;
    }

    public mpd(InputStream inputStream, lwh lwhVar) {
        this.b = (byte) 27;
        ijs ijsVar = new ijs(inputStream, lwhVar);
        this.c = ijsVar;
        ijsVar.mark(5242880);
    }

    public mpd(ekh ekhVar) {
        this.b = (byte) 29;
        ekhVar.getClass();
        this.c = new ArrayList(1);
    }

    public mpd(CameraCaptureSession cameraCaptureSession) {
        this.b = (byte) 7;
        cameraCaptureSession.getClass();
        this.c = cameraCaptureSession;
    }

    public /* synthetic */ mpd(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public mpd(String str) {
        this.b = (byte) 12;
        Parcel parcelObtain = Parcel.obtain();
        this.c = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    public mpd(ByteBuffer byteBuffer) {
        this.b = HttpConstants.CR;
        this.c = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
