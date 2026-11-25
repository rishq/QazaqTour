package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Parcel;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import androidx.compose.foundation.b;
import androidx.datastore.core.DirectBootUsageException;
import androidx.media3.common.a;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class kf60 {
    public static UserManager a = null;
    public static volatile boolean b = false;
    public static final gh5 c;
    public static final gh5 e;
    public static final gh5 g;
    public static final gh5 h;
    public static final gh5 d = new gh5(false, -316220145, new yh5(5));
    public static final gh5 f = new gh5(false, 607743552, new yh5(7));
    public static final gh5 i = new gh5(false, -2010052615, new gi5(18));
    public static final gh5 j = new gh5(false, 575386243, new ti5(3));
    public static final byte[] k = {0, 0, 0, 1};
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object m = new Object();
    public static int[] n = new int[10];
    public static final int[] o = {1, 2, 3, 6};
    public static final int[] p = {48000, 44100, 32000};
    public static final int[] q = {24000, 22050, 16000};
    public static final int[] r = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] s = {32, 40, 48, 56, 64, 80, 96, SyslogConstants.LOG_ALERT, 128, SyslogConstants.LOG_LOCAL4, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    public static final int[] t = {69, 87, SyslogConstants.LOG_AUDIT, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final lq50 u = new lq50(2);

    static {
        byte b2 = 8;
        c = new gh5(false, -1471375731, new rh5(b2));
        byte b3 = 6;
        e = new gh5(false, 249874295, new yh5(b3));
        g = new gh5(false, 2058300344, new yh5(b2));
        h = new gh5(false, 1097626133, new zh5(b3));
    }

    public static final ssd A(boolean z, boolean z2) {
        if (z) {
            return new ssd(R.string.membership, R.drawable.alltrails_logo_mono_24);
        }
        return z2 ? new ssd(R.string.for_you, R.drawable.ic_denali_card_list) : new ssd(R.string.for_you, R.drawable.ic_denali_card_list_subtle);
    }

    public static Application B(Context context) {
        if (context instanceof Application) {
            return (Application) context;
        }
        Context baseContext = context;
        while (baseContext instanceof ContextWrapper) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            if (baseContext instanceof Application) {
                return (Application) baseContext;
            }
        }
        qfu.h(context, "Could not find an Application in the given context: ");
        return null;
    }

    public static String C(List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            byte[] bArr = (byte[]) list.get(i2);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                nfg nfgVarS = sfg.s();
                int i3 = 0;
                while (i3 < bArr.length) {
                    int iZ = z(bArr, i3, bArr.length, zArr);
                    if (iZ != bArr.length) {
                        nfgVarS.b(Integer.valueOf(iZ));
                    }
                    i3 = iZ + 3;
                }
                cqs cqsVarG = nfgVarS.g();
                for (int i4 = 0; i4 < cqsVarG.e; i4++) {
                    if (((Integer) cqsVarG.get(i4)).intValue() + 3 < length) {
                        mop mopVar = new mop(bArr, ((Integer) cqsVarG.get(i4)).intValue() + 3, length);
                        t6 t6VarI = I(mopVar);
                        if (t6VarI.a == 33 && t6VarI.b == 0) {
                            mopVar.j(4);
                            int iE = mopVar.e(3);
                            mopVar.i();
                            wjl wjlVarJ = J(mopVar, true, iE, null);
                            return gs4.a(wjlVarJ.a, wjlVarJ.b, wjlVarJ.c, wjlVarJ.d, wjlVarJ.e, wjlVarJ.f);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final ceh D(peh pehVar) {
        if (pehVar instanceof ceh) {
            return (ceh) pehVar;
        }
        Object obj = null;
        if (!(pehVar instanceof igh)) {
            ktg.o(pehVar, "Cannot calculate JVM erasure for type: ");
            return null;
        }
        List upperBounds = ((igh) pehVar).getUpperBounds();
        for (Object obj2 : upperBounds) {
            peh pehVarO = ((fgh) obj2).o();
            ieh iehVar = pehVarO instanceof ieh ? (ieh) pehVarO : null;
            if (iehVar != null && iehVar.a0() != kn4.INTERFACE && iehVar.a0() != kn4.ANNOTATION_CLASS) {
                obj = obj2;
                break;
            }
        }
        fgh fghVar = (fgh) obj;
        if (fghVar == null) {
            fghVar = (fgh) CollectionsKt.firstOrNull(upperBounds);
        }
        return fghVar != null ? E(fghVar) : tos.a.b(Object.class);
    }

    public static final ceh E(fgh fghVar) {
        fghVar.getClass();
        peh pehVarO = fghVar.o();
        if (pehVarO != null) {
            return D(pehVarO);
        }
        ktg.o(fghVar, "Cannot calculate JVM erasure for type: ");
        return null;
    }

    public static String F(a aVar) {
        String str = aVar.p;
        String str2 = aVar.l;
        if (Objects.equals(str, "video/dolby-vision") && str2 != null) {
            if (str2.startsWith("dva1") || str2.startsWith("dvav")) {
                return "video/avc";
            }
            if (str2.startsWith("dvh1") || str2.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return aVar.p;
    }

    public static boolean G(byte[] bArr, int i2, a aVar) {
        int i3;
        if (Objects.equals(aVar.p, "video/avc")) {
            byte b2 = bArr[4];
            if (((b2 & 96) >> 5) == 0 && ((i3 = b2 & 31) == 1 || i3 == 9 || i3 == 14)) {
                return false;
            }
        } else if (Objects.equals(aVar.p, "video/hevc")) {
            t6 t6VarI = I(new mop(bArr, 4, i2 + 4));
            int i4 = t6VarI.a;
            if (i4 == 35) {
                return false;
            }
            if (i4 <= 14 && i4 % 2 == 0 && t6VarI.c == aVar.I - 1) {
                return false;
            }
        }
        return true;
    }

    public static int H(a aVar) {
        String strF = F(aVar);
        if (Objects.equals(strF, "video/avc")) {
            return 1;
        }
        return (Objects.equals(strF, "video/hevc") || Objects.equals(strF, "video/vvc")) ? 2 : 0;
    }

    public static t6 I(mop mopVar) {
        mopVar.i();
        return new t6(mopVar.e(6), mopVar.e(6), mopVar.e(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[SYNTHETIC] */
    public static wjl J(mop mopVar, boolean z, int i2, wjl wjlVar) {
        int[] iArr;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean zD;
        int iE;
        int i6;
        int i7;
        int[] iArr2 = new int[6];
        if (!z) {
            if (wjlVar != null) {
                int i8 = wjlVar.a;
                zD = wjlVar.b;
                iE = wjlVar.c;
                i6 = wjlVar.d;
                iArr2 = wjlVar.e;
                i3 = i8;
            } else {
                iArr = iArr2;
                i3 = 0;
                z2 = false;
                i4 = 0;
                i5 = 0;
            }
            int iE2 = mopVar.e(8);
            i7 = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                if (mopVar.d()) {
                    i7 += 88;
                }
                if (mopVar.d()) {
                    i7 += 8;
                }
            }
            mopVar.j(i7);
            if (i2 > 0) {
                mopVar.j((8 - i2) * 2);
            }
            return new wjl(i3, z2, i4, i5, iArr, iE2);
        }
        int iE3 = mopVar.e(2);
        zD = mopVar.d();
        iE = mopVar.e(5);
        i6 = 0;
        for (int i10 = 0; i10 < 32; i10++) {
            if (mopVar.d()) {
                i6 |= 1 << i10;
            }
        }
        for (int i11 = 0; i11 < 6; i11++) {
            iArr2[i11] = mopVar.e(8);
        }
        i3 = iE3;
        iArr = iArr2;
        z2 = zD;
        i4 = iE;
        i5 = i6;
        int iE4 = mopVar.e(8);
        i7 = 0;
        while (i9 < i2) {
            if (mopVar.d()) {
                i7 += 88;
            }
            if (mopVar.d()) {
                i7 += 8;
            }
        }
        mopVar.j(i7);
        if (i2 > 0) {
            mopVar.j((8 - i2) * 2);
        }
        return new wjl(i3, z2, i4, i5, iArr, iE4);
    }

    public static ad2 K(byte[] bArr, int i2, int i3) {
        byte b2;
        int i4 = i2 + 2;
        do {
            i3--;
            b2 = bArr[i3];
            if (b2 != 0) {
                break;
            }
        } while (i3 > i4);
        if (b2 == 0 || i3 <= i4) {
            return null;
        }
        mop mopVar = new mop(bArr, i4, i3 + 1);
        while (mopVar.b(16)) {
            int iE = mopVar.e(8);
            int i5 = 0;
            while (iE == 255) {
                i5 += 255;
                iE = mopVar.e(8);
            }
            int i6 = i5 + iE;
            int iE2 = mopVar.e(8);
            int i7 = 0;
            while (iE2 == 255) {
                i7 += 255;
                iE2 = mopVar.e(8);
            }
            int i8 = i7 + iE2;
            if (i8 == 0 || !mopVar.b(i8)) {
                return null;
            }
            if (i6 == 176) {
                int iF = mopVar.f();
                boolean zD = mopVar.d();
                int iF2 = zD ? mopVar.f() : 0;
                int iF3 = mopVar.f();
                int iF4 = -1;
                for (int i9 = 0; i9 <= iF3; i9++) {
                    iF4 = mopVar.f();
                    mopVar.f();
                    int iE3 = mopVar.e(6);
                    if (iE3 == 63) {
                        return null;
                    }
                    mopVar.e(iE3 == 0 ? Math.max(0, iF - 30) : Math.max(0, (iE3 + iF) - 31));
                    if (zD) {
                        int iE4 = mopVar.e(6);
                        if (iE4 == 63) {
                            return null;
                        }
                        mopVar.e(iE4 == 0 ? Math.max(0, iF2 - 30) : Math.max(0, (iE4 + iF2) - 31));
                    }
                    if (mopVar.d()) {
                        mopVar.j(10);
                    }
                }
                return new ad2(iF4, (byte) 5);
            }
            mopVar.j(i8 * 8);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    /* JADX WARN: Code duplicated, block: B:202:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    public static yjl L(byte[] bArr, int i2, int i3, zdk zdkVar) {
        int i4;
        int i5;
        int i6;
        int i7;
        int iF;
        int i8;
        int iF2;
        int i9;
        int i10;
        int iMax;
        int i11;
        int i12;
        int i13;
        int iF3;
        int iG;
        int i14;
        anc ancVar;
        ijc ijcVar;
        t6 t6VarI = I(new mop(bArr, i2, i3));
        mop mopVar = new mop(bArr, i2 + 2, i3);
        int i15 = 4;
        mopVar.j(4);
        int iE = mopVar.e(3);
        int i16 = t6VarI.b;
        boolean z = i16 != 0 && iE == 7;
        if (zdkVar != null) {
            sfg sfgVar = (sfg) zdkVar.b;
            if (sfgVar.isEmpty()) {
                i4 = 0;
            } else {
                i4 = ((vjl) sfgVar.get(Math.min(i16, sfgVar.size() - 1))).a;
            }
        } else {
            i4 = 0;
        }
        wjl wjlVarJ = null;
        if (!z) {
            mopVar.i();
            wjlVarJ = J(mopVar, true, iE, null);
        } else if (zdkVar != null) {
            tab tabVar = (tab) zdkVar.c;
            int[] iArr = (int[]) tabVar.c;
            sfg sfgVar2 = (sfg) tabVar.b;
            int i17 = iArr[i4];
            if (sfgVar2.size() > i17) {
                wjlVarJ = (wjl) sfgVar2.get(i17);
            }
        }
        mopVar.f();
        if (z) {
            int iE2 = mopVar.d() ? mopVar.e(8) : -1;
            if (zdkVar == null || (ijcVar = (ijc) zdkVar.d) == null) {
                iF = 0;
                iF2 = 0;
                i8 = 0;
                i10 = 0;
                i7 = 0;
                i9 = 0;
            } else {
                sfg sfgVar3 = (sfg) ijcVar.b;
                if (iE2 == -1) {
                    iE2 = ((int[]) ijcVar.c)[i4];
                }
                if (iE2 == -1 || sfgVar3.size() <= iE2) {
                    iF = 0;
                    iF2 = 0;
                    i8 = 0;
                    i10 = 0;
                    i7 = 0;
                    i9 = 0;
                } else {
                    xjl xjlVar = (xjl) sfgVar3.get(iE2);
                    int i18 = xjlVar.a;
                    i8 = xjlVar.d;
                    int i19 = xjlVar.e;
                    iF = xjlVar.b;
                    iF2 = xjlVar.c;
                    i7 = i19;
                    i9 = i7;
                    i10 = i8;
                }
            }
        } else {
            int iF4 = mopVar.f();
            if (iF4 == 3) {
                mopVar.i();
            }
            int iF5 = mopVar.f();
            int iF6 = mopVar.f();
            if (mopVar.d()) {
                int iF7 = mopVar.f();
                int iF8 = mopVar.f();
                int iF9 = mopVar.f();
                int iF10 = mopVar.f();
                i5 = iF5 - ((iF7 + iF8) * ((iF4 == 1 || iF4 == 2) ? 2 : 1));
                i6 = iF6 - ((iF9 + iF10) * (iF4 == 1 ? 2 : 1));
            } else {
                i5 = iF5;
                i6 = iF6;
            }
            i7 = i6;
            iF = mopVar.f();
            i8 = i5;
            iF2 = mopVar.f();
            i9 = iF6;
            i10 = iF5;
        }
        int iF11 = mopVar.f();
        if (z) {
            iMax = -1;
        } else {
            iMax = -1;
            for (int i20 = mopVar.d() ? 0 : iE; i20 <= iE; i20++) {
                mopVar.f();
                iMax = Math.max(mopVar.f(), iMax);
                mopVar.f();
            }
        }
        mopVar.f();
        mopVar.f();
        mopVar.f();
        mopVar.f();
        mopVar.f();
        mopVar.f();
        if (mopVar.d()) {
            int i21 = 6;
            if (z ? mopVar.d() : false) {
                mopVar.j(6);
            } else if (mopVar.d()) {
                int i22 = 0;
                while (i22 < i15) {
                    int i23 = 0;
                    while (i23 < i21) {
                        if (mopVar.d()) {
                            int iMin = Math.min(64, 1 << ((i22 << 1) + 4));
                            if (i22 > 1) {
                                mopVar.g();
                            }
                            for (int i24 = 0; i24 < iMin; i24++) {
                                mopVar.g();
                            }
                        } else {
                            mopVar.f();
                        }
                        i23 += i22 == 3 ? 3 : 1;
                        i21 = 6;
                    }
                    i22++;
                    i15 = 4;
                    i21 = 6;
                }
            }
        }
        mopVar.j(2);
        if (mopVar.d()) {
            mopVar.j(8);
            mopVar.f();
            mopVar.f();
            mopVar.i();
        }
        int iF12 = mopVar.f();
        int[] iArr2 = new int[0];
        int[] iArrCopyOf = new int[0];
        int i25 = 0;
        int iF13 = -1;
        int i26 = -1;
        while (i25 < iF12) {
            if (i25 == 0 || !mopVar.d()) {
                int iF14 = mopVar.f();
                iF13 = mopVar.f();
                int[] iArr3 = new int[iF14];
                int i27 = 0;
                while (i27 < iF14) {
                    iArr3[i27] = (i27 > 0 ? iArr3[i27 - 1] : 0) - (mopVar.f() + 1);
                    mopVar.i();
                    i27++;
                }
                int[] iArr4 = new int[iF13];
                int i28 = 0;
                while (i28 < iF13) {
                    iArr4[i28] = mopVar.f() + 1 + (i28 > 0 ? iArr4[i28 - 1] : 0);
                    mopVar.i();
                    i28++;
                }
                i26 = iF14;
                iArr2 = iArr3;
                iArrCopyOf = iArr4;
            } else {
                int i29 = i26 + iF13;
                int iF15 = (1 - ((mopVar.d() ? 1 : 0) * 2)) * (mopVar.f() + 1);
                int i30 = i29 + 1;
                boolean[] zArr = new boolean[i30];
                for (int i31 = 0; i31 <= i29; i31++) {
                    if (mopVar.d()) {
                        zArr[i31] = true;
                    } else {
                        zArr[i31] = mopVar.d();
                    }
                }
                int[] iArr5 = new int[i30];
                int[] iArr6 = new int[i30];
                int i32 = 0;
                for (int i33 = iF13 - 1; i33 >= 0; i33--) {
                    int i34 = iArrCopyOf[i33] + iF15;
                    if (i34 < 0 && zArr[i26 + i33]) {
                        iArr5[i32] = i34;
                        i32++;
                    }
                }
                if (iF15 < 0 && zArr[i29]) {
                    iArr5[i32] = iF15;
                    i32++;
                }
                int i35 = i32;
                int[] iArr7 = iArr2;
                for (int i36 = 0; i36 < i26; i36++) {
                    int i37 = iArr7[i36] + iF15;
                    if (i37 < 0 && zArr[i36]) {
                        iArr5[i35] = i37;
                        i35++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr5, i35);
                int i38 = 0;
                for (int i39 = i26 - 1; i39 >= 0; i39--) {
                    int i40 = iArr7[i39] + iF15;
                    if (i40 > 0 && zArr[i39]) {
                        iArr6[i38] = i40;
                        i38++;
                    }
                }
                if (iF15 > 0 && zArr[i29]) {
                    iArr6[i38] = iF15;
                    i38++;
                }
                int i41 = i35;
                int i42 = i38;
                for (int i43 = 0; i43 < iF13; i43++) {
                    int i44 = iArrCopyOf[i43] + iF15;
                    if (i44 > 0 && zArr[i26 + i43]) {
                        iArr6[i42] = i44;
                        i42++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr6, i42);
                iF13 = i42;
                i26 = i41;
                iArr2 = iArrCopyOf2;
            }
            i25++;
            iF12 = iF12;
            i4 = i4;
        }
        int i45 = i4;
        if (mopVar.d()) {
            int iF16 = mopVar.f();
            for (int i46 = 0; i46 < iF16; i46++) {
                mopVar.j(iF11 + 5);
            }
        }
        mopVar.j(2);
        float f2 = 1.0f;
        if (mopVar.d()) {
            if (mopVar.d()) {
                int iE3 = mopVar.e(8);
                if (iE3 == 255) {
                    int iE4 = mopVar.e(16);
                    int iE5 = mopVar.e(16);
                    if (iE4 != 0 && iE5 != 0) {
                        f2 = iE4 / iE5;
                    }
                } else if (iE3 < 17) {
                    f2 = l[iE3];
                } else {
                    cy3.q(iE3, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                }
            }
            if (mopVar.d()) {
                mopVar.i();
            }
            if (mopVar.d()) {
                mopVar.j(3);
                i14 = mopVar.d() ? 1 : 2;
                if (mopVar.d()) {
                    int iE6 = mopVar.e(8);
                    int iE7 = mopVar.e(8);
                    mopVar.j(8);
                    iF3 = xz4.f(iE6);
                    iG = xz4.g(iE7);
                } else {
                    iF3 = -1;
                    iG = -1;
                }
            } else if (zdkVar == null || (ancVar = (anc) zdkVar.e) == null) {
                iF3 = -1;
                iG = -1;
                i14 = -1;
            } else {
                sfg sfgVar4 = (sfg) ancVar.c;
                int i47 = ((int[]) ancVar.d)[i45];
                if (sfgVar4.size() > i47) {
                    zjl zjlVar = (zjl) sfgVar4.get(i47);
                    int i48 = zjlVar.a;
                    int i49 = zjlVar.b;
                    iG = zjlVar.c;
                    iF3 = i48;
                    i14 = i49;
                } else {
                    iF3 = -1;
                    iG = -1;
                    i14 = -1;
                }
            }
            if (mopVar.d()) {
                mopVar.f();
                mopVar.f();
            }
            mopVar.i();
            if (mopVar.d()) {
                i7 *= 2;
            }
            i11 = iF3;
            i13 = iG;
            i12 = i14;
        } else {
            i11 = -1;
            i12 = -1;
            i13 = -1;
        }
        return new yjl(iE, wjlVarJ, iF, iF2, i8, i7, i10, i9, f2, iMax, i11, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:473:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:62:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0122  */
    /* JADX WARN: Code duplicated, block: B:65:0x0128  */
    /* JADX WARN: Code duplicated, block: B:67:0x012e  */
    /* JADX WARN: Code duplicated, block: B:69:0x013b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0146  */
    /* JADX WARN: Code duplicated, block: B:74:0x014b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0153  */
    /* JADX WARN: Multi-variable type inference failed */
    public static zdk M(byte[] bArr, int i2, int i3) {
        int[] iArr;
        anc ancVar;
        int iE;
        int iE2;
        int iE3;
        int i4;
        cqs cqsVar;
        boolean[][] zArr;
        int i5;
        boolean[][] zArr2;
        int[] iArr2;
        int[] iArr3;
        int i6;
        boolean zD;
        int i7;
        int i8;
        int i9;
        boolean zD2;
        boolean zD3;
        int iF;
        int i10;
        int i11;
        int i12;
        boolean z;
        boolean z2;
        mop mopVar = new mop(bArr, i2, i3);
        I(mopVar);
        mopVar.j(4);
        boolean zD4 = mopVar.d();
        boolean zD5 = mopVar.d();
        int iE4 = mopVar.e(6);
        int i13 = iE4 + 1;
        int iE5 = mopVar.e(3);
        mopVar.j(17);
        wjl wjlVarJ = J(mopVar, true, iE5, null);
        for (int i14 = mopVar.d() ? 0 : iE5; i14 <= iE5; i14++) {
            mopVar.f();
            mopVar.f();
            mopVar.f();
        }
        int iE6 = mopVar.e(6);
        int iF2 = mopVar.f() + 1;
        int i15 = 6;
        tab tabVar = new tab(sfg.z(wjlVarJ), new int[1]);
        boolean z3 = i13 >= 2 && iF2 >= 2;
        boolean z4 = zD4 && zD5;
        int i16 = iE6 + 1;
        boolean z5 = i16 >= i13;
        if (!z3 || !z4 || !z5) {
            return new zdk((cqs) null, tabVar, (ijc) null, (anc) null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) cls, iF2, i16);
        int i17 = 1;
        int[] iArr5 = new int[iF2];
        int[] iArr6 = new int[iF2];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i18 = 1; i18 < iF2; i18++) {
            int i19 = 0;
            for (int i20 = 0; i20 <= iE6; i20++) {
                if (mopVar.d()) {
                    iArr4[i18][i19] = i20;
                    iArr6[i18] = i20;
                    i19++;
                }
                iArr5[i18] = i19;
            }
        }
        if (mopVar.d()) {
            mopVar.j(64);
            if (mopVar.d()) {
                mopVar.f();
            }
            int iF3 = mopVar.f();
            int i21 = 0;
            while (i21 < iF3) {
                mopVar.f();
                if (i21 == 0 || mopVar.d()) {
                    boolean zD6 = mopVar.d();
                    boolean zD7 = mopVar.d();
                    z2 = zD6;
                    z = zD7;
                    if (zD6 || zD7) {
                        zD = mopVar.d();
                        if (zD) {
                            mopVar.j(19);
                        }
                        mopVar.j(8);
                        if (zD) {
                            mopVar.j(4);
                        }
                        mopVar.j(15);
                        i8 = zD6;
                        i7 = zD7;
                    }
                    i9 = 0;
                    while (i9 <= iE5) {
                        zD2 = mopVar.d();
                        if (!zD2) {
                            zD2 = mopVar.d();
                        }
                        if (zD2) {
                            mopVar.f();
                            zD3 = false;
                        } else {
                            zD3 = mopVar.d();
                        }
                        if (zD3) {
                            iF = 0;
                        } else {
                            iF = mopVar.f();
                        }
                        int[][] iArr7 = iArr4;
                        i10 = i8 + i7;
                        int[] iArr8 = iArr6;
                        i11 = 0;
                        while (i11 < i10) {
                            int i22 = i10;
                            for (i12 = 0; i12 <= iF; i12++) {
                                mopVar.f();
                                mopVar.f();
                                if (zD) {
                                    mopVar.f();
                                    mopVar.f();
                                }
                                mopVar.i();
                            }
                            i11++;
                            i10 = i22;
                        }
                        i9++;
                        i21 = i21;
                        iArr4 = iArr7;
                        iArr6 = iArr8;
                    }
                    i21++;
                } else {
                    z2 = false;
                    z = false;
                }
                zD = false;
                i8 = z2;
                i7 = z;
                i9 = 0;
                while (i9 <= iE5) {
                    zD2 = mopVar.d();
                    if (!zD2) {
                        zD2 = mopVar.d();
                    }
                    if (zD2) {
                        mopVar.f();
                        zD3 = false;
                    } else {
                        zD3 = mopVar.d();
                    }
                    if (zD3) {
                        iF = mopVar.f();
                    } else {
                        iF = 0;
                    }
                    int[][] iArr9 = iArr4;
                    i10 = i8 + i7;
                    int[] iArr10 = iArr6;
                    i11 = 0;
                    while (i11 < i10) {
                        int i23 = i10;
                        while (i12 <= iF) {
                            mopVar.f();
                            mopVar.f();
                            if (zD) {
                                mopVar.f();
                                mopVar.f();
                            }
                            mopVar.i();
                        }
                        i11++;
                        i10 = i23;
                    }
                    i9++;
                    i21 = i21;
                    iArr4 = iArr9;
                    iArr6 = iArr10;
                }
                i21++;
            }
        }
        int[][] iArr11 = iArr4;
        int[] iArr12 = iArr6;
        if (!mopVar.d()) {
            return new zdk((cqs) null, tabVar, (ijc) null, (anc) null);
        }
        int i24 = mopVar.d;
        if (i24 > 0) {
            mopVar.j(8 - i24);
        }
        wjl wjlVarJ2 = J(mopVar, false, iE5, wjlVarJ);
        boolean zD8 = mopVar.d();
        boolean[] zArr3 = new boolean[16];
        int i25 = 0;
        for (int i26 = 0; i26 < 16; i26++) {
            boolean zD9 = mopVar.d();
            zArr3[i26] = zD9;
            if (zD9) {
                i25++;
            }
        }
        if (i25 == 0 || !zArr3[1]) {
            return new zdk((cqs) null, tabVar, (ijc) null, (anc) null);
        }
        int[] iArr13 = new int[i25];
        for (int i27 = 0; i27 < i25 - (zD8 ? 1 : 0); i27++) {
            iArr13[i27] = mopVar.e(3);
        }
        int[] iArr14 = new int[i25 + 1];
        if (zD8) {
            int i28 = 1;
            while (i28 < i25) {
                int[] iArr15 = iArr14;
                for (int i29 = 0; i29 < i28; i29++) {
                    iArr15[i28] = iArr13[i29] + 1 + iArr15[i28];
                }
                i28++;
                iArr14 = iArr15;
            }
            iArr = iArr14;
            iArr[i25] = 6;
        } else {
            iArr = iArr14;
        }
        int[][] iArr16 = (int[][]) Array.newInstance((Class<?>) cls, i13, i25);
        int[] iArr17 = new int[i13];
        iArr17[0] = 0;
        boolean zD10 = mopVar.d();
        int i30 = 1;
        while (i30 < i13) {
            if (zD10) {
                i6 = i30;
                iArr17[i6] = mopVar.e(i15);
            } else {
                i6 = i30;
                iArr17[i6] = i6;
            }
            if (zD8) {
                int i31 = 0;
                while (i31 < i25) {
                    int i32 = i31 + 1;
                    iArr16[i6][i31] = (iArr17[i6] & ((1 << iArr[i32]) - 1)) >> iArr[i31];
                    i31 = i32;
                }
            } else {
                int i33 = 0;
                while (i33 < i25) {
                    int i34 = i33;
                    iArr16[i6][i34] = mopVar.e(iArr13[i33] + 1);
                    i33 = i34 + 1;
                }
            }
            i30 = i6 + 1;
            i15 = 6;
        }
        int[] iArr18 = new int[i16];
        int i35 = 1;
        int i36 = 0;
        while (i36 < i13) {
            iArr18[iArr17[i36]] = -1;
            int[] iArr19 = iArr18;
            int i37 = 0;
            int i38 = 0;
            while (i37 < 16) {
                if (zArr3[i37]) {
                    if (i37 == i17) {
                        iArr19[iArr17[i36]] = iArr16[i36][i38];
                    }
                    i38++;
                }
                i37++;
                i17 = 1;
            }
            if (i36 > 0) {
                int i39 = 0;
                while (true) {
                    if (i39 >= i36) {
                        i35++;
                        break;
                    }
                    int i40 = i39;
                    if (iArr19[iArr17[i36]] == iArr19[iArr17[i39]]) {
                        break;
                    }
                    i39 = i40 + 1;
                }
            }
            i36++;
            iArr18 = iArr19;
            i17 = 1;
        }
        int[] iArr20 = iArr18;
        int iE7 = mopVar.e(4);
        if (i35 < 2 || iE7 == 0) {
            return new zdk((cqs) null, tabVar, (ijc) null, (anc) null);
        }
        int[] iArr21 = new int[i35];
        for (int i41 = 0; i41 < i35; i41++) {
            iArr21[i41] = mopVar.e(iE7);
        }
        int[] iArr22 = new int[i16];
        for (int i42 = 0; i42 < i13; i42++) {
            iArr22[Math.min(iArr17[i42], iE6)] = i42;
        }
        nfg nfgVarS = sfg.s();
        int i43 = 0;
        while (i43 <= iE6) {
            int[] iArr23 = iArr22;
            int i44 = i35;
            int iMin = Math.min(iArr20[i43], i44 - 1);
            nfgVarS.b(new vjl(iArr23[i43], iMin >= 0 ? iArr21[iMin] : -1));
            i43++;
            iArr22 = iArr23;
            iArr17 = iArr17;
            i35 = i44;
        }
        int[] iArr24 = iArr17;
        cqs cqsVarG = nfgVarS.g();
        if (((vjl) cqsVarG.get(0)).b == -1) {
            return new zdk((cqs) null, tabVar, (ijc) null, (anc) null);
        }
        int i45 = 1;
        while (true) {
            if (i45 > iE6) {
                i45 = -1;
                break;
            }
            if (((vjl) cqsVarG.get(i45)).b != -1) {
                break;
            }
            i45++;
        }
        if (i45 == -1) {
            return new zdk((cqs) null, tabVar, (ijc) null, (anc) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i13, i13);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i13, i13);
        for (int i46 = 1; i46 < i13; i46++) {
            for (int i47 = 0; i47 < i46; i47++) {
                boolean[] zArr6 = zArr4[i46];
                boolean[] zArr7 = zArr5[i46];
                boolean zD11 = mopVar.d();
                zArr7[i47] = zD11;
                zArr6[i47] = zD11;
            }
        }
        for (int i48 = 1; i48 < i13; i48++) {
            int i49 = 0;
            while (i49 < iE4) {
                boolean[][] zArr8 = zArr4;
                for (int i50 = 0; i50 < i48; i50++) {
                    boolean[] zArr9 = zArr5[i48];
                    if (zArr9[i50] && zArr5[i50][i49]) {
                        zArr9[i49] = true;
                        break;
                    }
                }
                i49++;
                zArr4 = zArr8;
            }
        }
        boolean[][] zArr10 = zArr4;
        int[] iArr25 = new int[i16];
        for (int i51 = 0; i51 < i13; i51++) {
            int i52 = 0;
            for (int i53 = 0; i53 < i51; i53++) {
                i52 += zArr10[i51][i53] ? 1 : 0;
            }
            iArr25[iArr24[i51]] = i52;
        }
        int i54 = 0;
        for (int i55 = 0; i55 < i13; i55++) {
            if (iArr25[iArr24[i55]] == 0) {
                i54++;
            }
        }
        if (i54 > 1) {
            return new zdk((cqs) null, tabVar, (ijc) null, (anc) null);
        }
        int[] iArr26 = new int[i13];
        int[] iArr27 = new int[iF2];
        if (mopVar.d()) {
            int i56 = 0;
            while (i56 < i13) {
                int i57 = i56;
                iArr26[i57] = mopVar.e(3);
                i56 = i57 + 1;
            }
        } else {
            Arrays.fill(iArr26, 0, i13, iE5);
        }
        int i58 = 0;
        while (i58 < iF2) {
            int i59 = i58;
            boolean[][] zArr11 = zArr5;
            int[] iArr28 = iArr26;
            int iMax = 0;
            for (int i60 = 0; i60 < iArr5[i59]; i60++) {
                iMax = Math.max(iMax, iArr28[((vjl) cqsVarG.get(iArr11[i59][i60])).a]);
            }
            iArr27[i59] = iMax + 1;
            i58 = i59 + 1;
            zArr5 = zArr11;
            iArr26 = iArr28;
        }
        boolean[][] zArr12 = zArr5;
        if (mopVar.d()) {
            int i61 = 0;
            while (i61 < iE4) {
                int i62 = i61 + 1;
                int i63 = i62;
                while (i63 < i13) {
                    if (zArr10[i63][i61]) {
                        mopVar.j(3);
                    }
                    i63++;
                    iE4 = iE4;
                }
                i61 = i62;
            }
        }
        mopVar.i();
        int iF4 = mopVar.f() + 1;
        nfg nfgVarS2 = sfg.s();
        nfgVarS2.b(wjlVarJ);
        if (iF4 > 1) {
            nfgVarS2.b(wjlVarJ2);
            for (int i64 = 2; i64 < iF4; i64++) {
                wjlVarJ2 = J(mopVar, mopVar.d(), iE5, wjlVarJ2);
                nfgVarS2.b(wjlVarJ2);
            }
        }
        cqs cqsVarG2 = nfgVarS2.g();
        int iF5 = mopVar.f() + iF2;
        if (iF5 > iF2) {
            return new zdk((cqs) null, tabVar, (ijc) null, (anc) null);
        }
        int iE8 = mopVar.e(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iF5, i16);
        int[] iArr29 = new int[iF5];
        int i65 = 0;
        int[] iArr30 = new int[iF5];
        int i66 = 0;
        while (i66 < iF2) {
            iArr29[i66] = i65;
            iArr30[i66] = iArr12[i66];
            if (iE8 == 0) {
                i5 = i66;
                zArr2 = zArr13;
                iArr2 = iArr29;
                iArr3 = iArr27;
                Arrays.fill(zArr13[i5], i65, iArr5[i5], true);
                iArr2[i5] = iArr5[i5];
            } else {
                i5 = i66;
                zArr2 = zArr13;
                iArr2 = iArr29;
                iArr3 = iArr27;
                if (iE8 == 1) {
                    int i67 = iArr12[i5];
                    for (int i68 = 0; i68 < iArr5[i5]; i68++) {
                        zArr2[i5][i68] = iArr11[i5][i68] == i67;
                    }
                    iArr2[i5] = 1;
                } else {
                    i65 = 0;
                    zArr2[0][0] = true;
                    iArr2[0] = 1;
                }
                i66 = i5 + 1;
                zArr13 = zArr2;
                iArr29 = iArr2;
                iArr27 = iArr3;
            }
            i65 = 0;
            i66 = i5 + 1;
            zArr13 = zArr2;
            iArr29 = iArr2;
            iArr27 = iArr3;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr31 = iArr29;
        int[] iArr32 = iArr27;
        int[] iArr33 = new int[i16];
        int i69 = 2;
        int[] iArr34 = new int[2];
        iArr34[1] = i16;
        iArr34[i65] = iF5;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr34);
        int i70 = 1;
        int i71 = 0;
        while (i70 < iF5) {
            if (iE8 == i69) {
                for (int i72 = 0; i72 < iArr5[i70]; i72++) {
                    zArr14[i70][i72] = mopVar.d();
                    int i73 = iArr31[i70];
                    boolean z6 = zArr14[i70][i72];
                    iArr31[i70] = i73 + (z6 ? 1 : 0);
                    if (z6) {
                        iArr30[i70] = iArr11[i70][i72];
                    }
                }
            }
            if (i71 == 0) {
                i4 = 0;
                if (iArr11[i70][0] == 0 && zArr14[i70][0]) {
                    for (int i74 = 1; i74 < iArr5[i70]; i74++) {
                        if (iArr11[i70][i74] == i45 && zArr14[i70][i45]) {
                            i71 = i70;
                        }
                    }
                }
            } else {
                i4 = 0;
            }
            int i75 = i4;
            while (i75 < iArr5[i70]) {
                if (iF4 > 1) {
                    zArr15[i70][i75] = zArr14[i70][i75];
                    cqsVar = cqsVarG2;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int iC = ol9.c(iF4);
                    if (!zArr[i70][i75]) {
                        int i76 = ((vjl) cqsVarG.get(iArr11[i70][i75])).a;
                        int i77 = i4;
                        while (i77 < i75) {
                            int i78 = i77;
                            if (zArr12[i76][((vjl) cqsVarG.get(iArr11[i70][i78])).a]) {
                                zArr[i70][i75] = true;
                                break;
                            }
                            i77 = i78 + 1;
                        }
                    }
                    if (zArr[i70][i75]) {
                        if (i71 <= 0 || i70 != i71) {
                            mopVar.j(iC);
                        } else {
                            iArr33[i75] = mopVar.e(iC);
                        }
                    }
                } else {
                    cqsVar = cqsVarG2;
                    zArr = zArr15;
                }
                i75++;
                cqsVarG2 = cqsVar;
                zArr15 = zArr;
            }
            cqs cqsVar2 = cqsVarG2;
            boolean[][] zArr16 = zArr15;
            if (iArr31[i70] == 1 && iArr25[iArr30[i70]] > 0) {
                mopVar.i();
            }
            i70++;
            cqsVarG2 = cqsVar2;
            zArr15 = zArr16;
            i69 = 2;
        }
        cqs cqsVar3 = cqsVarG2;
        boolean[][] zArr17 = zArr15;
        if (i71 == 0) {
            return new zdk((cqs) null, tabVar, (ijc) null, (anc) null);
        }
        int iF6 = mopVar.f();
        int i79 = iF6 + 1;
        nfg nfgVarT = sfg.t(i79);
        int[] iArr35 = new int[i13];
        for (int i80 = 0; i80 < i79; i80++) {
            int iE9 = mopVar.e(16);
            int iE10 = mopVar.e(16);
            if (mopVar.d()) {
                iE = mopVar.e(2);
                if (iE == 3) {
                    mopVar.i();
                }
                iE2 = mopVar.e(4);
                iE3 = mopVar.e(4);
            } else {
                iE = 0;
                iE2 = 0;
                iE3 = 0;
            }
            if (mopVar.d()) {
                int iF7 = mopVar.f();
                int iF8 = mopVar.f();
                int iF9 = mopVar.f();
                int iF10 = mopVar.f();
                iE9 -= (iF7 + iF8) * ((iE == 1 || iE == 2) ? 2 : 1);
                iE10 -= (iF9 + iF10) * (iE == 1 ? 2 : 1);
            }
            nfgVarT.b(new xjl(iE, iE2, iE3, iE9, iE10));
        }
        if (i79 <= 1 || !mopVar.d()) {
            for (int i81 = 1; i81 < i13; i81++) {
                iArr35[i81] = Math.min(i81, iF6);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int iC2 = ol9.c(i79);
            for (int i82 = 1; i82 < i13; i82++) {
                iArr35[i82] = mopVar.e(iC2);
            }
        }
        cqs cqsVarG3 = nfgVarT.g();
        ijc ijcVar = new ijc();
        ijcVar.b = sfg.u(cqsVarG3);
        ijcVar.c = iArr35;
        mopVar.j(2);
        for (int i83 = 1; i83 < i13; i83++) {
            if (iArr25[iArr24[i83]] == 0) {
                mopVar.i();
            }
        }
        for (int i84 = 1; i84 < iF5; i84++) {
            boolean zD12 = mopVar.d();
            int i85 = 0;
            while (i85 < iArr32[i84]) {
                if ((i85 <= 0 || !zD12) ? i85 == 0 : mopVar.d()) {
                    for (int i86 = 0; i86 < iArr5[i84]; i86++) {
                        if (zArr17[i84][i86]) {
                            mopVar.f();
                        }
                    }
                    mopVar.f();
                    mopVar.f();
                }
                i85++;
            }
        }
        int iF11 = mopVar.f() + 2;
        if (mopVar.d()) {
            mopVar.j(iF11);
        } else {
            for (int i87 = 1; i87 < i13; i87++) {
                for (int i88 = 0; i88 < i87; i88++) {
                    if (zArr10[i87][i88]) {
                        mopVar.j(iF11);
                    }
                }
            }
        }
        int iF12 = mopVar.f();
        for (int i89 = 1; i89 <= iF12; i89++) {
            mopVar.j(8);
        }
        if (mopVar.d()) {
            int i90 = mopVar.d;
            if (i90 > 0) {
                mopVar.j(8 - i90);
            }
            if (!mopVar.d() ? mopVar.d() : true) {
                mopVar.i();
            }
            boolean zD13 = mopVar.d();
            boolean zD14 = mopVar.d();
            if (zD13 || zD14) {
                for (int i91 = 0; i91 < iF2; i91++) {
                    for (int i92 = 0; i92 < iArr32[i91]; i92++) {
                        boolean zD15 = zD13 ? mopVar.d() : false;
                        boolean zD16 = zD14 ? mopVar.d() : false;
                        if (zD15) {
                            mopVar.j(32);
                        }
                        if (zD16) {
                            mopVar.j(18);
                        }
                    }
                }
            }
            boolean zD17 = mopVar.d();
            int iE11 = zD17 ? mopVar.e(4) + 1 : i13;
            nfg nfgVarT2 = sfg.t(iE11);
            int[] iArr36 = new int[i13];
            for (int i93 = 0; i93 < iE11; i93++) {
                mopVar.j(3);
                int i94 = mopVar.d() ? 1 : 2;
                int iF13 = xz4.f(mopVar.e(8));
                int iG = xz4.g(mopVar.e(8));
                mopVar.j(8);
                nfgVarT2.b(new zjl(iF13, i94, iG));
            }
            if (zD17 && iE11 > 1) {
                for (int i95 = 0; i95 < i13; i95++) {
                    iArr36[i95] = mopVar.e(4);
                }
            }
            ancVar = new anc(nfgVarT2.g(), iArr36);
        } else {
            ancVar = null;
        }
        return new zdk(cqsVarG, new tab(cqsVar3, iArr33), ijcVar, ancVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ae A[PHI: r19
  0x01ae: PHI (r19v6 float) = (r19v3 float), (r19v9 float), (r19v3 float), (r19v3 float), (r19v10 float) binds: [B:94:0x0190, B:104:0x01b5, B:98:0x01a6, B:99:0x01a8, B:100:0x01aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:102:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:113:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:114:0x01de  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:122:0x0208  */
    /* JADX WARN: Code duplicated, block: B:125:0x0214  */
    /* JADX WARN: Code duplicated, block: B:128:0x021f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0228  */
    /* JADX WARN: Code duplicated, block: B:134:0x022f  */
    /* JADX WARN: Code duplicated, block: B:137:0x023b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0261  */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x012e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:67:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:69:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:0x014f  */
    /* JADX WARN: Code duplicated, block: B:93:0x018c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0192  */
    /* JADX WARN: Code duplicated, block: B:97:0x019c  */
    public static bkl N(byte[] bArr, int i2, int i3) {
        int iF;
        int iF2;
        int i4;
        boolean z;
        int i5;
        int iF3;
        boolean z2;
        boolean zD;
        int i6;
        int i7;
        int i8;
        int iF4;
        int iF5;
        float f2;
        int i9;
        int i10;
        int i11;
        float f3;
        int i12;
        int i13;
        int iG;
        boolean zD2;
        boolean zD3;
        int iE;
        int iE2;
        int iE3;
        int i14;
        int i15;
        mop mopVar = new mop(bArr, i2 + 1, i3);
        int iE4 = mopVar.e(8);
        int iE5 = mopVar.e(8);
        int iE6 = mopVar.e(8);
        int iF6 = mopVar.f();
        if (iE4 == 100 || iE4 == 110 || iE4 == 122 || iE4 == 244 || iE4 == 44 || iE4 == 83 || iE4 == 86 || iE4 == 118 || iE4 == 128 || iE4 == 138) {
            iF = mopVar.f();
            boolean zD4 = iF == 3 ? mopVar.d() : false;
            int iF7 = mopVar.f();
            iF2 = mopVar.f();
            mopVar.i();
            if (mopVar.d()) {
                int i16 = iF != 3 ? 8 : 12;
                i4 = 16;
                int i17 = 0;
                while (i17 < i16) {
                    if (mopVar.d()) {
                        int i18 = i17 < 6 ? 16 : 64;
                        int iG2 = 8;
                        int i19 = 8;
                        for (int i20 = 0; i20 < i18; i20++) {
                            if (iG2 != 0) {
                                iG2 = ((mopVar.g() + i19) + 256) % 256;
                            }
                            if (iG2 != 0) {
                                i19 = iG2;
                            }
                        }
                    }
                    i17++;
                }
            } else {
                i4 = 16;
            }
            z = zD4;
            i5 = iF7;
        } else {
            iF = 1;
            i4 = 16;
            i5 = 0;
            z = false;
            iF2 = 0;
        }
        int iF8 = mopVar.f() + 4;
        int iF9 = mopVar.f();
        if (iF9 != 0) {
            if (iF9 == 1) {
                boolean zD5 = mopVar.d();
                mopVar.g();
                mopVar.g();
                iE4 = iE4;
                long jF = mopVar.f();
                iF9 = iF9;
                for (int i21 = 0; i21 < jF; i21++) {
                    mopVar.f();
                }
                iF2 = iF2;
                z2 = zD5;
                iF3 = 0;
            } else {
                iF3 = 0;
            }
            mopVar.f();
            mopVar.i();
            int iF10 = mopVar.f() + 1;
            int iF11 = mopVar.f() + 1;
            zD = mopVar.d();
            i6 = 2 - (zD ? 1 : 0);
            int i22 = iF11 * i6;
            if (!zD) {
                mopVar.i();
            }
            mopVar.i();
            i7 = iF10 * 16;
            i8 = i22 * 16;
            if (mopVar.d()) {
                int iF12 = mopVar.f();
                int iF13 = mopVar.f();
                int iF14 = mopVar.f();
                int iF15 = mopVar.f();
                if (iF == 0) {
                    i14 = 1;
                } else {
                    if (iF == 3) {
                        i14 = 1;
                    } else {
                        i14 = 2;
                    }
                    if (iF == 1) {
                        i15 = 2;
                    } else {
                        i15 = 1;
                    }
                    i6 *= i15;
                }
                i7 -= (iF12 + iF13) * i14;
                i8 -= (iF14 + iF15) * i6;
            }
            int i23 = i8;
            int i24 = i7;
            int i25 = iE4;
            iF4 = ((i25 != 44 || i25 == 86 || i25 == 100 || i25 == 110 || i25 == 122 || i25 == 244) && (iE5 & 16) != 0) ? 0 : i4;
            iF5 = -1;
            f2 = 1.0f;
            if (mopVar.d()) {
                if (!mopVar.d()) {
                    iE = mopVar.e(8);
                    if (iE == 255) {
                        int i26 = i4;
                        iE2 = mopVar.e(i26);
                        iE3 = mopVar.e(i26);
                        if (iE2 != 0 && iE3 != 0) {
                            f2 = iE2 / iE3;
                        }
                    } else if (iE < 17) {
                        f2 = l[iE];
                    } else {
                        cy3.q(iE, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                    }
                }
                if (mopVar.d()) {
                    mopVar.i();
                }
                if (mopVar.d()) {
                    mopVar.j(3);
                    if (mopVar.d()) {
                        i13 = 1;
                    } else {
                        i13 = 2;
                    }
                    if (mopVar.d()) {
                        int iE7 = mopVar.e(8);
                        int iE8 = mopVar.e(8);
                        mopVar.j(8);
                        iF5 = xz4.f(iE7);
                        iG = xz4.g(iE8);
                    } else {
                        iG = -1;
                    }
                } else {
                    i13 = -1;
                    iG = -1;
                }
                if (mopVar.d()) {
                    mopVar.f();
                    mopVar.f();
                }
                if (mopVar.d()) {
                    mopVar.j(65);
                }
                zD2 = mopVar.d();
                if (zD2) {
                    Q(mopVar);
                }
                zD3 = mopVar.d();
                if (zD3) {
                    Q(mopVar);
                }
                if (zD2 || zD3) {
                    mopVar.i();
                }
                mopVar.i();
                if (mopVar.d()) {
                    mopVar.i();
                    mopVar.f();
                    mopVar.f();
                    mopVar.f();
                    mopVar.f();
                    iF4 = mopVar.f();
                    mopVar.f();
                }
                f3 = f2;
                i12 = iF5;
                i10 = i13;
                i11 = iG;
                i9 = iF4;
            } else {
                iF8 = iF8;
                i9 = iF4;
                i10 = -1;
                i11 = -1;
                f3 = 1.0f;
                i12 = -1;
            }
            return new bkl(i25, iE5, iE6, iF6, i24, i23, f3, i5, iF2, z, zD, iF8, iF9, iF3, z2, i12, i10, i11, i9);
        }
        iF3 = mopVar.f() + 4;
        z2 = false;
        mopVar.f();
        mopVar.i();
        int iF16 = mopVar.f() + 1;
        int iF17 = mopVar.f() + 1;
        zD = mopVar.d();
        i6 = 2 - (zD ? 1 : 0);
        int i27 = iF17 * i6;
        if (!zD) {
            mopVar.i();
        }
        mopVar.i();
        i7 = iF16 * 16;
        i8 = i27 * 16;
        if (mopVar.d()) {
            int iF18 = mopVar.f();
            int iF19 = mopVar.f();
            int iF110 = mopVar.f();
            int iF111 = mopVar.f();
            if (iF == 0) {
                i14 = 1;
            } else {
                if (iF == 3) {
                    i14 = 1;
                } else {
                    i14 = 2;
                }
                if (iF == 1) {
                    i15 = 2;
                } else {
                    i15 = 1;
                }
                i6 *= i15;
            }
            i7 -= (iF18 + iF19) * i14;
            i8 -= (iF110 + iF111) * i6;
        }
        int i28 = i8;
        int i29 = i7;
        int i210 = iE4;
        if (i210 != 44) {
        }
        iF5 = -1;
        f2 = 1.0f;
        if (mopVar.d()) {
            if (!mopVar.d()) {
                iE = mopVar.e(8);
                if (iE == 255) {
                    int i211 = i4;
                    iE2 = mopVar.e(i211);
                    iE3 = mopVar.e(i211);
                    if (iE2 != 0) {
                        f2 = iE2 / iE3;
                    }
                } else if (iE < 17) {
                    f2 = l[iE];
                } else {
                    cy3.q(iE, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                }
            }
            if (mopVar.d()) {
                mopVar.i();
            }
            if (mopVar.d()) {
                mopVar.j(3);
                if (mopVar.d()) {
                    i13 = 1;
                } else {
                    i13 = 2;
                }
                if (mopVar.d()) {
                    int iE9 = mopVar.e(8);
                    int iE10 = mopVar.e(8);
                    mopVar.j(8);
                    iF5 = xz4.f(iE9);
                    iG = xz4.g(iE10);
                } else {
                    iG = -1;
                }
            } else {
                i13 = -1;
                iG = -1;
            }
            if (mopVar.d()) {
                mopVar.f();
                mopVar.f();
            }
            if (mopVar.d()) {
                mopVar.j(65);
            }
            zD2 = mopVar.d();
            if (zD2) {
                Q(mopVar);
            }
            zD3 = mopVar.d();
            if (zD3) {
                Q(mopVar);
            }
            if (zD2) {
                mopVar.i();
            } else {
                mopVar.i();
            }
            mopVar.i();
            if (mopVar.d()) {
                mopVar.i();
                mopVar.f();
                mopVar.f();
                mopVar.f();
                mopVar.f();
                iF4 = mopVar.f();
                mopVar.f();
            }
            f3 = f2;
            i12 = iF5;
            i10 = i13;
            i11 = iG;
            i9 = iF4;
        } else {
            iF8 = iF8;
            i9 = iF4;
            i10 = -1;
            i11 = -1;
            f3 = 1.0f;
            i12 = -1;
        }
        return new bkl(i210, iE5, iE6, iF6, i29, i28, f3, i5, iF2, z, zD, iF8, iF9, iF3, z2, i12, i10, i11, i9);
    }

    public static String P(int i2) {
        if (i2 != -1) {
            return i2 != 0 ? String.valueOf(i2) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    public static void Q(mop mopVar) {
        int iF = mopVar.f() + 1;
        mopVar.j(8);
        for (int i2 = 0; i2 < iF; i2++) {
            mopVar.f();
            mopVar.f();
            mopVar.i();
        }
        mopVar.j(20);
    }

    public static final ArrayList R(List list) {
        list.getClass();
        List list2 = list;
        ArrayList<String> arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.r0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            bge.Companion.getClass();
            bge bgeVarA = see.a(str);
            if (bgeVarA != null) {
                arrayList2.add(bgeVarA);
            }
        }
        return arrayList2;
    }

    public static final Feature S(x8k x8kVar) {
        x8kVar.getClass();
        Feature featureFromGeometry = Feature.fromGeometry(tsi.R(x8kVar.b()), (JsonObject) null, "id-" + x8kVar.g().name() + "-" + x8kVar.c());
        featureFromGeometry.addStringProperty(p9d.Id.getKey(), String.valueOf(x8kVar.c()));
        featureFromGeometry.addNumberProperty(p9d.Priority.getKey(), Double.valueOf(-x8kVar.e));
        featureFromGeometry.addBooleanProperty(p9d.Selected.getKey(), Boolean.valueOf(x8kVar.e()));
        featureFromGeometry.addStringProperty(p9d.MapPinType.getKey(), x8kVar.g().name());
        for (Map.Entry entry : x8kVar.d().entrySet()) {
            featureFromGeometry.addNumberProperty((String) entry.getKey(), (Number) entry.getValue());
        }
        for (Map.Entry entry2 : x8kVar.f().entrySet()) {
            featureFromGeometry.addStringProperty((String) entry2.getKey(), (String) entry2.getValue());
        }
        for (Map.Entry entry3 : x8kVar.a().entrySet()) {
            featureFromGeometry.addBooleanProperty((String) entry3.getKey(), (Boolean) entry3.getValue());
        }
        return featureFromGeometry;
    }

    public static String T(int i2) {
        return d6e.h(i2, "SortOrder(value=", ")");
    }

    public static int U(int i2, byte[] bArr) {
        int i3;
        synchronized (m) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                while (true) {
                    if (i4 >= i2 - 2) {
                        i4 = i2;
                        break;
                    }
                    try {
                        if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 3) {
                            break;
                        }
                        i4++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i4 < i2) {
                    int[] iArrCopyOf = n;
                    if (iArrCopyOf.length <= i5) {
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                        n = iArrCopyOf;
                    }
                    iArrCopyOf[i5] = i4;
                    i4 += 3;
                    i5++;
                }
            }
            i3 = i2 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = n[i8] - i7;
                System.arraycopy(bArr, i7, bArr, i6, i9);
                int i10 = i6 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i6 = i10 + 2;
                bArr[i11] = 0;
                i7 += i9 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i6, i3 - i6);
        }
        return i3;
    }

    public static final Exception V(String str, FileNotFoundException fileNotFoundException) {
        int i2;
        boolean zEquals = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            method.getClass();
            try {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.getClass();
                Process.myUserHandle().writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                i2 = parcelObtain.readInt();
            } catch (Throwable unused) {
                Log.d("DirectBootExceptionUtil", "Error when reading current user id. Selected default user id `0`.");
                i2 = 0;
            }
            Object objInvoke = method.invoke(null, "sys.user." + i2 + ".ce_available", "false");
            objInvoke.getClass();
            zEquals = ((String) objInvoke).equals("true");
        } catch (Throwable th) {
            lza.a(fileNotFoundException, th);
        }
        if (zEquals || str == null) {
            return fileNotFoundException;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return fileNotFoundException;
        } catch (IOException unused2) {
            return new DirectBootUsageException(fileNotFoundException);
        } finally {
            file.delete();
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0049 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:16:0x0017, B:18:0x001b, B:21:0x0028, B:23:0x002e, B:30:0x0049, B:32:0x004d, B:33:0x004f, B:27:0x003a), top: B:39:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x004d A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:16:0x0017, B:18:0x001b, B:21:0x0028, B:23:0x002e, B:30:0x0049, B:32:0x004d, B:33:0x004f, B:27:0x003a), top: B:39:0x0009, inners: #0 }] */
    public static boolean W(Context context) {
        boolean z = true;
        if (b) {
            return true;
        }
        synchronized (kf60.class) {
            try {
                if (b) {
                    return true;
                }
                int i2 = 1;
                while (true) {
                    if (i2 <= 2) {
                        UserManager userManager = a;
                        if (userManager == null) {
                            userManager = (UserManager) context.getSystemService(UserManager.class);
                            a = userManager;
                        }
                        if (userManager != null) {
                            try {
                                if (!userManager.isUserUnlocked() && userManager.isUserRunning(Process.myUserHandle())) {
                                }
                                if (z) {
                                    a = null;
                                }
                            } catch (NullPointerException e2) {
                                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e2);
                                a = null;
                                i2++;
                            }
                        }
                        if (z) {
                            b = z;
                        }
                        return z;
                    }
                    z = false;
                    if (z) {
                        a = null;
                    }
                    if (z) {
                        b = z;
                    }
                    return z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int X(int i2, int i3) {
        int i4;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || (i4 = i3 >> 1) >= 19) {
            return -1;
        }
        int i5 = p[i2];
        if (i5 == 44100) {
            int i6 = t[i4] + (i3 & 1);
            return i6 + i6;
        }
        int i7 = s[i4];
        return i5 == 32000 ? i7 * 6 : i7 * 4;
    }

    public static final void a(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1188592986);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new aj(function0, (byte) 2);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(o7lVar, false, null, null, (Function0) objO0, 15);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj.p.g(new k8g(new w8g(R.drawable.ic_denali_plus)), "Add", phw.d(l7l.b, 0.5f), null, null, wceVar, 432, 24);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i2, (byte) 3);
        }
    }

    public static final void b(ud4 ud4Var, rk5 rk5Var, int i2) {
        int i3;
        int i4;
        int i5;
        ud4Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1602602592);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? wceVar.h(ud4Var) : wceVar.j(ud4Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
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
            o7l o7lVarB = phd.b(1.0f, phw.e(l7lVar, 1.0f), true);
            h42 h42Var = al6.b;
            idu iduVarA = hdu.a(h42Var, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarB);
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
            String str = ud4Var.f;
            String str2 = ud4Var.e;
            int i6 = ud4Var.i;
            int i7 = ud4Var.g;
            wv7.c(0, wceVar, null, str);
            zfx.b.getClass();
            float f2 = y29.A;
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            o7l o7lVarV = phw.v(l7lVar, 3);
            float f3 = y29.D;
            o7l o7lVarH0 = ut3.H0(o7lVarV, f3, 0.0f, 2);
            x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarH0);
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
            j62.s(ud4Var.k, wceVar, 0);
            vlf vlfVar = vlf.u;
            vlfVar.y(dpy.f(ud4Var.b), null, null, null, riy.Size100, null, null, 0, 1, null, wceVar, 100687872, 0, 750);
            vlfVar.t(dpy.f(ud4Var.c), uiy.Size100, null, false, null, null, null, null, null, null, 2, 2, null, 0, wceVar, 48, 432, 26620);
            nn1.d(ud4Var.j, ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), wceVar, 0);
            wceVar.w(true);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.z;
            m8g m8gVar = m8g.Small;
            ja3 ja3Var = jy9.m;
            ofjVar.o(bx8Var, null, new tf20(ja3Var), m8gVar, null, wceVar, 3120, 16);
            wceVar.w(true);
            d3j.i(ud4Var.h, ut3.J0(l7lVar, 0.0f, y29.E, 0.0f, y29.C, 5), wceVar, 0, 0);
            idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            if (1 > i6 || i6 > i7) {
                i4 = i7;
                i5 = i6;
                wceVar.F0(1458049265);
                wceVar.w(false);
            } else {
                wceVar.F0(1457729779);
                i5 = i6;
                i4 = i7;
                ofjVar.h(bx8.s, null, ut3.J0(l7lVar, 0.0f, 0.0f, f2, 0.0f, 11), m8g.ExtraSmall, o29.d, wceVar, 3120, 0);
                wceVar.w(false);
            }
            apy apyVar = new apy(i4 + "/" + i5 + ServerSentEventKt.SPACE + ud4Var.d);
            uiy uiyVar = uiy.Size50;
            o29 o29Var = o29.d;
            vlfVar.t(apyVar, uiyVar, new uvh(1.0f, true), false, null, null, null, o29Var, null, null, 0, 0, null, 0, wceVar, 48, 0, 32504);
            wceVar = wceVar;
            if (str2 == null) {
                wceVar.F0(1458384281);
                wceVar.w(false);
            } else {
                vlfVar.t(jg3.d(wceVar, 1458384282, str2), uiyVar, null, false, null, null, null, o29Var, null, null, 0, 0, null, 0, wceVar, 48, 0, 32508);
                wceVar = wceVar;
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(ud4Var, i2, (byte) 7);
        }
    }

    public static final void c(int i2, rk5 rk5Var, tfg tfgVar, String str) {
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1187789155);
        int i3 = (wceVar.h(str) ? 4 : 2) | i2 | (wceVar.h(tfgVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new xi4((byte) 12);
                wceVar.R0(objO0);
            }
            rcg rcgVarE = zwk.e(str, (Function1) objO0, wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            y29 y29Var = y29.a;
            o7l o7lVarF0 = ut3.F0(o7lVarE, 1.5f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            p45.c(rcgVarE, null, phw.o(l7lVar, 140.0f, 140.0f), null, ofj.h, wceVar, 1573296, 3512);
            e78.d(wceVar, phw.n(l7lVar, y29.D));
            mbj.m(tfgVar, null, wceVar, (i3 >> 3) & 14, 2);
            e78.d(wceVar, phw.n(l7lVar, y29.G));
            tsi.B(6, 0, wceVar, phw.e(l7lVar, 1.0f));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o15(str, tfgVar, i2);
        }
    }

    public static final void d(final rj7 rj7Var, final ii7 ii7Var, final w5x w5xVar, final w5x w5xVar2, final w5x w5xVar3, final foq foqVar, final w5x w5xVar4, final du20 du20Var, final w5x w5xVar5, final w5x w5xVar6, final w5x w5xVar7, final w5x w5xVar8, final yho yhoVar, final boolean z, final Function1 function1, final Function0 function0, final lf7 lf7Var, final boolean z2, final boolean z3, final gh5 gh5Var, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        int i5;
        wce wceVar;
        Map mapB;
        int i6;
        pk5 pk5Var;
        final uhl uhlVar;
        vlf vlfVar = vlf.t;
        rj7Var.getClass();
        qj7 qj7Var = rj7Var.c;
        ii7Var.getClass();
        w5xVar.getClass();
        w5xVar2.getClass();
        w5xVar3.getClass();
        foqVar.getClass();
        w5xVar4.getClass();
        du20Var.getClass();
        w5xVar5.getClass();
        w5xVar6.getClass();
        w5xVar7.getClass();
        w5xVar8.getClass();
        function1.getClass();
        function0.getClass();
        lf7Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1425172168);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(rj7Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(ii7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.h(w5xVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.h(w5xVar2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar2.h(w5xVar3) ? 16384 : 8192;
        }
        int i7 = i2 & 196608;
        int i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i7 == 0) {
            i4 |= wceVar2.h(foqVar) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= wceVar2.h(w5xVar4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= wceVar2.h(du20Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= wceVar2.h(w5xVar5) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= wceVar2.h(w5xVar6) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (wceVar2.h(w5xVar7) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.h(w5xVar8) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar2.h(yhoVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar2.i(z) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (wceVar2.j(function0)) {
                i8 = 131072;
            }
            i5 |= i8;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= wceVar2.h(lf7Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= wceVar2.i(z2) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= wceVar2.i(z3) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= wceVar2.j(gh5Var) ? 536870912 : 268435456;
        }
        int i9 = i4;
        if (wceVar2.t0(i9 & 1, ((i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378) ? false : true)) {
            j39 j39Var = (j39) wceVar2.n(lm5.h);
            wceVar2.F0(-504073308);
            WeakHashMap weakHashMap = p530.x;
            float fP0 = j39Var.p0(wsy.a(wceVar2).c.e().d);
            wceVar2.w(false);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = androidx.compose.runtime.b.b(0);
                wceVar2.R0(objO0);
            }
            final hqw hqwVar = (hqw) objO0;
            uhl uhlVarN0 = al6.N0(new fp9(cn1.b0(wceVar2, hqwVar.g())), wceVar2);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var2) {
                objO1 = androidx.compose.runtime.b.b(0);
                wceVar2.R0(objO1);
            }
            final hqw hqwVar2 = (hqw) objO1;
            uhl uhlVarN1 = al6.N0(new fp9(cn1.b0(wceVar2, hqwVar2.g())), wceVar2);
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var2) {
                objO2 = androidx.compose.runtime.b.d(null, vlfVar);
                wceVar2.R0(objO2);
            }
            final uhl uhlVar2 = (uhl) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var2) {
                objO3 = androidx.compose.runtime.b.d(null, vlfVar);
                wceVar2.R0(objO3);
            }
            uhl uhlVar3 = (uhl) objO3;
            final float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            boolean zH = wceVar2.h(qj7Var) | wceVar2.f(hqwVar2.g());
            Object objO4 = wceVar2.o0();
            if (zH || objO4 == pk5Var2) {
                fp9 fp9Var = (fp9) uhlVarN1.getValue();
                float f2 = fp9Var.b;
                objO4 = androidx.compose.runtime.b.d(fp9Var, vlfVar);
                wceVar2.R0(objO4);
            }
            final uhl uhlVar4 = (uhl) objO4;
            uhl uhlVarN2 = al6.N0(Integer.valueOf(u84.O(((fp9) uhlVarN0.getValue()).b + 120.0f + fA + fP0, wceVar2)), wceVar2);
            float f3 = rj7Var.d;
            float f4 = ((fp9) uhlVarN0.getValue()).b;
            float f5 = ((fp9) uhlVar4.getValue()).b;
            fp9 fp9Var2 = (fp9) uhlVar2.getValue();
            float f6 = 120.0f + f4 + fA + fP0;
            w5x w5xVarA = ub1.a(f5, uq50.o0(250, 0, null, 6), "SheetContentHeightAnimation", wceVar2, 432, 8);
            boolean zE = wceVar2.e(f5) | wceVar2.e(f4) | wceVar2.h(qj7Var) | wceVar2.e(fP0) | wceVar2.e(fA) | wceVar2.e(((fp9) w5xVarA.getValue()).b);
            Object objO5 = wceVar2.o0();
            if (zE || objO5 == pk5Var2) {
                if (Intrinsics.f(qj7Var, ij7.a)) {
                    mapB = sjk.e(new Pair(f7w.Collapsed, new l6w(f6)), new Pair(f7w.MidExpanded, new l6w(f3 + f4 + fP0)), new Pair(f7w.Expanded, new o6w(0.93f)));
                } else if (qj7Var instanceof jj7) {
                    mapB = rjk.b(new Pair(f7w.MidExpanded, new l6w(420.0f + fP0)));
                } else if ((qj7Var instanceof mj7) || (qj7Var instanceof pj7) || (qj7Var instanceof nj7) || (qj7Var instanceof lj7)) {
                    float f7 = ((fp9) w5xVarA.getValue()).b + fP0;
                    if (fp9Var2 != null) {
                        float f8 = fp9Var2.b;
                        if (fp9.a(f7, f8) > 0) {
                            f7 = f8;
                        }
                    }
                    mapB = rjk.b(new Pair(f7w.MidExpanded, new l6w(f7)));
                } else {
                    if (!(qj7Var instanceof hj7) && !(qj7Var instanceof oj7) && !(qj7Var instanceof kj7)) {
                        k530.a();
                        return;
                    }
                    mapB = sjk.e(new Pair(f7w.Collapsed, new l6w(f6)), new Pair(f7w.MidExpanded, new o6w(0.5f)), new Pair(f7w.Expanded, new o6w(0.93f)));
                }
                objO5 = mapB;
                wceVar2.R0(objO5);
            }
            final Map map = (Map) objO5;
            f7w f7wVar = ((ll7) w5xVar6.getValue()).f;
            boolean zH2 = ((i9 & 14) == 4) | ((i9 & 1879048192) == 536870912) | wceVar2.h(uhlVarN2);
            Object objO6 = wceVar2.o0();
            if (zH2 || objO6 == pk5Var2) {
                i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
                pk5Var = pk5Var2;
                mc2 mc2Var = new mc2(w5xVar6, rj7Var, uhlVar3, uhlVarN2, hqwVar2, null, (byte) 2);
                uhlVar = uhlVar3;
                wceVar2.R0(mc2Var);
                objO6 = mc2Var;
            } else {
                pk5Var = pk5Var2;
                uhlVar = uhlVar3;
                i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
            }
            isg.k(wceVar2, f7wVar, (Function2) objO6);
            egc egcVar = egc.w;
            f7w f7wVar2 = ((ll7) w5xVar6.getValue()).f;
            boolean z4 = (i5 & 3670016) == i6;
            Object objO7 = wceVar2.o0();
            if (z4 || objO7 == pk5Var) {
                objO7 = new ft4(1, lf7Var, lf7.class, "onStateChangeRequestAction", "onStateChangeRequestAction(Lcom/alltrails/denali/compose/foundation/sheet/SheetState;)V", 0, (byte) 25);
                wceVar2.R0(objO7);
            }
            egcVar.s(null, gh5Var, szr.K(-571577147, wceVar2, new y3e() { // from class: kg7
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    s6w s6wVar = (s6w) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    s6wVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var2).h(s6wVar) : ((wce) rk5Var2).j(s6wVar) ? 4 : 2;
                    }
                    boolean z5 = true;
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        uhlVar2.setValue(new fp9(cn1.a0(s6wVar.e(), wceVar3)));
                        int i10 = iIntValue;
                        rj7 rj7Var2 = rj7Var;
                        qj7 qj7Var2 = rj7Var2.c;
                        boolean zH3 = wceVar3.h(rj7Var2);
                        if ((i10 & 14) != 4 && ((i10 & 8) == 0 || !wceVar3.j(s6wVar))) {
                            z5 = false;
                        }
                        boolean z6 = zH3 | z5;
                        Object objO8 = wceVar3.o0();
                        pk5 pk5Var3 = qk5.a;
                        if (z6 || objO8 == pk5Var3) {
                            s36 s36Var = new s36((Object) rj7Var2, (Object) s6wVar, (Object) uhlVar, (Object) hqwVar2, (Continuation) null, (byte) 6);
                            wceVar3.R0(s36Var);
                            objO8 = s36Var;
                        }
                        isg.m(qj7Var2, map, (Function2) objO8, wceVar3);
                        Object objO9 = wceVar3.o0();
                        if (objO9 == pk5Var3) {
                            objO9 = new g32(hqwVar, (byte) 11);
                            wceVar3.R0(objO9);
                        }
                        Function1 function2 = (Function1) objO9;
                        uhl uhlVar5 = uhlVar4;
                        boolean zH4 = wceVar3.h(uhlVar5);
                        float f9 = fA;
                        boolean zE2 = zH4 | wceVar3.e(f9);
                        Object objO10 = wceVar3.o0();
                        if (zE2 || objO10 == pk5Var3) {
                            objO10 = new ng7(f9, uhlVar5);
                            wceVar3.R0(objO10);
                        }
                        Function1 function3 = (Function1) objO10;
                        o7l o7lVarB = l7l.b;
                        if (z3) {
                            wceVar3.F0(470269340);
                            Object objO11 = wceVar3.o0();
                            if (objO11 == pk5Var3) {
                                objO11 = new ys6((byte) 20);
                                wceVar3.R0(objO11);
                            }
                            o7lVarB = yhv.b(o7lVarB, (Function1) objO11);
                        } else {
                            wceVar3.F0(470270253);
                        }
                        wceVar3.w(false);
                        pjf.i(rj7Var2, ii7Var, w5xVar, w5xVar2, w5xVar3, w5xVar6, foqVar, w5xVar4, du20Var, w5xVar5, lf7Var, function2, function3, o7lVarB, wceVar3, 0);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), map, null, szr.K(417105570, wceVar2, new y3e() { // from class: lg7
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((s6w) obj).getClass();
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        nn1.g(w5xVar7, yhoVar, w5xVar8, function1, function0, lf7Var, z, z2, z3, wceVar3, 0);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), null, false, false, f7wVar2, (Function1) ((dfh) objO7), null, null, null, wceVar2, ((i5 >> 24) & SyslogConstants.LOG_ALERT) | 196992, 14801);
            wceVar = wceVar2;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: mg7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    kf60.d(rj7Var, ii7Var, w5xVar, w5xVar2, w5xVar3, foqVar, w5xVar4, du20Var, w5xVar5, w5xVar6, w5xVar7, w5xVar8, yhoVar, z, function1, function0, lf7Var, z2, z3, gh5Var, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void e(bpy bpyVar, ku4 ku4Var, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2144881762);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(bpyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar.h(ku4Var) : wceVar.j(ku4Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarH0 = ut3.H0(ut3.R(l7l.b, null, 3), 24.0f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            q(bpyVar, wceVar, i3 & 14);
            if (ku4Var != null) {
                if (ku4Var instanceof iu4) {
                    wceVar.F0(-313198079);
                    m(wceVar, 0);
                    wceVar.w(false);
                } else if (ku4Var instanceof ju4) {
                    wceVar.F0(-313195779);
                    hza.i((i3 >> 6) & 14, gh5Var, wceVar, false);
                }
                wceVar.w(true);
            }
            throw yjx.p(wceVar, -313200450, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) bpyVar, (Object) ku4Var, (Object) gh5Var, i2, (byte) 26);
        }
    }

    public static final void f(bpy bpyVar, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2138368165);
        int i3 = (wceVar.h(bpyVar) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.TRUE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new kw1(function0, uhlVar, (byte) 5);
                wceVar.R0(objO1);
            }
            wceVar.l0((Function0) objO1);
            j740.g(((Boolean) uhlVar.getValue()).booleanValue(), null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(664452659, wceVar, new vr(bpyVar, uhlVar, (byte) 22)), wceVar, 200064, 18);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s9b(bpyVar, function0, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void g(final boolean z, final int i2, final Function0 function0, final acb acbVar, final boolean z2, final double d2, final Function1 function1, rk5 rk5Var, final int i3) {
        int i4;
        wce wceVar;
        float f2;
        byte b2;
        wce wceVar2;
        jy9 jy9Var = jy9.r;
        g42 g42Var = al6.d;
        ia3 ia3Var = jy9.p;
        ka3 ka3Var = jy9.j;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-440178202);
        int i5 = i3 & 6;
        fk3 fk3Var = fk3.a;
        if (i5 == 0) {
            i4 = (wceVar3.h(fk3Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar3.i(z) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar3.f(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar3.j(function0) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar3.j(acbVar) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i4 |= wceVar3.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i3 & 1572864) == 0) {
            i4 |= wceVar3.d(d2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i4 |= wceVar3.j(function1) ? 8388608 : 4194304;
        }
        int i6 = i4;
        if (wceVar3.t0(i6 & 1, (i6 & 4793491) != 4793490)) {
            l7l l7lVar = l7l.b;
            Object obj = qk5.a;
            if (d2 < 8.0d || i2 > 500) {
                wceVar3.F0(-813247428);
                o7l o7lVarF0 = ut3.F0(fk3Var.a(l7lVar, ka3Var), 8.0f);
                x05 x05VarA = v05.a(g42Var, ia3Var, wceVar3, 48);
                int iHashCode = Long.hashCode(wceVar3.T);
                q2q q2qVarP = wceVar3.p();
                o7l o7lVarF = e78.F(wceVar3, o7lVarF0);
                jk5.j0.getClass();
                Function0 function2 = ik5.b;
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(function2);
                } else {
                    wceVar3.U0();
                }
                h7z.f(wceVar3, x05VarA, ik5.g);
                h7z.f(wceVar3, q2qVarP, ik5.f);
                h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar3, ik5.k);
                h7z.f(wceVar3, o7lVarF, ik5.d);
                if (z2) {
                    wceVar3.F0(-1666721526);
                    wceVar3.w(false);
                } else {
                    bpy bpyVarH = yjx.h(-1666975230, R.string.download_area_toast_zoom_in_text, wceVar3);
                    boolean z3 = (i6 & 29360128) == 8388608;
                    Object objO0 = wceVar3.o0();
                    if (z3 || objO0 == obj) {
                        objO0 = new kp5(function1, (byte) 9);
                        wceVar3.R0(objO0);
                    }
                    f(bpyVarH, (Function0) objO0, wceVar3, 0);
                    wceVar3.w(false);
                }
                jy9Var.E(new bpy(R.string.download_area_button_zoom_in_text), null, acbVar, null, null, false, z2, null, null, 0, 0, wceVar3, ((i6 >> 6) & 896) | 48 | ((i6 << 3) & 3670016), 4024);
                wceVar3.w(true);
                wceVar3.w(false);
                wceVar = wceVar3;
            } else {
                wceVar3.F0(-812372670);
                o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
                x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar3, 48);
                int iHashCode2 = Long.hashCode(wceVar3.T);
                q2q q2qVarP2 = wceVar3.p();
                o7l o7lVarF2 = e78.F(wceVar3, o7lVarA);
                jk5.j0.getClass();
                Function0 function3 = ik5.b;
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(function3);
                } else {
                    wceVar3.U0();
                }
                h7z.f(wceVar3, x05VarA2, ik5.g);
                h7z.f(wceVar3, q2qVarP2, ik5.f);
                h7z.b(wceVar3, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar3, ik5.k);
                h7z.f(wceVar3, o7lVarF2, ik5.d);
                Object objO1 = wceVar3.o0();
                if (objO1 == obj) {
                    objO1 = androidx.compose.runtime.b.d(Boolean.TRUE, vlf.t);
                    wceVar3.R0(objO1);
                }
                uhl uhlVar = (uhl) objO1;
                if (z) {
                    f2 = 8.0f;
                    b2 = 0;
                    wceVar3.F0(-1670099021);
                    wceVar3.w(false);
                    wceVar2 = wceVar3;
                } else {
                    wceVar3.F0(-1671046567);
                    b2 = 0;
                    f2 = 8.0f;
                    j740.b(y05.a, ((Boolean) uhlVar.getValue()).booleanValue(), null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-616652100, wceVar3, new v9b(function1, uhlVar, b2)), wceVar3, 1600518, 18);
                    wce wceVar4 = wceVar3;
                    wceVar4.w(false);
                    wceVar2 = wceVar4;
                }
                jy9Var.t(dpy.f(uq50.V(R.plurals.download_area_button_trails_text, i2, new Object[]{Integer.valueOf(i2)}, wceVar2)), null, function0, ut3.F0(l7lVar, f2), null, false, z2, null, null, 0, 0, wceVar2, ((i6 >> 3) & 896) | 3120 | ((i6 << 3) & 3670016), 0, 4016);
                wceVar2.w(true);
                wceVar2.w(b2);
                wceVar = wceVar2;
            }
        } else {
            wceVar3.w0();
            wceVar = wceVar3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: w9b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    kf60.g(z, i2, function0, acbVar, z2, d2, function1, (rk5) obj2, p45.i0(i3 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void h(final int i2, final boolean z, final Function0 function0, final Function0 function1, final acb acbVar, final float f2, final float f3, final double d2, final boolean z2, final Function1 function2, rk5 rk5Var, final int i3) {
        zis zisVarD;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1313965460);
        int i4 = i3 | (wceVar.f(i2) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(acbVar) ? 16384 : 8192) | (wceVar.e(f2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.e(f3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.d(d2) ? 8388608 : 4194304) | (wceVar.i(z2) ? 67108864 : 33554432) | (wceVar.j(function2) ? 536870912 : 268435456);
        if (wceVar.t0(i4 & 1, (306783379 & i4) != 306783378)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(null, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            nw4.h(d2, acbVar, 0.0d, wceVar, ((i4 >> 21) & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT));
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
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
            guh guhVar = (guh) uhlVar.getValue();
            if (guhVar != null) {
                long jC = guhVar.C(0L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jC & 4294967295L));
                int iG = (int) (guhVar.g() >> 32);
                int i5 = (int) (jC >> 32);
                zisVarD = cn1.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i5))) << 32), (((long) Float.floatToRawIntBits(((int) (guhVar.g() & 4294967295L)) + fIntBitsToFloat)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i5) + iG)) << 32));
            } else {
                zisVarD = null;
            }
            if (zisVarD == null) {
                wceVar.F0(628189707);
                wceVar.w(false);
            } else {
                wceVar.F0(628189708);
                n(zisVarD, wceVar, 0);
                wceVar.w(false);
            }
            o7l o7lVarA = fk3.a.a(ut3.I0(phw.d(l7lVar, 1.0f), 8.0f, f2, 8.0f, f3), ka3Var);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new vf(uhlVar, (byte) 26);
                wceVar.R0(objO1);
            }
            int i6 = i4 << 3;
            j(z2, i2, z, function0, function1, acbVar, (Function1) objO1, d2, function2, o7lVarA, wceVar, ((i4 >> 24) & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (i6 & 458752) | (i4 & 29360128) | (234881024 & (i4 >> 3)));
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(i2, z, function0, function1, acbVar, f2, f3, d2, z2, function2, i3) { // from class: t9b
                public final /* synthetic */ int b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ acb f;
                public final /* synthetic */ float g;
                public final /* synthetic */ float h;
                public final /* synthetic */ double i;
                public final /* synthetic */ boolean j;
                public final /* synthetic */ Function1 k;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    kf60.h(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void i(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1521706684);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.guides_intro_header_title), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, 8.0f, 7), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24624, 0, 1000);
            vlfVar.I(new bpy(R.string.guides_intro_header_description), null, new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1002);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i2, (byte) 9);
        }
    }

    public static final void j(final boolean z, final int i2, final boolean z2, final Function0 function0, final Function0 function1, final acb acbVar, final Function1 function2, final double d2, final Function1 function3, final o7l o7lVar, rk5 rk5Var, final int i3) {
        int i4;
        int i5;
        boolean z3;
        Function0 function4;
        Function1 function5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1525358264);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.i(z) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 = i2;
            i4 |= wceVar.f(i5) ? 32 : 16;
        } else {
            i5 = i2;
        }
        if ((i3 & 384) == 0) {
            z3 = z2;
            i4 |= wceVar.i(z3) ? 256 : 128;
        } else {
            z3 = z2;
        }
        if ((i3 & 3072) == 0) {
            function4 = function0;
            i4 |= wceVar.j(function4) ? 2048 : 1024;
        } else {
            function4 = function0;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= wceVar.j(acbVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i6 = i4 | (wceVar.d(d2) ? 8388608 : 4194304);
        if ((100663296 & i3) == 0) {
            function5 = function3;
            i6 |= wceVar.j(function5) ? 67108864 : 33554432;
        } else {
            function5 = function3;
        }
        int i7 = i6 | (wceVar.h(o7lVar) ? 536870912 : 268435456);
        if (wceVar.t0(i7 & 1, (306783379 & i7) != 306783378)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = uq50.n(o7lVar, 2.0f, new wrw(e19.d.d(wceVar)), pwt.b(8.0f));
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new k5a(function2, (byte) 5);
                wceVar.R0(objO0);
            }
            o7l o7lVarF = eo1.F(o7lVarN, (Function1) objO0);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF);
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
            h7z.f(wceVar, o7lVarF2, ik5.d);
            vlf vlfVar = vlf.j;
            o7l o7lVarA = fk3.a.a(ut3.F0(l7l.b, 8.0f), ka3Var);
            mx8 mx8Var2 = mx8.a;
            vlfVar.x(bx8.D, "Close Download Area Window", null, o7lVarA, false, null, null, y7g.b, function4, wceVar, ((i7 << 15) & 234881024) | 12583344, SyslogConstants.LOG_ALERT);
            int i8 = i7 << 3;
            int i9 = i7 >> 3;
            wceVar = wceVar;
            g(z, i5, function1, acbVar, z3, d2, function5, wceVar, (i8 & 896) | (i8 & SyslogConstants.LOG_ALERT) | 6 | (i9 & 7168) | (57344 & i9) | ((i7 << 9) & 458752) | (3670016 & i9) | (i9 & 29360128));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: u9b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    kf60.j(z, i2, z2, function0, function1, acbVar, function2, d2, function3, o7lVar, (rk5) obj, p45.i0(i3 | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void k(mqg mqgVar, Function1 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        Function1 function3 = function1;
        tfg tfgVar = mqgVar.a;
        function3.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1869261378);
        byte b2 = 2;
        int i3 = 32;
        int i4 = 256;
        int i5 = i2 | (wceVar.h(mqgVar) ? 4 : 2) | (wceVar.j(function3) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i5 & 1, (i5 & 1171) != 1170)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarN, y29.G, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            wceVar.F0(-1170103932);
            int i6 = 0;
            for (Object obj : tfgVar.b) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    iz4.p();
                    throw null;
                }
                yhz yhzVar = (yhz) obj;
                zfx.b.getClass();
                float f2 = y29.D;
                l7l l7lVar = l7l.b;
                o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f2, 7);
                boolean zH = ((i5 & 896) == i4) | wceVar.h(yhzVar);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = new n3b(function2, yhzVar, b2);
                    wceVar.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                boolean zH2 = ((i5 & SyslogConstants.LOG_ALERT) == i3) | wceVar.h(yhzVar);
                Object objO1 = wceVar.o0();
                if (zH2 || objO1 == pk5Var) {
                    objO1 = new n3b(function3, yhzVar, (byte) 3);
                    wceVar.R0(objO1);
                }
                Function0 function4 = (Function0) objO1;
                int i8 = i5;
                int i9 = i6;
                int i10 = i3;
                int i11 = i4;
                waj.D(yhzVar, o7lVarJ0, 0.0f, 0.0f, null, function0, null, function4, wceVar, 0, 92);
                if (i9 < tfgVar.b.size() - 1) {
                    wceVar.F0(-74697637);
                    jy9.t.D(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f2, 7), null, 0.0f, wceVar, 0, 6);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-74542916);
                    wceVar.w(false);
                }
                function3 = function1;
                i4 = i11;
                i6 = i7;
                i5 = i8;
                i3 = i10;
                b2 = 2;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) mqgVar, function1, (b4e) function2, (Object) o7lVar, i2, (byte) 6);
        }
    }

    public static final void l(Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-935655495);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            o(ex8.j, new bpy(R.string.saved_new_custom_list), function0, null, wceVar, (i3 << 6) & 896);
            o(dx8.t, new bpy(R.string.saved_build_custom_route), function1, null, wceVar, (i3 << 3) & 896);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b1e(function0, function1, o7lVar, i2, (byte) 1);
        }
    }

    public static final void m(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1613174012);
        byte b2 = 6;
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.f, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarG = phw.g(phw.r(l7lVar, 60.0f), 44.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarG);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            l3j.h(k2j.NEUTRAL_400, wceVar, 6);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i2, b2);
        }
    }

    public static final void n(zis zisVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(975158938);
        int i3 = (wceVar.h(zisVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            mx8 mx8Var = zfx.a;
            long jC = vz4.c(c19.d.d(wceVar), 0.3f);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            boolean zG = wceVar.g(jC) | ((i3 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (zG || objO0 == qk5.a) {
                objO0 = new bz0((Object) zisVar, jC, (byte) 7);
                wceVar.R0(objO0);
            }
            o41.a(6, wceVar, o7lVarD, (Function1) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(zisVar, i2, HttpConstants.CR);
        }
    }

    public static final void o(x8g x8gVar, bpy bpyVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(809567997);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(bpyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            bx9 bx9Var = t94.a;
            ss4 ss4Var = ss4.f;
            mx8 mx8Var = zfx.a;
            pa4 pa4Var = new pa4(ry8.d);
            na4 na4Var = na4.Md;
            oa4 oa4Var = oa4.Ghost;
            o7lVar2 = l7l.b;
            ss4Var.g(pa4Var, phw.e(o7lVar2, 1.0f), na4Var, oa4Var, null, function0, szr.K(290284933, wceVar, new sbe(x8gVar, bpyVar, (byte) 14)), wceVar, ((i4 << 9) & 458752) | 12586368, 80);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) x8gVar, (Object) bpyVar, function0, o7lVar2, i2, (byte) 9);
        }
    }

    public static final void p(ku4 ku4Var, boolean z, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        ku4Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(946097318);
        int i3 = (wceVar.h(ku4Var) ? 4 : 2) | i2 | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            e(new bpy(R.string.collab_list_drawer_share_title), ku4Var, szr.K(-580365398, wceVar, new dh8(function0, z, function1)), wceVar, ((i3 << 3) & SyslogConstants.LOG_ALERT) | 384);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) ku4Var, z, (Object) function0, (Object) function1, i2, (byte) 6);
        }
    }

    public static final void q(bpy bpyVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-770053560);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.h(bpyVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            jy9 jy9Var = al6.f;
            ja3 ja3Var = jy9.m;
            o7l o7lVarG0 = ut3.G0(phw.e(l7l.b, 1.0f), 24.0f, 16.0f);
            idu iduVarA = hdu.a(jy9Var, ja3Var, wceVar, 54);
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
            vlf.u.y(bpyVar, null, new uhy(3), null, riy.Size200, null, null, 2, 1, null, wceVar, (i3 & 14) | 113270784, 0, 618);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(bpyVar, i2, (byte) 10);
        }
    }

    public static final zis s(w4n w4nVar, guh guhVar, zis zisVar) {
        return zisVar.j(w4nVar.A(guhVar, false).e());
    }

    public static final int u(ckj ckjVar, az azVar) {
        ckj ckjVarF0 = ckjVar.F0();
        if (ckjVarF0 == null) {
            gmg.b("Child of " + ckjVar + " cannot be null when calculating alignment line");
        }
        if (ckjVar.Q0().a().containsKey(azVar)) {
            Integer num = (Integer) ckjVar.Q0().a().get(azVar);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iZ = ckjVarF0.Z(azVar);
            if (iZ != Integer.MIN_VALUE) {
                ckjVarF0.k = true;
                ckjVar.l = true;
                ckjVar.W0();
                ckjVarF0.k = false;
                ckjVar.l = false;
                return iZ + ((int) (azVar instanceof g0g ? ckjVarF0.S0() & 4294967295L : ckjVarF0.S0() >> 32));
            }
        }
        return Level.ALL_INT;
    }

    public static void v(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void w(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static long x(InputStream inputStream, OutputStream outputStream, boolean z) {
        byte[] bArr = new byte[1024];
        long j2 = 0;
        while (true) {
            try {
                int i2 = inputStream.read(bArr, 0, 1024);
                if (i2 == -1) {
                    break;
                }
                j2 += (long) i2;
                outputStream.write(bArr, 0, i2);
            } catch (Throwable th) {
                if (z) {
                    w(inputStream);
                    w(outputStream);
                }
                throw th;
            }
        }
        if (z) {
            w(inputStream);
            w(outputStream);
        }
        return j2;
    }

    public static final o7l y(o7l o7lVar, p6a p6aVar, rk5 rk5Var, int i2) {
        bpy bpyVar;
        Pair pair;
        o7lVar.getClass();
        p6aVar.getClass();
        if (p6aVar instanceof k6a) {
            bpyVar = ((k6a) p6aVar).b;
        } else if (p6aVar instanceof l6a) {
            bpyVar = ((l6a) p6aVar).b;
        } else if (p6aVar instanceof i6a) {
            bpyVar = ((i6a) p6aVar).c;
        } else {
            if (!(p6aVar instanceof j6a)) {
                k530.a();
                return null;
            }
            bpyVar = ((j6a) p6aVar).b;
        }
        String strC = bpyVar.c(rk5Var, 0);
        o6a o6aVarA = p6aVar.a();
        if (o6aVarA != null) {
            if (o6aVarA instanceof n6a) {
                pair = new Pair("tier", ((n6a) o6aVarA).a);
            } else if (o6aVarA instanceof m6a) {
                pair = new Pair("generic", ((m6a) o6aVarA).a);
            }
            return u2j.B(o7lVar, new gw7(p6aVar, (String) pair.b, (nnx) pair.c, strC), rk5Var, i2 & 14);
        }
        k530.a();
        return null;
    }

    public static int z(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        ln1.F(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            v(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            v(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            v(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    v(zArr);
                    return i7;
                }
                i6 -= 2;
            }
            i6 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    public void t(Context context, o38 o38Var) {
    }

    public void O(Context context, com.bumptech.glide.a aVar, bqs bqsVar) {
    }
}
