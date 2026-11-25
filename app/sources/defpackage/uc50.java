package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.health.platform.client.impl.ipc.ApiVersionException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzgwz;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.cookie.CookieHeaderNames;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.Unit;
import kotlinx.serialization.json.JsonEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class uc50 implements s5e, vxg, vc60, u350 {
    public static uc50 g;
    public final /* synthetic */ byte b;
    public int c;
    public Object d;
    public Object e;
    public Object f;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public uc50(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        int i;
        this.b = (byte) 11;
        og60 og60Var = new og60(this);
        this.d = og60Var;
        if (!tj50.a(2)) {
            vf30.h("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        this.e = str;
        this.f = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str.hashCode()) {
            case -1823053428:
                if (str.equals("HMACSHA1")) {
                    i = 20;
                    this.c = i;
                    og60Var.get();
                    return;
                }
                break;
            case 392315023:
                if (str.equals("HMACSHA224")) {
                    i = 28;
                    this.c = i;
                    og60Var.get();
                    return;
                }
                break;
            case 392315118:
                if (str.equals("HMACSHA256")) {
                    i = 32;
                    this.c = i;
                    og60Var.get();
                    return;
                }
                break;
            case 392316170:
                if (str.equals("HMACSHA384")) {
                    i = 48;
                    this.c = i;
                    og60Var.get();
                    return;
                }
                break;
            case 392317873:
                if (str.equals("HMACSHA512")) {
                    i = 64;
                    this.c = i;
                    og60Var.get();
                    return;
                }
                break;
        }
        throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
    }

    public static synchronized uc50 t(Context context) {
        uc50 uc50Var;
        uc50Var = g;
        if (uc50Var == null) {
            uc50Var = new uc50(context);
            g = uc50Var;
        }
        return uc50Var;
    }

    public static /* synthetic */ void u(int i, uc50 uc50Var) {
        synchronized (uc50Var.f) {
            try {
                if (uc50Var.c == i) {
                    return;
                }
                uc50Var.c = i;
                for (WeakReference weakReference : (CopyOnWriteArrayList) uc50Var.e) {
                    n670 n670Var = (n670) weakReference.get();
                    if (n670Var != null) {
                        o670 o670Var = n670Var.a;
                        g260 g260Var = o670.m;
                        o670Var.f(i);
                    } else {
                        ((CopyOnWriteArrayList) uc50Var.e).remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.u350
    /* JADX INFO: renamed from: a */
    public void mo566a(Object obj) {
        ((n370) obj).a(0, (z270) ((m370) this.d).a, (r270) this.e, (w270) this.f, this.c);
    }

    @Override // defpackage.vc60
    public byte[] b(int i, byte[] bArr) throws InvalidAlgorithmParameterException {
        og60 og60Var = (og60) this.d;
        if (i > this.c) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ((Mac) og60Var.get()).update(bArr);
        return Arrays.copyOf(((Mac) og60Var.get()).doFinal(), i);
    }

    public void c(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.f;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.f = Arrays.copyOf(cArr, i3);
        }
    }

    @Override // defpackage.vxg
    public void d(char c) {
        byte[] bArr = (byte[]) this.e;
        if (c < 128) {
            if (bArr.length - this.c < 1) {
                h();
            }
            int i = this.c;
            this.c = i + 1;
            bArr[i] = (byte) c;
            return;
        }
        if (c < 2048) {
            if (bArr.length - this.c < 2) {
                h();
            }
            int i2 = this.c;
            int i3 = i2 + 1;
            this.c = i3;
            bArr[i2] = (byte) ((c >> 6) | 192);
            this.c = i2 + 2;
            bArr[i3] = (byte) ((c & '?') | 128);
            return;
        }
        if (55296 <= c && c < 57344) {
            if (bArr.length - this.c < 1) {
                h();
            }
            int i4 = this.c;
            this.c = i4 + 1;
            bArr[i4] = 63;
            return;
        }
        if (c < 0) {
            if (bArr.length - this.c < 3) {
                h();
            }
            int i5 = this.c;
            int i6 = i5 + 1;
            this.c = i6;
            bArr[i5] = (byte) ((c >> '\f') | 224);
            int i7 = i5 + 2;
            this.c = i7;
            bArr[i6] = (byte) (((c >> 6) & 63) | 128);
            this.c = i5 + 3;
            bArr[i7] = (byte) ((c & '?') | 128);
            return;
        }
        if (c > 65535) {
            throw new JsonEncodingException(d6e.h(c, "Unexpected code point: ", ". Check your strings for malformed UTF-8 sequences."), null, null, 14);
        }
        if (bArr.length - this.c < 4) {
            h();
        }
        int i8 = this.c;
        int i9 = i8 + 1;
        this.c = i9;
        bArr[i8] = (byte) ((c >> 18) | 240);
        int i10 = i8 + 2;
        this.c = i10;
        bArr[i9] = (byte) (((c >> '\f') & 63) | 128);
        int i11 = i8 + 3;
        this.c = i11;
        bArr[i10] = (byte) (((c >> 6) & 63) | 128);
        this.c = i8 + 4;
        bArr[i11] = (byte) ((c & '?') | 128);
    }

    @Override // defpackage.vxg
    public void e(String str) {
        byte b;
        str.getClass();
        c(0, str.length() + 2);
        char[] cArr = (char[]) this.f;
        cArr[0] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, 1);
        int i = length + 1;
        int length2 = 1;
        while (length2 < i) {
            char c = cArr[length2];
            String[] strArr = fdx.a;
            if (c <= 31 || c == '\"' || c == '\\') {
                int length3 = str.length();
                for (int i2 = length2 - 1; i2 < length3; i2++) {
                    c(length2, 2);
                    char cCharAt = str.charAt(i2);
                    byte[] bArr = fdx.b;
                    if (cCharAt >= bArr.length || (b = bArr[cCharAt]) == 0) {
                        int i3 = length2 + 1;
                        ((char[]) this.f)[length2] = cCharAt;
                        length2 = i3;
                    } else if (b == 1) {
                        String str2 = fdx.a[cCharAt];
                        str2.getClass();
                        c(length2, str2.length());
                        str2.getChars(0, str2.length(), (char[]) this.f, length2);
                        length2 = str2.length() + length2;
                    } else {
                        char[] cArr2 = (char[]) this.f;
                        cArr2[length2] = CoreConstants.ESCAPE_CHAR;
                        cArr2[length2 + 1] = (char) b;
                        length2 += 2;
                    }
                }
                c(length2, 1);
                char[] cArr3 = (char[]) this.f;
                cArr3[length2] = '\"';
                m(cArr3, length2 + 1);
                h();
                return;
            }
            length2++;
        }
        cArr[i] = '\"';
        m(cArr, length + 2);
        h();
    }

    @Override // defpackage.vxg
    public void f(String str) {
        str.getClass();
        int length = str.length();
        c(0, length);
        str.getChars(0, length, (char[]) this.f, 0);
        m((char[]) this.f, length);
    }

    public Object g(Object obj) {
        if (this.f.equals(obj)) {
            return this.d;
        }
        uc50 uc50Var = (uc50) this.e;
        if (uc50Var != null) {
            return uc50Var.g(obj);
        }
        return null;
    }

    public void h() {
        ((OutputStream) this.d).write((byte[]) this.e, 0, this.c);
        this.c = 0;
    }

    public int i() {
        int i = this.c;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    public Object j(pa0 pa0Var) {
        int i = this.c;
        sax saxVar = sax.V3;
        if (i >= saxVar.getRawValue()) {
            ((va0) this.d).f().debug("Storage already at version " + saxVar.getRawValue());
            return Unit.a;
        }
        ((zgj) this.f).debug("Migrating storage to version " + saxVar.getRawValue());
        Object objK = k(pa0Var);
        return objK == vo6.COROUTINE_SUSPENDED ? objK : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ed, code lost:
    
        if (r3.b(r1) == r2) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(defpackage.yk6 r13) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc50.k(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(int i, Integer num, yk6 yk6Var) throws Throwable {
        t12 t12Var;
        Integer num2;
        mil milVar;
        mil milVar2;
        if (yk6Var instanceof t12) {
            t12Var = (t12) yk6Var;
            int i2 = t12Var.m;
            if ((i2 & Level.ALL_INT) != 0) {
                t12Var.m = i2 - Level.ALL_INT;
            } else {
                t12Var = new t12(this, yk6Var);
            }
        } else {
            t12Var = new t12(this, yk6Var);
        }
        Object obj = t12Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = t12Var.m;
        try {
            try {
                try {
                    if (i3 == 0) {
                        hzg.W(obj);
                        oil oilVar = (oil) this.f;
                        t12Var.i = num;
                        t12Var.j = oilVar;
                        t12Var.h = i;
                        t12Var.m = 1;
                        if (oilVar.a(t12Var) != vo6Var) {
                            num2 = num;
                            milVar = oilVar;
                        }
                        return vo6Var;
                    }
                    if (i3 != 1) {
                        if (i3 != 2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        milVar2 = t12Var.j;
                        try {
                            hzg.W(obj);
                            Unit unit = Unit.a;
                            milVar2.c(null);
                            return unit;
                        } catch (Throwable th) {
                            th = th;
                            milVar2.c(null);
                            throw th;
                        }
                    }
                    i = t12Var.h;
                    milVar = t12Var.j;
                    num2 = t12Var.i;
                    hzg.W(obj);
                    if (((xs4) this.d).y(t12Var) != vo6Var) {
                        milVar2 = milVar;
                        Unit unit2 = Unit.a;
                        milVar2.c(null);
                        return unit2;
                    }
                    return vo6Var;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    milVar2 = milVar;
                    milVar2.c(null);
                    throw th;
                }
                Integer num3 = (Integer) this.e;
                if (num3 != null) {
                    num2 = num3;
                }
                this.e = num2;
                t12Var.i = null;
                t12Var.j = milVar;
                t12Var.h = i;
                t12Var.m = 2;
            } catch (Throwable th3) {
                th = th3;
            }
            this.c += i;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public void m(char[] cArr, int i) {
        byte[] bArr = (byte[]) this.e;
        if (i < 0) {
            k530.l("count < 0");
            return;
        }
        if (i > cArr.length) {
            wg3.j(cArr.length, fbu.o(i, "count > string.length: ", " > "));
            return;
        }
        int i2 = 0;
        while (i2 < i) {
            char c = cArr[i2];
            if (c < 128) {
                if (bArr.length - this.c < 1) {
                    h();
                }
                int i3 = this.c;
                int i4 = i3 + 1;
                this.c = i4;
                bArr[i3] = (byte) c;
                i2++;
                int iMin = Math.min(i, (bArr.length - i4) + i2);
                while (i2 < iMin) {
                    char c2 = cArr[i2];
                    if (c2 >= 128) {
                        break;
                    }
                    int i5 = this.c;
                    this.c = i5 + 1;
                    bArr[i5] = (byte) c2;
                    i2++;
                }
            } else {
                if (c < 2048) {
                    if (bArr.length - this.c < 2) {
                        h();
                    }
                    int i6 = this.c;
                    int i7 = i6 + 1;
                    this.c = i7;
                    bArr[i6] = (byte) ((c >> 6) | 192);
                    this.c = i6 + 2;
                    bArr[i7] = (byte) ((c & '?') | 128);
                } else if (c < 55296 || c > 57343) {
                    if (bArr.length - this.c < 3) {
                        h();
                    }
                    int i8 = this.c;
                    int i9 = i8 + 1;
                    this.c = i9;
                    bArr[i8] = (byte) ((c >> '\f') | 224);
                    int i10 = i8 + 2;
                    this.c = i10;
                    bArr[i9] = (byte) (((c >> 6) & 63) | 128);
                    this.c = i8 + 3;
                    bArr[i10] = (byte) ((c & '?') | 128);
                } else {
                    int i11 = i2 + 1;
                    char c3 = i11 < i ? cArr[i11] : (char) 0;
                    if (c > 56319 || 56320 > c3 || c3 >= 57344) {
                        if (bArr.length - this.c < 1) {
                            h();
                        }
                        int i12 = this.c;
                        this.c = i12 + 1;
                        bArr[i12] = 63;
                        i2 = i11;
                    } else {
                        int i13 = (((c & 1023) << 10) | (c3 & 1023)) + AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        if (bArr.length - this.c < 4) {
                            h();
                        }
                        int i14 = this.c;
                        int i15 = i14 + 1;
                        this.c = i15;
                        bArr[i14] = (byte) ((i13 >> 18) | 240);
                        int i16 = i14 + 2;
                        this.c = i16;
                        bArr[i15] = (byte) (((i13 >> 12) & 63) | 128);
                        int i17 = i14 + 3;
                        this.c = i17;
                        bArr[i16] = (byte) (((i13 >> 6) & 63) | 128);
                        this.c = i14 + 4;
                        bArr[i17] = (byte) ((i13 & 63) | 128);
                        i2 += 2;
                    }
                }
                i2++;
            }
        }
    }

    public int n() {
        int i;
        synchronized (this.f) {
            i = this.c;
        }
        return i;
    }

    public zze o() {
        zze zzeVar;
        uc50 uc50Var = (uc50) this.f;
        if (uc50Var == null) {
            zzeVar = null;
        } else {
            zzeVar = new zze(uc50Var.c, (String) uc50Var.d, (String) uc50Var.e, null, null);
        }
        return new zze(this.c, (String) this.d, (String) this.e, zzeVar, null);
    }

    @Override // defpackage.s5e
    public void onFailure(Throwable th) {
        ((ouv) this.d).j(th);
    }

    @Override // defpackage.s5e
    public void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        ouv ouvVar = (ouv) this.d;
        int iIntValue = num.intValue();
        int i = this.c;
        xnv xnvVar = (xnv) this.f;
        lng lngVar = xnvVar.a;
        f26 f26Var = xnvVar.b;
        if (iIntValue >= i) {
            eq4 eq4Var = new eq4(xnvVar, lngVar, (izs) this.e, ouvVar);
            Handler handler = f26Var.c;
            handler.sendMessage(handler.obtainMessage(3, eq4Var));
        } else {
            e63 e63Var = new e63(lngVar);
            Handler handler2 = f26Var.c;
            handler2.sendMessage(handler2.obtainMessage(3, e63Var));
            ouvVar.j(new ApiVersionException(num.intValue(), i));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        if (r1 != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean p(defpackage.e540 r9, defpackage.ypu r10) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc50.p(e540, ypu):boolean");
    }

    public Looper q() {
        Looper looper;
        synchronized (this.f) {
            try {
                int i = this.c;
                HandlerThread handlerThread = (HandlerThread) this.d;
                if (i != 0) {
                    cn1.y(handlerThread, "Invalid state: handlerThread should already been initialized.");
                } else if (handlerThread == null) {
                    zvz.N("Starting the looper thread.");
                    HandlerThread handlerThread2 = new HandlerThread("LooperProvider");
                    this.d = handlerThread2;
                    handlerThread2.start();
                    this.e = new ap30(((HandlerThread) this.d).getLooper(), (byte) 1);
                    zvz.N("Looper thread started.");
                } else {
                    zvz.N("Resuming the looper thread");
                    this.f.notifyAll();
                }
                this.c++;
                looper = ((HandlerThread) this.d).getLooper();
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }

    public JSONObject r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Code", this.c);
        jSONObject.put("Message", (String) this.d);
        jSONObject.put(CookieHeaderNames.DOMAIN, (String) this.e);
        uc50 uc50Var = (uc50) this.f;
        if (uc50Var == null) {
            jSONObject.put("Cause", "null");
            return jSONObject;
        }
        jSONObject.put("Cause", uc50Var.r());
        return jSONObject;
    }

    public k540 s(int i) {
        String string;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f;
        int i2 = this.c;
        if (i == 1) {
            StringBuilder sb = new StringBuilder("LATMTD");
            sb.append(i2 - 1);
            string = sharedPreferences.getString(sb.toString(), null);
        } else {
            StringBuilder sb2 = new StringBuilder("FBAMTD");
            sb2.append(i2 - 1);
            string = sharedPreferences.getString(sb2.toString(), null);
        }
        if (!TextUtils.isEmpty(string)) {
            try {
                byte[] bArrI = eo1.I(string);
                k540 k540VarE = k540.E(bh60.A(bArrI, 0, bArrI.length));
                String strH = k540VarE.H();
                File fileI = jw50.i(strH, "pcam.jar", v());
                if (!fileI.exists()) {
                    fileI = jw50.i(strH, "pcam", v());
                }
                File fileI2 = jw50.i(strH, "pcbc", v());
                if (fileI.exists() && fileI2.exists()) {
                    return k540VarE;
                }
            } catch (zzgwz unused) {
            }
        }
        return null;
    }

    public String toString() {
        switch (this.b) {
            case 1:
                try {
                    return r().toString(2);
                } catch (JSONException unused) {
                    return "Error forming toString output.";
                }
            default:
                return super.toString();
        }
    }

    public File v() {
        File file = new File((File) this.d, Integer.toString(this.c - 1));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    @Override // defpackage.vxg
    public void writeLong(long j) {
        f(String.valueOf(j));
    }

    public uc50(int i, String str, String str2, uc50 uc50Var) {
        this.b = (byte) 1;
        this.c = i;
        this.d = str;
        this.e = str2;
        this.f = uc50Var;
    }

    public uc50(wx50 wx50Var, w030 w030Var) {
        this.b = (byte) 14;
        l060 l060Var = new l060((byte) 12);
        this.d = wx50Var;
        this.e = w030Var;
        this.f = l060Var;
        this.c = ByteChannelKt.CHANNEL_MAX_SIZE;
    }

    public /* synthetic */ uc50(m370 m370Var, r270 r270Var, w270 w270Var, int i) {
        this.b = HttpConstants.CR;
        this.d = m370Var;
        this.e = r270Var;
        this.f = w270Var;
        this.c = i;
    }

    public uc50(Context context) {
        this.b = (byte) 0;
        this.d = new Handler(Looper.getMainLooper());
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new xb50(this), intentFilter);
    }

    public uc50(Context context, int i) {
        this.b = (byte) 10;
        this.f = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        jw50.g(dir, false);
        this.d = dir;
        File dir2 = context.getDir("tmppccache", 0);
        jw50.g(dir2, true);
        this.e = dir2;
        this.c = i;
    }

    public uc50() {
        this.b = (byte) 9;
        this.d = null;
        this.e = null;
        this.c = 0;
        this.f = new Object();
    }

    public uc50(gt40 gt40Var) throws s560 {
        this.b = (byte) 12;
        this.d = gt40Var.getLayoutParams();
        ViewParent parent = gt40Var.getParent();
        this.f = gt40Var.P();
        if (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            this.e = viewGroup;
            this.c = viewGroup.indexOfChild(gt40Var.K());
            viewGroup.removeView(gt40Var.K());
            gt40Var.S0(true);
            return;
        }
        throw new s560("Could not get the parent of the WebView for an overlay.");
    }

    public uc50(OutputStream outputStream) {
        this.b = (byte) 7;
        this.d = outputStream;
        this.e = yq3.c.b(512);
        this.f = ai4.e.H(128);
    }

    public uc50(va0 va0Var) {
        this.b = (byte) 5;
        this.d = va0Var;
        jt5 jt5Var = va0Var.a;
        this.f = va0Var.f();
        SharedPreferences sharedPreferences = jt5Var.b.getSharedPreferences("amplitude-android-" + jt5Var.e, 0);
        sharedPreferences.getClass();
        this.e = sharedPreferences;
        this.c = sharedPreferences.getInt("storage_version", 0);
    }

    public uc50(int i, Object obj, Object obj2, uc50 uc50Var) {
        this.b = (byte) 3;
        this.c = i;
        this.f = obj;
        this.d = obj2;
        this.e = uc50Var;
    }

    public uc50(nml nmlVar, int i) {
        this.b = (byte) 6;
        this.d = nmlVar.g;
        this.c = i;
        ivf ivfVar = nmlVar.i;
        this.e = ivfVar.b();
        aaa.b.getClass();
        Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        this.f = bundleX;
        ((gqu) ivfVar.j).a.f(bundleX);
    }

    public uc50(Bundle bundle) {
        this.b = (byte) 6;
        bundle.getClass();
        bundle.getClass();
        this.d = x9j.N(bundle, "nav-entry-state:id");
        this.c = x9j.G(bundle, "nav-entry-state:destination-id");
        this.e = x9j.L(bundle, "nav-entry-state:args");
        this.f = x9j.L(bundle, "nav-entry-state:saved-state");
    }

    public uc50(xs4 xs4Var) {
        this.b = (byte) 2;
        this.d = xs4Var;
        this.f = uq50.f();
    }

    public uc50(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.b = (byte) 8;
        this.d = str;
        this.c = i2;
        if (arrayList == null) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.e = listUnmodifiableList;
        this.f = bArr;
    }

    public uc50(xnv xnvVar, int i, ouv ouvVar, izs izsVar) {
        this.b = (byte) 4;
        this.f = xnvVar;
        this.c = i;
        this.d = ouvVar;
        this.e = izsVar;
    }
}
