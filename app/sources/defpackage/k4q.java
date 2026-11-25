package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.facebook.FacebookException;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k4q {
    public static final gh5 a = new gh5(false, 1731569019, new xx4((byte) 22));
    public static final gh5 b = new gh5(false, -881195687, new qh5(23));
    public static final gh5 c = new gh5(false, -1444157525, new qh5(24));
    public static final gh5 d = new gh5(false, 183596454, new gi5(7));
    public static final gh5 e = new gh5(false, -1426307282, new li5(19));
    public static final i650 f = new i650(11);
    public static final /* synthetic */ int g = 0;

    public static boolean A(Canvas canvas, Rect rect) {
        return canvas.clipOutRect(rect);
    }

    public static boolean B(Canvas canvas, RectF rectF) {
        return canvas.clipOutRect(rectF);
    }

    public static void C(d98 d98Var) {
        if (d98Var != null) {
            try {
                d98Var.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final Object D(t9h t9hVar, egh eghVar, InputStream inputStream) {
        t9hVar.getClass();
        eghVar.getClass();
        gfz gfzVar = new gfz(inputStream);
        yi4 yi4Var = (yi4) gfzVar.c;
        try {
            vm3 vm3Var = new vm3(gfzVar, u9h.e.H(16384), t9hVar.a);
            try {
                Object objF = new ocx(t9hVar, e7i.OBJ, vm3Var, eghVar.getDescriptor(), null).f(eghVar);
                vm3Var.o();
                vm3Var.E();
                xq3 xq3Var = xq3.c;
                byte[] bArrArray = yi4Var.c.array();
                bArrArray.getClass();
                xq3Var.getClass();
                xq3Var.a(bArrArray);
                return objF;
            } catch (Throwable th) {
                vm3Var.E();
                throw th;
            }
        } catch (Throwable th2) {
            xq3 xq3Var2 = xq3.c;
            byte[] bArrArray2 = yi4Var.c.array();
            bArrArray2.getClass();
            xq3Var2.getClass();
            xq3Var2.a(bArrArray2);
            throw th2;
        }
    }

    public static final double E(imk imkVar) {
        double d2;
        double d3;
        imk imkVar2;
        imk imkVar3 = imkVar;
        int i = imkVar3.a;
        int i2 = imkVar3.b;
        double d4 = 0.0d;
        if (i != i2) {
            k530.l("Matrix.determinant: Only available for square matrices");
            return 0.0d;
        }
        int i3 = 0;
        if (i == 1) {
            return imkVar3.b(0, 0);
        }
        if (i == 2) {
            return (imkVar3.b(1, 1) * imkVar3.b(0, 0)) - (imkVar3.b(1, 0) * imkVar3.b(0, 1));
        }
        double[] dArr = new double[i];
        for (int i4 = 0; i4 < i; i4++) {
            dArr[i4] = imkVar3.b(i4, 0);
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 >= i) {
                d2 = 0.0d;
                break;
            }
            d2 = dArr[i5];
            if (d2 != 0.0d) {
                break;
            }
            i6++;
            i5++;
        }
        if (d2 == 0.0d) {
            return 0.0d;
        }
        int i7 = i6 != 0 ? -1 : 1;
        if (i6 < 0 || i <= 0 || i6 >= i) {
            k530.l("Matrix.switchRow: Index out of bounds");
            return 0.0d;
        }
        if (i6 != 0) {
            int i8 = i * i2;
            double[] dArr2 = new double[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                int i10 = i9 / i2;
                int i11 = i9 % i2;
                dArr2[i9] = i10 == 0 ? imkVar3.b(i6, i11) : i10 == i6 ? imkVar3.b(0, i11) : imkVar3.b(i10, i11);
            }
            imkVar3 = new imk(i, i2, dArr2);
        }
        imk imkVarC = imkVar3.c(1, i, 0, 1);
        imk imkVarC2 = imkVar3.c(0, 1, 1, i2);
        double d5 = 1.0d / d2;
        imk imkVarC3 = imkVar3.c(1, i, 1, i2);
        double d6 = ((double) i7) * d2;
        int i12 = imkVarC.a;
        imkVarC2.getClass();
        int i13 = imkVarC.b;
        int i14 = imkVarC2.a;
        int i15 = imkVarC2.b;
        if (i13 == i14) {
            int i16 = i12 * i15;
            double[] dArr3 = new double[i16];
            int i17 = 0;
            while (i17 < i16) {
                double d7 = d4;
                int i18 = i17 / i15;
                int i19 = i17 % i15;
                double dB = d7;
                while (i3 < i13) {
                    dB = (imkVarC2.b(i3, i19) * imkVarC.b(i18, i3)) + dB;
                    i3++;
                }
                dArr3[i17] = dB;
                i17++;
                d4 = d7;
                i3 = 0;
            }
            d3 = d4;
            imkVar2 = new imk(i12, i15, dArr3);
        } else {
            d3 = 0.0d;
            k530.l("Matrix.times: Illegal Matrix multiplication.");
            imkVar2 = null;
        }
        imk imkVarG = imkVar2.r(Double.valueOf(d5));
        int i20 = imkVarC3.b;
        imkVarG.getClass();
        int i21 = imkVarC3.a;
        if (i21 != imkVarG.a || i20 != imkVarG.b) {
            k530.l("Matrix.minus: Two matrices should have the same shape.");
            return d3;
        }
        int i22 = i21 * i20;
        double[] dArr4 = new double[i22];
        for (int i23 = 0; i23 < i22; i23++) {
            dArr4[i23] = imkVarC3.c[i23] - imkVarG.c[i23];
        }
        return E(new imk(i21, i20, dArr4)) * d6;
    }

    public static final void F(yr9 yr9Var, long j, long j2, long j3) {
        List listJ = iz4.j(new vz4(vz4.c(j, 0.5f)), new vz4(vz4.c(j, 0.4f)), new vz4(vz4.c(j, 0.3f)), new vz4(vz4.c(j, 0.2f)), new vz4(vz4.i));
        int i = (int) (j3 >> 32);
        int i2 = (int) (j3 & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i) / Float.intBitsToFloat(i2);
        nwr nwrVar = new nwr(listJ, null, j2, Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f);
        float fMax = Math.max(fIntBitsToFloat * 2.0f, 2.0f);
        float fMax2 = Math.max((1.0f / fIntBitsToFloat) * 2.0f, 2.0f);
        rt60 rt60VarB0 = yr9Var.B0();
        long jO = rt60VarB0.o();
        rt60VarB0.k().q();
        try {
            ((s0f) rt60VarB0.b).A(fMax, fMax2, j2);
            yr9Var.z0(nwrVar, Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f, j2);
        } finally {
            u.D(rt60VarB0, jO);
        }
    }

    public static final void G(yr9 yr9Var, long j, long j2, float f2, float f3) {
        float f4 = f2 * 3.0f;
        yr9Var.z0(new nwr(iz4.j(new vz4(vz4.c(j, 0.5f * f3)), new vz4(vz4.c(j, 0.4f * f3)), new vz4(vz4.c(j, 0.3f * f3)), new vz4(vz4.c(j, f3 * 0.2f)), new vz4(vz4.i)), null, j2, f4), f4, j2);
    }

    public static final void H(t9h t9hVar, egh eghVar, Object obj, OutputStream outputStream) {
        t9hVar.getClass();
        eghVar.getClass();
        uc50 uc50Var = new uc50(outputStream);
        byte[] bArr = (byte[]) uc50Var.e;
        try {
            jq6.y(t9hVar, uc50Var, eghVar, obj);
        } finally {
            uc50Var.h();
            ai4.e.E((char[]) uc50Var.f);
            yq3 yq3Var = yq3.c;
            yq3Var.getClass();
            yq3Var.a(bArr);
        }
    }

    public static final String I(double d2) {
        return String.format(Locale.US, "%.5f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
    }

    public static fzq J(JSONObject jSONObject) {
        jSONObject.getClass();
        return new fzq(jSONObject.optString("source_name", null), jSONObject.optString("source_version", null), (byte) 11);
    }

    public static k4q K(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        if (i == 0) {
            return new kal(dArr, dArr2);
        }
        if (i == 2) {
            double d2 = dArr[0];
            double[] dArr3 = dArr2[0];
            q47 q47Var = new q47();
            q47Var.h = d2;
            q47Var.i = dArr3;
            return q47Var;
        }
        pci pciVar = new pci();
        int length = dArr2[0].length;
        pciVar.j = new double[length];
        pciVar.h = dArr;
        pciVar.i = dArr2;
        if (length > 2) {
            double d3 = 0.0d;
            int i2 = 0;
            while (true) {
                double d4 = d3;
                if (i2 >= dArr.length) {
                    break;
                }
                double d5 = dArr2[i2][0];
                if (i2 > 0) {
                    Math.hypot(d5 - d3, d5 - d4);
                }
                i2++;
                d3 = d5;
            }
        }
        return pciVar;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:115:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea A[Catch: all -> 0x00fd, Exception -> 0x0101, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee A[Catch: all -> 0x00fd, Exception -> 0x0101, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0120 A[Catch: all -> 0x00fd, Exception -> 0x0101, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012d A[Catch: all -> 0x00fd, Exception -> 0x0101, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0137 A[Catch: all -> 0x00fd, Exception -> 0x0101, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0144 A[Catch: all -> 0x00fd, Exception -> 0x0101, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:67:0x0154 A[Catch: all -> 0x00fd, Exception -> 0x0101, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:69:0x015e A[Catch: all -> 0x00fd, Exception -> 0x0101, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0162 A[Catch: all -> 0x00fd, Exception -> 0x0101, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:72:0x016b A[Catch: all -> 0x00fd, Exception -> 0x0101, TRY_LEAVE, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:76:0x017e  */
    /* JADX WARN: Code duplicated, block: B:77:0x017f A[Catch: all -> 0x01ac, Exception -> 0x01b0, TryCatch #9 {Exception -> 0x01b0, all -> 0x01ac, blocks: (B:74:0x0178, B:77:0x017f, B:80:0x0195, B:82:0x019b, B:90:0x01c0), top: B:118:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0193 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:95:0x01cf A[Catch: all -> 0x00fd, Exception -> 0x0101, TRY_ENTER, TryCatch #8 {Exception -> 0x0101, all -> 0x00fd, blocks: (B:42:0x00dc, B:44:0x00ea, B:46:0x00ee, B:53:0x0106, B:55:0x0120, B:57:0x012d, B:64:0x014c, B:69:0x015e, B:71:0x0162, B:72:0x016b, B:67:0x0154, B:60:0x0137, B:62:0x0144, B:95:0x01cf, B:96:0x01d6), top: B:119:0x00dc }] */
    public static fc2 L(Context context) throws Throwable {
        fc2 fc2Var;
        Exception exc;
        Cursor cursor;
        Throwable th;
        fc2 fc2Var2;
        String[] strArr;
        ProviderInfo providerInfoResolveContentProvider;
        ProviderInfo providerInfoResolveContentProvider2;
        Uri uri;
        String str;
        Uri uri2;
        PackageManager packageManager;
        String installerPackageName;
        Cursor cursorQuery;
        int columnIndex;
        int columnIndex2;
        String str2;
        ec2 ec2Var;
        Intent intent;
        Method methodR;
        Object objX;
        context.getClass();
        Cursor cursor2 = null;
        try {
            Method methodR2 = bb20.R("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
            try {
                if (methodR2 != null) {
                    Object objX2 = bb20.X(null, methodR2, context);
                    if ((objX2 instanceof Integer) && objX2.equals(0) && (methodR = bb20.R("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) != null && (objX = bb20.X(null, methodR, context)) != null) {
                        Method methodQ = bb20.Q(objX.getClass(), "getId", new Class[0]);
                        Method methodQ2 = bb20.Q(objX.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                        if (methodQ != null && methodQ2 != null) {
                            fc2Var = new fc2();
                            fc2Var.a = (String) bb20.X(objX, methodQ, new Object[0]);
                            Boolean bool = (Boolean) bb20.X(objX, methodQ2, new Object[0]);
                            fc2Var.e = bool == null ? false : bool.booleanValue();
                        }
                    }
                    if (fc2Var == null) {
                        ec2Var = new ec2();
                        intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                        intent.setPackage("com.google.android.gms");
                        try {
                            if (context.bindService(intent, ec2Var, 1)) {
                                try {
                                    try {
                                        dc2 dc2Var = new dc2(ec2Var.a());
                                        fc2 fc2Var3 = new fc2();
                                        fc2Var3.a = dc2Var.g0();
                                        fc2Var3.e = dc2Var.l0();
                                        context.unbindService(ec2Var);
                                        fc2Var = fc2Var3;
                                    } catch (Exception unused) {
                                        y8c y8cVar = y8c.a;
                                        context.unbindService(ec2Var);
                                        fc2Var = null;
                                        if (fc2Var == null) {
                                            fc2Var = new fc2();
                                        }
                                        if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
                                            throw new FacebookException("getAttributionIdentifiers cannot be called on the main thread.");
                                        }
                                        fc2Var2 = fc2.f;
                                        if (fc2Var2 == null) {
                                        }
                                        strArr = new String[]{"aid", "androidid", "limit_tracking"};
                                        providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                                        providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                                        if (providerInfoResolveContentProvider != null) {
                                            HashSet hashSet = a9c.a;
                                            str2 = providerInfoResolveContentProvider.packageName;
                                            str2.getClass();
                                            if (a9c.a(context, str2)) {
                                                uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                                            } else {
                                                if (providerInfoResolveContentProvider2 != null) {
                                                    HashSet hashSet2 = a9c.a;
                                                    str = providerInfoResolveContentProvider2.packageName;
                                                    str.getClass();
                                                    if (a9c.a(context, str)) {
                                                        uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                                                    }
                                                }
                                                uri = null;
                                            }
                                            uri = uri2;
                                        } else {
                                            if (providerInfoResolveContentProvider2 != null) {
                                                HashSet hashSet3 = a9c.a;
                                                str = providerInfoResolveContentProvider2.packageName;
                                                str.getClass();
                                                if (a9c.a(context, str)) {
                                                    uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                                                    uri = uri2;
                                                }
                                            }
                                            uri = null;
                                        }
                                        packageManager = context.getPackageManager();
                                        if (packageManager == null) {
                                            installerPackageName = null;
                                        } else {
                                            installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
                                        }
                                        if (installerPackageName != null) {
                                            fc2Var.d = installerPackageName;
                                        }
                                        if (uri == null) {
                                            fc2Var.b = System.currentTimeMillis();
                                            fc2.f = fc2Var;
                                        } else {
                                            cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                                            if (cursorQuery != null) {
                                                try {
                                                    if (cursorQuery.moveToFirst()) {
                                                        int columnIndex3 = cursorQuery.getColumnIndex("aid");
                                                        columnIndex = cursorQuery.getColumnIndex("androidid");
                                                        columnIndex2 = cursorQuery.getColumnIndex("limit_tracking");
                                                        fc2Var.c = cursorQuery.getString(columnIndex3);
                                                        if (columnIndex > 0) {
                                                            fc2Var.a = cursorQuery.getString(columnIndex);
                                                            fc2Var.e = Boolean.parseBoolean(cursorQuery.getString(columnIndex2));
                                                        }
                                                        cursorQuery.close();
                                                        fc2Var.b = System.currentTimeMillis();
                                                        fc2.f = fc2Var;
                                                        return fc2Var;
                                                    }
                                                } catch (Exception e2) {
                                                    cursor = cursorQuery;
                                                    exc = e2;
                                                    try {
                                                        Intrinsics.j(exc, "Caught unexpected exception in getAttributionId(): ");
                                                        y8c y8cVar2 = y8c.a;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                        }
                                                        return null;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        cursor2 = cursor;
                                                        if (cursor2 == null) {
                                                            throw th;
                                                        }
                                                        cursor2.close();
                                                        throw th;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    cursor2 = cursorQuery;
                                                    th = th;
                                                    if (cursor2 == null) {
                                                        throw th;
                                                    }
                                                    cursor2.close();
                                                    throw th;
                                                }
                                            }
                                            fc2Var.b = System.currentTimeMillis();
                                            fc2.f = fc2Var;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                        }
                                        return fc2Var;
                                    }
                                } catch (Throwable th4) {
                                    context.unbindService(ec2Var);
                                    throw th4;
                                }
                            } else {
                                fc2Var = null;
                            }
                        } catch (SecurityException unused2) {
                        }
                        if (fc2Var == null) {
                            fc2Var = new fc2();
                        }
                    }
                    if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
                        throw new FacebookException("getAttributionIdentifiers cannot be called on the main thread.");
                    }
                    fc2Var2 = fc2.f;
                    if (fc2Var2 == null && System.currentTimeMillis() - fc2Var2.b < CoreConstants.MILLIS_IN_ONE_HOUR) {
                        return fc2Var2;
                    }
                    strArr = new String[]{"aid", "androidid", "limit_tracking"};
                    providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                    providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                    if (providerInfoResolveContentProvider != null) {
                        HashSet hashSet4 = a9c.a;
                        str2 = providerInfoResolveContentProvider.packageName;
                        str2.getClass();
                        if (a9c.a(context, str2)) {
                            uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                        } else {
                            if (providerInfoResolveContentProvider2 != null) {
                                HashSet hashSet5 = a9c.a;
                                str = providerInfoResolveContentProvider2.packageName;
                                str.getClass();
                                if (a9c.a(context, str)) {
                                    uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                                }
                            }
                            uri = null;
                        }
                        uri = uri2;
                    } else {
                        if (providerInfoResolveContentProvider2 != null) {
                            HashSet hashSet6 = a9c.a;
                            str = providerInfoResolveContentProvider2.packageName;
                            str.getClass();
                            if (a9c.a(context, str)) {
                                uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                                uri = uri2;
                            }
                        }
                        uri = null;
                    }
                    packageManager = context.getPackageManager();
                    if (packageManager == null) {
                        installerPackageName = null;
                    } else {
                        installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
                    }
                    if (installerPackageName != null) {
                        fc2Var.d = installerPackageName;
                    }
                    if (uri == null) {
                        fc2Var.b = System.currentTimeMillis();
                        fc2.f = fc2Var;
                    } else {
                        cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                        if (cursorQuery != null) {
                            if (cursorQuery.moveToFirst()) {
                                int columnIndex4 = cursorQuery.getColumnIndex("aid");
                                columnIndex = cursorQuery.getColumnIndex("androidid");
                                columnIndex2 = cursorQuery.getColumnIndex("limit_tracking");
                                fc2Var.c = cursorQuery.getString(columnIndex4);
                                if (columnIndex > 0 && columnIndex2 > 0 && fc2Var.a() == null) {
                                    fc2Var.a = cursorQuery.getString(columnIndex);
                                    fc2Var.e = Boolean.parseBoolean(cursorQuery.getString(columnIndex2));
                                }
                                cursorQuery.close();
                                fc2Var.b = System.currentTimeMillis();
                                fc2.f = fc2Var;
                                return fc2Var;
                            }
                        }
                        fc2Var.b = System.currentTimeMillis();
                        fc2.f = fc2Var;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                    return fc2Var;
                }
                if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
                    throw new FacebookException("getAttributionIdentifiers cannot be called on the main thread.");
                }
                fc2Var2 = fc2.f;
                if (fc2Var2 == null) {
                }
                strArr = new String[]{"aid", "androidid", "limit_tracking"};
                providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                if (providerInfoResolveContentProvider != null) {
                    HashSet hashSet7 = a9c.a;
                    str2 = providerInfoResolveContentProvider.packageName;
                    str2.getClass();
                    if (a9c.a(context, str2)) {
                        uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                    } else {
                        if (providerInfoResolveContentProvider2 != null) {
                            HashSet hashSet8 = a9c.a;
                            str = providerInfoResolveContentProvider2.packageName;
                            str.getClass();
                            if (a9c.a(context, str)) {
                                uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            }
                        }
                        uri = null;
                    }
                    uri = uri2;
                } else {
                    if (providerInfoResolveContentProvider2 != null) {
                        HashSet hashSet9 = a9c.a;
                        str = providerInfoResolveContentProvider2.packageName;
                        str.getClass();
                        if (a9c.a(context, str)) {
                            uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            uri = uri2;
                        }
                    }
                    uri = null;
                }
                packageManager = context.getPackageManager();
                if (packageManager == null) {
                    installerPackageName = null;
                } else {
                    installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
                }
                if (installerPackageName != null) {
                    fc2Var.d = installerPackageName;
                }
                if (uri == null) {
                    fc2Var.b = System.currentTimeMillis();
                    fc2.f = fc2Var;
                } else {
                    cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                    if (cursorQuery != null) {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex5 = cursorQuery.getColumnIndex("aid");
                            columnIndex = cursorQuery.getColumnIndex("androidid");
                            columnIndex2 = cursorQuery.getColumnIndex("limit_tracking");
                            fc2Var.c = cursorQuery.getString(columnIndex5);
                            if (columnIndex > 0) {
                                fc2Var.a = cursorQuery.getString(columnIndex);
                                fc2Var.e = Boolean.parseBoolean(cursorQuery.getString(columnIndex2));
                            }
                            cursorQuery.close();
                            fc2Var.b = System.currentTimeMillis();
                            fc2.f = fc2Var;
                            return fc2Var;
                        }
                    }
                    fc2Var.b = System.currentTimeMillis();
                    fc2.f = fc2Var;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
                return fc2Var;
            } catch (Exception e3) {
                exc = e3;
                cursor = null;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception unused3) {
            y8c y8cVar3 = y8c.a;
        }
        fc2Var = null;
        if (fc2Var == null) {
            ec2Var = new ec2();
            intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, ec2Var, 1)) {
                dc2 dc2Var2 = new dc2(ec2Var.a());
                fc2 fc2Var4 = new fc2();
                fc2Var4.a = dc2Var2.g0();
                fc2Var4.e = dc2Var2.l0();
                context.unbindService(ec2Var);
                fc2Var = fc2Var4;
            } else {
                fc2Var = null;
            }
            if (fc2Var == null) {
                fc2Var = new fc2();
            }
        }
    }

    public static Object M(Future future) {
        oo3.D("Future was expected to be done, " + future, future.isDone());
        return S(future);
    }

    public static Object S(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static dfg T(Object obj) {
        return obj == null ? dfg.d : new dfg(obj, (byte) 0);
    }

    public static lpi U(lpi lpiVar) {
        lpiVar.getClass();
        return lpiVar.isDone() ? lpiVar : dl5.G(new v5e(lpiVar, (byte) 1));
    }

    public static void V(lpi lpiVar, tw3 tw3Var) {
        W(true, lpiVar, tw3Var, pg9.b());
    }

    public static void W(boolean z, lpi lpiVar, tw3 tw3Var, pg9 pg9Var) {
        lpiVar.getClass();
        tw3Var.getClass();
        pg9Var.getClass();
        lpiVar.k(new b6e(lpiVar, new mpd((Object) tw3Var, (byte) 22), (byte) 0), pg9Var);
        if (z) {
            vd vdVar = new vd(lpiVar, (byte) 11);
            pg9 pg9VarB = pg9.b();
            k8t k8tVar = tw3Var.c;
            if (k8tVar != null) {
                k8tVar.k(vdVar, pg9VarB);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object X(nw3 nw3Var, Collection collection, yk6 yk6Var) {
        ldd lddVar;
        if (yk6Var instanceof ldd) {
            lddVar = (ldd) yk6Var;
            int i = lddVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lddVar.j = i - Level.ALL_INT;
            } else {
                lddVar = new ldd(yk6Var);
            }
        } else {
            lddVar = new ldd(yk6Var);
        }
        Object obj = lddVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = lddVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            add ofbVar = new ofb(collection, (byte) 3);
            lddVar.h = collection;
            lddVar.j = 1;
            return nw3Var.collect(ofbVar, lddVar) == obj2 ? obj2 : collection;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Collection collection2 = lddVar.h;
        hzg.W(obj);
        return collection2;
    }

    public static final x0 Y(uz5 uz5Var, Context context, boolean z, boolean z2) {
        uz5Var.getClass();
        context.getClass();
        sdi actionLink = uz5Var.getActionLink();
        wdi rel = actionLink != null ? actionLink.getRel() : null;
        int i = rel == null ? -1 : k06.a[rel.ordinal()];
        if (i == 1) {
            if (z && uz5Var.getConnectionStatuses().contains(u26.FollowedBy)) {
                String string = context.getString(R.string.follow_back_member);
                string.getClass();
                return new i06(string);
            }
            String string2 = context.getString(R.string.follow_member);
            string2.getClass();
            return new i06(string2);
        }
        if (i == 2) {
            String string3 = context.getString(R.string.requested);
            return new j06(string3, sh5.p(context, R.string.unfollow, string3));
        }
        if (i == 3) {
            String string4 = context.getString(R.string.following);
            return new j06(string4, sh5.p(context, R.string.unfollow, string4));
        }
        if (i != 4) {
            if (i != 5) {
                return g06.d;
            }
            String string5 = context.getString(R.string.block_member);
            return new h06(string5, sh5.p(context, R.string.block_member, string5));
        }
        if (z2) {
            String string6 = context.getString(R.string.unblock);
            return new j06(string6, sh5.p(context, R.string.unblock, string6));
        }
        String string7 = context.getString(R.string.blocked);
        return new h06(string7, sh5.p(context, R.string.unblock, string7));
    }

    public static final a4q Z(n4q n4qVar) {
        y3q y3qVar;
        n4qVar.getClass();
        wtc wtcVar = n4qVar.a;
        wtcVar.getClass();
        long j = wtcVar.a;
        String str = wtcVar.b;
        String str2 = wtcVar.c;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        cuc cucVar = wtcVar.d;
        if (cucVar != null) {
            Long l = cucVar.a;
            if (l == null) {
                k530.f("Pet profile photo id is missing");
                return null;
            }
            long jLongValue = l.longValue();
            String str4 = cucVar.e;
            if (str4 == null) {
                k530.f("Pet profile photo hash is missing");
                return null;
            }
            y3qVar = new y3q(jLongValue, str4);
        } else {
            y3qVar = null;
        }
        return new a4q(j, str, str3, y3qVar, null);
    }

    public static final void a(za zaVar, ufx ufxVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        za zaVar2 = zaVar;
        zaVar2.getClass();
        ufxVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-844720708);
        int i2 = i | (wceVar.h(zaVar2) ? 4 : 2) | (wceVar.h(ufxVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarC = b.c(jq6.n(0.74f, l7lVar, false), false, null, null, function0, 15);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = zaVar2.b;
            rcg rcgVarA = pcgVar.a();
            if (0.7f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            p45.c(rcgVarA, null, ut3.H0(new uvh(0.7f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.7f, true), 4.0f, 0.0f, 2), null, ofj.g, wceVar, 1572912, 4024);
            if (0.3f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(0.3f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.3f, true);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            zaVar2 = zaVar;
            wceVar = wceVar;
            int i3 = (i2 << 6) & 7168;
            vlfVar.J(zaVar2.c, null, null, ufxVar, viy.Size100, 0, 0, null, null, null, wceVar, i3 | 24576, 998);
            vlfVar.y(zaVar2.e, ut3.J0(l7lVar, 0.0f, 8.0f, 0.0f, 0.0f, 13), new uhy(3), ufxVar, riy.Size500, null, null, 0, 2, null, wceVar, i3 | 100687920, 0, 736);
            wceVar.w(true);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) zaVar2, (Object) ufxVar, (Object) function0, (Object) o7lVar2, i, (byte) 0);
        }
    }

    public static w8g a0(Context context, String str) {
        context.getClass();
        w8g w8gVar = null;
        if (str != null) {
            int identifier = context.getResources().getIdentifier("ic_denali_".concat(c.q(str, "-", "_", false)), "drawable", context.getPackageName());
            Integer numValueOf = identifier == 0 ? null : Integer.valueOf(identifier);
            if (numValueOf != null) {
                w8gVar = new w8g(numValueOf.intValue());
            }
        }
        return w8gVar == null ? new w8g(R.drawable.ic_denali_info) : w8gVar;
    }

    public static final void b(mur murVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1828475285);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = i | (wceVar2.h(murVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            elj eljVarV = shj.V(murVar.a(), wceVar2, 0);
            rkj rkjVarM = a930.m(eljVarV, false, null, murVar.c(), wceVar2, 958);
            yh6 yh6Var = ofj.h;
            boolean zH = wceVar2.h(rkjVarM) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 14) == 4);
            Object objO0 = wceVar2.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new ga(function0, murVar, rkjVarM, b2);
                wceVar2.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            e78.c(eljVarV, (Function0) objO0, l7lVar, false, false, false, false, null, false, null, null, yh6Var, false, false, null, null, false, wceVar, i3 & 896, 48, 129016);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) murVar, (Object) function0, (Object) o7lVar2, i, (byte) 6);
        }
    }

    public static Object b0(nw3 nw3Var, uwe uweVar) {
        return X(nw3Var, new ArrayList(), uweVar);
    }

    public static final void c(o7l o7lVar, our ourVar, Function0 function0, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-3254173);
        int i2 = i | 6;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(ourVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            zfx.b.getClass();
            float f2 = y29.I;
            o7lVar2 = l7l.b;
            eo1.b(phw.n(o7lVar2, f2), pwt.a, py8.d.d(wceVar), 0L, null, 5.0f, szr.K(512438598, wceVar, new vc(ourVar, function0, (byte) 15)), wceVar, 1769472, 24);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) o7lVar2, (Object) ourVar, (Object) function0, i, (byte) 5);
        }
    }

    public static ed4 c0(lpi lpiVar, d72 d72Var, Executor executor) {
        ed4 ed4Var = new ed4(d72Var, lpiVar);
        lpiVar.k(ed4Var, executor);
        return ed4Var;
    }

    public static final void d(final tfg tfgVar, final boolean z, final oy5 oy5Var, final float f2, rk5 rk5Var, final int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(855642550);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(oy5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.e(f2) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            List listF0 = CollectionsKt.F0(5, tfgVar);
            gh5 gh5VarK = szr.K(1191437013, wceVar, new xt4(listF0, z, oy5Var, f2));
            int iO = u84.O(f2, wceVar);
            float f3 = 0.125f * f2;
            int iO2 = u84.O(f3, wceVar);
            int size = listF0.size() + (z ? 1 : 0);
            int iO3 = u84.O((size * f2) - (f3 * (size - 1)), wceVar);
            boolean zF = wceVar.f(iO3) | wceVar.f(iO) | wceVar.f(iO2) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zF || objO0 == qk5.a) {
                objO0 = new au4(iO3, iO, iO2, z);
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hza.i(6, gh5VarK, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: yt4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    k4q.d(tfgVar, z, oy5Var, f2, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void e(vie vieVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(938349277);
        byte b2 = 4;
        int i2 = (wceVar.h(vieVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uq4 uq4Var = (uq4) wceVar.n(lm5.e);
            String strD0 = uq50.d0(wceVar, R.string.coordinates_label);
            String strC0 = uq50.c0(R.string.condition_report_sheet_coordinates, new Object[]{I(vieVar.b), I(vieVar.c)}, wceVar);
            String strC1 = uq50.c0(R.string.custom_route_waypoints_copy_coordinates_content_desc, new Object[]{strC0}, wceVar);
            String strD1 = uq50.d0(wceVar, R.string.custom_route_waypoints_copy_coordinates_on_click_label);
            boolean zJ = wceVar.j(uq4Var) | wceVar.h(strD0) | wceVar.h(strC0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new ijd(uq4Var, strD0, strC0, b2);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(l7l.b, false, strD1, null, (Function0) objO0, 13);
            boolean zH = wceVar.h(strC1);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new zac(strC1, (byte) 8);
                wceVar.R0(objO1);
            }
            o7l o7lVarC2 = yhv.c(o7lVarC, true, (Function1) objO1);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            mx8 mx8Var = mx8.a;
            dx8 dx8Var = dx8.f;
            mx8 mx8Var2 = zfx.a;
            ofjVar.o(dx8Var, null, null, m8g.Medium, l29.d, wceVar, 3120, 4);
            vlf.u.t(dpy.f(strC0), uiy.Size200, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32764);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g7f(vieVar, i, (byte) 0);
        }
    }

    public static final void f(uv9 uv9Var, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        gh5 gh5Var2;
        gh5 gh5Var3 = gh5Var;
        uv9Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(47069362);
        int i2 = i | (wceVar.h(uv9Var) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.j(gh5Var3) ? 256 : 128);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            zfx.b.getClass();
            final float f2 = y29.m;
            boolean zE = wceVar.e(f2);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zE || objO0 == pk5Var) {
                objO0 = new x48(f2, b2);
                wceVar.R0(objO0);
            }
            o7l o7lVarT = e78.T(ln1.Z(o7lVar, (Function1) objO0), uv9Var.toString());
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarT);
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
            final long j = uv9Var.a;
            final long j2 = uv9Var.b;
            final long j3 = uv9Var.c;
            final long j4 = uv9Var.d;
            final long j5 = uv9Var.e;
            final long j6 = uv9Var.f;
            final long j7 = uv9Var.g;
            gkg gkgVarU = yg8.U("background-animation", wceVar, 0);
            lr6 lr6Var = wx9.d;
            final ekg ekgVarH = yg8.h(gkgVarU, 0.0f, 360.0f, new dkg(uq50.o0(16000, 0, lr6Var, 2), y2t.Restart, 0L), "angle", wceVar, 29112, 0);
            j210 j210VarO0 = uq50.o0(14000, 0, lr6Var, 2);
            y2t y2tVar = y2t.Reverse;
            final ekg ekgVarH2 = yg8.h(gkgVarU, -0.2f, 1.4f, uq50.M(j210VarO0, y2tVar, 4), "diagonalAnim", wceVar, 29064, 0);
            final ekg ekgVarH3 = yg8.h(gkgVarU, 0.1f, 1.0f, uq50.M(uq50.o0(3500, 0, lr6Var, 2), y2tVar, 4), "diagonalAlphaAnim", wceVar, 29112, 0);
            final ekg ekgVarH4 = yg8.h(gkgVarU, 0.01f, 0.3f, uq50.M(uq50.o0(7000, 0, lr6Var, 2), y2tVar, 4), "scaleAnim", wceVar, 29112, 0);
            l7l l7lVar = l7l.b;
            fk3 fk3Var = fk3.a;
            o7l o7lVarB = fk3Var.b(l7lVar);
            boolean zG = wceVar.g(j2) | wceVar.g(j6) | wceVar.h(ekgVarH) | wceVar.h(ekgVarH2) | wceVar.g(j) | wceVar.e(f2) | wceVar.g(j5) | wceVar.g(j3) | wceVar.h(ekgVarH4) | wceVar.g(j7) | wceVar.g(j4) | wceVar.h(ekgVarH3);
            Object objO1 = wceVar.o0();
            if (zG || objO1 == pk5Var) {
                objO1 = new Function1() { // from class: vv9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        yr9 yr9Var = (yr9) obj;
                        yr9Var.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L));
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 / 2.0f)) & 4294967295L);
                        double radians = Math.toRadians(((Number) ekgVarH.getValue()).floatValue());
                        long jI = z1o.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((((float) Math.cos(radians)) * fIntBitsToFloat) * 0.6f)) << 32) | (((long) Float.floatToRawIntBits(((float) Math.sin(radians)) * fIntBitsToFloat2 * 0.6f)) & 4294967295L));
                        w5x w5xVar = ekgVarH2;
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((((Number) w5xVar.getValue()).floatValue() * fIntBitsToFloat) - (fIntBitsToFloat * 0.1f))) << 32) | (((long) Float.floatToRawIntBits((((Number) w5xVar.getValue()).floatValue() * fIntBitsToFloat2) - (0.1f * fIntBitsToFloat2))) & 4294967295L);
                        float f3 = f2;
                        yr9.t0(yr9Var, j, 0L, 0L, (((long) Float.floatToRawIntBits(yr9Var.x0(f3))) << 32) | (((long) Float.floatToRawIntBits(yr9Var.x0(f3))) & 4294967295L), null, 0.0f, 246);
                        float f4 = fIntBitsToFloat * 1.0f;
                        float f5 = fIntBitsToFloat * 1.7f;
                        float f6 = fIntBitsToFloat2 * 1.0f;
                        k4q.F(yr9Var, j5, (((long) Float.floatToRawIntBits(fIntBitsToFloat2 * 0.0f)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32), (((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
                        float f7 = fIntBitsToFloat2 * 0.5f;
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat * 0.5f) << 32);
                        w5x w5xVar2 = ekgVarH4;
                        k4q.G(yr9Var, j3, jFloatToRawIntBits3, ((Number) w5xVar2.getValue()).floatValue() * fIntBitsToFloat * 0.6f, ((Number) w5xVar2.getValue()).floatValue());
                        k4q.F(yr9Var, j6, (((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (Float.floatToRawIntBits(0.0f * fIntBitsToFloat) << 32), (((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
                        k4q.F(yr9Var, j7, (((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32), (((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
                        float f8 = fIntBitsToFloat * 0.2f;
                        w5x w5xVar3 = ekgVarH3;
                        k4q.G(yr9Var, j4, jFloatToRawIntBits2, f8, ((Number) w5xVar3.getValue()).floatValue());
                        k4q.G(yr9Var, j2, jI, f8, 1.0f - ((Number) w5xVar3.getValue()).floatValue());
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            o41.a(0, wceVar, o7lVarB, (Function1) objO1);
            gh5 gh5Var4 = gh5Var;
            gh5Var4.invoke(fk3Var, wceVar, Integer.valueOf(((i2 >> 3) & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
            gh5Var2 = gh5Var4;
        } else {
            wceVar.w0();
            gh5Var2 = gh5Var3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wv9(uv9Var, o7lVar, gh5Var2, i);
        }
    }

    public static final void g(obe obeVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, o7l o7lVar, rk5 rk5Var, int i) {
        bx8 bx8Var;
        int i2;
        int i3;
        Object obj;
        obeVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1387060198);
        int i4 = i | (wceVar.h(obeVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function2) ? 16384 : 8192) | (wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i4 & 1, (599187 & i4) != 599186)) {
            idu iduVarA = hdu.a(new j42(8.0f, true, new b31((byte) 25)), jy9.l, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.j;
            if (z) {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                bx8Var = bx8.D;
            } else {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                bx8Var = bx8.k;
            }
            a8g a8gVar = a8g.SMALL;
            o7l o7lVarT = e78.T(a930.P(l7l.b, 180.0f), "Close_gallery__icon_button_component");
            if (z) {
                i2 = -618479731;
                i3 = R.string.gallery_toolbar_close_icon_description;
            } else {
                i2 = -618379570;
                i3 = R.string.gallery_toolbar_back_icon_description;
            }
            vlfVar.x(bx8Var, hza.d(wceVar, i2, i3, wceVar, false), null, o7lVarT, false, a8gVar, null, y7g.b, function0, wceVar, ((i4 << 18) & 234881024) | 12782976, 80);
            wceVar = wceVar;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            e78.d(wceVar, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            j740.f(false, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(703773534, wceVar, new kn(function1, (byte) 10)), wceVar, 1600518, 18);
            j740.f(obeVar.b, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-1162018681, wceVar, new kn(function2, (byte) 11)), wceVar, 1600518, 18);
            int i5 = lbe.a[obeVar.a.ordinal()];
            if (i5 == 1) {
                obj = bx8.q;
            } else {
                if (i5 != 2) {
                    k530.a();
                    return;
                }
                obj = ex8.h;
            }
            j740.f(obeVar.c, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-1296601370, wceVar, new vr(obj, function3, (byte) 29)), wceVar, 1600518, 18);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hg2((Object) obeVar, z, (Object) function0, (b4e) function1, (b4e) function2, (b4e) function3, o7lVar, i, (byte) 3);
        }
    }

    public static final void h(h7f h7fVar, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        String strV;
        int i2;
        int i3;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(11602291);
        int i4 = i | (wceVar.h(h7fVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            float f2 = y29.G;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarE, f2, 0.0f, 2), 0.0f, 0.0f, 0.0f, f2, 7);
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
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
            float f3 = y29.C;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, f3, 1);
            idu iduVarA = hdu.a(new j42(f3, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            uvh uvhVarC = sh5.c(wceVar, o7lVarF2, wa1Var4, 1.0f, true);
            x05 x05VarA2 = v05.a(new j42(y29.D, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, uvhVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            to5 to5Var = h7fVar.b;
            long j = h7fVar.e;
            c0f.e(to5Var, null, wceVar, 0);
            x05 x05VarA3 = v05.a(new j42(y29.A, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA3, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.y(dpy.f(h7fVar.c), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            boolean zG = wceVar.g(j);
            Object objO0 = wceVar.o0();
            if (zG || objO0 == qk5.a) {
                int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - j) / CoreConstants.MILLIS_IN_ONE_DAY);
                if (iCurrentTimeMillis < 0) {
                    iCurrentTimeMillis = 0;
                }
                objO0 = Integer.valueOf(iCurrentTimeMillis);
                wceVar.R0(objO0);
            }
            int iIntValue = ((Number) objO0).intValue();
            boolean z = h7fVar.f;
            if (z && iIntValue == 0) {
                i2 = -2114468440;
                i3 = R.string.condition_report_sheet_you_reported_today;
            } else {
                if (z) {
                    wceVar.F0(-2114464956);
                    strV = uq50.V(R.plurals.condition_report_sheet_you_reported_days_ago, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, wceVar);
                    wceVar.w(false);
                } else if (iIntValue == 0) {
                    i2 = -2114461148;
                    i3 = R.string.condition_report_sheet_reported_today;
                } else {
                    wceVar.F0(-2114458592);
                    strV = uq50.V(R.plurals.condition_report_sheet_reported_days_ago, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, wceVar);
                    wceVar.w(false);
                }
                apy apyVarF = dpy.f(strV);
                tiy tiyVar = tiy.Size100;
                mx8 mx8Var = zfx.a;
                vlfVar.C(apyVarF, tiyVar, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
                wceVar.w(true);
                wceVar.w(true);
                u8o.j(h7fVar.f, function1, function2, null, wceVar, (i4 >> 3) & 1008);
                vlf vlfVar2 = vlf.j;
                mx8 mx8Var2 = mx8.a;
                vlfVar2.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), null, false, a8g.SMALL, null, null, function0, wceVar, ((i4 << 21) & 234881024) | 196608, 216);
                wceVar = wceVar;
                wceVar.w(true);
                e(h7fVar.d, wceVar, 0);
                wceVar.w(true);
            }
            strV = hza.d(wceVar, i2, i3, wceVar, false);
            apy apyVarF2 = dpy.f(strV);
            tiy tiyVar2 = tiy.Size100;
            mx8 mx8Var3 = zfx.a;
            vlfVar.C(apyVarF2, tiyVar2, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
            wceVar.w(true);
            wceVar.w(true);
            u8o.j(h7fVar.f, function1, function2, null, wceVar, (i4 >> 3) & 1008);
            vlf vlfVar3 = vlf.j;
            mx8 mx8Var4 = mx8.a;
            vlfVar3.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), null, false, a8g.SMALL, null, null, function0, wceVar, ((i4 << 21) & 234881024) | 196608, 216);
            wceVar = wceVar;
            wceVar.w(true);
            e(h7fVar.d, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(h7fVar, function0, function1, function2, o7lVar, i, (byte) 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0220  */
    /* JADX WARN: Code duplicated, block: B:102:0x0224  */
    /* JADX WARN: Code duplicated, block: B:105:0x023f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0242  */
    /* JADX WARN: Code duplicated, block: B:109:0x024f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0281  */
    /* JADX WARN: Code duplicated, block: B:113:0x029a  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00df  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    /* JADX WARN: Code duplicated, block: B:85:0x0117  */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    /* JADX WARN: Code duplicated, block: B:89:0x014f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0175  */
    /* JADX WARN: Code duplicated, block: B:98:0x0190  */
    public static final void i(gqf gqfVar, boolean z, cpy cpyVar, i1r i1rVar, Function1 function1, Function1 function2, Function1 function3, o7l o7lVar, boolean z2, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean z3;
        wce wceVar;
        boolean z4;
        f6s f6sVarE;
        vuh vuhVar;
        Object objO0;
        pk5 pk5Var;
        uhl uhlVar;
        boolean z5;
        Object objO1;
        byte b2;
        xfx xfxVar;
        i1rVar.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-672039929);
        if ((i & 6) == 0) {
            i3 = (wceVar2.h(gqfVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar2.h(cpyVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar2.f(i1rVar.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i3 |= wceVar2.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 8388608 : 4194304;
        }
        int i4 = i2 & 256;
        if (i4 == 0) {
            if ((100663296 & i) == 0) {
                i3 |= wceVar2.i(z2) ? 67108864 : 33554432;
            }
            if ((38347923 & i3) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i3 & 1, z3)) {
                if (i4 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, o7lVar);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar2, mokVarC, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar2, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar2, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar2, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar2, o7lVarF, wa1Var4);
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                    wceVar2.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                String strD = gqfVar.d();
                l7l l7lVar = l7l.b;
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                if (((Boolean) uhlVar.getValue()).booleanValue() || !z) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                o7l o7lVarD2 = cm60.D(o7lVarD, z5, null, 14);
                yh6 yh6Var = ofj.g;
                gh5 gh5Var = o2o.i;
                gh5 gh5Var2 = o2o.j;
                objO1 = wceVar2.o0();
                b2 = 6;
                if (objO1 == pk5Var) {
                    objO1 = new edc(uhlVar, b2);
                    wceVar2.R0(objO1);
                }
                thj.s(strD, null, o7lVarD2, gh5Var, null, gh5Var2, null, (Function1) objO1, null, yh6Var, wceVar2, 102260784, 48, 128680);
                j740.g(((Boolean) uhlVar.getValue()).booleanValue(), null, bpa.f(null, 3), bpa.g(null, 3), null, o2o.k, wceVar2, 200064, 18);
                wceVar = wceVar2;
                o7l o7lVarG0 = ut3.G0(fk3.a.a(l7lVar, jy9.i), 24.0f, 64.0f);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarG0);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    xfxVar = f29.d;
                } else {
                    xfxVar = l29.d;
                }
                r(gqfVar.a(), xfxVar, null, wceVar, 0);
                if (z4) {
                    wceVar.F0(1224647181);
                    int i5 = i3 >> 6;
                    j(gqfVar, i1rVar, function1, function2, function3, null, wceVar, (i3 & 14) | (i5 & SyslogConstants.LOG_ALERT) | (i5 & 896) | (i5 & 7168) | (i5 & 57344));
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    wceVar.F0(1224980524);
                    q(cpyVar, xfxVar, wceVar, (i3 >> 6) & 14);
                    wceVar.w(false);
                }
                wceVar.w(true);
                wceVar.w(true);
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new jqf(gqfVar, z, cpyVar, i1rVar, function1, function2, function3, o7lVar, z4, i, i2);
            }
        }
        i3 |= 100663296;
        if ((38347923 & i3) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i3 & 1, z3)) {
            if (i4 != 0) {
                z4 = false;
            } else {
                z4 = z2;
            }
            mok mokVarC2 = rj3.c(jy9.c, false);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar2, mokVarC2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar2, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar2, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar2, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar2, o7lVarF3, wa1Var8);
            objO0 = wceVar2.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            String strD2 = gqfVar.d();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarD3 = phw.d(l7lVar2, 1.0f);
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                z5 = false;
            } else {
                z5 = false;
            }
            o7l o7lVarD4 = cm60.D(o7lVarD3, z5, null, 14);
            yh6 yh6Var2 = ofj.g;
            gh5 gh5Var3 = o2o.i;
            gh5 gh5Var4 = o2o.j;
            objO1 = wceVar2.o0();
            b2 = 6;
            if (objO1 == pk5Var) {
                objO1 = new edc(uhlVar, b2);
                wceVar2.R0(objO1);
            }
            thj.s(strD2, null, o7lVarD4, gh5Var3, null, gh5Var4, null, (Function1) objO1, null, yh6Var2, wceVar2, 102260784, 48, 128680);
            j740.g(((Boolean) uhlVar.getValue()).booleanValue(), null, bpa.f(null, 3), bpa.g(null, 3), null, o2o.k, wceVar2, 200064, 18);
            wceVar = wceVar2;
            o7l o7lVarG1 = ut3.G0(fk3.a.a(l7lVar2, jy9.i), 24.0f, 64.0f);
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarG1);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var5);
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                xfxVar = f29.d;
            } else {
                xfxVar = l29.d;
            }
            r(gqfVar.a(), xfxVar, null, wceVar, 0);
            if (z4) {
                wceVar.F0(1224647181);
                int i6 = i3 >> 6;
                j(gqfVar, i1rVar, function1, function2, function3, null, wceVar, (i3 & 14) | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (i6 & 57344));
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(1224980524);
                q(cpyVar, xfxVar, wceVar, (i3 >> 6) & 14);
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jqf(gqfVar, z, cpyVar, i1rVar, function1, function2, function3, o7lVar, z4, i, i2);
        }
    }

    public static final void j(gqf gqfVar, i1r i1rVar, Function1 function1, Function1 function2, Function1 function3, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(620484135);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(gqfVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.f(i1rVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function3) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(789053430, wceVar, new mb(gqfVar, i1rVar, function1, function3, function2)), wceVar, 3120, 4);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) gqfVar, (Object) i1rVar, (Object) function1, (Object) function2, (Object) function3, (Object) o7lVar2, i, (byte) 10);
        }
    }

    public static final void k(gqf gqfVar, i1r i1rVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(827797976);
        byte b2 = 2;
        int i2 = i | (wceVar.h(gqfVar) ? 4 : 2) | (wceVar.f(i1rVar.ordinal()) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            i1r.Companion.getClass();
            h1r.a(i1rVar).a(phw.n(l7l.b, 16.0f), wceVar, 6);
            egc egcVar = egc.p;
            bpy bpyVar = new bpy(R.string.gallery_tour);
            boolean z = ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hae(function1, gqfVar, b2);
                wceVar.R0(objO0);
            }
            egcVar.t(bpyVar, null, null, null, (Function0) objO0, 0, 0, wceVar, 0, 110);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) gqfVar, (Object) i1rVar, (Object) function1, (Object) o7lVar, i, (byte) 0);
        }
    }

    public static final void l(tfg tfgVar, cph cphVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-250900546);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(cphVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar.h(o7lVar2) ? 256 : 128;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            zfx.b.getClass();
            float f2 = y29.G;
            float f3 = y29.C;
            cso csoVar = new cso(f2, f3, f2, f3);
            j42 j42Var = new j42(y29.H, true, new b31((byte) 25));
            boolean z = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new uxd((Object) tfgVar, (Object) cphVar, (byte) 23);
                wceVar.R0(objO0);
            }
            p45.d(o7lVar2, e1iVarA, csoVar, j42Var, null, null, false, null, (Function1) objO0, wceVar, (i2 >> 6) & 14, 488);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) tfgVar, (Object) cphVar, (Object) o7lVar, i, (byte) 18);
        }
    }

    public static final void m(cph cphVar, Function0 function0, Function0 function1, cph cphVar2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-975371790);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cphVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(cphVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            uhl uhlVarD0 = ut3.d0(cphVar.f, wceVar, 0);
            tfg tfgVar = ((aph) uhlVarD0.getValue()).a;
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar).g, wceVar);
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, py8.d.d(wceVar), bb20.k);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f2 = y29.D;
            float f3 = y29.G;
            o((i2 >> 3) & 14, wceVar, ut3.I0(o7lVarE, f2, gogVarJ.d() + f3, f2, f2), function0);
            int i3 = i2 >> 6;
            l(tfgVar, cphVar2, new uvh(1.0f, true), wceVar, i3 & SyslogConstants.LOG_ALERT);
            n(function1, ut3.I0(phw.e(l7lVar, 1.0f), f3, ((aph) uhlVarD0.getValue()).b != null ? y29.I : y29.E, f3, gogVarJ.a() + f3), ((aph) uhlVarD0.getValue()).b, wceVar, i3 & 14);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) cphVar, (Object) function0, (Object) function1, (Object) cphVar2, (Object) o7lVar, i, (byte) 20);
        }
    }

    public static final void n(Function0 function0, o7l o7lVar, dm9 dm9Var, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1828370108);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.f(dm9Var == null ? -1 : dm9Var.ordinal()) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.landmark_lens_offline_download_list_button);
            int i3 = i2;
            bpy bpyVar2 = new bpy(R.string.landmark_lens_offline_download_list_button);
            ka3 ka3Var = jy9.j;
            fk3 fk3Var = fk3.a;
            l7l l7lVar = l7l.b;
            jy9Var.t(bpyVar, bpyVar2, function0, phw.e(fk3Var.a(l7lVar, ka3Var), 1.0f), null, false, false, null, null, 0, 0, wceVar, (i3 << 6) & 896, 0, 4080);
            if (dm9Var == null) {
                wceVar.F0(-1148638811);
                wceVar.w(false);
            } else {
                wceVar.F0(-1148638810);
                e3o e3oVar = e3o.u;
                cpy message = dm9Var.getMessage();
                x8g icon = dm9Var.getIcon();
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarA = fk3Var.a(ut3.J0(o7lVarE, 0.0f, 0.0f, 0.0f, y29.H, 7), jy9.d);
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new alg((byte) 15);
                    wceVar.R0(objO0);
                }
                e3oVar.f(message, (Function0) objO0, o7lVarA, null, icon, null, null, null, null, null, null, false, wceVar, 48, 0, 4072);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a(function0, o7lVar, dm9Var, i);
        }
    }

    public static final void o(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(27507857);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i3 = i2;
            vlf vlfVar = vlf.j;
            String string = new bpy(R.string.button_back_content_description).b(wceVar).toString();
            String string2 = new bpy(R.string.button_back_on_click_label).b(wceVar).toString();
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.r(bx8.l, string, string2, null, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 24) & 234881024) | 196608, 216);
            zfx.b.getClass();
            e78.d(wceVar, phw.n(l7l.b, y29.E));
            vlf.u.y(new bpy(R.string.landmark_lens_offline_download_list_title), null, null, l29.d, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i, (byte) 12);
        }
    }

    public static final void p(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1148032123);
        if (wceVar.t0(i & 1, i != 0)) {
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            ofj ofjVar = ofj.p;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarA = fk3.a.a(ut3.F0(o7lVarD, y29.D), jy9.g);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.h(gx8.H, null, o7lVarA, null, c09.d, wceVar, 48, 8);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i, (byte) 4);
        }
    }

    public static final void q(cpy cpyVar, xfx xfxVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(496637937);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(xfxVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2;
            vlf.u.y(cpyVar, null, null, xfxVar, riy.Size200, null, null, 0, 0, null, wceVar, (i3 & 14) | 24576 | ((i3 << 6) & 7168), 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(cpyVar, xfxVar, i, (byte) 2);
        }
    }

    public static final void r(cpy cpyVar, xfx xfxVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1420669539);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(xfxVar) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            vlf.u.y(cpyVar, l7lVar, null, xfxVar, riy.Size500, null, null, 0, 0, null, wceVar, (i2 & 14) | 24624 | ((i2 << 6) & 7168), 0, 996);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(cpyVar, xfxVar, o7lVar2, i, (byte) 6);
        }
    }

    public static final void s(gz10 gz10Var, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        gz10Var.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1654267299);
        int i2 = i | (wceVar2.f(gz10Var.ordinal()) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | 3072;
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            egc egcVar = egc.w;
            l7l l7lVar = l7l.b;
            o7l o7lVarO = o41.O(l7lVar);
            f7w f7wVar = f7w.Expanded;
            wceVar = wceVar2;
            egcVar.j(o7lVarO, szr.K(505934727, wceVar2, new sbe(gz10Var, function1, (byte) 11)), sjk.e(new Pair(f7wVar, new l6w(300.0f)), new Pair(f7w.Hidden, m6w.b)), false, f7wVar, null, null, null, null, null, function0, null, null, wceVar, 24624, 6, 7144);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) gz10Var, function1, (b4e) function0, (Object) o7lVar2, i, (byte) 12);
        }
    }

    public static final void t(gz10 gz10Var, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        long jD;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1848026661);
        int i2 = i | (wceVar.f(gz10Var.ordinal()) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            if (z) {
                wceVar.F0(1671666045);
                mx8 mx8Var = zfx.a;
                jD = cz8.d.d(wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(1671735640);
                mx8 mx8Var2 = zfx.a;
                jD = gz8.d.d(wceVar);
                wceVar.w(false);
            }
            o7l o7lVarN = yg8.n(phw.e(o7lVar, 1.0f), py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            float f2 = y29.m;
            o7l o7lVarC = b.c(uq50.m(hzg.i(o7lVarN, pwt.b(f2)), 1.0f, jD, pwt.b(f2)), false, null, null, function0, 15);
            float f3 = y29.D;
            float f4 = y29.E;
            o7l o7lVarG0 = ut3.G0(o7lVarC, f3, f4);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            e78.d(wceVar, phw.r(l7l.b, f4));
            vlf.u.J(new bpy(gz10Var.getLabelResId()), null, null, l29.d, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) gz10Var, z, (Object) function0, (Object) o7lVar, i, (byte) 14);
        }
    }

    public static final String u(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": ".concat(str));
        }
        return sb.toString();
    }

    public static final o7l v(o7l o7lVar, Function2 function2) {
        return o7lVar.d(new au(function2));
    }

    public static Bitmap w(int i, Context context) {
        context.getClass();
        Drawable drawableQ = cn1.Q(context, i);
        if (drawableQ == null) {
            return null;
        }
        if (drawableQ instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawableQ).getBitmap();
        }
        Drawable.ConstantState constantState = drawableQ.getConstantState();
        if (constantState == null) {
            return null;
        }
        Drawable drawableMutate = constantState.newDrawable().mutate();
        drawableMutate.getClass();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableMutate.getIntrinsicWidth(), drawableMutate.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableMutate.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableMutate.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static boolean x(Canvas canvas, Path path) {
        return canvas.clipOutPath(path);
    }

    public static boolean y(Canvas canvas, float f2, float f3, float f4, float f5) {
        return canvas.clipOutRect(f2, f3, f4, f5);
    }

    public static boolean z(Canvas canvas, int i, int i2, int i3, int i4) {
        return canvas.clipOutRect(i, i2, i3, i4);
    }

    public abstract double N(double d2);

    public abstract void O(double d2, double[] dArr);

    public abstract void P(double d2, float[] fArr);

    public abstract void Q(double d2, double[] dArr);

    public abstract double[] R();
}
