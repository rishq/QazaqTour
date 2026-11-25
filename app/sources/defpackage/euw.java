package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.net.Uri;
import android.os.Build;
import android.util.Size;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.Window;
import androidx.viewpager2.widget.ViewPager2;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.photo.BasePhotoFragment;
import com.github.chrisbanes.photoview.PhotoView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import com.userleap.internal.data.MobileReplaySettings;
import com.userleap.internal.data.ReplayRequest;
import com.userleap.internal.data.SdkConfig;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import java.util.zip.Inflater;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class euw implements cuw, qc, taz, mj30, kx30 {
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;

    public euw(Context context, String str) {
        this.b = (byte) 28;
        this.e = context;
        this.f = str;
        this.c = (String) cd2.o.e();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.d = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        linkedHashMap.put("v", "3");
        linkedHashMap.put("os", Build.VERSION.RELEASE);
        linkedHashMap.put("api_v", Build.VERSION.SDK);
        g470 g470Var = g470.A;
        m170 m170Var = g470Var.c;
        linkedHashMap.put("device", m170.H());
        linkedHashMap.put("app", context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        linkedHashMap.put("is_lite_sdk", true != m170.e(context) ? "0" : "1");
        lpi lpiVarB = qp40.a.b(new y240(g470Var.n, context, (byte) 3));
        try {
            linkedHashMap.put("network_coarse", Integer.toString(((om40) lpiVarB.get()).j));
            linkedHashMap.put("network_fine", Integer.toString(((om40) lpiVarB.get()).k));
        } catch (Exception e) {
            g470Var = g470.A;
            g470Var.g.h("CsiConfiguration.CsiConfiguration", e);
        }
        lp40 lp40Var = g470Var.g;
        qa40 qa40Var = xa40.Wa;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            ((LinkedHashMap) this.d).put("is_bstar", true != m170.c(context) ? "0" : "1");
        }
        if (((Boolean) wa40Var2.a(xa40.c9)).booleanValue() && ((Boolean) wa40Var2.a(xa40.k2)).booleanValue() && !nz50.c(lp40Var.g)) {
            ((LinkedHashMap) this.d).put("plugin", lp40Var.g);
        }
    }

    public static bl20 m(euw euwVar, ceh cehVar) {
        cehVar.getClass();
        String strT = cehVar.t();
        if (strT != null) {
            return euwVar.l(cehVar, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strT));
        }
        k530.l("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public static void z(long j, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            gvw gvwVar = (gvw) it.next();
            if (gvwVar.a.c()) {
                j740.V(gvwVar.a, null, Long.valueOf(j), 1);
            }
            z(j, gvwVar.b);
        }
    }

    public void A() {
        int itemCount;
        qvy qvyVar = (qvy) this.d;
        yuf yufVar = (yuf) this.c;
        ViewPager2 viewPager2 = (ViewPager2) this.f;
        int i = R.id.accessibilityActionPageLeft;
        tj20.l(viewPager2, R.id.accessibilityActionPageLeft);
        tj20.h(viewPager2, 0);
        tj20.l(viewPager2, R.id.accessibilityActionPageRight);
        tj20.h(viewPager2, 0);
        tj20.l(viewPager2, R.id.accessibilityActionPageUp);
        tj20.h(viewPager2, 0);
        tj20.l(viewPager2, R.id.accessibilityActionPageDown);
        tj20.h(viewPager2, 0);
        if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.s) {
            return;
        }
        if (viewPager2.getOrientation() != 0) {
            if (viewPager2.e < itemCount - 1) {
                tj20.m(viewPager2, new v7(R.id.accessibilityActionPageDown, (CharSequence) null), null, yufVar);
            }
            if (viewPager2.e > 0) {
                tj20.m(viewPager2, new v7(R.id.accessibilityActionPageUp, (CharSequence) null), null, qvyVar);
                return;
            }
            return;
        }
        boolean z = viewPager2.h.N() == 1;
        int i2 = z ? 16908360 : 16908361;
        if (z) {
            i = 16908361;
        }
        if (viewPager2.e < itemCount - 1) {
            tj20.m(viewPager2, new v7(i2, (CharSequence) null), null, yufVar);
        }
        if (viewPager2.e > 0) {
            tj20.m(viewPager2, new v7(i, (CharSequence) null), null, qvyVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    public Serializable B(Uri uri, Context context, yk6 yk6Var) {
        ph10 ph10Var;
        Object objA;
        File file;
        caz cazVar = (caz) this.f;
        ofy ofyVar = (ofy) this.e;
        if (yk6Var instanceof ph10) {
            ph10Var = (ph10) yk6Var;
            int i = ph10Var.k;
            if ((i & Level.ALL_INT) != 0) {
                ph10Var.k = i - Level.ALL_INT;
            } else {
                ph10Var = new ph10(this, yk6Var);
            }
        } else {
            ph10Var = new ph10(this, yk6Var);
        }
        ph10 ph10Var2 = ph10Var;
        Object obj = ph10Var2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ph10Var2.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                File fileCreateTempFile = File.createTempFile("gpx_upload", ".gpx", context.getCacheDir());
                laz lazVarF = ofyVar.f(cazVar);
                yza yzaVar = (yza) this.d;
                ba2 ba2Var = new ba2(lazVarF, fileCreateTempFile, context, uri, this, null);
                qh10 qh10Var = new qh10((Object) fileCreateTempFile, continuation, (byte) 0);
                ph10Var2.h = fileCreateTempFile;
                ph10Var2.k = 1;
                objA = yzaVar.a(ba2Var, qh10Var, ph10Var2);
                if (objA == vo6Var) {
                    return vo6Var;
                }
                file = fileCreateTempFile;
            } catch (IOException e) {
                tfj.k(ofyVar.a(), "UploadRouteRepository", "Failed to upload file during temp file creation", e, null, null, 24);
                ect ectVar = gct.c;
                return new fct(e);
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file = ph10Var2.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            ofyVar.c(cazVar);
            lg10 lg10Var = (lg10) CollectionsKt.firstOrNull(((mg10) objA).a);
            if (lg10Var != null) {
                return new Long(lg10Var.a);
            }
            return null;
        }
        tfj.k(ofyVar.a(), "UploadRouteRepository", "Failed to upload file", thB, null, null, 24);
        ofyVar.e(cazVar);
        if (file.exists()) {
            file.delete();
        }
        return new fct(thB);
    }

    public fi40 C(Context context, VersionInfoParcel versionInfoParcel, is50 is50Var) {
        fi40 fi40Var;
        synchronized (this.c) {
            try {
                fi40Var = (fi40) this.e;
                if (fi40Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    fi40Var = new fi40(context, versionInfoParcel, (String) qb40.d.c.a(xa40.a), is50Var);
                    this.e = fi40Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fi40Var;
    }

    public synchronized void D(k040 k040Var) {
        try {
            HashMap map = (HashMap) this.c;
            String strB = k040Var.b();
            List list = (List) map.remove(strB);
            if (list == null || list.isEmpty()) {
                return;
            }
            if (s040.a) {
                s040.c("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), strB);
            }
            k040 k040Var2 = (k040) list.remove(0);
            ((HashMap) this.c).put(strB, list);
            synchronized (k040Var2.f) {
                k040Var2.l = this;
            }
            try {
                ((PriorityBlockingQueue) this.e).put(k040Var2);
            } catch (InterruptedException e) {
                s040.b("Couldn't add request to queue. %s", e.toString());
                Thread.currentThread().interrupt();
                f040 f040Var = (f040) this.d;
                f040Var.e = true;
                f040Var.interrupt();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public fi40 E(Context context, VersionInfoParcel versionInfoParcel, is50 is50Var) {
        fi40 fi40Var;
        synchronized (this.d) {
            try {
                fi40Var = (fi40) this.f;
                if (fi40Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    fi40Var = new fi40(context, versionInfoParcel, (String) si3.j.e(), is50Var);
                    this.f = fi40Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fi40Var;
    }

    public synchronized boolean F(k040 k040Var) {
        try {
            HashMap map = (HashMap) this.c;
            String strB = k040Var.b();
            boolean zContainsKey = map.containsKey(strB);
            HashMap map2 = (HashMap) this.c;
            if (!zContainsKey) {
                map2.put(strB, null);
                synchronized (k040Var.f) {
                    k040Var.l = this;
                }
                if (s040.a) {
                    s040.a("new request, sending to network %s", strB);
                }
                return false;
            }
            List arrayList = (List) map2.get(strB);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            k040Var.d("waiting-for-response");
            arrayList.add(k040Var);
            ((HashMap) this.c).put(strB, arrayList);
            if (s040.a) {
                s040.a("Request for cacheKey=%s is in flight, putting on hold.", strB);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.cuw
    public auw a() {
        return (auw) ((v2y) this.f).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(yk6 yk6Var) {
        zdz zdzVar;
        oil oilVar;
        if (yk6Var instanceof zdz) {
            zdzVar = (zdz) yk6Var;
            int i = zdzVar.k;
            if ((i & Level.ALL_INT) != 0) {
                zdzVar.k = i - Level.ALL_INT;
            } else {
                zdzVar = new zdz(this, yk6Var);
            }
        } else {
            zdzVar = new zdz(this, yk6Var);
        }
        Object obj = zdzVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zdzVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = (oil) this.e;
            zdzVar.h = oilVar2;
            zdzVar.k = 1;
            if (oilVar2.a(zdzVar) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = zdzVar.h;
            hzg.W(obj);
        }
        try {
            tfj.b(((ofy) this.d).a(), "TrackRecorderScheduler", "Canceling gps updates", null, 12);
            y1x y1xVar = (y1x) this.f;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            this.f = null;
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    public void c(long j) {
        ArrayList arrayListF = f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListF) {
            if (!((s7a) obj).r(z4a.c)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((s7a) it.next()).m(gta.c, Long.valueOf(j));
        }
    }

    @Override // defpackage.mj30
    public void d(ni30 ni30Var) {
        ni30Var.getClass();
        ti30 ti30Var = (ti30) this.d;
        if (ti30Var != null) {
            ti30Var.h(ni30Var);
        }
        this.d = null;
        fm30 fm30Var = (fm30) this.e;
        if (fm30Var != null) {
            fm30Var.d = null;
            Window window = (Window) this.f;
            if (window != null && window.getCallback() == fm30Var) {
                window.setCallback(fm30Var.b);
            }
            this.e = null;
            this.f = null;
        }
        si30.a.a(new SprigEvent(th30.a[ni30Var.ordinal()] == 1 ? EventName.REPLAY_CAPTURE_COMPLETED : EventName.REPLAY_CAPTURE_STOPPED, new JSONObject(d6e.w("reason", ni30Var.name()))));
    }

    public dsx e(rc rcVar) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            dsx dsxVar = (dsx) arrayList.get(i);
            if (dsxVar != null && dsxVar.b == rcVar) {
                return dsxVar;
            }
        }
        dsx dsxVar2 = new dsx((Context) this.d, rcVar);
        arrayList.add(dsxVar2);
        return dsxVar2;
    }

    public ArrayList f() {
        Collection collectionValues = ((ConcurrentHashMap) this.c).values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((s7a) obj).c()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:77:0x01f4  */
    @Override // defpackage.kx30
    public void g(int i, int i2, v42 v42Var, byte[] bArr) {
        boolean z;
        yx40 yx40Var;
        int i3;
        int i4;
        int i5;
        yx40 yx40Var2;
        int i6;
        int i7;
        int iV;
        g260 g260VarV;
        Rect rect;
        int i8;
        byte b = this.b;
        int i9 = 3;
        Object obj = this.c;
        yx40 yx40Var3 = null;
        int i10 = 0;
        int i11 = 2;
        boolean z2 = true;
        int i12 = 4;
        switch (b) {
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                i5q i5qVar = (i5q) this.e;
                int[] iArr = i5qVar.a;
                rd50 rd50Var = (rd50) i5qVar.i;
                rd50 rd50Var2 = (rd50) this.d;
                rd50 rd50Var3 = (rd50) obj;
                rd50Var3.h(i + i2, bArr);
                rd50Var3.j(i);
                Inflater inflater = (Inflater) this.f;
                if (inflater == null) {
                    inflater = new Inflater();
                    this.f = inflater;
                }
                if (vi50.f(rd50Var3, rd50Var2, inflater)) {
                    rd50Var3.h(rd50Var2.c, rd50Var2.a);
                }
                i5qVar.c = 0;
                i5qVar.d = 0;
                i5qVar.e = 0;
                i5qVar.f = 0;
                i5qVar.g = 0;
                i5qVar.h = 0;
                rd50Var.g(0);
                i5qVar.b = false;
                ArrayList arrayList = new ArrayList();
                for (int i13 = 3; rd50Var3.n() >= i13; i13 = 3) {
                    int i14 = rd50Var3.c;
                    int iT = rd50Var3.t();
                    int iX = rd50Var3.x();
                    int i15 = rd50Var3.b + iX;
                    if (i15 > i14) {
                        rd50Var3.j(i14);
                        i3 = i10;
                        z = z2;
                        yx40Var2 = null;
                    } else {
                        if (iT != 128) {
                            switch (iT) {
                                case 20:
                                    if (iX % 5 != i11) {
                                        z = z2;
                                    } else {
                                        rd50Var3.k(i11);
                                        Arrays.fill(iArr, i10);
                                        int i16 = iX / 5;
                                        int i17 = i10;
                                        while (i17 < i16) {
                                            int iT2 = rd50Var3.t();
                                            int iT3 = rd50Var3.t();
                                            int iT4 = rd50Var3.t();
                                            double d = iT3;
                                            int iT5 = rd50Var3.t() - 128;
                                            int iT6 = rd50Var3.t() << 24;
                                            int i18 = vi50.a;
                                            double d2 = iT4 - 128;
                                            int iMax = Math.max(0, Math.min((int) ((1.402d * d2) + d), 255)) << 16;
                                            double d3 = iT5;
                                            iArr[iT2] = (Math.max(0, Math.min((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 255)) << 8) | iT6 | iMax | Math.max(0, Math.min((int) ((1.772d * d3) + d), 255));
                                            i17++;
                                            i16 = i16;
                                            z2 = true;
                                        }
                                        z = z2;
                                        i5qVar.b = z;
                                    }
                                    i3 = 0;
                                    break;
                                case 21:
                                    if (iX >= i12) {
                                        rd50Var3.k(3);
                                        int i19 = iX - 4;
                                        if ((128 & rd50Var3.t()) == 0) {
                                            i6 = rd50Var.b;
                                            i7 = rd50Var.c;
                                            if (i6 < i7 && i19 > 0) {
                                                int iMin = Math.min(i19, i7 - i6);
                                                rd50Var3.f(rd50Var.a, i6, iMin);
                                                rd50Var.j(i6 + iMin);
                                            }
                                        } else if (i19 >= 7 && (iV = rd50Var3.v()) >= i12) {
                                            i5qVar.g = rd50Var3.x();
                                            i5qVar.h = rd50Var3.x();
                                            rd50Var.g(iV - 4);
                                            i19 = iX - 11;
                                            i6 = rd50Var.b;
                                            i7 = rd50Var.c;
                                            if (i6 < i7) {
                                                int iMin2 = Math.min(i19, i7 - i6);
                                                rd50Var3.f(rd50Var.a, i6, iMin2);
                                                rd50Var.j(i6 + iMin2);
                                            }
                                        }
                                    }
                                    i3 = i10;
                                    z = z2;
                                    break;
                                case 22:
                                    if (iX >= 19) {
                                        i5qVar.c = rd50Var3.x();
                                        i5qVar.d = rd50Var3.x();
                                        rd50Var3.k(11);
                                        i5qVar.e = rd50Var3.x();
                                        i5qVar.f = rd50Var3.x();
                                    }
                                    i3 = i10;
                                    z = z2;
                                    break;
                                default:
                                    i3 = i10;
                                    z = z2;
                                    break;
                            }
                            yx40Var = null;
                        } else {
                            z = z2;
                            if (i5qVar.c == 0 || i5qVar.d == 0 || i5qVar.g == 0 || i5qVar.h == 0 || (i4 = rd50Var.c) == 0 || rd50Var.b != i4 || !i5qVar.b) {
                                yx40Var = null;
                            } else {
                                rd50Var.j(0);
                                int i20 = i5qVar.g * i5qVar.h;
                                int[] iArr2 = new int[i20];
                                int i21 = 0;
                                while (i21 < i20) {
                                    int iT7 = rd50Var.t();
                                    if (iT7 != 0) {
                                        i5 = i21 + 1;
                                        iArr2[i21] = iArr[iT7];
                                    } else {
                                        int iT8 = rd50Var.t();
                                        if (iT8 != 0) {
                                            int iT9 = iT8 & 63;
                                            if ((iT8 & 64) != 0) {
                                                iT9 = (iT9 << 8) | rd50Var.t();
                                            }
                                            i5 = iT9 + i21;
                                            Arrays.fill(iArr2, i21, i5, (iT8 & 128) == 0 ? iArr[0] : iArr[rd50Var.t()]);
                                        }
                                    }
                                    i21 = i5;
                                }
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, i5qVar.g, i5qVar.h, Bitmap.Config.ARGB_8888);
                                float f = i5qVar.e;
                                float f2 = i5qVar.c;
                                float f3 = f / f2;
                                float f4 = i5qVar.f;
                                float f5 = i5qVar.d;
                                yx40Var = new yx40(null, null, null, bitmapCreateBitmap, f4 / f5, 0, 0, f3, 0, Level.ALL_INT, -3.4028235E38f, i5qVar.g / f2, i5qVar.h / f5, Level.ALL_INT, 0.0f);
                            }
                            i3 = 0;
                            i5qVar.c = 0;
                            i5qVar.d = 0;
                            i5qVar.e = 0;
                            i5qVar.f = 0;
                            i5qVar.g = 0;
                            i5qVar.h = 0;
                            rd50Var.g(0);
                            i5qVar.b = false;
                        }
                        rd50Var3.j(i15);
                        yx40Var2 = yx40Var;
                    }
                    if (yx40Var2 != null) {
                        arrayList.add(yx40Var2);
                    }
                    z2 = z;
                    i10 = i3;
                    i11 = 2;
                    i12 = 4;
                }
                v42Var.mo566a(new cx30(-9223372036854775807L, -9223372036854775807L, arrayList));
                break;
            default:
                rd50 rd50Var4 = (rd50) this.d;
                hy30 hy30Var = (hy30) this.e;
                rd50 rd50Var5 = (rd50) obj;
                rd50Var5.h(i + i2, bArr);
                rd50Var5.j(i);
                Inflater inflater2 = (Inflater) this.f;
                if (inflater2 == null) {
                    inflater2 = new Inflater();
                    this.f = inflater2;
                }
                if (vi50.f(rd50Var5, rd50Var4, inflater2)) {
                    rd50Var5.h(rd50Var4.c, rd50Var4.a);
                }
                hy30Var.c = false;
                hy30Var.g = null;
                hy30Var.h = -1;
                hy30Var.i = -1;
                int iN = rd50Var5.n();
                if (iN < 2) {
                    yx40Var3 = null;
                } else if (rd50Var5.x() == iN) {
                    int[] iArr3 = hy30Var.a;
                    int[] iArr4 = hy30Var.d;
                    if (iArr4 != null && hy30Var.b) {
                        rd50Var5.k(rd50Var5.x() - 2);
                        int iX2 = rd50Var5.x();
                        while (rd50Var5.b < iX2 && rd50Var5.n() > 0) {
                            int iT10 = rd50Var5.t();
                            if (iT10 == i9) {
                                i8 = i9;
                                if (rd50Var5.n() >= 2) {
                                    int iT11 = rd50Var5.t();
                                    int iT12 = rd50Var5.t();
                                    int i22 = iT11 >> 4;
                                    if (i22 >= iArr4.length) {
                                        i22 = 0;
                                    }
                                    iArr3[i8] = iArr4[i22];
                                    int i23 = iT11 & 15;
                                    if (i23 >= iArr4.length) {
                                        i23 = 0;
                                    }
                                    iArr3[2] = iArr4[i23];
                                    int i24 = iT12 >> 4;
                                    if (i24 >= iArr4.length) {
                                        i24 = 0;
                                    }
                                    iArr3[1] = iArr4[i24];
                                    int i25 = iT12 & 15;
                                    if (i25 >= iArr4.length) {
                                        i25 = 0;
                                    }
                                    iArr3[0] = iArr4[i25];
                                    hy30Var.c = true;
                                    i9 = i8;
                                }
                            } else if (iT10 == 4) {
                                i8 = i9;
                                if (rd50Var5.n() >= 2 && hy30Var.c) {
                                    int iT13 = rd50Var5.t();
                                    int iT14 = rd50Var5.t();
                                    iArr3[i8] = hy30.a(iArr3[i8], iT13 >> 4);
                                    iArr3[2] = hy30.a(iArr3[2], iT13 & 15);
                                    iArr3[1] = hy30.a(iArr3[1], iT14 >> 4);
                                    iArr3[0] = hy30.a(iArr3[0], iT14 & 15);
                                    i9 = i8;
                                }
                            } else if (iT10 != 5) {
                                if (iT10 == 6 && rd50Var5.n() >= 4) {
                                    hy30Var.h = rd50Var5.x();
                                    hy30Var.i = rd50Var5.x();
                                }
                            } else if (rd50Var5.n() >= 6) {
                                int iT15 = rd50Var5.t();
                                int iT16 = rd50Var5.t();
                                int i26 = iT16 >> 4;
                                int iT17 = ((iT16 & 15) << 8) | rd50Var5.t();
                                int iT18 = rd50Var5.t();
                                int iT19 = rd50Var5.t();
                                i8 = i9;
                                hy30Var.g = new Rect((iT15 << 4) | i26, (iT18 << 4) | (iT19 >> 4), iT17 + 1, (((iT19 & 15) << 8) | rd50Var5.t()) + 1);
                                i9 = i8;
                            }
                        }
                    }
                    if (hy30Var.d == null || !hy30Var.b || !hy30Var.c || (rect = hy30Var.g) == null || hy30Var.h == -1 || hy30Var.i == -1 || rect.width() < 2 || hy30Var.g.height() < 2) {
                        yx40Var3 = null;
                    } else {
                        Rect rect2 = hy30Var.g;
                        int[] iArr5 = new int[rect2.height() * rect2.width()];
                        xb4 xb4Var = new xb4((byte) 4);
                        rd50Var5.j(hy30Var.h);
                        xb4Var.G(rd50Var5);
                        hy30Var.b(xb4Var, true, rect2, iArr5);
                        rd50Var5.j(hy30Var.i);
                        xb4Var.G(rd50Var5);
                        hy30Var.b(xb4Var, false, rect2, iArr5);
                        yx40Var3 = new yx40(null, null, null, Bitmap.createBitmap(iArr5, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / hy30Var.f, 0, 0, rect2.left / hy30Var.e, 0, Level.ALL_INT, -3.4028235E38f, rect2.width() / hy30Var.e, rect2.height() / hy30Var.f, Level.ALL_INT, 0.0f);
                    }
                }
                if (yx40Var3 != null) {
                    g260VarV = o160.v(yx40Var3);
                } else {
                    m160 m160Var = o160.c;
                    g260VarV = g260.f;
                }
                v42Var.mo566a(new cx30(-9223372036854775807L, 5000000L, g260VarV));
                break;
        }
    }

    @Override // defpackage.taz
    public paz h(String str, String str2, String str3) {
        str.getClass();
        String str4 = str + str2 + str3;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f;
        Object obj = concurrentHashMap.get(str4);
        if (obj == null) {
            q3y q3yVarA = ((s1v) this.c).a(str);
            if (str3 != null) {
                q3yVarA.e = str3;
            }
            if (str2 != null) {
                q3yVarA.d = str2;
            }
            qaz qazVarX = q3yVarA.x();
            qazVarX.getClass();
            raz razVar = new raz(qazVarX, (xp30) this.d, (ud5) this.e);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str4, razVar);
            obj = objPutIfAbsent == null ? razVar : objPutIfAbsent;
        }
        return (paz) obj;
    }

    @Override // defpackage.mj30
    public ti30 i() {
        return (ti30) this.d;
    }

    public Size[] j(int i) {
        HashMap map = (HashMap) this.e;
        Size[] outputSizes = null;
        if (map.containsKey(Integer.valueOf(i))) {
            if (((Size[]) map.get(Integer.valueOf(i))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) map.get(Integer.valueOf(i))).clone();
        }
        try {
            outputSizes = ((StreamConfigurationMap) ((yuf) this.c).c).getOutputSizes(i);
        } catch (Throwable th) {
            chj.d0("StreamConfigurationMapCompat", "Failed to get output sizes for " + i, th);
        }
        if (outputSizes != null && outputSizes.length != 0) {
            Size[] sizeArrS = ((phm) this.d).s(outputSizes, i);
            map.put(Integer.valueOf(i), sizeArrS);
            return (Size[]) sizeArrS.clone();
        }
        chj.c0("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i);
        return outputSizes;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object k(long j, ZonedDateTime zonedDateTime, yk6 yk6Var) {
        hl00 hl00Var;
        Object objA;
        long j2;
        ZonedDateTime zonedDateTime2;
        if (yk6Var instanceof hl00) {
            hl00Var = (hl00) yk6Var;
            int i = hl00Var.l;
            if ((i & Level.ALL_INT) != 0) {
                hl00Var.l = i - Level.ALL_INT;
            } else {
                hl00Var = new hl00(this, yk6Var);
            }
        } else {
            hl00Var = new hl00(this, yk6Var);
        }
        hl00 hl00Var2 = hl00Var;
        Object obj = hl00Var2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hl00Var2.l;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            vok vokVarK = ((n030) this.e).k();
            yza yzaVar = (yza) this.d;
            xtf xtfVar = new xtf((byte) 4, j, this, zonedDateTime, vokVarK, null);
            jl00 jl00Var = new jl00(vokVarK, continuation, (byte) 0);
            hl00Var2.i = zonedDateTime;
            hl00Var2.h = j;
            hl00Var2.l = 1;
            objA = yzaVar.a(xtfVar, jl00Var, hl00Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
            j2 = j;
            zonedDateTime2 = zonedDateTime;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = hl00Var2.h;
            zonedDateTime2 = hl00Var2.i;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new oyi((ggy) objA);
        }
        tfj.k(((ofy) this.f).a(), "TrailTerrainRepositoryImpl", "Failed to getTerrain for trailId " + j2 + " on date " + zonedDateTime2, thB, null, null, 24);
        return new lyi(thB);
    }

    public bl20 l(ceh cehVar, String str) {
        bl20 bl20Var;
        bl20 bl20VarC;
        cehVar.getClass();
        str.getClass();
        synchronized (((u4u) this.f)) {
            try {
                ll20 ll20Var = (ll20) this.c;
                ll20Var.getClass();
                bl20Var = (bl20) ll20Var.a.get(str);
                if (cehVar.q(bl20Var)) {
                    Object obj = (il20) this.d;
                    if (obj instanceof kl20) {
                        bl20Var.getClass();
                        ((kl20) obj).d(bl20Var);
                    }
                    bl20Var.getClass();
                } else {
                    fgl fglVar = new fgl((hw6) this.e);
                    fglVar.a.put(s0f.g, str);
                    il20 il20Var = (il20) this.d;
                    il20Var.getClass();
                    try {
                        try {
                            bl20VarC = il20Var.b(cehVar, fglVar);
                        } catch (AbstractMethodError unused) {
                            bl20VarC = il20Var.c(vbh.E(cehVar));
                        }
                    } catch (AbstractMethodError unused2) {
                        bl20VarC = il20Var.a(vbh.E(cehVar), fglVar);
                    }
                    bl20Var = bl20VarC;
                    ll20 ll20Var2 = (ll20) this.c;
                    ll20Var2.getClass();
                    bl20Var.getClass();
                    bl20 bl20Var2 = (bl20) ll20Var2.a.put(str, bl20Var);
                    if (bl20Var2 != null) {
                        bl20Var2.b.b();
                        bl20Var2.A6();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bl20Var;
    }

    public ycd n(long j, lb10 lb10Var, isi isiVar) {
        isiVar.getClass();
        return p45.G(j740.v(new nfd(new cgu(new so8(j, this, isiVar, (Continuation) null)), new a90(oo3.r(((pcz) ((x7s) this.d)).H), (byte) 23), new d90(lb10Var, null, (byte) 24))), (io6) this.c);
    }

    @Override // defpackage.qc
    public boolean o(rc rcVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.c).onActionItemClicked(e(rcVar), new vzk((Context) this.d, (hsx) menuItem));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object p(yk6 yk6Var) {
        aez aezVar;
        oil oilVar;
        if (yk6Var instanceof aez) {
            aezVar = (aez) yk6Var;
            int i = aezVar.k;
            if ((i & Level.ALL_INT) != 0) {
                aezVar.k = i - Level.ALL_INT;
            } else {
                aezVar = new aez(this, yk6Var);
            }
        } else {
            aezVar = new aez(this, yk6Var);
        }
        Object obj = aezVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aezVar.k;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = (oil) this.e;
            aezVar.h = oilVar2;
            aezVar.k = 1;
            if (oilVar2.a(aezVar) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = aezVar.h;
            hzg.W(obj);
        }
        try {
            y1x y1xVar = (y1x) this.f;
            if (y1xVar == null || !y1xVar.isActive()) {
                z = false;
            }
            return Boolean.valueOf(z);
        } finally {
            oilVar.c(null);
        }
    }

    @Override // defpackage.qc
    public void q(rc rcVar) {
        ((ActionMode.Callback) this.c).onDestroyActionMode(e(rcVar));
    }

    public boolean r(b89 b89Var) {
        if (((b89) this.d).equals(b89Var)) {
            return true;
        }
        euw euwVar = (euw) this.c;
        return euwVar != null ? euwVar.r(b89Var) : false;
    }

    @Override // defpackage.mj30
    public void record() {
        Set<String> maskClasses;
        Window.Callback callback;
        Boolean maskSecureText;
        SdkConfig.Companion.getClass();
        SdkConfig sdkConfig = SdkConfig.instance;
        if (sdkConfig == null) {
            return;
        }
        MobileReplaySettings mobileReplaySettings = sdkConfig.getMobileReplaySettings();
        Integer maxMobileReplayDurationSeconds = sdkConfig.getMaxMobileReplayDurationSeconds();
        byte b = 0;
        int iIntValue = maxMobileReplayDurationSeconds != null ? maxMobileReplayDurationSeconds.intValue() : 0;
        boolean zBooleanValue = (mobileReplaySettings == null || (maskSecureText = mobileReplaySettings.getMaskSecureText()) == null) ? false : maskSecureText.booleanValue();
        if (mobileReplaySettings == null || (maskClasses = mobileReplaySettings.getMaskClasses()) == null) {
            maskClasses = jaa.b;
        }
        long j = ((long) iIntValue) * 1000;
        if (iIntValue == 0) {
            return;
        }
        pi30 pi30Var = pi30.b;
        Activity activityM = pi30.m();
        if (activityM != null) {
            j3h j3hVar = new j3h(CollectionsKt.M0(maskClasses));
            byte b2 = 1;
            ArrayList arrayListL = iz4.l(j3hVar);
            if (zBooleanValue) {
                arrayListL.add(new kdw((byte) 9));
            }
            sg30 sg30Var = e3o.w;
            if (sg30Var == null) {
                Intrinsics.l("instance");
                throw null;
            }
            ti30 ti30VarE = sg30Var.e((ReplayRequest) this.c);
            this.d = ti30VarE;
            ti30VarE.d(j + 20000);
            ti30VarE.e();
            Window window = activityM.getWindow();
            if (window != null && (callback = window.getCallback()) != null) {
                fm30 fm30Var = new fm30(callback, new wh30(ti30VarE, b), new wh30(ti30VarE, b2));
                window.setCallback(fm30Var);
                this.e = fm30Var;
                this.f = window;
            }
            ti30VarE.b(new mng(this, (byte) 23));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object s(yk6 yk6Var) {
        bu00 bu00Var;
        Object objC;
        e6x e6xVar = (e6x) this.e;
        if (yk6Var instanceof bu00) {
            bu00Var = (bu00) yk6Var;
            int i = bu00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                bu00Var.j = i - Level.ALL_INT;
            } else {
                bu00Var = new bu00(this, yk6Var);
            }
        } else {
            bu00Var = new bu00(this, yk6Var);
        }
        Object obj = bu00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bu00Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            e6xVar.m(null, gu00.a);
            by00 by00Var = (by00) this.c;
            bu00Var.j = 1;
            objC = by00Var.c(bu00Var);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objC = ((gct) obj).b;
        }
        Throwable thB = gct.b(objC);
        if (thB == null) {
            List list = (List) objC;
            e6xVar.m(null, list.isEmpty() ? du00.a : new fu00(isg.c0(list)));
        } else {
            tfj.k(((ofy) this.d).a(), "TripAssistantHistoryDelegate", "Failed to load the Trip Assistant history", thB, null, null, 24);
            e6xVar.m(null, eu00.a);
        }
        return Unit.a;
    }

    public void t() {
        lju ljuVar = (lju) this.d;
        if (ljuVar != null) {
            ljuVar.invoke();
        }
    }

    public void u(boolean z) {
        PhotoView photoView = (PhotoView) ((i94) this.c).d;
        unm unmVar = (unm) this.e;
        if (z) {
            ((z5q) unmVar.c).s.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = photoView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, 0);
                return;
            }
            return;
        }
        ((z5q) unmVar.c).s.setVisibility(0);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 120.0f, photoView.getResources().getDisplayMetrics());
        ViewGroup.LayoutParams layoutParams2 = photoView.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, iApplyDimension);
        }
    }

    @Override // defpackage.qc
    public boolean v(rc rcVar, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.c;
        dsx dsxVarE = e(rcVar);
        obw obwVar = (obw) this.f;
        Menu o0lVar = (Menu) obwVar.get(menu);
        if (o0lVar == null) {
            o0lVar = new o0l((Context) this.d, (dzk) menu);
            obwVar.put(menu, o0lVar);
        }
        return callback.onCreateActionMode(dsxVarE, o0lVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(pbz pbzVar, yk6 yk6Var) {
        bez bezVar;
        oil oilVar;
        if (yk6Var instanceof bez) {
            bezVar = (bez) yk6Var;
            int i = bezVar.l;
            if ((i & Level.ALL_INT) != 0) {
                bezVar.l = i - Level.ALL_INT;
            } else {
                bezVar = new bez(this, yk6Var);
            }
        } else {
            bezVar = new bez(this, yk6Var);
        }
        Object obj = bezVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bezVar.l;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            oilVar = (oil) this.e;
            bezVar.h = pbzVar;
            bezVar.i = oilVar;
            bezVar.l = 1;
            if (oilVar.a(bezVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oil oilVar2 = bezVar.i;
            pbz pbzVar2 = bezVar.h;
            hzg.W(obj);
            oilVar = oilVar2;
            pbzVar = pbzVar2;
        }
        try {
            tfj.b(((ofy) this.d).a(), "TrackRecorderScheduler", "Starting gps updates", null, 12);
            y1x y1xVar = (y1x) this.f;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            this.f = null;
            this.f = ln1.f0((to6) this.c, null, null, new gud(pbzVar, continuation, (byte) 3), 3);
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    @Override // defpackage.qc
    public boolean x(rc rcVar, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.c;
        dsx dsxVarE = e(rcVar);
        obw obwVar = (obw) this.f;
        Menu o0lVar = (Menu) obwVar.get(menu);
        if (o0lVar == null) {
            o0lVar = new o0l((Context) this.d, (dzk) menu);
            obwVar.put(menu, o0lVar);
        }
        return callback.onPrepareActionMode(dsxVarE, o0lVar);
    }

    public void y(long j) {
        for (s7a s7aVar : f()) {
            s9j s9jVarU = s7aVar.u();
            Long lG = s7aVar.g();
            if ((s9jVarU instanceof qvw) && lG != null) {
                long jLongValue = lG.longValue() + ((qvw) s9jVarU).a;
                if (j >= jLongValue) {
                    s7aVar.m(gta.c, Long.valueOf(jLongValue));
                }
            }
        }
    }

    public /* synthetic */ euw(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public euw(ReplayRequest replayRequest) {
        this.b = (byte) 24;
        this.c = replayRequest;
    }

    public euw(List list) {
        int i;
        this.b = (byte) 26;
        this.c = new rd50();
        this.d = new rd50();
        hy30 hy30Var = new hy30();
        this.e = hy30Var;
        String strTrim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        int i2 = vi50.a;
        for (String str : strTrim.split("\\r?\\n", -1)) {
            if (str.startsWith("palette: ")) {
                String[] strArrSplit = str.substring(9).split(",", -1);
                hy30Var.d = new int[strArrSplit.length];
                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                    int[] iArr = hy30Var.d;
                    try {
                        i = Integer.parseInt(strArrSplit[i3].trim(), 16);
                    } catch (RuntimeException unused) {
                        i = 0;
                    }
                    iArr[i3] = i;
                }
            } else if (str.startsWith("size: ")) {
                String[] strArrSplit2 = str.substring(6).trim().split("x", -1);
                if (strArrSplit2.length == 2) {
                    try {
                        hy30Var.e = Integer.parseInt(strArrSplit2[0]);
                        hy30Var.f = Integer.parseInt(strArrSplit2[1]);
                        hy30Var.b = true;
                    } catch (RuntimeException e) {
                        uwm.U("VobsubParser", "Parsing IDX failed", e);
                    }
                }
            }
        }
    }

    public euw(f040 f040Var, PriorityBlockingQueue priorityBlockingQueue, qvy qvyVar) {
        this.b = (byte) 27;
        this.c = new HashMap();
        this.f = qvyVar;
        this.d = f040Var;
        this.e = priorityBlockingQueue;
    }

    public euw(xme xmeVar, ymg ymgVar, a5x a5xVar) {
        this.b = (byte) 0;
        this.c = xmeVar;
        this.d = ymgVar;
        this.e = a5xVar;
        this.f = myh.b(new duw(this, (byte) 0));
    }

    public euw(s1v s1vVar, xp30 xp30Var, ud5 ud5Var) {
        this.b = (byte) 8;
        xp30Var.getClass();
        this.c = s1vVar;
        this.d = xp30Var;
        this.e = ud5Var;
        this.f = new ConcurrentHashMap();
    }

    public euw(y830 y830Var, ov9 ov9Var, ofy ofyVar, io6 io6Var) {
        this.b = (byte) 2;
        y830Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.c = y830Var;
        this.d = ov9Var;
        this.e = ofyVar;
        this.f = io6Var;
    }

    public euw(Context context, hm2 hm2Var, v1k v1kVar, qdf qdfVar) {
        this.b = (byte) 7;
        hm2Var.getClass();
        v1kVar.getClass();
        this.c = context;
        this.d = hm2Var;
        this.e = v1kVar;
        this.f = qdfVar;
    }

    public euw(qdz qdzVar, zt9 zt9Var, ofy ofyVar, io6 io6Var) {
        this.b = (byte) 11;
        qdzVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.c = qdzVar;
        this.d = zt9Var;
        this.e = ofyVar;
        this.f = io6Var;
    }

    public euw(by00 by00Var, ofy ofyVar) {
        this.b = (byte) 15;
        by00Var.getClass();
        ofyVar.getClass();
        this.c = by00Var;
        this.d = ofyVar;
        e6x e6xVarO = al6.O(gu00.a);
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
    }

    public euw(to6 to6Var, ofy ofyVar) {
        this.b = (byte) 12;
        to6Var.getClass();
        ofyVar.getClass();
        this.c = to6Var;
        this.d = ofyVar;
        this.e = uq50.f();
    }

    public euw(mna mnaVar, yza yzaVar, ofy ofyVar) {
        this.b = (byte) 18;
        mnaVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.c = mnaVar;
        this.d = yzaVar;
        this.e = ofyVar;
        daz dazVar = eaz.V0;
        Set setA0 = w52.a0(new nfy[]{s2l.u, w2l.t});
        dazVar.getClass();
        setA0.getClass();
        this.f = new caz("UploadRouteRepository", setA0);
    }

    public euw(evw evwVar, t6 t6Var, hat hatVar, fmy fmyVar, vaz vazVar) {
        this.b = (byte) 9;
        hatVar.getClass();
        this.c = evwVar;
        this.d = t6Var;
        this.e = hatVar;
        this.f = fmyVar;
    }

    public euw(byte b) {
        this.b = b;
        switch (b) {
            case 23:
                this.c = new CopyOnWriteArrayList();
                this.d = new CopyOnWriteArrayList();
                this.e = new CopyOnWriteArrayList();
                this.f = new CopyOnWriteArrayList();
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                this.c = new rd50();
                this.d = new rd50();
                this.e = new i5q((byte) 1);
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                this.c = new Object();
                this.d = new Object();
                break;
            default:
                this.c = new ConcurrentHashMap();
                this.e = new ConcurrentLinkedQueue();
                this.f = new Object();
                break;
        }
    }

    public euw(io6 io6Var, x7s x7sVar, pcz pczVar, wpq wpqVar) {
        this.b = (byte) 17;
        io6Var.getClass();
        x7sVar.getClass();
        wpqVar.getClass();
        this.c = io6Var;
        this.d = x7sVar;
        this.e = pczVar;
        this.f = wpqVar;
    }

    public euw(ft00 ft00Var, hz0 hz0Var) {
        ot00 ot00Var;
        this.b = (byte) 14;
        hz0Var.getClass();
        this.c = hz0Var;
        this.d = (ft00Var == null || (ot00Var = ft00Var.a) == null) ? null : ot00Var.getAnalyticsEnum();
        this.e = ft00Var != null ? ft00Var.c : null;
        this.f = ft00Var != null ? ft00Var.b : null;
    }

    public euw(ll20 ll20Var, il20 il20Var, hw6 hw6Var) {
        this.b = (byte) 19;
        ll20Var.getClass();
        il20Var.getClass();
        hw6Var.getClass();
        this.c = ll20Var;
        this.d = il20Var;
        this.e = hw6Var;
        this.f = new u4u(false);
    }

    public euw(StreamConfigurationMap streamConfigurationMap, phm phmVar) {
        this.b = (byte) 3;
        this.e = new HashMap();
        this.f = new HashMap();
        new HashMap();
        this.c = new yuf(streamConfigurationMap, (byte) 21);
        this.d = phmVar;
    }

    public euw(ox50 ox50Var, kdw kdwVar, r8f r8fVar, s9 s9Var, o220 o220Var) {
        this.b = (byte) 5;
        s9Var.getClass();
        o220Var.getClass();
        this.c = ox50Var;
        this.d = r8fVar;
        this.e = s9Var;
        this.f = o220Var;
    }

    public euw(Logger logger) {
        this.b = (byte) 6;
        this.d = new AtomicBoolean(false);
        this.c = logger;
        this.e = new zxr(0.08333333333333333d, 5.0d);
        this.f = new zxr(0.016666666666666666d, 1.0d);
    }

    public euw(kbz kbzVar, i94 i94Var, BasePhotoFragment basePhotoFragment) {
        this.b = (byte) 10;
        this.f = kbzVar;
        this.d = basePhotoFragment;
        this.c = i94Var;
        ((PhotoView) i94Var.d).setOnPhotoTapListener(new s3x(this, (byte) 18));
        this.e = new unm((z5q) i94Var.c);
    }

    public euw(Context context, ActionMode.Callback callback) {
        this.b = (byte) 4;
        this.d = context;
        this.c = callback;
        this.e = new ArrayList();
        this.f = new obw(0);
    }

    public euw(q6x q6xVar, cvm cvmVar) {
        this.b = (byte) 21;
        this.f = q6xVar;
        this.c = new SparseIntArray(1);
        this.d = new SparseIntArray(1);
        this.e = cvmVar;
    }

    public euw(ViewPager2 viewPager2) {
        this.b = (byte) 20;
        this.f = viewPager2;
        this.c = new yuf(this, (byte) 29);
        this.d = new qvy((Object) this, (byte) 6);
    }
}
