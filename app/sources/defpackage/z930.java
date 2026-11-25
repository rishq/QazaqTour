package defpackage;

import android.R;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowInsetsAnimation;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.recyclerview.widget.h;
import androidx.work.impl.WorkDatabase_Impl;
import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.qazaqtour.worker.map.MapDownloadException;
import com.google.android.gms.location.LocationRequest;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class z930 implements oe5, tl6, jhx, ocw, jw3, eur, hfw, iys {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public z930(byte b) {
        this.b = b;
        switch (b) {
            case 8:
                this.c = new ArrayList();
                this.d = new ArrayList();
                break;
            case 14:
                AtomicReference atomicReference = new AtomicReference();
                this.c = atomicReference;
                AtomicReference atomicReference2 = new AtomicReference();
                this.d = atomicReference2;
                wcl wclVar = new wcl();
                atomicReference2.lazySet(wclVar);
                break;
            case 18:
                break;
            case 22:
                this.c = new ConcurrentHashMap();
                this.d = new AtomicInteger(0);
                break;
            case 24:
                this.c = new obw(0);
                this.d = new qjj((Object) null);
                break;
            default:
                this.c = new Object();
                this.d = new LinkedHashMap();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static z930 f(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new z930(channel, fileLockLock, (byte) 5);
                } catch (IOException e) {
                    e = e;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e2) {
                    e = e2;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                } catch (OverlappingFileLockException e3) {
                    e = e3;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e4) {
                e = e4;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e5) {
            e = e5;
            channel = null;
            fileLockLock = null;
        }
    }

    public static t210 i(List list) {
        list.getClass();
        return list.isEmpty() ? t210.d : new t210(list);
    }

    public void A(qfu qfuVar) {
        this.d = qfuVar;
        View viewFindViewById = ((StartActivity) this.c).findViewById(R.id.content);
        viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new bxw(this, viewFindViewById, (byte) 0));
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        pbt pbtVar = (pbt) obj;
        JsonReader jsonReaderNewJsonReader = ((Gson) this.c).newJsonReader(pbtVar.charStream());
        try {
            Object obj2 = ((TypeAdapter) this.d).read(jsonReaderNewJsonReader);
            if (jsonReaderNewJsonReader.peek() != JsonToken.END_DOCUMENT) {
                throw new JsonIOException("JSON document was not fully consumed.");
            }
            pbtVar.close();
            return obj2;
        } catch (Throwable th) {
            pbtVar.close();
            throw th;
        }
    }

    @Override // defpackage.oe5, defpackage.hnk
    public void a() {
        ((oe5) this.d).a();
    }

    @Override // defpackage.eur
    public void b(dur durVar, int i) throws IOException {
        int[] iArr = (int[]) this.d;
        try {
            durVar.read((byte[]) this.c, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            durVar.close();
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        switch (this.b) {
            case 3:
                jj9.replace((yd5) this.c, cj9Var);
                break;
            default:
                ((hfw) this.c).c(cj9Var);
                break;
        }
    }

    @Override // defpackage.rcw
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // defpackage.jhx
    public void d(ihx ihxVar) {
        ugl uglVar = (ugl) this.d;
        uglVar.a();
        ahl ahlVar = ihxVar.b;
        Object[] objArr = ahlVar.b;
        long[] jArr = ahlVar.c;
        int i = ahlVar.e;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object objB = ((izh) this.c).b(obj);
            int iD = uglVar.d(objB);
            int i3 = iD >= 0 ? uglVar.c[iD] : 0;
            if (i3 == 7) {
                ihxVar.remove(obj);
            } else {
                uglVar.g(i3 + 1, objB);
            }
            i = i2;
        }
    }

    @Override // defpackage.jhx
    public boolean e(Object obj, Object obj2) {
        izh izhVar = (izh) this.c;
        return Intrinsics.f(izhVar.b(obj), izhVar.b(obj2));
    }

    public void g(String str, String str2) {
        str.getClass();
        str2.getClass();
        ((ArrayList) this.c).add(pk5.A(0, 0, 91, str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false));
        ((ArrayList) this.d).add(pk5.A(0, 0, 91, str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false));
    }

    public void h(h hVar, xm xmVar) {
        obw obwVar = (obw) this.c;
        tk20 tk20VarA = (tk20) obwVar.get(hVar);
        if (tk20VarA == null) {
            tk20VarA = tk20.a();
            obwVar.put(hVar, tk20VarA);
        }
        tk20VarA.c = xmVar;
        tk20VarA.a |= 8;
    }

    @Override // defpackage.rcw
    public boolean isEmpty() {
        return ((wcl) ((AtomicReference) this.d).get()) == ((wcl) ((AtomicReference) this.c).get());
    }

    public su2 j(uq5 uq5Var) throws FirebaseRemoteConfigClientException {
        String string;
        JSONArray jSONArray = uq5Var.g;
        long j = uq5Var.f;
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string2 = jSONObject.getString("rolloutId");
                JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray2.length() > 1) {
                    Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string2, jSONArray2));
                }
                String strOptString = jSONArray2.optString(0, "");
                uq5 uq5VarC = ((rq5) this.c).c();
                String string3 = null;
                if (uq5VarC == null) {
                    string = null;
                } else {
                    try {
                        string = uq5VarC.b.getString(strOptString);
                    } catch (JSONException unused) {
                        string = null;
                    }
                }
                if (string == null) {
                    uq5 uq5VarC2 = ((rq5) this.d).c();
                    if (uq5VarC2 != null) {
                        try {
                            string3 = uq5VarC2.b.getString(strOptString);
                        } catch (JSONException unused2) {
                        }
                    }
                    string = string3 != null ? string3 : "";
                }
                pu2 pu2VarA = rut.a();
                pu2VarA.d(string2);
                pu2VarA.f(jSONObject.getString("variantId"));
                pu2VarA.b(strOptString);
                pu2VarA.c(string);
                pu2VarA.e(j);
                hashSet.add(pu2VarA.a());
            } catch (JSONException e) {
                throw new FirebaseRemoteConfigClientException("Exception parsing rollouts metadata to create RolloutsState.", e);
            }
        }
        return new su2(hashSet);
    }

    public int k(String str) {
        int iIntValue;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.c;
        gbw gbwVar = new gbw(this, (byte) 2);
        Integer num = (Integer) concurrentHashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        synchronized (concurrentHashMap) {
            try {
                Integer num2 = (Integer) concurrentHashMap.get(str);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    Object objInvoke = gbwVar.invoke(str);
                    concurrentHashMap.putIfAbsent(str, Integer.valueOf(((Number) objInvoke).intValue()));
                    iIntValue = ((Number) objInvoke).intValue();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public KeyListener l(KeyListener keyListener) {
        if ((keyListener instanceof NumberKeyListener) || (keyListener instanceof b9a)) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new b9a(keyListener);
    }

    public ArrayList m(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.c;
        ivt ivtVarA = ivt.a(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            ivtVarA.t(1);
        } else {
            ivtVarA.r0(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorA0.getCount());
            while (cursorA0.moveToNext()) {
                arrayList.add(cursorA0.isNull(0) ? null : cursorA0.getString(0));
            }
            return arrayList;
        } finally {
            cursorA0.close();
            ivtVarA.b();
        }
    }

    @Override // defpackage.iys
    public /* synthetic */ void n(mh1 mh1Var, hey heyVar) {
        ((zg50) mh1Var).h((PendingIntent) this.c, (LocationRequest) this.d, heyVar);
    }

    public k930 o() {
        k930 k930Var = (k930) this.d;
        if (k930Var != null) {
            return k930Var;
        }
        k930 k930Var2 = new k930(this);
        this.d = k930Var2;
        return k930Var2;
    }

    @Override // defpackage.rcw
    public boolean offer(Object obj) {
        if (obj == null) {
            k530.j("Null is not a valid element");
            return false;
        }
        wcl wclVar = new wcl();
        wclVar.b = obj;
        ((wcl) ((AtomicReference) this.c).getAndSet(wclVar)).lazySet(wclVar);
        return true;
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        switch (this.b) {
            case 3:
                ((oe5) this.d).onError(th);
                break;
            default:
                ((hfw) this.c).onError(th);
                break;
        }
    }

    @Override // defpackage.jw3
    public void onFailure(xv3 xv3Var, IOException iOException) {
        try {
            ((iw3) this.c).u((s2o) this.d, iOException);
        } catch (Throwable th) {
            vbh.e0(th);
            th.printStackTrace();
        }
    }

    @Override // defpackage.jw3
    public void onResponse(xv3 xv3Var, kbt kbtVar) {
        iw3 iw3Var = (iw3) this.c;
        s2o s2oVar = (s2o) this.d;
        try {
            try {
                iw3Var.d(s2oVar, s2oVar.d(kbtVar));
            } catch (Throwable th) {
                vbh.e0(th);
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            vbh.e0(th2);
            try {
                iw3Var.u(s2oVar, th2);
            } catch (Throwable th3) {
                vbh.e0(th3);
                th3.printStackTrace();
            }
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        hfw hfwVar = (hfw) this.c;
        try {
            ((tew) this.d).d.accept(obj);
            hfwVar.onSuccess(obj);
        } catch (Throwable th) {
            hvo.K(th);
            hfwVar.onError(th);
        }
    }

    public void p() {
        int i;
        TypedValue typedValue = new TypedValue();
        StartActivity startActivity = (StartActivity) this.c;
        Resources.Theme theme = startActivity.getTheme();
        theme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.windowSplashScreenBackground, typedValue, true);
        if (theme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
            theme.getDrawable(typedValue.resourceId);
        }
        theme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.splashScreenIconSize, typedValue, true);
        if (!theme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.postSplashScreenTheme, typedValue, true) || (i = typedValue.resourceId) == 0) {
            return;
        }
        startActivity.setTheme(i);
    }

    @Override // defpackage.rcw
    public Object poll() {
        wcl wclVar;
        AtomicReference atomicReference = (AtomicReference) this.d;
        wcl wclVar2 = (wcl) atomicReference.get();
        wcl wclVar3 = (wcl) wclVar2.get();
        if (wclVar3 != null) {
            Object obj = wclVar3.b;
            wclVar3.b = null;
            atomicReference.lazySet(wclVar3);
            return obj;
        }
        if (wclVar2 == ((wcl) ((AtomicReference) this.c).get())) {
            return null;
        }
        do {
            wclVar = (wcl) wclVar2.get();
        } while (wclVar == null);
        Object obj2 = wclVar.b;
        wclVar.b = null;
        atomicReference.lazySet(wclVar);
        return obj2;
    }

    public zd5 q(ogk ogkVar, final t0k t0kVar, final Long l, final Float f, MapDownloadException mapDownloadException) {
        ogkVar.getClass();
        t0kVar.getClass();
        byte b = 2;
        de5 de5Var = new de5(new n1k(this, ogkVar, f, mapDownloadException, (byte) 1), b);
        c9j c9jVar = (c9j) this.c;
        ya30 ya30Var = (ya30) c9jVar.d;
        final String string = ogkVar.toString();
        final qty qtyVar = (qty) ya30Var;
        qtyVar.getClass();
        return new zd5(de5Var, new ymk(new xmk(new de5(new wb() { // from class: lty
            @Override // defpackage.wb
            public final void run() throws q2 {
                Long l2;
                qty qtyVar2 = qtyVar;
                if (!Intrinsics.f(qtyVar2.e.s(), Boolean.TRUE)) {
                    throw new q2((byte) 10);
                }
                Float f2 = f;
                String str = string;
                t0k t0kVar2 = t0kVar;
                if (f2 == null || (l2 = l) == null) {
                    l58 l58VarA = qtyVar2.d().A();
                    l58VarA.getClass();
                    t0kVar2.getClass();
                    khg.x0(l58VarA.a, false, true, new nb4(l58VarA, t0kVar2, str));
                    return;
                }
                l58 l58VarA2 = qtyVar2.d().A();
                float fFloatValue = f2.floatValue();
                long jLongValue = l2.longValue();
                l58VarA2.getClass();
                t0kVar2.getClass();
                khg.x0(l58VarA2.a, false, true, new Function1(l58VarA2, t0kVar2, fFloatValue, jLongValue, str) { // from class: k58
                    public final /* synthetic */ t0k b;
                    public final /* synthetic */ float c;
                    public final /* synthetic */ long d;
                    public final /* synthetic */ String e;

                    {
                        this.b = t0kVar2;
                        this.c = fFloatValue;
                        this.d = jLongValue;
                        this.e = str;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) throws Exception {
                        t0k t0kVar3 = this.b;
                        float f3 = this.c;
                        long j = this.d;
                        String str2 = this.e;
                        ofu ofuVar = (ofu) obj;
                        ofuVar.getClass();
                        ufu ufuVarI1 = ofuVar.i1("UPDATE MAP_LAYER_DOWNLOAD_BUNDLE SET status = ?, completionFraction = ?, size = ? WHERE mapBundleKey = ?");
                        try {
                            ufuVarI1.I(1, vo5.c(t0kVar3));
                            ufuVarI1.s(f3, 2);
                            ufuVarI1.p(3, j);
                            ufuVarI1.I(4, str2);
                            ufuVarI1.g1();
                            return Unit.a;
                        } finally {
                            ufuVarI1.close();
                        }
                    }
                });
            }
        }, b).l(Unit.a), new ozz(new zd00(c9jVar, ogkVar, (byte) 20), (byte) 18), (byte) 1), new ozz(new tc00(c9jVar, (byte) 11), (byte) 19)).k((q0b) c9jVar.e), (byte) 0);
    }

    public void r(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.c).getContext().obtainStyledAttributes(attributeSet, kwr.i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            z(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public y8a s(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        un8 un8Var = (un8) this.d;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            fzq fzqVar = (fzq) un8Var.c;
            if (!(inputConnection instanceof y8a)) {
                inputConnection = new y8a(editorInfo, inputConnection, (EditText) fzqVar.c);
            }
            inputConnection2 = inputConnection;
        }
        return (y8a) inputConnection2;
    }

    public xm t(h hVar, int i) {
        tk20 tk20Var;
        xm xmVar;
        obw obwVar = (obw) this.c;
        int iE = obwVar.e(hVar);
        if (iE >= 0 && (tk20Var = (tk20) obwVar.l(iE)) != null) {
            int i2 = tk20Var.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                tk20Var.a = i3;
                if (i == 4) {
                    xmVar = tk20Var.b;
                } else if (i == 8) {
                    xmVar = tk20Var.c;
                } else {
                    k530.l("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    obwVar.j(iE);
                    tk20Var.a = 0;
                    tk20Var.b = null;
                    tk20Var.c = null;
                    tk20.d.a(tk20Var);
                }
                return xmVar;
            }
        }
        return null;
    }

    public String toString() {
        switch (this.b) {
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return "Bounds{lower=" + ((zng) this.c) + " upper=" + ((zng) this.d) + "}";
            default:
                return super.toString();
        }
    }

    public void u() {
        try {
            ((FileLock) this.d).release();
            ((FileChannel) this.c).close();
        } catch (IOException e) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
        }
    }

    public void v(h hVar) {
        tk20 tk20Var = (tk20) ((obw) this.c).get(hVar);
        if (tk20Var == null) {
            return;
        }
        tk20Var.a &= -2;
    }

    public void w(h hVar) {
        qjj qjjVar = (qjj) this.d;
        for (int i = qjjVar.i() - 1; i >= 0; i--) {
            if (hVar == qjjVar.j(i)) {
                Object[] objArr = qjjVar.d;
                Object obj = objArr[i];
                Object obj2 = a930.g;
                if (obj == obj2) {
                    break;
                }
                objArr[i] = obj2;
                qjjVar.b = true;
                break;
            }
        }
        tk20 tk20Var = (tk20) ((obw) this.c).remove(hVar);
        if (tk20Var != null) {
            tk20Var.a = 0;
            tk20Var.b = null;
            tk20Var.c = null;
            tk20.d.a(tk20Var);
        }
    }

    public void x(oke okeVar) {
        okeVar.getClass();
        Boolean bool = (Boolean) ((LinkedHashMap) this.d).remove(okeVar);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            int i = pke.a[okeVar.ordinal()];
            dr5 dr5Var = (dr5) this.c;
            mir mirVar = i == 1 ? (gwt) dr5Var.e : (hcl) dr5Var.h;
            mirVar.g = zBooleanValue;
            if (zBooleanValue || !mirVar.q) {
                return;
            }
            mirVar.r = true;
        }
    }

    public void y(oke okeVar) {
        okeVar.getClass();
        int i = pke.a[okeVar.ordinal()];
        dr5 dr5Var = (dr5) this.c;
        mir mirVar = i == 1 ? (gwt) dr5Var.e : (hcl) dr5Var.h;
        ((LinkedHashMap) this.d).put(okeVar, Boolean.valueOf(mirVar.g));
        mirVar.g = false;
        if (mirVar.q) {
            mirVar.r = true;
        }
    }

    public void z(boolean z) {
        j9a j9aVar = (j9a) ((fzq) ((un8) this.d).c).d;
        if (j9aVar.d != z) {
            if (j9aVar.c != null) {
                r8a r8aVarA = r8a.a();
                i9a i9aVar = j9aVar.c;
                r8aVarA.getClass();
                oo3.C(i9aVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = r8aVarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    r8aVarA.b.remove(i9aVar);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            j9aVar.d = z;
            if (z) {
                j9a.a(j9aVar.b, r8a.a().c());
            }
        }
    }

    public /* synthetic */ z930(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    public z930(dr5 dr5Var) {
        this.b = (byte) 9;
        this.c = dr5Var;
        this.d = new LinkedHashMap();
    }

    public z930(c9j c9jVar, co9 co9Var) {
        this.b = (byte) 23;
        co9Var.getClass();
        this.c = c9jVar;
        this.d = co9Var;
    }

    public z930(hm2 hm2Var, un8 un8Var) {
        this.b = HttpConstants.CR;
        hm2Var.getClass();
        this.c = hm2Var;
        this.d = un8Var;
    }

    public z930(s39 s39Var, to6 to6Var) {
        this.b = (byte) 19;
        to6Var.getClass();
        this.c = s39Var;
        this.d = to6Var;
    }

    public z930(Context context, zgj zgjVar) {
        this.b = (byte) 1;
        context.getClass();
        zgjVar.getClass();
        this.c = context;
        this.d = zgjVar;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
            return;
        }
        zgjVar.warn("No ACCESS_NETWORK_STATE permission, offline mode is not supported. To enable, add <uses-permission android:name=\"android.permission.ACCESS_NETWORK_STATE\" /> to your AndroidManifest.xml. Learn more at https://www.docs.developers.amplitude.com/data/sdks/android-kotlin/#offline-mode");
    }

    public z930(WorkDatabase_Impl workDatabase_Impl) {
        this.b = (byte) 0;
        this.c = workDatabase_Impl;
        this.d = new r39(workDatabase_Impl, false, (byte) 6);
        new p3y(workDatabase_Impl, (byte) 20);
    }

    public z930(bvt bvtVar) {
        this.b = (byte) 11;
        this.c = bvtVar;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.getClass();
        this.d = setNewSetFromMap;
    }

    public z930(Context context) {
        this.b = (byte) 6;
        this.c = context;
        this.d = null;
    }

    public /* synthetic */ z930(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public z930(EditText editText) {
        this.b = (byte) 2;
        this.c = editText;
        this.d = new un8(editText);
    }

    public z930(Cfor cfor) {
        this.b = (byte) 16;
        this.d = Collections.synchronizedMap(new HashMap());
        this.c = cfor;
    }

    public z930(izh izhVar) {
        this.b = (byte) 12;
        this.c = izhVar;
        ugl uglVar = ign.a;
        this.d = new ugl();
    }

    public z930(WindowInsetsAnimation.Bounds bounds) {
        this.b = (byte) 25;
        this.c = m430.g(bounds);
        this.d = m430.f(bounds);
    }

    public z930(StartActivity startActivity) {
        this.b = (byte) 21;
        this.c = startActivity;
        this.d = new qfu((byte) 12);
    }
}
