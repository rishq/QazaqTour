package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.ParcelableSparseArray;
import io.ktor.sse.ServerSentEventKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zi3 {
    public static final gsv a = new gsv(25);
    public static final f42 b = new f42();
    public static final gh5 c = new gh5(false, -1389072813, new qh5(HttpConstants.CR));
    public static final gh5 d = new gh5(false, -598747617, new yh5(22));
    public static final gh5 e = new gh5(false, -2070033091, new hi5(23));
    public static final gh5 f = new gh5(false, -887224524, new qi5((byte) 16));
    public static final gh5 g = new gh5(false, -1994433426, new qi5((byte) 17));
    public static final byte[] h = {112, 114, 111, 0};
    public static final byte[] i = {112, 114, 109, 0};
    public static final nb40 j = new nb40(4, "gads:pan:experiment_id", "");
    public static final y060 k = new y060((byte) 8);

    public static String A(byte[] bArr, String str, String str2) {
        byte[] bArr2 = u84.m;
        byte[] bArr3 = u84.n;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ServerSentEventKt.COLON : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(ServerSentEventKt.COLON, "!");
            }
            if (ServerSentEventKt.COLON.equals(obj)) {
                return str2.replace("!", ServerSentEventKt.COLON);
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(ServerSentEventKt.COLON)) {
                if ("!".equals(obj)) {
                    return str2.replace(ServerSentEventKt.COLON, "!");
                }
                if (ServerSentEventKt.COLON.equals(obj)) {
                    return str2.replace("!", ServerSentEventKt.COLON);
                }
            } else if (!str2.endsWith(".apk")) {
                return u.p(new StringBuilder(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ServerSentEventKt.COLON : "!", str2);
            }
        }
        return str2;
    }

    public static final ed0 B(String str) {
        dd0 dd0Var = ed0.Companion;
        String strO = o(str);
        dd0Var.getClass();
        return dd0.a(strO);
    }

    public static q1f C(Context context, GoogleSignInOptions googleSignInOptions) {
        cn1.x(googleSignInOptions);
        return new q1f(context, null, nw4.a, googleSignInOptions, new j1f(new jy9((byte) 24), Looper.getMainLooper()));
    }

    public static final Intent D(Context context, Uri uri) {
        Object fctVar;
        context.getClass();
        uri.getClass();
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        try {
            ect ectVar = gct.c;
            fctVar = context.getPackageManager().queryIntentActivities(intent, 0);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        List list = (List) fctVar;
        if (list == null) {
            return null;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            String str = ((ResolveInfo) obj).activityInfo.packageName;
            str.getClass();
            if (x9j.w(str, new CharSequence[]{"com.qazaqtour"})) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
            arrayList2.add(new ComponentName(activityInfo.packageName, activityInfo.name));
        }
        ComponentName[] componentNameArr = (ComponentName[]) arrayList2.toArray(new ComponentName[0]);
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((ResolveInfo) it2.next()).activityInfo.packageName);
        }
        Set setQ0 = CollectionsKt.Q0(arrayList3);
        ArrayList<String> arrayList4 = new ArrayList();
        for (Object obj2 : setQ0) {
            String str2 = (String) obj2;
            str2.getClass();
            if (!x9j.w(str2, new CharSequence[]{"com.qazaqtour"})) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
        for (String str3 : arrayList4) {
            Intent intent2 = new Intent("android.intent.action.VIEW", uri);
            intent2.setPackage(str3);
            arrayList5.add(intent2);
        }
        Intent[] intentArr = (Intent[]) arrayList5.toArray(new Intent[0]);
        Intent intentCreateChooser = Intent.createChooser(intent, "");
        intentCreateChooser.putExtra("android.intent.extra.EXCLUDE_COMPONENTS", componentNameArr);
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        return intentCreateChooser;
    }

    public static w470 E(Intent intent) {
        z1f z1fVar;
        GoogleSignInAccount googleSignInAccount;
        t040 t040Var = wp30.a;
        if (intent == null) {
            z1fVar = new z1f(null, Status.h);
        } else {
            Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status == null) {
                    status = Status.h;
                }
                z1fVar = new z1f(null, status);
            } else {
                z1fVar = new z1f(googleSignInAccount2, Status.f);
            }
        }
        Status status2 = z1fVar.b;
        return (!status2.isSuccess() || (googleSignInAccount = z1fVar.c) == null) ? Tasks.c(p510.Q(status2)) : Tasks.d(googleSignInAccount);
    }

    public static final void H(Context context, Uri uri) {
        context.getClass();
        uri.getClass();
        try {
            context.startActivity(D(context, uri));
        } catch (Exception e2) {
            y.b("HandleUriExternally", "Error opening browser chooser", e2);
        }
    }

    public static final l61 I(Resources resources, int i2) {
        Drawable drawable = resources.getDrawable(i2, null);
        drawable.getClass();
        return new l61(((BitmapDrawable) drawable).getBitmap());
    }

    public static String J(ej4 ej4Var, n6h n6hVar) {
        if (ej4Var.b(n6hVar)) {
            return null;
        }
        return ej4Var.getDescription();
    }

    public static JSONObject K(String str) {
        if (str == null || str.length() == 0) {
            return new JSONObject();
        }
        try {
            return new JSONObject(str);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static int[] L(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int iS = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iS += (int) pjf.S(byteArrayInputStream, 2);
            iArr[i3] = iS;
        }
        return iArr;
    }

    public static vb9[] M(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, vb9[] vb9VarArr) throws IOException {
        byte[] bArr3 = u84.o;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, u84.p)) {
                k530.f("Unsupported meta version");
                return null;
            }
            int iS = (int) pjf.S(fileInputStream, 2);
            byte[] bArrQ = pjf.Q(fileInputStream, (int) pjf.S(fileInputStream, 4), (int) pjf.S(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                k530.f("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrQ);
            try {
                vb9[] vb9VarArrO = O(byteArrayInputStream, bArr2, iS, vb9VarArr);
                byteArrayInputStream.close();
                return vb9VarArrO;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(u84.j, bArr2)) {
            k530.f("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            k530.f("Unsupported meta version");
            return null;
        }
        int iS2 = (int) pjf.S(fileInputStream, 1);
        byte[] bArrQ2 = pjf.Q(fileInputStream, (int) pjf.S(fileInputStream, 4), (int) pjf.S(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            k530.f("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrQ2);
        try {
            vb9[] vb9VarArrN = N(byteArrayInputStream2, iS2, vb9VarArr);
            byteArrayInputStream2.close();
            return vb9VarArrN;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static vb9[] N(ByteArrayInputStream byteArrayInputStream, int i2, vb9[] vb9VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new vb9[0];
        }
        if (i2 != vb9VarArr.length) {
            k530.f("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iS = (int) pjf.S(byteArrayInputStream, 2);
            iArr[i3] = (int) pjf.S(byteArrayInputStream, 2);
            strArr[i3] = new String(pjf.P(byteArrayInputStream, iS), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            vb9 vb9Var = vb9VarArr[i4];
            if (!vb9Var.b.equals(strArr[i4])) {
                k530.f("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            vb9Var.e = i5;
            vb9Var.h = L(byteArrayInputStream, i5);
        }
        return vb9VarArr;
    }

    public static vb9[] O(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, vb9[] vb9VarArr) throws IOException {
        vb9 vb9Var;
        if (byteArrayInputStream.available() == 0) {
            return new vb9[0];
        }
        if (i2 != vb9VarArr.length) {
            k530.f("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            pjf.S(byteArrayInputStream, 2);
            String str = new String(pjf.P(byteArrayInputStream, (int) pjf.S(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jS = pjf.S(byteArrayInputStream, 4);
            int iS = (int) pjf.S(byteArrayInputStream, 2);
            if (vb9VarArr.length <= 0) {
                vb9Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(ServerSentEventKt.COLON);
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i4 = 0;
            while (true) {
                if (i4 >= vb9VarArr.length) {
                    vb9Var = null;
                    break;
                }
                if (vb9VarArr[i4].b.equals(strSubstring)) {
                    vb9Var = vb9VarArr[i4];
                    break;
                }
                i4++;
            }
            if (vb9Var == null) {
                k530.f("Missing profile key: ".concat(str));
                return null;
            }
            vb9Var.d = jS;
            int[] iArrL = L(byteArrayInputStream, iS);
            if (Arrays.equals(bArr, u84.n)) {
                vb9Var.e = iS;
                vb9Var.h = iArrL;
            }
        }
        return vb9VarArr;
    }

    public static vb9[] P(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, u84.k)) {
            k530.f("Unsupported version");
            return null;
        }
        int iS = (int) pjf.S(fileInputStream, 1);
        byte[] bArrQ = pjf.Q(fileInputStream, (int) pjf.S(fileInputStream, 4), (int) pjf.S(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            k530.f("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrQ);
        try {
            vb9[] vb9VarArrQ = Q(byteArrayInputStream, str, iS);
            byteArrayInputStream.close();
            return vb9VarArrQ;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static vb9[] Q(ByteArrayInputStream byteArrayInputStream, String str, int i2) throws IOException {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new vb9[0];
        }
        vb9[] vb9VarArr = new vb9[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int iS = (int) pjf.S(byteArrayInputStream, 2);
            int iS2 = (int) pjf.S(byteArrayInputStream, 2);
            vb9VarArr[i4] = new vb9(str, new String(pjf.P(byteArrayInputStream, iS), StandardCharsets.UTF_8), pjf.S(byteArrayInputStream, 4), iS2, (int) pjf.S(byteArrayInputStream, 4), (int) pjf.S(byteArrayInputStream, 4), new int[iS2], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i2) {
            vb9 vb9Var = vb9VarArr[i5];
            int iAvailable = byteArrayInputStream.available();
            int i6 = vb9Var.f;
            int i7 = vb9Var.g;
            TreeMap treeMap = vb9Var.i;
            int i8 = iAvailable - i6;
            int iS3 = i3;
            while (byteArrayInputStream.available() > i8) {
                iS3 += (int) pjf.S(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iS3), 1);
                int iS4 = (int) pjf.S(byteArrayInputStream, 2);
                while (iS4 > 0) {
                    pjf.S(byteArrayInputStream, 2);
                    int iS5 = (int) pjf.S(byteArrayInputStream, 1);
                    if (iS5 != 6 && iS5 != 7) {
                        while (iS5 > 0) {
                            pjf.S(byteArrayInputStream, 1);
                            int i9 = i3;
                            int i10 = i5;
                            for (int iS6 = (int) pjf.S(byteArrayInputStream, 1); iS6 > 0; iS6--) {
                                pjf.S(byteArrayInputStream, 2);
                            }
                            iS5--;
                            i3 = i9;
                            i5 = i10;
                        }
                    }
                    iS4--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i11 = i3;
            int i12 = i5;
            if (byteArrayInputStream.available() != i8) {
                k530.f("Read too much data during profile line parse");
                return null;
            }
            vb9Var.h = L(byteArrayInputStream, vb9Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(pjf.P(byteArrayInputStream, (((i7 * 2) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i7; i13++) {
                int i14 = bitSetValueOf.get(i13) ? 2 : i11;
                if (bitSetValueOf.get(i13 + i7)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | numValueOf.intValue()));
                }
            }
            i5 = i12 + 1;
            i3 = i11;
        }
        return vb9VarArr;
    }

    public static void R(mz2 mz2Var, View view) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        mz2Var.setBounds(rect);
        mz2Var.e(view, null);
    }

    public static j42 S(float f2) {
        return new j42(f2, false, null);
    }

    public static String T(int i2) {
        return d6e.h(i2, "CostingValue(value=", ")");
    }

    public static boolean U(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, vb9[] vb9VarArr) throws IOException {
        int length;
        byte[] bArr2 = u84.n;
        byte[] bArr3 = u84.m;
        byte[] bArr4 = u84.j;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = u84.k;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrQ = q(vb9VarArr, bArr5);
                pjf.Y(byteArrayOutputStream, vb9VarArr.length, 1);
                pjf.Y(byteArrayOutputStream, bArrQ.length, 4);
                byte[] bArrW = pjf.w(bArrQ);
                pjf.Y(byteArrayOutputStream, bArrW.length, 4);
                byteArrayOutputStream.write(bArrW);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                pjf.Y(byteArrayOutputStream, vb9VarArr.length, 1);
                for (vb9 vb9Var : vb9VarArr) {
                    int size = vb9Var.i.size() * 4;
                    String strA = A(bArr3, vb9Var.a, vb9Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    pjf.Z(byteArrayOutputStream, strA.getBytes(charset).length);
                    pjf.Z(byteArrayOutputStream, vb9Var.h.length);
                    pjf.Y(byteArrayOutputStream, size, 4);
                    pjf.Y(byteArrayOutputStream, vb9Var.c, 4);
                    byteArrayOutputStream.write(strA.getBytes(charset));
                    Iterator it = vb9Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        pjf.Z(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        pjf.Z(byteArrayOutputStream, 0);
                    }
                    for (int i3 : vb9Var.h) {
                        pjf.Z(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr6 = u84.l;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrQ2 = q(vb9VarArr, bArr6);
                pjf.Y(byteArrayOutputStream, vb9VarArr.length, 1);
                pjf.Y(byteArrayOutputStream, bArrQ2.length, 4);
                byte[] bArrW2 = pjf.w(bArrQ2);
                pjf.Y(byteArrayOutputStream, bArrW2.length, 4);
                byteArrayOutputStream.write(bArrW2);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            pjf.Z(byteArrayOutputStream, vb9VarArr.length);
            for (vb9 vb9Var2 : vb9VarArr) {
                String str = vb9Var2.a;
                TreeMap treeMap = vb9Var2.i;
                String strA2 = A(bArr2, str, vb9Var2.b);
                Charset charset2 = StandardCharsets.UTF_8;
                pjf.Z(byteArrayOutputStream, strA2.getBytes(charset2).length);
                pjf.Z(byteArrayOutputStream, treeMap.size());
                pjf.Z(byteArrayOutputStream, vb9Var2.h.length);
                pjf.Y(byteArrayOutputStream, vb9Var2.c, 4);
                byteArrayOutputStream.write(strA2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    pjf.Z(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : vb9Var2.h) {
                    pjf.Z(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            pjf.Z(byteArrayOutputStream2, vb9VarArr.length);
            int i5 = 2;
            int i6 = 2;
            for (vb9 vb9Var3 : vb9VarArr) {
                pjf.Y(byteArrayOutputStream2, vb9Var3.c, 4);
                pjf.Y(byteArrayOutputStream2, vb9Var3.d, 4);
                pjf.Y(byteArrayOutputStream2, vb9Var3.g, 4);
                String strA3 = A(bArr4, vb9Var3.a, vb9Var3.b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strA3.getBytes(charset3).length;
                pjf.Z(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(strA3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            xa30 xa30Var = new xa30(exc.DEX_FILES, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList.add(xa30Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            for (int i8 = 0; i8 < vb9VarArr.length; i8++) {
                try {
                    vb9 vb9Var4 = vb9VarArr[i8];
                    pjf.Z(byteArrayOutputStream3, i8);
                    pjf.Z(byteArrayOutputStream3, vb9Var4.e);
                    i7 = i7 + 4 + (vb9Var4.e * i5);
                    int[] iArr = vb9Var4.h;
                    int length3 = iArr.length;
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < length3) {
                        int i11 = iArr[i9];
                        pjf.Z(byteArrayOutputStream3, i11 - i10);
                        i9++;
                        i5 = i5;
                        i10 = i11;
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            xa30 xa30Var2 = new xa30(exc.CLASSES, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList.add(xa30Var2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i12 = 0;
            int i13 = 0;
            while (i12 < vb9VarArr.length) {
                try {
                    vb9 vb9Var5 = vb9VarArr[i12];
                    Iterator it3 = vb9Var5.i.entrySet().iterator();
                    int iIntValue = i2;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        Z(byteArrayOutputStream5, iIntValue, vb9Var5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            a0(byteArrayOutputStream6, vb9Var5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            pjf.Z(byteArrayOutputStream4, i12);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i13 + 6;
                            pjf.Y(byteArrayOutputStream4, length4, 4);
                            pjf.Z(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i13 = i14 + length4;
                            i12++;
                            i2 = 0;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            xa30 xa30Var3 = new xa30(exc.METHODS, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList.add(xa30Var3);
            long size2 = 12 + ((long) (arrayList.size() * 16));
            pjf.Y(byteArrayOutputStream, arrayList.size(), 4);
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                xa30 xa30Var4 = (xa30) arrayList.get(i15);
                exc excVar = xa30Var4.a;
                byte[] bArr7 = xa30Var4.b;
                pjf.Y(byteArrayOutputStream, excVar.getValue(), 4);
                pjf.Y(byteArrayOutputStream, size2, 4);
                if (xa30Var4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrW3 = pjf.w(bArr7);
                    arrayList2.add(bArrW3);
                    pjf.Y(byteArrayOutputStream, bArrW3.length, 4);
                    pjf.Y(byteArrayOutputStream, length5, 4);
                    length = bArrW3.length;
                } else {
                    arrayList2.add(bArr7);
                    pjf.Y(byteArrayOutputStream, bArr7.length, 4);
                    pjf.Y(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
            }
            for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i16));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static i2 V(i2 i2Var, ht5 ht5Var) {
        ht5 ht5VarL = i2Var.l();
        ecw ecwVar = i2Var.b;
        ht5 ht5Var2 = ht5.STRING;
        byte b2 = 3;
        if (ht5VarL == ht5Var2) {
            String str = (String) i2Var.d();
            int i2 = gs8.a[ht5Var.ordinal()];
            if (i2 == 1) {
                try {
                    try {
                        return new vr5(ecwVar, Long.parseLong(str), str);
                    } catch (NumberFormatException unused) {
                        return new yq5(ecwVar, Double.parseDouble(str), str);
                    }
                } catch (NumberFormatException unused2) {
                    return i2Var;
                }
            }
            if (i2 == 2) {
                return str.equals("null") ? new ks5(ecwVar) : i2Var;
            }
            if (i2 != 3) {
                return i2Var;
            }
            if (str.equals("true") || str.equals("yes") || str.equals("on")) {
                return new oq5(ecwVar, true);
            }
            return (str.equals("false") || str.equals("no") || str.equals("off")) ? new oq5(ecwVar, false) : i2Var;
        }
        if (ht5Var == ht5Var2) {
            int i3 = gs8.a[i2Var.l().ordinal()];
            return (i3 == 1 || i3 == 3) ? new bt5(ecwVar, i2Var.M()) : i2Var;
        }
        if (ht5Var != ht5.LIST || i2Var.l() != ht5.OBJECT) {
            return i2Var;
        }
        e2 e2Var = (e2) i2Var;
        HashMap map = new HashMap();
        for (String str2 : e2Var.keySet()) {
            try {
                int i4 = Integer.parseInt(str2, 10);
                if (i4 >= 0) {
                    map.put(Integer.valueOf(i4), e2Var.get(str2));
                }
            } catch (NumberFormatException unused3) {
            }
        }
        if (map.isEmpty()) {
            return i2Var;
        }
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, new ms7(b2));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Map.Entry) it.next()).getValue());
        }
        return new acw(ecwVar, arrayList2, s9t.b(arrayList2));
    }

    public static void W(Rect rect, float f2, float f3, float f4, float f5) {
        rect.set((int) (f2 - f4), (int) (f3 - f5), (int) (f2 + f4), (int) (f3 + f5));
    }

    public static void X(ByteArrayOutputStream byteArrayOutputStream, vb9 vb9Var) throws IOException {
        a0(byteArrayOutputStream, vb9Var);
        int i2 = vb9Var.g;
        int[] iArr = vb9Var.h;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            pjf.Z(byteArrayOutputStream, i5 - i4);
            i3++;
            i4 = i5;
        }
        byte[] bArr = new byte[(((i2 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : vb9Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i6 = iIntValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i7 = iIntValue + i2;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void Y(ByteArrayOutputStream byteArrayOutputStream, vb9 vb9Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        pjf.Z(byteArrayOutputStream, str.getBytes(charset).length);
        pjf.Z(byteArrayOutputStream, vb9Var.e);
        pjf.Y(byteArrayOutputStream, vb9Var.f, 4);
        pjf.Y(byteArrayOutputStream, vb9Var.c, 4);
        pjf.Y(byteArrayOutputStream, vb9Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void Z(ByteArrayOutputStream byteArrayOutputStream, int i2, vb9 vb9Var) throws IOException {
        int i3 = vb9Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i2 & (-2)) * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : vb9Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & iIntValue2) == i5) {
                        int i6 = (i4 * i3) + iIntValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final void a(uy1 uy1Var, o7l o7lVar, Function0 function0, Function1 function1, Function1 function2, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        Function1 function3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1918611736);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(uy1Var) : wceVar.j(uy1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function0) ? 256 : 128;
        }
        int i5 = i4 | 3072;
        if ((i2 & 24576) == 0) {
            i5 |= wceVar.j(function2) ? 16384 : 8192;
        }
        byte b2 = 0;
        if (wceVar.t0(i5 & 1, (i5 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new wd1((byte) 21);
                wceVar.R0(objO0);
            }
            Function1 function4 = (Function1) objO0;
            boolean z = (uy1Var == null || uy1Var.a.b.isEmpty()) ? false : true;
            o7lVar2 = l7l.b;
            r2j.h(uy1Var, null, o7lVar2, z, function0, null, szr.K(1533254580, wceVar, new vv1(function4, function2, b2)), wceVar, (i5 & 14) | 1572912 | ((i5 << 3) & 896) | ((i5 << 6) & 57344), 32);
            function3 = function4;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            function3 = function1;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(uy1Var, o7lVar2, function0, function3, function2, i2);
        }
    }

    public static void a0(ByteArrayOutputStream byteArrayOutputStream, vb9 vb9Var) throws IOException {
        int i2 = 0;
        for (Map.Entry entry : vb9Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                pjf.Z(byteArrayOutputStream, iIntValue - i2);
                pjf.Z(byteArrayOutputStream, 0);
                i2 = iIntValue;
            }
        }
    }

    public static final void b(qj7 qj7Var, Function0 function0, rk5 rk5Var, int i2) {
        boolean z;
        qj7Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(891037928);
        byte b2 = 4;
        int i3 = (wceVar.h(qj7Var) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (qj7Var instanceof kj7) {
                z = true;
            } else {
                z = qj7Var instanceof oj7 ? ((oj7) qj7Var).a.t : false;
            }
            o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar).e, wceVar).a();
            zfx.b.getClass();
            j740.g(z, ut3.J0(o7lVarA, 0.0f, 0.0f, 0.0f, fA + y29.G, 7), bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-1584088118, wceVar, new kn(function0, b2)), wceVar, 200064, 16);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(qj7Var, function0, i2, b3);
        }
    }

    public static final void c(boolean z, ekb ekbVar, tmw tmwVar, qjb qjbVar, z7b z7bVar, rk5 rk5Var, int i2) {
        r6p r6pVar;
        gdb gdbVar;
        pz1 pz1Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(230289932);
        int i3 = (wceVar.i(z) ? 4 : 2) | i2 | (wceVar.j(ekbVar) ? 32 : 16) | (wceVar.j(tmwVar) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? wceVar.h(qjbVar) : wceVar.j(qjbVar) ? 2048 : 1024;
        }
        int i4 = i3 | (wceVar.j(z7bVar) ? 16384 : 8192);
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            uhl uhlVarU = hvo.u(ekbVar.c.d, wceVar, 0);
            u1o u1oVar = (u1o) hvo.u(ekbVar.s, wceVar, 0).getValue();
            ikb ikbVar = (ikb) uhlVarU.getValue();
            gdb gdbVar2 = qjbVar.a;
            ahz ahzVar = qjbVar.b;
            r6p r6pVar2 = qjbVar.c;
            pz1 pz1Var2 = qjbVar.d;
            lse lseVar = qjbVar.e;
            acb acbVar = qjbVar.f;
            boolean z2 = (i4 & SyslogConstants.LOG_ALERT) == 32 || wceVar.j(ekbVar);
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                r6pVar = r6pVar2;
                gdbVar = gdbVar2;
                pz1Var = pz1Var2;
                adb adbVar = new adb(1, ekbVar, ekb.class, "onOfflineToastShown", "onOfflineToastShown(Z)V", 0, (byte) 9);
                wceVar.R0(adbVar);
                objO0 = adbVar;
            } else {
                gdbVar = gdbVar2;
                r6pVar = r6pVar2;
                pz1Var = pz1Var2;
            }
            bkb.b(z, u1oVar, ikbVar, ekbVar, gdbVar, tmwVar, ahzVar, r6pVar, pz1Var, lseVar, z7bVar, acbVar, (Function1) ((dfh) objO0), wceVar, (i4 & 14) | 4096 | ((i4 << 6) & 7168) | 262144 | ((i4 << 9) & 458752), (i4 >> 12) & 14);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mkb(z, ekbVar, tmwVar, qjbVar, z7bVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:127:0x030d  */
    /* JADX WARN: Code duplicated, block: B:128:0x030f  */
    /* JADX WARN: Code duplicated, block: B:134:0x031c  */
    public static final void d(r3c r3cVar, k7w k7wVar, boolean z, boolean z2, iap iapVar, q3c q3cVar, c cVar, vzf vzfVar, q5z q5zVar, ekb ekbVar, tmw tmwVar, m230 m230Var, qjb qjbVar, iz7 iz7Var, jkb jkbVar, rk5 rk5Var, int i2) {
        jkb jkbVar2;
        wce wceVar;
        m230 m230Var2;
        pk5 pk5Var;
        byte b2;
        acb acbVar;
        q3c q3cVar2;
        pk5 pk5Var2;
        byte b3;
        eab eabVar;
        pk5 pk5Var3;
        boolean z3;
        Object objO0;
        boolean z4;
        Object objO1;
        z7b z7bVar = jkbVar.c;
        z7b z7bVar2 = jkbVar.b;
        r3cVar.getClass();
        s0d s0dVar = r3cVar.h;
        msw mswVar = r3cVar.g;
        k7wVar.getClass();
        iapVar.getClass();
        q3cVar.getClass();
        znh znhVar = q3cVar.i;
        cVar.getClass();
        vzfVar.getClass();
        ekbVar.getClass();
        m230Var.getClass();
        iz7Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1933149277);
        int i3 = i2 | (wceVar2.j(r3cVar) ? 32 : 16) | (wceVar2.h(k7wVar) ? 256 : 128) | (wceVar2.i(z) ? 2048 : 1024) | (wceVar2.i(z2) ? 16384 : 8192);
        boolean zF = wceVar2.f(300);
        int i4 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        int i5 = (zF ? 131072 : 65536) | i3 | (wceVar2.h(iapVar) ? 1048576 : 524288) | (wceVar2.h(q3cVar) ? 8388608 : 4194304) | (wceVar2.j(cVar) ? 67108864 : 33554432) | (wceVar2.j(vzfVar) ? 536870912 : 268435456);
        int i6 = 4680 | (wceVar2.j(q5zVar) ? 4 : 2) | (wceVar2.j(ekbVar) ? 32 : 16) | (wceVar2.j(tmwVar) ? 256 : 128) | (wceVar2.j(m230Var) ? 2048 : 1024) | (wceVar2.h(qjbVar) ? 16384 : 8192);
        if (wceVar2.h(iz7Var)) {
            i4 = 131072;
        }
        int i7 = i6 | i4 | (wceVar2.h(jkbVar) ? 1048576 : 524288);
        if (wceVar2.t0(i5 & 1, ((i5 & 306783377) == 306783376 && (i7 & 599187) == 599186) ? false : true)) {
            z7b z7bVar3 = jkbVar.a;
            acb acbVar2 = jkbVar.d;
            vi7 vi7Var = jkbVar.e;
            int i8 = i5 >> 21;
            int i9 = ((i5 >> 6) & 14) | 64 | (i8 & SyslogConstants.LOG_ALERT) | 512 | (i8 & 896) | ((i5 >> 12) & 7168);
            int i10 = q5z.q;
            khg.g(k7wVar, cVar, vzfVar, q3cVar, q5zVar, z7bVar3, z7bVar2, z7bVar, acbVar2, vi7Var, wceVar2, i9 | 32768 | ((i7 << 12) & 57344));
            boolean z5 = (i5 & 234881024) == 67108864 || wceVar2.j(cVar);
            Object objO2 = wceVar2.o0();
            pk5 pk5Var4 = qk5.a;
            if (z5 || objO2 == pk5Var4) {
                pk5Var = pk5Var4;
                adb adbVar = new adb(1, cVar, c.class, "setForceHideFloatingMapButton", "setForceHideFloatingMapButton(Z)V", 0, (byte) 10);
                wceVar2.R0(adbVar);
                objO2 = adbVar;
            } else {
                pk5Var = pk5Var4;
            }
            wq60.h(z, z2, (Function1) ((dfh) objO2), wceVar2, (i5 >> 9) & 1022);
            int i11 = i5 >> 18;
            int i12 = i11 & SyslogConstants.LOG_ALERT;
            u84.p(iapVar, q3cVar, wceVar2, i11 & 126);
            acb acbVar3 = jkbVar.f;
            int i13 = i5 & 29360128;
            boolean z6 = i13 == 8388608;
            Object objO3 = wceVar2.o0();
            if (z6 || objO3 == pk5Var) {
                b2 = 1;
                objO3 = new kkb(q3cVar, b2);
                wceVar2.R0(objO3);
            } else {
                b2 = 1;
            }
            Function2 function2 = (Function2) objO3;
            byte b4 = i13 == 8388608 ? b2 : (byte) 0;
            Object objO4 = wceVar2.o0();
            if (b4 != 0 || objO4 == pk5Var) {
                acbVar = acbVar3;
                ijb ijbVar = new ijb(0, q3cVar, q3c.class, "onCloseDownloadAreaEditModeClick", "onCloseDownloadAreaEditModeClick()V", 0, (byte) 6);
                wceVar2.R0(ijbVar);
                objO4 = ijbVar;
            } else {
                acbVar = acbVar3;
            }
            pk5 pk5Var5 = pk5Var;
            e250.k(r3cVar, acbVar, function2, (Function0) ((dfh) objO4), wceVar2, 8 | ((i5 >> 3) & 14));
            m230Var2 = m230Var;
            jkbVar2 = jkbVar;
            c(r3cVar.p, ekbVar, tmwVar, qjbVar, z7bVar2, wceVar2, (i7 & SyslogConstants.LOG_ALERT) | 576 | (i7 & 896) | ((i7 >> 3) & 7168));
            if (((Boolean) hvo.u(q3cVar.U1, wceVar2, 0).getValue()).booleanValue()) {
                wceVar2.F0(-763480621);
                elv elvVar = elv.v;
                boolean z7 = i13 == 8388608;
                Object objO5 = wceVar2.o0();
                if (z7) {
                    pk5Var3 = pk5Var5;
                } else {
                    pk5Var3 = pk5Var5;
                    if (objO5 != pk5Var3) {
                        wceVar = wceVar2;
                        pk5Var2 = pk5Var3;
                    }
                    Function0 function0 = (Function0) ((dfh) objO5);
                    if (i13 == 8388608) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO0 = wceVar.o0();
                    if (z3 || objO0 == pk5Var2) {
                        ijb ijbVar2 = new ijb(0, q3cVar, q3c.class, "onDismissDeleteWaypointDialog", "onDismissDeleteWaypointDialog()V", 0, (byte) 8);
                        wceVar.R0(ijbVar2);
                        objO0 = ijbVar2;
                    }
                    Function0 function1 = (Function0) ((dfh) objO0);
                    if (i13 == 8388608) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO1 = wceVar.o0();
                    if (!z4 || objO1 == pk5Var2) {
                        q3cVar2 = q3cVar;
                        ijb ijbVar3 = new ijb(0, q3cVar2, q3c.class, "onDismissDeleteWaypointDialog", "onDismissDeleteWaypointDialog()V", 0, (byte) 9);
                        wceVar.R0(ijbVar3);
                        objO1 = ijbVar3;
                    } else {
                        q3cVar2 = q3cVar;
                    }
                    elvVar.y(function0, function1, (Function0) ((dfh) objO1), wceVar, 3072);
                    wceVar.w(false);
                }
                wceVar = wceVar2;
                pk5Var2 = pk5Var3;
                ijb ijbVar4 = new ijb(0, q3cVar, q3c.class, "onConfirmDeleteWaypointClick", "onConfirmDeleteWaypointClick()V", 0, (byte) 7);
                wceVar.R0(ijbVar4);
                objO5 = ijbVar4;
                Function0 function3 = (Function0) ((dfh) objO5);
                if (i13 == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO0 = wceVar.o0();
                if (z3) {
                    ijb ijbVar5 = new ijb(0, q3cVar, q3c.class, "onDismissDeleteWaypointDialog", "onDismissDeleteWaypointDialog()V", 0, (byte) 8);
                    wceVar.R0(ijbVar5);
                    objO0 = ijbVar5;
                } else {
                    ijb ijbVar6 = new ijb(0, q3cVar, q3c.class, "onDismissDeleteWaypointDialog", "onDismissDeleteWaypointDialog()V", 0, (byte) 8);
                    wceVar.R0(ijbVar6);
                    objO0 = ijbVar6;
                }
                Function0 function4 = (Function0) ((dfh) objO0);
                if (i13 == 8388608) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO1 = wceVar.o0();
                if (z4) {
                    q3cVar2 = q3cVar;
                    ijb ijbVar7 = new ijb(0, q3cVar2, q3c.class, "onDismissDeleteWaypointDialog", "onDismissDeleteWaypointDialog()V", 0, (byte) 9);
                    wceVar.R0(ijbVar7);
                    objO1 = ijbVar7;
                } else {
                    q3cVar2 = q3cVar;
                    ijb ijbVar8 = new ijb(0, q3cVar2, q3c.class, "onDismissDeleteWaypointDialog", "onDismissDeleteWaypointDialog()V", 0, (byte) 9);
                    wceVar.R0(ijbVar8);
                    objO1 = ijbVar8;
                }
                elvVar.y(function3, function4, (Function0) ((dfh) objO1), wceVar, 3072);
                wceVar.w(false);
            } else {
                q3cVar2 = q3cVar;
                wceVar = wceVar2;
                pk5Var2 = pk5Var5;
                wceVar.F0(-763186555);
                wceVar.w(false);
            }
            if (mswVar.a) {
                wceVar.F0(-763125113);
                tfg tfgVar = qvb.a;
                kvb kvbVarC = vzd.C(mswVar.b);
                vi7 vi7Var2 = jkbVar2.g;
                boolean z8 = i13 == 8388608;
                Object objO6 = wceVar.o0();
                if (z8 || objO6 == pk5Var2) {
                    objO6 = new hhb(q3cVar2, (byte) 2);
                    wceVar.R0(objO6);
                }
                doj.g(tfgVar, kvbVarC, vi7Var2, (Function0) objO6, jkbVar2.h, null, wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-762758011);
                wceVar.w(false);
            }
            if (r3cVar.u) {
                wceVar.F0(-762691206);
                Object objO7 = wceVar.o0();
                if (objO7 == pk5Var2) {
                    objO7 = new g4b((byte) 21);
                    wceVar.R0(objO7);
                }
                b3 = 0;
                waj.x((Function0) objO7, new vd9(39, b3), false, szr.K(-1356947433, wceVar, new kkb(q3cVar2, b3)), wceVar, 3126, 4);
                wceVar.w(false);
            } else {
                b3 = 0;
                wceVar.F0(-762250107);
                wceVar.w(false);
            }
            poh pohVar = ((ioh) hvo.u(znhVar.e, wceVar, b3).getValue()).d;
            boolean z9 = i13 == 8388608;
            Object objO8 = wceVar.o0();
            if (z9 || objO8 == pk5Var2) {
                ijb ijbVar9 = new ijb(0, q3cVar2, q3c.class, "onDismissLandManagerSelection", "onDismissLandManagerSelection()V", 0, (byte) 3);
                wceVar.R0(ijbVar9);
                objO8 = ijbVar9;
            }
            wv7.r(pohVar, q3cVar2, (Function0) ((dfh) objO8), wceVar, i12);
            eoh eohVar = (eoh) hvo.u(znhVar.g, wceVar, 0).getValue();
            boolean z10 = i13 == 8388608;
            Object objO9 = wceVar.o0();
            if (z10 || objO9 == pk5Var2) {
                ijb ijbVar10 = new ijb(0, q3cVar2, q3c.class, "hideLandBoundariesDetailSheet", "hideLandBoundariesDetailSheet()V", 0, (byte) 4);
                wceVar.R0(ijbVar10);
                objO9 = ijbVar10;
            }
            wv7.q(eohVar, (Function0) ((dfh) objO9), wceVar, 0);
            if (Intrinsics.f(r3cVar.v, g230.a)) {
                wceVar.F0(-761571920);
                boolean z11 = i13 == 8388608;
                Object objO10 = wceVar.o0();
                if (z11 || objO10 == pk5Var2) {
                    ijb ijbVar11 = new ijb(0, q3cVar, q3c.class, "setWelcomeParkSheetClose", "setWelcomeParkSheetClose()V", 0, (byte) 5);
                    wceVar.R0(ijbVar11);
                    objO10 = ijbVar11;
                }
                j(m230Var2, (Function0) ((dfh) objO10), wceVar, 8 | ((i7 >> 9) & 14));
                wceVar.w(false);
            } else {
                wceVar.F0(-761397979);
                wceVar.w(false);
            }
            if (s0dVar.a) {
                wceVar.F0(-761326121);
                g1d g1dVar = s0dVar.b;
                int i14 = okb.a[((es0) z7bVar.invoke()).ordinal()];
                if (i14 != 1) {
                    eabVar = i14 != 2 ? eab.Unknown : eab.ExploreMapView;
                } else {
                    eabVar = eab.ExploreListView;
                }
                eab eabVar2 = eabVar;
                ybb ybbVar = jkbVar2.i;
                boolean z12 = i13 == 8388608;
                Object objO11 = wceVar.o0();
                if (z12 || objO11 == pk5Var2) {
                    ux4 ux4Var = new ux4(1, q3cVar, q3c.class, "setFilterSheetOpen", "setFilterSheetOpen(ZLcom/qazaqtour/shared/explore/filters/FilterType;)V", 0, (byte) 5);
                    wceVar.R0(ux4Var);
                    objO11 = ux4Var;
                }
                cm60.m(g1dVar, eabVar2, iz7Var, ybbVar, (Function1) objO11, jkbVar2.j, wceVar, (i7 >> 9) & 896);
                wceVar.w(false);
            } else {
                wceVar.F0(-760851387);
                wceVar.w(false);
            }
        } else {
            jkbVar2 = jkbVar;
            wceVar = wceVar2;
            m230Var2 = m230Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lkb(r3cVar, k7wVar, z, z2, iapVar, q3cVar, cVar, vzfVar, q5zVar, ekbVar, tmwVar, m230Var2, qjbVar, iz7Var, jkbVar2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    public static final void e(final gh5 gh5Var, final gh5 gh5Var2, final gh5 gh5Var3, final o7l o7lVar, final ja3 ja3Var, float f2, boolean z, rk5 rk5Var, final int i2, final int i3) {
        float f3;
        int i4;
        final boolean z2;
        boolean z3;
        final float f4;
        f6s f6sVarE;
        float f5;
        boolean z4;
        int iO;
        boolean zF;
        Object objO0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(925949089);
        int i5 = i2 | (wceVar.h(o7lVar) ? 2048 : 1024);
        int i6 = i3 & 32;
        if (i6 != 0) {
            i4 = i5 | 196608;
            f3 = f2;
        } else {
            f3 = f2;
            i4 = i5 | (wceVar.e(f3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        }
        int i7 = i3 & 64;
        if (i7 == 0) {
            if ((i2 & 1572864) == 0) {
                z2 = z;
                i4 |= wceVar.i(z2) ? 1048576 : 524288;
            }
            if ((599187 & i4) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i6 != 0) {
                    f5 = 0.0f;
                } else {
                    f5 = f3;
                }
                if (i7 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                iO = u84.O(f5, wceVar);
                zF = wceVar.f(iO) | ((3670016 & i4) == 1048576);
                objO0 = wceVar.o0();
                if (zF || objO0 == qk5.a) {
                    ac5 ac5Var = new ac5(iO, z4, (b4e) gh5Var, (Object) gh5Var3, (b4e) gh5Var2, (Object) ja3Var, (byte) 5);
                    wceVar.R0(ac5Var);
                    objO0 = ac5Var;
                }
                jq6.k(o7lVar, (Function2) objO0, wceVar, (i4 >> 9) & 14, 0);
                f4 = f5;
                z2 = z4;
            } else {
                wceVar.w0();
                f4 = f3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: w2i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        zi3.e(gh5Var, gh5Var2, gh5Var3, o7lVar, ja3Var, f4, z2, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 1572864;
        z2 = z;
        if ((599187 & i4) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            if (i6 != 0) {
                f5 = 0.0f;
            } else {
                f5 = f3;
            }
            if (i7 != 0) {
                z4 = false;
            } else {
                z4 = z2;
            }
            iO = u84.O(f5, wceVar);
            zF = wceVar.f(iO) | ((3670016 & i4) == 1048576);
            objO0 = wceVar.o0();
            if (zF) {
                ac5 ac5Var2 = new ac5(iO, z4, (b4e) gh5Var, (Object) gh5Var3, (b4e) gh5Var2, (Object) ja3Var, (byte) 5);
                wceVar.R0(ac5Var2);
                objO0 = ac5Var2;
            } else {
                ac5 ac5Var3 = new ac5(iO, z4, (b4e) gh5Var, (Object) gh5Var3, (b4e) gh5Var2, (Object) ja3Var, (byte) 5);
                wceVar.R0(ac5Var3);
                objO0 = ac5Var3;
            }
            jq6.k(o7lVar, (Function2) objO0, wceVar, (i4 >> 9) & 14, 0);
            f4 = f5;
            z2 = z4;
        } else {
            wceVar.w0();
            f4 = f3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: w2i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    zi3.e(gh5Var, gh5Var2, gh5Var3, o7lVar, ja3Var, f4, z2, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(h0p h0pVar, uy1 uy1Var, Function1 function1, Function1 function2, rk5 rk5Var, int i2) {
        h0p h0pVar2;
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1561329069);
        if ((i2 & 6) == 0) {
            h0pVar2 = h0pVar;
            i3 = (wceVar2.h(h0pVar2) ? 4 : 2) | i2;
        } else {
            h0pVar2 = h0pVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(uy1Var) : wceVar2.j(uy1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        byte b2 = 1;
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            float f2 = y29.G;
            wceVar = wceVar2;
            ln1.c(h0pVar2, null, ut3.N(f2, 0.0f, f2, f2, 2), null, 0, y29.D, null, null, false, null, null, null, null, szr.K(955112084, wceVar2, new nb((Object) uy1Var, function2, (Object) function1, b2)), wceVar, i3 & 14, 24576, 16346);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) h0pVar, (Object) uy1Var, (Object) function1, (Object) function2, i2, (byte) 3);
        }
    }

    public static final void g(h0p h0pVar, int i2, rk5 rk5Var, int i3) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1904267417);
        int i4 = (wceVar.h(h0pVar) ? 4 : 2) | i3;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            if (i2 > 1) {
                wceVar.F0(2102698870);
                mx8 mx8Var = zfx.a;
                o7l o7lVarN = yg8.n(l7lVar, w19.d.d(wceVar), pwt.a(50));
                mok mokVarC = rj3.c(jy9.g, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarN);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                vlf.u.J(dpy.e(R.string.poi_nearby_position, dpy.f(String.valueOf(h0pVar.d.c() + 1)), dpy.f(String.valueOf(i2))), ut3.G0(l7lVar, y29.E, y29.A), null, f29.d, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 996);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar.F0(2103493772);
                jwo.t(l7lVar, y29.G, wceVar, false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(h0pVar, i2, i3, (byte) 2);
        }
    }

    public static final void h(k4l k4lVar, o7l o7lVar, Function0 function0, rk5 rk5Var, int i2) {
        k4l k4lVar2 = k4lVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(761466595);
        int i3 = i2 | (wceVar.h(k4lVar2) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarF0 = ut3.F0(phw.e(o7lVar, 1.0f), y29.E);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.J(k4lVar2.b, null, null, null, viy.Size200, 2, 1, null, null, null, wceVar, 1794048, 910);
            wceVar = wceVar;
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 4.0f, 0.0f, 0.0f, 13);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            k4lVar2 = k4lVar;
            cpy cpyVar = k4lVar2.c;
            if (cpyVar == null) {
                wceVar.F0(1160286740);
                wceVar.w(false);
            } else {
                wceVar.F0(1160286741);
                mx8 mx8Var = zfx.a;
                vlfVar.C(cpyVar, tiy.Size100, null, null, null, o29.d, 2, 1, null, wceVar, 14155824, 0, 796);
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            cpy cpyVar2 = k4lVar2.d;
            if (cpyVar2 == null) {
                wceVar.F0(1160670334);
                wceVar.w(false);
            } else {
                bpy bpyVarH = yjx.h(1160670335, R.string.text_separator, wceVar);
                mx8 mx8Var2 = zfx.a;
                o29 o29Var = o29.d;
                vlfVar.C(bpyVarH, tiy.Size100, null, null, null, o29Var, 2, 1, null, wceVar, 14155824, 0, 796);
                egc.p.k(cpyVar2, siy.Size100, l7lVar, null, o29Var, null, null, null, false, function0, 1, 2, wceVar, ((i3 << 21) & 1879048192) | 100663728, 54, 232);
                wceVar = wceVar;
                Unit unit2 = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
            o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            uoy uoyVar = k4lVar2.e;
            mx8 mx8Var3 = zfx.a;
            vlfVar.C(uoyVar, tiy.Size100, o7lVarJ1, null, null, o29.d, 2, 1, null, wceVar, 14156208, 0, 792);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((byte) 12, i2, o7lVar, (Object) k4lVar2, (Object) function0);
        }
    }

    public static final void i(x8g x8gVar, rk5 rk5Var, int i2) {
        x8g x8gVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1430593773);
        int i3 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarC = phw.c(l7l.b, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarR = phw.r(yg8.n(o7lVarC, ey8.d.d(wceVar), bb20.k), 80.0f);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarR);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            x8gVar2 = x8gVar;
            ofj.p.o(x8gVar2, null, null, m8g.Large, null, wceVar, (i3 & 14) | 3120, 20);
            wceVar.w(true);
        } else {
            x8gVar2 = x8gVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uv1(x8gVar2, i2, b2);
        }
    }

    public static final void j(m230 m230Var, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(912281135);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(m230Var) : wceVar.j(m230Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        int i4 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new g4b((byte) 20);
                wceVar.R0(objO0);
            }
            waj.x((Function0) objO0, new vd9(36, i4), false, szr.K(419045020, wceVar, new lk7(m230Var, function0, (byte) 25)), wceVar, 3126, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(m230Var, function0, i2, (byte) 24);
        }
    }

    public static boolean k(Collection collection, Iterator it) {
        collection.getClass();
        it.getClass();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static void l(mz2 mz2Var, View view) {
        R(mz2Var, view);
        WeakReference weakReference = mz2Var.n;
        if ((weakReference != null ? (FrameLayout) weakReference.get() : null) == null) {
            view.getOverlay().add(mz2Var);
        } else {
            WeakReference weakReference2 = mz2Var.n;
            (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(mz2Var);
        }
    }

    public static Object n(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(zi3.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static final String o(String str) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            if (str != null && !StringsKt.T(str)) {
                fctVar = CollectionsKt.b0(StringsKt__StringsKt.split$default(str, new String[]{"-"}, false, 0, 6, null), "", null, null, new z9((byte) 8), 30);
                return (String) (fctVar instanceof fct ? "Unknown" : fctVar);
            }
            return "Unknown";
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
    }

    public static SparseArray p(Context context, ParcelableSparseArray parcelableSparseArray) {
        SparseArray sparseArray = new SparseArray(parcelableSparseArray.size());
        for (int i2 = 0; i2 < parcelableSparseArray.size(); i2++) {
            int iKeyAt = parcelableSparseArray.keyAt(i2);
            BadgeState$State badgeState$State = (BadgeState$State) parcelableSparseArray.valueAt(i2);
            if (badgeState$State == null) {
                k530.l("BadgeDrawable's savedState cannot be null");
                return null;
            }
            sparseArray.put(iKeyAt, new mz2(context, badgeState$State));
        }
        return sparseArray;
    }

    public static byte[] q(vb9[] vb9VarArr, byte[] bArr) throws IOException {
        int i2 = 0;
        int length = 0;
        for (vb9 vb9Var : vb9VarArr) {
            length += ((((vb9Var.g * 2) + 7) & (-8)) / 8) + (vb9Var.e * 2) + A(bArr, vb9Var.a, vb9Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + vb9Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, u84.l)) {
            int length2 = vb9VarArr.length;
            while (i2 < length2) {
                vb9 vb9Var2 = vb9VarArr[i2];
                Y(byteArrayOutputStream, vb9Var2, A(bArr, vb9Var2.a, vb9Var2.b));
                X(byteArrayOutputStream, vb9Var2);
                i2++;
            }
        } else {
            for (vb9 vb9Var3 : vb9VarArr) {
                Y(byteArrayOutputStream, vb9Var3, A(bArr, vb9Var3.a, vb9Var3.b));
            }
            int length3 = vb9VarArr.length;
            while (i2 < length3) {
                X(byteArrayOutputStream, vb9VarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        ziq.e(byteArrayOutputStream.size(), length, " expected=", "The bytes saved do not match expectation. actual=");
        return null;
    }

    public static final pz0 r() {
        return new pz0("", -1L, -1L, -1L, false, of0.Unknown, -1L, qf0.Unknown, (ol0) null, af0.Unknown, -1L, (Long) null, (Integer) null, 6400);
    }

    public static ParcelableSparseArray s(SparseArray sparseArray) {
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            int iKeyAt = sparseArray.keyAt(i2);
            mz2 mz2Var = (mz2) sparseArray.valueAt(i2);
            if (mz2Var == null) {
                k530.l("badgeDrawable cannot be null");
                return null;
            }
            parcelableSparseArray.put(iKeyAt, (BadgeState$State) mz2Var.f.d);
        }
        return parcelableSparseArray;
    }

    public static final String u(bs3 bs3Var, Charset charset) {
        charset.getClass();
        return new String(bs3Var.b, charset);
    }

    public static void v(mz2 mz2Var, View view) {
        if (mz2Var == null) {
            return;
        }
        WeakReference weakReference = mz2Var.n;
        if ((weakReference != null ? (FrameLayout) weakReference.get() : null) == null) {
            view.getOverlay().remove(mz2Var);
        } else {
            WeakReference weakReference2 = mz2Var.n;
            (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
        }
    }

    public static final ArrayList w(double d2, List list) {
        list.getClass();
        if (list.size() <= 3) {
            return new ArrayList(list);
        }
        double[] dArr = (double[]) CollectionsKt.U(list);
        double[] dArr2 = (double[]) CollectionsKt.d0(list);
        int size = list.size() - 1;
        int i2 = -1;
        double d3 = 0.0d;
        for (int i3 = 1; i3 < size; i3++) {
            double[] dArr3 = (double[]) list.get(i3);
            dArr3.getClass();
            dArr.getClass();
            dArr2.getClass();
            double d4 = dArr2[0];
            double d5 = dArr[0];
            double d6 = d4 - d5;
            double d7 = dArr2[1];
            double d8 = dArr[1];
            double d9 = d7 - d8;
            double dAbs = Math.abs(((d4 * d8) + ((dArr3[0] * d9) - (dArr3[1] * d6))) - (d7 * d5));
            double dSqrt = Math.sqrt((d9 * d9) + (d6 * d6));
            double d10 = dSqrt == 0.0d ? 0.0d : dAbs / dSqrt;
            if (d10 > d3) {
                i2 = i3;
                d3 = d10;
            }
        }
        if (i2 == -1 || d3 <= d2) {
            return iz4.l(dArr, dArr2);
        }
        return new ArrayList(CollectionsKt.s0(CollectionsKt.R(1, w(d2, list.subList(0, i2 + 1))), w(d2, list.subList(i2, list.size()))));
    }

    public static boolean x(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !z7j.C(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static final boolean y(int i2) {
        return i2 == 0;
    }

    public static l1e z(x20 x20Var) {
        return new l1e(new xoy(R.string.mod_upsell_timeline_start_trial), new xoy(R.string.mod_upsell_timeline_day5), new voy(R.string.mod_upsell_timeline_day7, (cpy[]) Arrays.copyOf(new cpy[]{new apy(x20Var.b.b.c)}, 1)));
    }

    public int F(ofu ofuVar, Object obj) {
        ofuVar.getClass();
        if (obj == null) {
            return 0;
        }
        ufu ufuVarI1 = ofuVar.i1(t());
        try {
            m(ufuVarI1, obj);
            ufuVarI1.g1();
            sm30.p(ufuVarI1, null);
            return swi.z(ofuVar);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public int G(ofu ofuVar, Iterable iterable) {
        ofuVar.getClass();
        int iZ = 0;
        if (iterable == null) {
            return 0;
        }
        ufu ufuVarI1 = ofuVar.i1(t());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    m(ufuVarI1, obj);
                    ufuVarI1.g1();
                    ufuVarI1.reset();
                    iZ += swi.z(ofuVar);
                }
            }
            Unit unit = Unit.a;
            sm30.p(ufuVarI1, null);
            return iZ;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public void m(ufu ufuVar, Object obj) {
        r020 r020Var = (r020) obj;
        ufuVar.getClass();
        r020Var.getClass();
        ufuVar.p(1, r020Var.getId());
        Long remoteId = r020Var.getRemoteId();
        if (remoteId == null) {
            ufuVar.t(2);
        } else {
            ufuVar.p(2, remoteId.longValue());
        }
        ufuVar.p(3, r020Var.getListLocalId());
        c120.a aVar = c120.Companion;
        ufuVar.I(4, aVar.fromListItemType(r020Var.getType()));
        Long itemRemoteId = r020Var.getItemRemoteId();
        if (itemRemoteId == null) {
            ufuVar.t(5);
        } else {
            ufuVar.p(5, itemRemoteId.longValue());
        }
        Long itemLocalId = r020Var.getItemLocalId();
        if (itemLocalId == null) {
            ufuVar.t(6);
        } else {
            ufuVar.p(6, itemLocalId.longValue());
        }
        ufuVar.p(7, r020Var.getSortOrder());
        ufuVar.p(8, r020Var.getMarkedForSync() ? 1L : 0L);
        ufuVar.p(9, r020Var.getMarkedForDeletion() ? 1L : 0L);
        String strInstantToIsoDateTimeString = aVar.instantToIsoDateTimeString(r020Var.getCreatedAt());
        if (strInstantToIsoDateTimeString == null) {
            ufuVar.t(10);
        } else {
            ufuVar.I(10, strInstantToIsoDateTimeString);
        }
        String strInstantToIsoDateTimeString2 = aVar.instantToIsoDateTimeString(r020Var.getUpdatedAt());
        if (strInstantToIsoDateTimeString2 == null) {
            ufuVar.t(11);
        } else {
            ufuVar.I(11, strInstantToIsoDateTimeString2);
        }
        ufuVar.p(12, r020Var.getId());
    }

    public String t() {
        return "UPDATE OR ABORT `UserListItem2` SET `id` = ?,`remoteId` = ?,`listLocalId` = ?,`type` = ?,`itemRemoteId` = ?,`itemLocalId` = ?,`sortOrder` = ?,`markedForSync` = ?,`markedForDeletion` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
    }
}
