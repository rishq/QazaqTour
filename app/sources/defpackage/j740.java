package defpackage;

import android.R;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.infra.map.data.offline.DatabaseOfflineTileCache;
import com.mapbox.geojson.Point;
import io.embrace.android.embracesdk.spans.ErrorCode;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class j740 {
    public static ClassLoader a;
    public static Thread b;
    public static final gh5 c;
    public static final gh5 d;
    public static final gh5 e;
    public static final ebu f;
    public static final oh5 g;
    public static final int[] h;
    public static final int[] i;
    public static final int[] j;
    public static final int[] k;
    public static final int[] l;
    public static final fi1 m;

    static {
        new gh5(false, 866784315, new oh5((byte) 4));
        byte b2 = 5;
        new gh5(false, 1714259275, new oh5(b2));
        new gh5(false, -1836397928, new vh5((byte) 1));
        new gh5(false, -1406416085, new oh5((byte) 6));
        byte b3 = 7;
        new gh5(false, 566090785, new oh5(b3));
        c = new gh5(false, -1624772335, new oh5((byte) 8));
        d = new gh5(false, 939725476, new vh5((byte) 2));
        e = new gh5(false, -1341284559, new oh5((byte) 9));
        f = new ebu(b2);
        g = new oh5((byte) 15);
        h = new int[]{R.attr.theme, com.alltrails.alltrails.R.attr.theme};
        i = new int[]{com.alltrails.alltrails.R.attr.materialThemeOverlay};
        j = new int[]{R.attr.state_pressed};
        k = new int[]{R.attr.state_selected, R.attr.state_pressed};
        l = new int[]{R.attr.state_selected};
        m = new fi1("Wearable.API", new xm30(b3), new rh1());
    }

    public static ColorStateList A(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList colorStateListV;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListV = szr.v(resourceId, context)) == null) ? typedArray.getColorStateList(i2) : colorStateListV;
    }

    public static String B(gn3 gn3Var, int i2) {
        gn3Var.getClass();
        return i2 <= 16777215 ? String.valueOf(i2) : gn3Var.b(i2);
    }

    public static Drawable C(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable drawableQ;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (drawableQ = cn1.Q(context, resourceId)) == null) ? typedArray.getDrawable(i2) : drawableQ;
    }

    public static Sequence D(enl enlVar) {
        enlVar.getClass();
        return vlv.e(enlVar, new j0b((byte) 20));
    }

    public static jc0 E(String str) {
        jc0 jc0Var;
        str.getClass();
        synchronized (jc0.c) {
            try {
                LinkedHashMap linkedHashMap = jc0.d;
                Object jc0Var2 = linkedHashMap.get(str);
                if (jc0Var2 == null) {
                    jc0Var2 = new jc0();
                    linkedHashMap.put(str, jc0Var2);
                }
                jc0Var = (jc0) jc0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jc0Var;
    }

    public static void F(Context context) {
        context.getClass();
        if (yf3.a() != null) {
            yf3.a();
            return;
        }
        yf3 yf3Var = new yf3(context);
        Set set = qp6.a;
        if (!set.contains(yf3.class)) {
            try {
                if (!set.contains(yf3Var)) {
                    try {
                        g7.j((Context) yf3Var.b).q(yf3Var, new IntentFilter("com.parse.bolts.measurement_event"));
                    } catch (Throwable th) {
                        qp6.a(yf3Var, th);
                    }
                }
            } catch (Throwable th2) {
                qp6.a(yf3.class, th2);
            }
        }
        if (!qp6.a.contains(yf3.class)) {
            try {
                yf3.c = yf3Var;
            } catch (Throwable th3) {
                qp6.a(yf3.class, th3);
            }
        }
        yf3.a();
    }

    public static DatabaseOfflineTileCache G(Context context, String str, ofy ofyVar) {
        DatabaseOfflineTileCache databaseOfflineTileCacheN;
        str.getClass();
        ofyVar.getClass();
        synchronized (DatabaseOfflineTileCache.l) {
            try {
                HashMap map = DatabaseOfflineTileCache.m;
                databaseOfflineTileCacheN = (DatabaseOfflineTileCache) map.get(str);
                if (databaseOfflineTileCacheN != null) {
                    y.e("DbOTC", "Pre-existing DB instance found for path ".concat(str));
                } else {
                    y.e("DbOTC", "Creating new DB instance for path ".concat(str));
                    databaseOfflineTileCacheN = n(context, str, ofyVar);
                    map.put(str, databaseOfflineTileCacheN);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return databaseOfflineTileCacheN;
    }

    public static final boolean H(qzi qziVar) {
        return (qziVar instanceof yyi) && qziVar.a() && ((yyi) qziVar).b();
    }

    public static final boolean I(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[9];
        float f12 = fArr[10];
        float f13 = fArr[11];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[14];
        float f17 = fArr[15];
        float f18 = (f2 * f7) - (f3 * f6);
        float f19 = (f2 * f8) - (f4 * f6);
        float f20 = (f2 * f9) - (f5 * f6);
        float f21 = (f3 * f8) - (f4 * f7);
        float f22 = (f3 * f9) - (f5 * f7);
        float f23 = (f4 * f9) - (f5 * f8);
        float f24 = (f10 * f15) - (f11 * f14);
        float f25 = (f10 * f16) - (f12 * f14);
        float f26 = (f10 * f17) - (f13 * f14);
        float f27 = (f11 * f16) - (f12 * f15);
        float f28 = (f11 * f17) - (f13 * f15);
        float f29 = (f12 * f17) - (f13 * f16);
        float f30 = (f23 * f24) + (((f21 * f26) + ((f20 * f27) + ((f18 * f29) - (f19 * f28)))) - (f22 * f25));
        if (f30 != 0.0f) {
            float f31 = 1.0f / f30;
            fArr2[0] = ((f9 * f27) + ((f7 * f29) - (f8 * f28))) * f31;
            fArr2[1] = (((f4 * f28) + ((-f3) * f29)) - (f5 * f27)) * f31;
            fArr2[2] = ((f17 * f21) + ((f15 * f23) - (f16 * f22))) * f31;
            fArr2[3] = (((f12 * f22) + ((-f11) * f23)) - (f13 * f21)) * f31;
            float f32 = -f6;
            fArr2[4] = (((f8 * f26) + (f32 * f29)) - (f9 * f25)) * f31;
            fArr2[5] = ((f5 * f25) + ((f29 * f2) - (f4 * f26))) * f31;
            float f33 = -f14;
            fArr2[6] = (((f16 * f20) + (f33 * f23)) - (f17 * f19)) * f31;
            fArr2[7] = ((f13 * f19) + ((f23 * f10) - (f12 * f20))) * f31;
            fArr2[8] = ((f9 * f24) + ((f6 * f28) - (f7 * f26))) * f31;
            fArr2[9] = (((f26 * f3) + ((-f2) * f28)) - (f5 * f24)) * f31;
            fArr2[10] = ((f17 * f18) + ((f14 * f22) - (f15 * f20))) * f31;
            fArr2[11] = (((f20 * f11) + ((-f10) * f22)) - (f13 * f18)) * f31;
            fArr2[12] = (((f7 * f25) + (f32 * f27)) - (f8 * f24)) * f31;
            fArr2[13] = ((f4 * f24) + ((f2 * f27) - (f3 * f25))) * f31;
            fArr2[14] = (((f15 * f19) + (f33 * f21)) - (f16 * f18)) * f31;
            fArr2[15] = ((f12 * f18) + ((f10 * f21) - (f11 * f19))) * f31;
        }
        return !(f30 == 0.0f);
    }

    public static boolean J(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static final boolean K(bvh bvhVar) {
        if (bvhVar.i == null) {
            return false;
        }
        bvh bvhVarW = bvhVar.w();
        return (bvhVarW != null ? bvhVarW.i : null) == null || bvhVar.H.b;
    }

    public static final boolean L(jwt jwtVar) {
        long j2 = jwtVar.e;
        return (j2 >>> 32) == (4294967295L & j2) && j2 == jwtVar.f && j2 == jwtVar.g && j2 == jwtVar.h;
    }

    public static final boolean M(rg6 rg6Var) {
        rg6Var.getClass();
        if (!(rg6Var instanceof og6)) {
            return true;
        }
        og6 og6Var = (og6) rg6Var;
        return ((og6Var.b() instanceof foi) || (og6Var.b() instanceof eoi)) ? false : true;
    }

    public static String N(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            k530.l("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            sb.append(str.charAt(i2));
            if (str2.length() > i2) {
                sb.append(str2.charAt(i2));
            }
        }
        return sb.toString();
    }

    public static cbo O(cs3... cs3VarArr) {
        if (cs3VarArr.length == 0) {
            return new cbo(new cs3[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(new m42(cs3VarArr, false));
        nz4.t(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(-1);
        }
        int length = cs3VarArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            arrayList2.set(iz4.g(arrayList, cs3VarArr[i3]), Integer.valueOf(i4));
            i3++;
            i4++;
        }
        if (((cs3) arrayList.get(0)).d() <= 0) {
            k530.l("the empty byte string is not a supported option");
            return null;
        }
        int i5 = 0;
        while (i5 < arrayList.size()) {
            cs3 cs3Var = (cs3) arrayList.get(i5);
            int i6 = i5 + 1;
            int i7 = i6;
            while (i7 < arrayList.size()) {
                cs3 cs3Var2 = (cs3) arrayList.get(i7);
                cs3Var2.getClass();
                cs3Var.getClass();
                if (!cs3Var2.m(0, cs3Var, cs3Var.d())) {
                    break;
                }
                if (cs3Var2.d() == cs3Var.d()) {
                    bwm.s(cs3Var2, "duplicate option: ");
                    return null;
                }
                if (((Number) arrayList2.get(i7)).intValue() > ((Number) arrayList2.get(i5)).intValue()) {
                    arrayList.remove(i7);
                    ((Number) arrayList2.remove(i7)).intValue();
                } else {
                    i7++;
                }
            }
            i5 = i6;
        }
        fm3 fm3Var = new fm3();
        o(0L, fm3Var, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i8 = (int) (fm3Var.c / 4);
        int[] iArr = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            iArr[i9] = fm3Var.readInt();
        }
        return new cbo((cs3[]) Arrays.copyOf(cs3VarArr, cs3VarArr.length), iArr);
    }

    public static o7l P(o7l o7lVar, f81 f81Var) {
        return o7lVar.d(new osq(f81Var));
    }

    public static void Q(String str) {
        str.getClass();
        synchronized (DatabaseOfflineTileCache.l) {
            String strConcat = "purge ".concat(str);
            System.currentTimeMillis();
            gvp gvpVar = new gvp("DbOTC", strConcat);
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
            lgjVar.f(gvpVar);
            File file = new File(str);
            String str2 = "Exists: " + file.exists() + ", Writable: " + file.canWrite();
            ((ykg) lgjVar.o()).g(gvpVar, new ruw(str2, gvpVar.asSpanRoot()), hvw.a(str2));
            d0(str);
            String str3 = "Result: " + file.delete();
            if (StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                ((ykg) lgjVar.o()).g(gvpVar, new ruw(str3, gvpVar.asSpanRoot()), hvw.a(str3));
            }
            lgjVar.c(gvpVar);
            Unit unit = Unit.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:2:0x0000, B:9:0x001e, B:11:0x0035, B:12:0x0038, B:14:0x003e, B:23:0x0054, B:15:0x0041, B:16:0x004c, B:18:0x004e, B:19:0x0050), top: B:30:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0041 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:2:0x0000, B:9:0x001e, B:11:0x0035, B:12:0x0038, B:14:0x003e, B:23:0x0054, B:15:0x0041, B:16:0x004c, B:18:0x004e, B:19:0x0050), top: B:30:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    public static final Pair R(InputStream inputStream) throws IOException {
        cmr cmrVar;
        s4 s4Var;
        try {
            uo3 uo3Var = uo3.f;
            uo3 uo3VarG = eo1.G(inputStream);
            uo3 uo3Var2 = uo3.f;
            int i2 = uo3VarG.c;
            uo3Var2.getClass();
            int i3 = uo3Var2.c;
            int i4 = uo3VarG.b;
            int i5 = uo3Var2.b;
            if (i4 == 0) {
                if (i5 == 0 && i2 == i3) {
                    z5c z5cVarM = sao.m(q0s.b);
                    bdh bdhVar = cmr.m;
                    bdhVar.getClass();
                    hs4 hs4Var = new hs4(inputStream);
                    s4Var = (s4) bdhVar.b(hs4Var, z5cVarM);
                    try {
                        hs4Var.a(0);
                        if (s4Var.a()) {
                            InvalidProtocolBufferException invalidProtocolBufferExceptionA = new UninitializedMessageException().a();
                            invalidProtocolBufferExceptionA.b = s4Var;
                            throw invalidProtocolBufferExceptionA;
                        }
                        cmrVar = (cmr) s4Var;
                    } catch (InvalidProtocolBufferException e2) {
                        e2.b = s4Var;
                        throw e2;
                    }
                } else {
                    cmrVar = null;
                }
            } else if (i4 != i5 || i2 > i3) {
                cmrVar = null;
            } else {
                z5c z5cVarM2 = sao.m(q0s.b);
                bdh bdhVar2 = cmr.m;
                bdhVar2.getClass();
                hs4 hs4Var2 = new hs4(inputStream);
                s4Var = (s4) bdhVar2.b(hs4Var2, z5cVarM2);
                hs4Var2.a(0);
                if (s4Var.a()) {
                    InvalidProtocolBufferException invalidProtocolBufferExceptionA2 = new UninitializedMessageException().a();
                    invalidProtocolBufferExceptionA2.b = s4Var;
                    throw invalidProtocolBufferExceptionA2;
                }
                cmrVar = (cmr) s4Var;
            }
            Pair pair = new Pair(cmrVar, uo3VarG);
            inputStream.close();
            return pair;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(inputStream, th);
                throw th2;
            }
        }
    }

    public static final eh4 S(sm3 sm3Var) {
        return new eh4(sm3Var, false);
    }

    public static ColorStateList T(ColorStateList colorStateList) {
        return colorStateList != null ? colorStateList : ColorStateList.valueOf(0);
    }

    public static boolean U(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i2 : iArr) {
            if (i2 == 16842910) {
                z = true;
            } else if (i2 == 16842908 || i2 == 16842919 || i2 == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }

    public static /* synthetic */ void V(v7a v7aVar, ErrorCode errorCode, Long l2, int i2) {
        if ((i2 & 1) != 0) {
            errorCode = null;
        }
        if ((i2 & 2) != 0) {
            l2 = null;
        }
        v7aVar.s(errorCode, l2);
    }

    public static final evd W(evd evdVar, evd evdVar2) {
        evdVar.getClass();
        evdVar2.getClass();
        fvd fvdVar = evdVar.a;
        fvd fvdVar2 = evdVar2.a;
        if (!evdVar.equals(evdVar2) && !fvdVar2.c()) {
            String str = fvdVar.a;
            String str2 = fvdVar2.a;
            if (!c.t(str, str2, false) || str.charAt(str2.length()) != '.') {
                return evdVar;
            }
        }
        if (fvdVar2.c()) {
            return evdVar;
        }
        return evdVar.equals(evdVar2) ? evd.c : new evd(fvdVar.a.substring(fvdVar2.a.length() + 1));
    }

    public static final roa X(pp00 pp00Var, Function1 function1, Object obj, rk5 rk5Var) {
        roa roaVar;
        wce wceVar = (wce) rk5Var;
        wceVar.A0(-422486745, pp00Var);
        boolean zI = pp00Var.i();
        df1 df1Var = pp00Var.a;
        if (zI) {
            wceVar.F0(-212166497);
            wceVar.C();
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                roaVar = roa.Visible;
            } else {
                roaVar = ((Boolean) function1.invoke(df1Var.j0())).booleanValue() ? roa.PostExit : roa.PreEnter;
            }
        } else {
            wceVar.F0(-211892364);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            if (((Boolean) function1.invoke(df1Var.j0())).booleanValue()) {
                uhlVar.setValue(Boolean.TRUE);
            }
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                roaVar = roa.Visible;
            } else {
                roaVar = ((Boolean) uhlVar.getValue()).booleanValue() ? roa.PostExit : roa.PreEnter;
            }
            wceVar.C();
        }
        wceVar.y();
        return roaVar;
    }

    public static final kg6 Y(ji6 ji6Var, boolean z, boolean z2) {
        ji6Var.getClass();
        int iB = sh5.B(ji6Var);
        if (iB == 0) {
            goi goiVar = (goi) ji6Var;
            int iC = coi.C(goiVar);
            if (iC == 0) {
                return new zf6(doi.j((doi) goiVar, z, null, null, null, 1007));
            }
            if (iC == 1) {
                return new zf6(foi.j((foi) goiVar, null, 223));
            }
            if (iC == 2) {
                return new zf6(eoi.j((eoi) goiVar));
            }
            k530.a();
            return null;
        }
        if (iB == 1) {
            wg wgVar = ((ki6) ji6Var).a;
            return z != wgVar.b().b() ? new gf6(wg.a(wgVar, pg.a(z))) : new gf6(wgVar);
        }
        if (iB != 2) {
            if (iB == 3) {
                sh5.u(ji6Var);
                throw null;
            }
            if (iB == 4) {
                return ((li6) ji6Var).b(z, z2);
            }
            if (iB != 5) {
                k530.l("Unsupported ContentUiModel. Cannot convert to ContentListUiModel");
                return null;
            }
            sh5.u(ji6Var);
            throw null;
        }
        riz rizVar = ((mi6) ji6Var).a;
        if (z == rizVar.d.a) {
            return new hg6(rizVar);
        }
        miz mizVar = new miz(z);
        long j2 = rizVar.a;
        liz lizVar = rizVar.b;
        niz nizVar = rizVar.c;
        kiz kizVar = rizVar.e;
        oiz oizVar = rizVar.f;
        i9p i9pVar = rizVar.g;
        lxm lxmVar = rizVar.h;
        lxmVar.getClass();
        return new hg6(new riz(j2, lizVar, nizVar, mizVar, kizVar, oizVar, i9pVar, lxmVar));
    }

    public static final vie Z(lcw lcwVar) {
        lcwVar.getClass();
        return new vie(lcwVar.getLatitude(), lcwVar.getLongitude(), (n3l) null);
    }

    public static final void a(pp00 pp00Var, Function1 function1, o7l o7lVar, ipa ipaVar, w1b w1bVar, Function2 function2, y3e y3eVar, rk5 rk5Var, int i2) {
        int i3;
        y3e y3eVar2;
        byte b2;
        y3e y3eVar3;
        y3e y3eVar4 = y3eVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1912839215);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(pp00Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(ipaVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(w1bVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i4 = i3 | 1572864;
        if ((12582912 & i2) == 0) {
            i4 |= wceVar.j(y3eVar4) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            uhl uhlVar = pp00Var.d;
            df1 df1Var = pp00Var.a;
            if (((Boolean) function1.invoke(((nqw) uhlVar).getValue())).booleanValue() || ((Boolean) function1.invoke(df1Var.j0())).booleanValue() || pp00Var.i() || pp00Var.d()) {
                wceVar.F0(-232386135);
                int i5 = i4 & 14;
                int i6 = i5 | 48;
                int i7 = i6 & 14;
                boolean z = ((i7 ^ 6) > 4 && wceVar.h(pp00Var)) || (i6 & 6) == 4;
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (z || objO0 == pk5Var) {
                    objO0 = df1Var.j0();
                    wceVar.R0(objO0);
                }
                if (pp00Var.i()) {
                    objO0 = df1Var.j0();
                }
                wceVar.F0(1844425648);
                roa roaVarX = X(pp00Var, function1, objO0, wceVar);
                wceVar.C();
                Object value = ((nqw) pp00Var.d).getValue();
                wceVar.F0(1844425648);
                roa roaVarX2 = X(pp00Var, function1, value, wceVar);
                wceVar.C();
                int i8 = i7 | 3072;
                int i9 = (i8 & 14) ^ 6;
                int i10 = i4;
                boolean z2 = (i9 > 4 && wceVar.h(pp00Var)) || (i8 & 6) == 4;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new pp00(new zhl(roaVarX), pp00Var, u.p(new StringBuilder(), pp00Var.c, " > EnterExitTransition"));
                    wceVar.R0(objO1);
                }
                pp00 pp00Var2 = (pp00) objO1;
                boolean zH = ((i9 > 4 && wceVar.h(pp00Var)) || (i8 & 6) == 4) | wceVar.h(pp00Var2);
                Object objO2 = wceVar.o0();
                if (zH || objO2 == pk5Var) {
                    objO2 = new um2(pp00Var, pp00Var2, (byte) 21);
                    wceVar.R0(objO2);
                }
                isg.f(pp00Var2, (Function1) objO2, wceVar);
                if (pp00Var.i()) {
                    pp00Var2.m(roaVarX, roaVarX2);
                } else {
                    pp00Var2.r(roaVarX2);
                    ((nqw) pp00Var2.k).setValue(Boolean.FALSE);
                }
                ipa ipaVarU = bpa.u(pp00Var2, ipaVar, wceVar, (i10 >> 6) & SyslogConstants.LOG_ALERT);
                uhl uhlVar2 = pp00Var2.d;
                df1 df1Var2 = pp00Var2.a;
                w1b w1bVarV = bpa.v(pp00Var2, w1bVar, wceVar, (i10 >> 9) & SyslogConstants.LOG_ALERT);
                uhl uhlVarN0 = al6.N0(function2, wceVar);
                Object objInvoke = function2.invoke(df1Var2.j0(), ((nqw) uhlVar2).getValue());
                boolean zH2 = wceVar.h(pp00Var2) | wceVar.h(uhlVarN0);
                Object objO3 = wceVar.o0();
                if (zH2 || objO3 == pk5Var) {
                    b2 = 0;
                    objO3 = new ed1(pp00Var2, uhlVarN0, null, b2);
                    wceVar.R0(objO3);
                } else {
                    b2 = 0;
                }
                uhl uhlVarP = oo3.P(wceVar, objInvoke, (Function2) objO3);
                Object objJ0 = df1Var2.j0();
                roa roaVar = roa.PostExit;
                if (objJ0 == roaVar && ((nqw) uhlVar2).getValue() == roaVar && ((Boolean) uhlVarP.getValue()).booleanValue()) {
                    wceVar.F0(-229368781);
                    wceVar.C();
                    y3eVar3 = y3eVar;
                } else {
                    wceVar.F0(-230699766);
                    byte b3 = i5 == 4 ? (byte) 1 : b2;
                    Object objO4 = wceVar.o0();
                    if (b3 != 0 || objO4 == pk5Var) {
                        objO4 = new pd1(pp00Var2);
                        wceVar.R0(objO4);
                    }
                    pd1 pd1Var = (pd1) objO4;
                    o7l o7lVarA = bpa.a(pp00Var2, ipaVarU, w1bVarV, "Built-in", wceVar, 199680, 8);
                    wceVar.F0(-7404393);
                    wceVar.C();
                    o7l o7lVarD = o7lVar.d(o7lVarA.d(l7l.b));
                    Object objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new yc1(pd1Var);
                        wceVar.R0(objO5);
                    }
                    yc1 yc1Var = (yc1) objO5;
                    int iHashCode = Long.hashCode(wceVar.N());
                    q2q q2qVarP = wceVar.P();
                    o7l o7lVarF = e78.F(wceVar, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, yc1Var, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    y3e y3eVar5 = y3eVar;
                    y3eVar5.invoke(pd1Var, wceVar, Integer.valueOf((i10 >> 18) & SyslogConstants.LOG_ALERT));
                    wceVar.z();
                    wceVar.C();
                    y3eVar3 = y3eVar5;
                }
                wceVar.C();
                y3eVar2 = y3eVar3;
            } else {
                wceVar.F0(-229362829);
                wceVar.C();
                y3eVar2 = y3eVar4;
            }
        } else {
            wceVar.w0();
            y3eVar2 = y3eVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cd1(pp00Var, function1, o7lVar, ipaVar, w1bVar, function2, y3eVar2, i2);
        }
    }

    public static final Point a0(lcw lcwVar) {
        lcwVar.getClass();
        Point pointFromLngLat = Point.fromLngLat(lcwVar.getLongitude(), lcwVar.getLatitude());
        pointFromLngLat.getClass();
        return pointFromLngLat;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0054  */
    /* JADX WARN: Code duplicated, block: B:35:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x0105  */
    /* JADX WARN: Code duplicated, block: B:73:0x0113  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void b(y05 y05Var, boolean z, o7l o7lVar, ipa ipaVar, w1b w1bVar, String str, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        ipa ipaVar2;
        int i5;
        w1b w1bVar2;
        int i6;
        int i7;
        gh5 gh5Var2;
        boolean z2;
        o7l o7lVar2;
        w1b w1bVar3;
        String str2;
        f6s f6sVarE;
        o7l o7lVar3;
        ipa ipaVarA;
        w1b w1bVarA;
        Object objO0;
        int i8;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1799879339);
        if ((i2 & 48) == 0) {
            i4 = (wceVar.i(z) ? 32 : 16) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 3072) == 0) {
                ipaVar2 = ipaVar;
                i4 |= wceVar.h(ipaVar2) ? 2048 : 1024;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    w1bVar2 = w1bVar;
                    if (wceVar.h(w1bVar2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 196608;
                if ((1572864 & i2) == 0) {
                    gh5Var2 = gh5Var;
                    if (wceVar.j(gh5Var2)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i7 |= i8;
                } else {
                    gh5Var2 = gh5Var;
                }
                if ((599185 & i7) != 599184) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i7 & 1, z2)) {
                    if (i9 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if (i10 != 0) {
                        ipaVarA = bpa.f(null, 3).a(bpa.e(null, null, 15));
                    } else {
                        ipaVarA = ipaVar2;
                    }
                    if (i5 != 0) {
                        w1bVarA = bpa.g(null, 3).a(bpa.l(null, null, 15));
                    } else {
                        w1bVarA = w1bVar2;
                    }
                    int i11 = i7 >> 3;
                    pp00 pp00VarF0 = hzg.f0(Boolean.valueOf(z), "AnimatedVisibility", wceVar, (i11 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), 0);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = qa0.z;
                        wceVar.R0(objO0);
                    }
                    h(pp00VarF0, (Function1) objO0, o7lVar3, ipaVarA, w1bVarA, gh5Var2, wceVar, (i7 & 57344) | (i7 & 896) | 48 | (i7 & 7168) | (i11 & 458752));
                    w1bVar3 = w1bVarA;
                    str2 = "AnimatedVisibility";
                    ipaVar2 = ipaVarA;
                    o7lVar2 = o7lVar3;
                } else {
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    w1bVar3 = w1bVar2;
                    str2 = str;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new jd1(y05Var, z, o7lVar2, ipaVar2, w1bVar3, str2, gh5Var, i2, i3);
                }
            }
            i4 |= 24576;
            w1bVar2 = w1bVar;
            i7 = i4 | 196608;
            if ((1572864 & i2) == 0) {
                gh5Var2 = gh5Var;
                if (wceVar.j(gh5Var2)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i7 |= i8;
            } else {
                gh5Var2 = gh5Var;
            }
            if ((599185 & i7) != 599184) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i7 & 1, z2)) {
                if (i9 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar;
                }
                if (i10 != 0) {
                    ipaVarA = bpa.f(null, 3).a(bpa.e(null, null, 15));
                } else {
                    ipaVarA = ipaVar2;
                }
                if (i5 != 0) {
                    w1bVarA = bpa.g(null, 3).a(bpa.l(null, null, 15));
                } else {
                    w1bVarA = w1bVar2;
                }
                int i12 = i7 >> 3;
                pp00 pp00VarF1 = hzg.f0(Boolean.valueOf(z), "AnimatedVisibility", wceVar, (i12 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), 0);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = qa0.z;
                    wceVar.R0(objO0);
                }
                h(pp00VarF1, (Function1) objO0, o7lVar3, ipaVarA, w1bVarA, gh5Var2, wceVar, (i7 & 57344) | (i7 & 896) | 48 | (i7 & 7168) | (i12 & 458752));
                w1bVar3 = w1bVarA;
                str2 = "AnimatedVisibility";
                ipaVar2 = ipaVarA;
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                w1bVar3 = w1bVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new jd1(y05Var, z, o7lVar2, ipaVar2, w1bVar3, str2, gh5Var, i2, i3);
            }
        }
        i4 |= 3072;
        ipaVar2 = ipaVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                w1bVar2 = w1bVar;
                if (wceVar.h(w1bVar2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i4 | 196608;
            if ((1572864 & i2) == 0) {
                gh5Var2 = gh5Var;
                if (wceVar.j(gh5Var2)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i7 |= i8;
            } else {
                gh5Var2 = gh5Var;
            }
            if ((599185 & i7) != 599184) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i7 & 1, z2)) {
                if (i9 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar;
                }
                if (i10 != 0) {
                    ipaVarA = bpa.f(null, 3).a(bpa.e(null, null, 15));
                } else {
                    ipaVarA = ipaVar2;
                }
                if (i5 != 0) {
                    w1bVarA = bpa.g(null, 3).a(bpa.l(null, null, 15));
                } else {
                    w1bVarA = w1bVar2;
                }
                int i13 = i7 >> 3;
                pp00 pp00VarF2 = hzg.f0(Boolean.valueOf(z), "AnimatedVisibility", wceVar, (i13 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), 0);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = qa0.z;
                    wceVar.R0(objO0);
                }
                h(pp00VarF2, (Function1) objO0, o7lVar3, ipaVarA, w1bVarA, gh5Var2, wceVar, (i7 & 57344) | (i7 & 896) | 48 | (i7 & 7168) | (i13 & 458752));
                w1bVar3 = w1bVarA;
                str2 = "AnimatedVisibility";
                ipaVar2 = ipaVarA;
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                w1bVar3 = w1bVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new jd1(y05Var, z, o7lVar2, ipaVar2, w1bVar3, str2, gh5Var, i2, i3);
            }
        }
        i4 |= 24576;
        w1bVar2 = w1bVar;
        i7 = i4 | 196608;
        if ((1572864 & i2) == 0) {
            gh5Var2 = gh5Var;
            if (wceVar.j(gh5Var2)) {
                i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i8 = 524288;
            }
            i7 |= i8;
        } else {
            gh5Var2 = gh5Var;
        }
        if ((599185 & i7) != 599184) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i7 & 1, z2)) {
            if (i9 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar;
            }
            if (i10 != 0) {
                ipaVarA = bpa.f(null, 3).a(bpa.e(null, null, 15));
            } else {
                ipaVarA = ipaVar2;
            }
            if (i5 != 0) {
                w1bVarA = bpa.g(null, 3).a(bpa.l(null, null, 15));
            } else {
                w1bVarA = w1bVar2;
            }
            int i14 = i7 >> 3;
            pp00 pp00VarF3 = hzg.f0(Boolean.valueOf(z), "AnimatedVisibility", wceVar, (i14 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), 0);
            objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = qa0.z;
                wceVar.R0(objO0);
            }
            h(pp00VarF3, (Function1) objO0, o7lVar3, ipaVarA, w1bVarA, gh5Var2, wceVar, (i7 & 57344) | (i7 & 896) | 48 | (i7 & 7168) | (i14 & 458752));
            w1bVar3 = w1bVarA;
            str2 = "AnimatedVisibility";
            ipaVar2 = ipaVarA;
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            w1bVar3 = w1bVar2;
            str2 = str;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jd1(y05Var, z, o7lVar2, ipaVar2, w1bVar3, str2, gh5Var, i2, i3);
        }
    }

    public static final Point b0(lcw lcwVar) {
        lcwVar.getClass();
        Point pointFromLngLat = Point.fromLngLat(lcwVar.getLongitude(), lcwVar.getLatitude());
        pointFromLngLat.getClass();
        return pointFromLngLat;
    }

    public static final void c(zhl zhlVar, o7l o7lVar, ipa ipaVar, w1b w1bVar, String str, gh5 gh5Var, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        String str2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1238803325);
        int i3 = i2 | (wceVar.h(zhlVar) ? 32 : 16) | 384 | (wceVar.h(ipaVar) ? 2048 : 1024) | (wceVar.h(w1bVar) ? 16384 : 8192) | 196608;
        if (wceVar.t0(i3 & 1, (599185 & i3) != 599184)) {
            pp00 pp00VarP = hzg.P(zhlVar, "AnimatedVisibility", wceVar, ((i3 >> 3) & 14) | 48);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = qa0.x;
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            h(pp00VarP, (Function1) objO0, l7lVar, ipaVar, w1bVar, gh5Var, wceVar, (i3 & 57344) | (i3 & 7168) | 432 | 196608);
            o7lVar2 = l7lVar;
            str2 = "AnimatedVisibility";
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            str2 = str;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fd1(zhlVar, o7lVar2, ipaVar, w1bVar, str2, gh5Var, i2);
        }
    }

    public static final lcw c0(Point point) {
        point.getClass();
        return new lcw(point.latitude(), point.longitude());
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void d(zhl zhlVar, o7l o7lVar, ipa ipaVar, w1b w1bVar, String str, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        ipa ipaVar2;
        int i6;
        int i7;
        boolean z;
        o7l o7lVar3;
        ipa ipaVar3;
        String str2;
        f6s f6sVarE;
        o7l o7lVar4;
        ipa ipaVarA;
        Object objO0;
        int i8;
        int i9;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(657024243);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? wceVar.h(zhlVar) : wceVar.j(zhlVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    ipaVar2 = ipaVar;
                    if (wceVar.h(ipaVar2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                if ((i2 & 3072) == 0) {
                    if (wceVar.h(w1bVar)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i4 |= i9;
                }
                i7 = i4 | 24576;
                if ((196608 & i2) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i8;
                }
                if ((74899 & i7) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i7 & 1, z)) {
                    if (i10 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        ipaVarA = bpa.f(null, 3).a(bpa.d());
                    } else {
                        ipaVarA = ipaVar2;
                    }
                    pp00 pp00VarP = hzg.P(zhlVar, "AnimatedVisibility", wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT));
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = qa0.A;
                        wceVar.R0(objO0);
                    }
                    Function1 function1 = (Function1) objO0;
                    int i11 = i7 << 3;
                    h(pp00VarP, function1, o7lVar4, ipaVarA, w1bVar, gh5Var, wceVar, (i11 & 57344) | (i11 & 896) | 48 | (i11 & 7168) | (i7 & 458752));
                    str2 = "AnimatedVisibility";
                    o7lVar3 = o7lVar4;
                    ipaVar3 = ipaVarA;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ipaVar3 = ipaVar2;
                    str2 = str;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new kd1(zhlVar, o7lVar3, ipaVar3, w1bVar, str2, gh5Var, i2, i3);
                }
            }
            i4 |= 384;
            ipaVar2 = ipaVar;
            if ((i2 & 3072) == 0) {
                if (wceVar.h(w1bVar)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            i7 = i4 | 24576;
            if ((196608 & i2) == 0) {
                if (wceVar.j(gh5Var)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i8;
            }
            if ((74899 & i7) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                if (i10 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    ipaVarA = bpa.f(null, 3).a(bpa.d());
                } else {
                    ipaVarA = ipaVar2;
                }
                pp00 pp00VarP2 = hzg.P(zhlVar, "AnimatedVisibility", wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT));
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = qa0.A;
                    wceVar.R0(objO0);
                }
                Function1 function2 = (Function1) objO0;
                int i12 = i7 << 3;
                h(pp00VarP2, function2, o7lVar4, ipaVarA, w1bVar, gh5Var, wceVar, (i12 & 57344) | (i12 & 896) | 48 | (i12 & 7168) | (i7 & 458752));
                str2 = "AnimatedVisibility";
                o7lVar3 = o7lVar4;
                ipaVar3 = ipaVarA;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ipaVar3 = ipaVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new kd1(zhlVar, o7lVar3, ipaVar3, w1bVar, str2, gh5Var, i2, i3);
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                ipaVar2 = ipaVar;
                if (wceVar.h(ipaVar2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            if ((i2 & 3072) == 0) {
                if (wceVar.h(w1bVar)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            i7 = i4 | 24576;
            if ((196608 & i2) == 0) {
                if (wceVar.j(gh5Var)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i8;
            }
            if ((74899 & i7) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                if (i10 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    ipaVarA = bpa.f(null, 3).a(bpa.d());
                } else {
                    ipaVarA = ipaVar2;
                }
                pp00 pp00VarP3 = hzg.P(zhlVar, "AnimatedVisibility", wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT));
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = qa0.A;
                    wceVar.R0(objO0);
                }
                Function1 function3 = (Function1) objO0;
                int i13 = i7 << 3;
                h(pp00VarP3, function3, o7lVar4, ipaVarA, w1bVar, gh5Var, wceVar, (i13 & 57344) | (i13 & 896) | 48 | (i13 & 7168) | (i7 & 458752));
                str2 = "AnimatedVisibility";
                o7lVar3 = o7lVar4;
                ipaVar3 = ipaVarA;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ipaVar3 = ipaVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new kd1(zhlVar, o7lVar3, ipaVar3, w1bVar, str2, gh5Var, i2, i3);
            }
        }
        i4 |= 384;
        ipaVar2 = ipaVar;
        if ((i2 & 3072) == 0) {
            if (wceVar.h(w1bVar)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i4 |= i9;
        }
        i7 = i4 | 24576;
        if ((196608 & i2) == 0) {
            if (wceVar.j(gh5Var)) {
                i8 = 131072;
            } else {
                i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i7 |= i8;
        }
        if ((74899 & i7) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i7 & 1, z)) {
            if (i10 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i5 != 0) {
                ipaVarA = bpa.f(null, 3).a(bpa.d());
            } else {
                ipaVarA = ipaVar2;
            }
            pp00 pp00VarP4 = hzg.P(zhlVar, "AnimatedVisibility", wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT));
            objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = qa0.A;
                wceVar.R0(objO0);
            }
            Function1 function4 = (Function1) objO0;
            int i14 = i7 << 3;
            h(pp00VarP4, function4, o7lVar4, ipaVarA, w1bVar, gh5Var, wceVar, (i14 & 57344) | (i14 & 896) | 48 | (i14 & 7168) | (i7 & 458752));
            str2 = "AnimatedVisibility";
            o7lVar3 = o7lVar4;
            ipaVar3 = ipaVarA;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            ipaVar3 = ipaVar2;
            str2 = str;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kd1(zhlVar, o7lVar3, ipaVar3, w1bVar, str2, gh5Var, i2, i3);
        }
    }

    public static void d0(String str) {
        try {
            HashMap map = DatabaseOfflineTileCache.m;
            DatabaseOfflineTileCache databaseOfflineTileCache = (DatabaseOfflineTileCache) map.get(str);
            if (databaseOfflineTileCache != null) {
                y.e("DbOTC", "Closing created DB instance for path " + str);
                databaseOfflineTileCache.g.q();
            }
            map.remove(str);
        } catch (Throwable th) {
            y.b("DbOTC", "Problem closing DB instance", th);
        }
    }

    public static final void e(pp00 pp00Var, Function1 function1, o7l o7lVar, ipa ipaVar, w1b w1bVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1699747442);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(pp00Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(ipaVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(w1bVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(gh5Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            h(pp00Var, function1, o7lVar, ipaVar, w1bVar, gh5Var, wceVar, i3 & 524286);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gd1(pp00Var, function1, o7lVar, ipaVar, w1bVar, gh5Var, i2, (byte) 0);
        }
    }

    public static Point e0(Point point, Point point2) {
        point.getClass();
        point2.getClass();
        double dAbs = Math.abs(point2.longitude() - point.longitude());
        if (dAbs <= 180.0d || dAbs >= 360.0d) {
            return point;
        }
        double dLongitude = point.longitude();
        if (point.longitude() > 0.0d && point2.longitude() < 0.0d) {
            dLongitude -= 360.0d;
        } else if (point.longitude() < 0.0d && point2.longitude() > 0.0d) {
            dLongitude += 360.0d;
        }
        Point pointFromLngLat = Point.fromLngLat(dLongitude, point.latitude());
        pointFromLngLat.getClass();
        return pointFromLngLat;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    public static final void f(boolean z, o7l o7lVar, ipa ipaVar, w1b w1bVar, String str, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        ipa ipaVarA;
        int i5;
        w1b w1bVar2;
        int i6;
        int i7;
        boolean z2;
        o7l o7lVar2;
        ipa ipaVar2;
        w1b w1bVar3;
        String str2;
        f6s f6sVarE;
        w1b w1bVarA;
        Object objO0;
        int i8;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(234057107);
        if ((i2 & 48) == 0) {
            i4 = (wceVar.i(z) ? 32 : 16) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i4 | 384;
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 3072) == 0) {
                ipaVarA = ipaVar;
                i9 |= wceVar.h(ipaVarA) ? 2048 : 1024;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    w1bVar2 = w1bVar;
                    if (wceVar.h(w1bVar2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i9 |= i6;
                }
                i7 = i9 | 196608;
                if ((1572864 & i2) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i7 |= i8;
                }
                if ((599185 & i7) != 599184) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i7 & 1, z2)) {
                    if (i10 != 0) {
                        ipaVarA = bpa.f(null, 3).a(bpa.b(null, 15));
                    }
                    ipa ipaVar3 = ipaVarA;
                    if (i5 != 0) {
                        w1bVarA = bpa.g(null, 3).a(bpa.i(null, 15));
                    } else {
                        w1bVarA = w1bVar2;
                    }
                    int i11 = i7 >> 3;
                    str2 = "AnimatedVisibility";
                    pp00 pp00VarF0 = hzg.f0(Boolean.valueOf(z), "AnimatedVisibility", wceVar, (i11 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), 0);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = qa0.y;
                        wceVar.R0(objO0);
                    }
                    l7l l7lVar = l7l.b;
                    h(pp00VarF0, (Function1) objO0, l7lVar, ipaVar3, w1bVarA, gh5Var, wceVar, (i7 & 896) | 48 | (i7 & 7168) | (i7 & 57344) | (458752 & i11));
                    o7lVar2 = l7lVar;
                    ipaVar2 = ipaVar3;
                    w1bVar3 = w1bVarA;
                } else {
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ipaVar2 = ipaVarA;
                    w1bVar3 = w1bVar2;
                    str2 = str;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new id1(z, o7lVar2, ipaVar2, w1bVar3, str2, gh5Var, i2, i3);
                }
            }
            i9 |= 24576;
            w1bVar2 = w1bVar;
            i7 = i9 | 196608;
            if ((1572864 & i2) == 0) {
                if (wceVar.j(gh5Var)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i7 |= i8;
            }
            if ((599185 & i7) != 599184) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i7 & 1, z2)) {
                if (i10 != 0) {
                    ipaVarA = bpa.f(null, 3).a(bpa.b(null, 15));
                }
                ipa ipaVar4 = ipaVarA;
                if (i5 != 0) {
                    w1bVarA = bpa.g(null, 3).a(bpa.i(null, 15));
                } else {
                    w1bVarA = w1bVar2;
                }
                int i12 = i7 >> 3;
                str2 = "AnimatedVisibility";
                pp00 pp00VarF1 = hzg.f0(Boolean.valueOf(z), "AnimatedVisibility", wceVar, (i12 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), 0);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = qa0.y;
                    wceVar.R0(objO0);
                }
                l7l l7lVar2 = l7l.b;
                h(pp00VarF1, (Function1) objO0, l7lVar2, ipaVar4, w1bVarA, gh5Var, wceVar, (i7 & 896) | 48 | (i7 & 7168) | (i7 & 57344) | (458752 & i12));
                o7lVar2 = l7lVar2;
                ipaVar2 = ipaVar4;
                w1bVar3 = w1bVarA;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                ipaVar2 = ipaVarA;
                w1bVar3 = w1bVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new id1(z, o7lVar2, ipaVar2, w1bVar3, str2, gh5Var, i2, i3);
            }
        }
        i9 = i4 | 3456;
        ipaVarA = ipaVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                w1bVar2 = w1bVar;
                if (wceVar.h(w1bVar2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i9 |= i6;
            }
            i7 = i9 | 196608;
            if ((1572864 & i2) == 0) {
                if (wceVar.j(gh5Var)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i7 |= i8;
            }
            if ((599185 & i7) != 599184) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i7 & 1, z2)) {
                if (i10 != 0) {
                    ipaVarA = bpa.f(null, 3).a(bpa.b(null, 15));
                }
                ipa ipaVar5 = ipaVarA;
                if (i5 != 0) {
                    w1bVarA = bpa.g(null, 3).a(bpa.i(null, 15));
                } else {
                    w1bVarA = w1bVar2;
                }
                int i13 = i7 >> 3;
                str2 = "AnimatedVisibility";
                pp00 pp00VarF2 = hzg.f0(Boolean.valueOf(z), "AnimatedVisibility", wceVar, (i13 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), 0);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = qa0.y;
                    wceVar.R0(objO0);
                }
                l7l l7lVar3 = l7l.b;
                h(pp00VarF2, (Function1) objO0, l7lVar3, ipaVar5, w1bVarA, gh5Var, wceVar, (i7 & 896) | 48 | (i7 & 7168) | (i7 & 57344) | (458752 & i13));
                o7lVar2 = l7lVar3;
                ipaVar2 = ipaVar5;
                w1bVar3 = w1bVarA;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                ipaVar2 = ipaVarA;
                w1bVar3 = w1bVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new id1(z, o7lVar2, ipaVar2, w1bVar3, str2, gh5Var, i2, i3);
            }
        }
        i9 |= 24576;
        w1bVar2 = w1bVar;
        i7 = i9 | 196608;
        if ((1572864 & i2) == 0) {
            if (wceVar.j(gh5Var)) {
                i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i8 = 524288;
            }
            i7 |= i8;
        }
        if ((599185 & i7) != 599184) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i7 & 1, z2)) {
            if (i10 != 0) {
                ipaVarA = bpa.f(null, 3).a(bpa.b(null, 15));
            }
            ipa ipaVar6 = ipaVarA;
            if (i5 != 0) {
                w1bVarA = bpa.g(null, 3).a(bpa.i(null, 15));
            } else {
                w1bVarA = w1bVar2;
            }
            int i14 = i7 >> 3;
            str2 = "AnimatedVisibility";
            pp00 pp00VarF3 = hzg.f0(Boolean.valueOf(z), "AnimatedVisibility", wceVar, (i14 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), 0);
            objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = qa0.y;
                wceVar.R0(objO0);
            }
            l7l l7lVar4 = l7l.b;
            h(pp00VarF3, (Function1) objO0, l7lVar4, ipaVar6, w1bVarA, gh5Var, wceVar, (i7 & 896) | 48 | (i7 & 7168) | (i7 & 57344) | (458752 & i14));
            o7lVar2 = l7lVar4;
            ipaVar2 = ipaVar6;
            w1bVar3 = w1bVarA;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            ipaVar2 = ipaVarA;
            w1bVar3 = w1bVar2;
            str2 = str;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new id1(z, o7lVar2, ipaVar2, w1bVar3, str2, gh5Var, i2, i3);
        }
    }

    public static Context f0(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i, i2, i3);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        boolean z = (context instanceof qj6) && ((qj6) context).a == resourceId;
        if (resourceId == 0 || z) {
            return context;
        }
        qj6 qj6Var = new qj6(context, resourceId);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, h);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            qj6Var.getTheme().applyStyle(resourceId2, true);
        }
        return qj6Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x011e  */
    /* JADX WARN: Code duplicated, block: B:87:0x012c  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void g(boolean z, o7l o7lVar, ipa ipaVar, w1b w1bVar, String str, y3e y3eVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        ipa ipaVar2;
        int i6;
        int i7;
        w1b w1bVar2;
        int i8;
        int i9;
        int i10;
        boolean z2;
        o7l o7lVar3;
        ipa ipaVar3;
        w1b w1bVar3;
        String str2;
        f6s f6sVarE;
        o7l o7lVar4;
        ipa ipaVarA;
        w1b w1bVarA;
        String str3;
        Object objO0;
        int i11;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1448730565);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    ipaVar2 = ipaVar;
                    if (wceVar.h(ipaVar2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & 3072) == 0) {
                        w1bVar2 = w1bVar;
                        if (wceVar.h(w1bVar2)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((i2 & 24576) == 0) {
                            if (wceVar.h(str)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                        if ((196608 & i2) == 0) {
                            if (wceVar.j(y3eVar)) {
                                i11 = 131072;
                            } else {
                                i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i4 |= i11;
                        }
                        if ((74899 & i4) != 74898) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (wceVar.t0(i4 & 1, z2)) {
                            if (i12 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i5 != 0) {
                                ipaVarA = bpa.f(null, 3).a(bpa.d());
                            } else {
                                ipaVarA = ipaVar2;
                            }
                            if (i7 != 0) {
                                w1bVarA = bpa.k().a(bpa.g(null, 3));
                            } else {
                                w1bVarA = w1bVar2;
                            }
                            if (i9 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str;
                            }
                            pp00 pp00VarF0 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                            objO0 = wceVar.o0();
                            if (objO0 == qk5.a) {
                                objO0 = qa0.w;
                                wceVar.R0(objO0);
                            }
                            Function1 function1 = (Function1) objO0;
                            int i13 = i4 << 3;
                            h(pp00VarF0, function1, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i13 & 57344) | (i13 & 896) | 48 | (i13 & 7168) | (i4 & 458752));
                            str2 = str3;
                            o7lVar3 = o7lVar4;
                            ipaVar3 = ipaVarA;
                            w1bVar3 = w1bVarA;
                        } else {
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            ipaVar3 = ipaVar2;
                            w1bVar3 = w1bVar2;
                            str2 = str;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                        }
                    }
                    i4 |= 24576;
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(y3eVar)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (wceVar.t0(i4 & 1, z2)) {
                        if (i12 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            ipaVarA = bpa.f(null, 3).a(bpa.d());
                        } else {
                            ipaVarA = ipaVar2;
                        }
                        if (i7 != 0) {
                            w1bVarA = bpa.k().a(bpa.g(null, 3));
                        } else {
                            w1bVarA = w1bVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        pp00 pp00VarF1 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = qa0.w;
                            wceVar.R0(objO0);
                        }
                        Function1 function2 = (Function1) objO0;
                        int i14 = i4 << 3;
                        h(pp00VarF1, function2, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i14 & 57344) | (i14 & 896) | 48 | (i14 & 7168) | (i4 & 458752));
                        str2 = str3;
                        o7lVar3 = o7lVar4;
                        ipaVar3 = ipaVarA;
                        w1bVar3 = w1bVarA;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        ipaVar3 = ipaVar2;
                        w1bVar3 = w1bVar2;
                        str2 = str;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                    }
                }
                i4 |= 3072;
                w1bVar2 = w1bVar;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        if (wceVar.h(str)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(y3eVar)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (wceVar.t0(i4 & 1, z2)) {
                        if (i12 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            ipaVarA = bpa.f(null, 3).a(bpa.d());
                        } else {
                            ipaVarA = ipaVar2;
                        }
                        if (i7 != 0) {
                            w1bVarA = bpa.k().a(bpa.g(null, 3));
                        } else {
                            w1bVarA = w1bVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        pp00 pp00VarF2 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = qa0.w;
                            wceVar.R0(objO0);
                        }
                        Function1 function3 = (Function1) objO0;
                        int i15 = i4 << 3;
                        h(pp00VarF2, function3, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i15 & 57344) | (i15 & 896) | 48 | (i15 & 7168) | (i4 & 458752));
                        str2 = str3;
                        o7lVar3 = o7lVar4;
                        ipaVar3 = ipaVarA;
                        w1bVar3 = w1bVarA;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        ipaVar3 = ipaVar2;
                        w1bVar3 = w1bVar2;
                        str2 = str;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                    }
                }
                i4 |= 24576;
                if ((196608 & i2) == 0) {
                    if (wceVar.j(y3eVar)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i4 & 1, z2)) {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        ipaVarA = bpa.f(null, 3).a(bpa.d());
                    } else {
                        ipaVarA = ipaVar2;
                    }
                    if (i7 != 0) {
                        w1bVarA = bpa.k().a(bpa.g(null, 3));
                    } else {
                        w1bVarA = w1bVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    pp00 pp00VarF3 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = qa0.w;
                        wceVar.R0(objO0);
                    }
                    Function1 function4 = (Function1) objO0;
                    int i16 = i4 << 3;
                    h(pp00VarF3, function4, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i16 & 57344) | (i16 & 896) | 48 | (i16 & 7168) | (i4 & 458752));
                    str2 = str3;
                    o7lVar3 = o7lVar4;
                    ipaVar3 = ipaVarA;
                    w1bVar3 = w1bVarA;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ipaVar3 = ipaVar2;
                    w1bVar3 = w1bVar2;
                    str2 = str;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                }
            }
            i4 |= 384;
            ipaVar2 = ipaVar;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    w1bVar2 = w1bVar;
                    if (wceVar.h(w1bVar2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        if (wceVar.h(str)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(y3eVar)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (wceVar.t0(i4 & 1, z2)) {
                        if (i12 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            ipaVarA = bpa.f(null, 3).a(bpa.d());
                        } else {
                            ipaVarA = ipaVar2;
                        }
                        if (i7 != 0) {
                            w1bVarA = bpa.k().a(bpa.g(null, 3));
                        } else {
                            w1bVarA = w1bVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        pp00 pp00VarF4 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = qa0.w;
                            wceVar.R0(objO0);
                        }
                        Function1 function5 = (Function1) objO0;
                        int i17 = i4 << 3;
                        h(pp00VarF4, function5, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i17 & 57344) | (i17 & 896) | 48 | (i17 & 7168) | (i4 & 458752));
                        str2 = str3;
                        o7lVar3 = o7lVar4;
                        ipaVar3 = ipaVarA;
                        w1bVar3 = w1bVarA;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        ipaVar3 = ipaVar2;
                        w1bVar3 = w1bVar2;
                        str2 = str;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                    }
                }
                i4 |= 24576;
                if ((196608 & i2) == 0) {
                    if (wceVar.j(y3eVar)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i4 & 1, z2)) {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        ipaVarA = bpa.f(null, 3).a(bpa.d());
                    } else {
                        ipaVarA = ipaVar2;
                    }
                    if (i7 != 0) {
                        w1bVarA = bpa.k().a(bpa.g(null, 3));
                    } else {
                        w1bVarA = w1bVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    pp00 pp00VarF5 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = qa0.w;
                        wceVar.R0(objO0);
                    }
                    Function1 function6 = (Function1) objO0;
                    int i18 = i4 << 3;
                    h(pp00VarF5, function6, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i4 & 458752));
                    str2 = str3;
                    o7lVar3 = o7lVar4;
                    ipaVar3 = ipaVarA;
                    w1bVar3 = w1bVarA;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ipaVar3 = ipaVar2;
                    w1bVar3 = w1bVar2;
                    str2 = str;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                }
            }
            i4 |= 3072;
            w1bVar2 = w1bVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    if (wceVar.h(str)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((196608 & i2) == 0) {
                    if (wceVar.j(y3eVar)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i4 & 1, z2)) {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        ipaVarA = bpa.f(null, 3).a(bpa.d());
                    } else {
                        ipaVarA = ipaVar2;
                    }
                    if (i7 != 0) {
                        w1bVarA = bpa.k().a(bpa.g(null, 3));
                    } else {
                        w1bVarA = w1bVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    pp00 pp00VarF6 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = qa0.w;
                        wceVar.R0(objO0);
                    }
                    Function1 function7 = (Function1) objO0;
                    int i19 = i4 << 3;
                    h(pp00VarF6, function7, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | (i4 & 458752));
                    str2 = str3;
                    o7lVar3 = o7lVar4;
                    ipaVar3 = ipaVarA;
                    w1bVar3 = w1bVarA;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ipaVar3 = ipaVar2;
                    w1bVar3 = w1bVar2;
                    str2 = str;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                }
            }
            i4 |= 24576;
            if ((196608 & i2) == 0) {
                if (wceVar.j(y3eVar)) {
                    i11 = 131072;
                } else {
                    i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i11;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i12 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    ipaVarA = bpa.f(null, 3).a(bpa.d());
                } else {
                    ipaVarA = ipaVar2;
                }
                if (i7 != 0) {
                    w1bVarA = bpa.k().a(bpa.g(null, 3));
                } else {
                    w1bVarA = w1bVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                pp00 pp00VarF7 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = qa0.w;
                    wceVar.R0(objO0);
                }
                Function1 function8 = (Function1) objO0;
                int i110 = i4 << 3;
                h(pp00VarF7, function8, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i110 & 57344) | (i110 & 896) | 48 | (i110 & 7168) | (i4 & 458752));
                str2 = str3;
                o7lVar3 = o7lVar4;
                ipaVar3 = ipaVarA;
                w1bVar3 = w1bVarA;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ipaVar3 = ipaVar2;
                w1bVar3 = w1bVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                ipaVar2 = ipaVar;
                if (wceVar.h(ipaVar2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    w1bVar2 = w1bVar;
                    if (wceVar.h(w1bVar2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        if (wceVar.h(str)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(y3eVar)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (wceVar.t0(i4 & 1, z2)) {
                        if (i12 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            ipaVarA = bpa.f(null, 3).a(bpa.d());
                        } else {
                            ipaVarA = ipaVar2;
                        }
                        if (i7 != 0) {
                            w1bVarA = bpa.k().a(bpa.g(null, 3));
                        } else {
                            w1bVarA = w1bVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        pp00 pp00VarF8 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = qa0.w;
                            wceVar.R0(objO0);
                        }
                        Function1 function9 = (Function1) objO0;
                        int i111 = i4 << 3;
                        h(pp00VarF8, function9, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i111 & 57344) | (i111 & 896) | 48 | (i111 & 7168) | (i4 & 458752));
                        str2 = str3;
                        o7lVar3 = o7lVar4;
                        ipaVar3 = ipaVarA;
                        w1bVar3 = w1bVarA;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        ipaVar3 = ipaVar2;
                        w1bVar3 = w1bVar2;
                        str2 = str;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                    }
                }
                i4 |= 24576;
                if ((196608 & i2) == 0) {
                    if (wceVar.j(y3eVar)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i4 & 1, z2)) {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        ipaVarA = bpa.f(null, 3).a(bpa.d());
                    } else {
                        ipaVarA = ipaVar2;
                    }
                    if (i7 != 0) {
                        w1bVarA = bpa.k().a(bpa.g(null, 3));
                    } else {
                        w1bVarA = w1bVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    pp00 pp00VarF9 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = qa0.w;
                        wceVar.R0(objO0);
                    }
                    Function1 function10 = (Function1) objO0;
                    int i112 = i4 << 3;
                    h(pp00VarF9, function10, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i112 & 57344) | (i112 & 896) | 48 | (i112 & 7168) | (i4 & 458752));
                    str2 = str3;
                    o7lVar3 = o7lVar4;
                    ipaVar3 = ipaVarA;
                    w1bVar3 = w1bVarA;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ipaVar3 = ipaVar2;
                    w1bVar3 = w1bVar2;
                    str2 = str;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                }
            }
            i4 |= 3072;
            w1bVar2 = w1bVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    if (wceVar.h(str)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((196608 & i2) == 0) {
                    if (wceVar.j(y3eVar)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i4 & 1, z2)) {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        ipaVarA = bpa.f(null, 3).a(bpa.d());
                    } else {
                        ipaVarA = ipaVar2;
                    }
                    if (i7 != 0) {
                        w1bVarA = bpa.k().a(bpa.g(null, 3));
                    } else {
                        w1bVarA = w1bVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    pp00 pp00VarF10 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = qa0.w;
                        wceVar.R0(objO0);
                    }
                    Function1 function11 = (Function1) objO0;
                    int i113 = i4 << 3;
                    h(pp00VarF10, function11, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i113 & 57344) | (i113 & 896) | 48 | (i113 & 7168) | (i4 & 458752));
                    str2 = str3;
                    o7lVar3 = o7lVar4;
                    ipaVar3 = ipaVarA;
                    w1bVar3 = w1bVarA;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ipaVar3 = ipaVar2;
                    w1bVar3 = w1bVar2;
                    str2 = str;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                }
            }
            i4 |= 24576;
            if ((196608 & i2) == 0) {
                if (wceVar.j(y3eVar)) {
                    i11 = 131072;
                } else {
                    i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i11;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i12 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    ipaVarA = bpa.f(null, 3).a(bpa.d());
                } else {
                    ipaVarA = ipaVar2;
                }
                if (i7 != 0) {
                    w1bVarA = bpa.k().a(bpa.g(null, 3));
                } else {
                    w1bVarA = w1bVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                pp00 pp00VarF11 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = qa0.w;
                    wceVar.R0(objO0);
                }
                Function1 function12 = (Function1) objO0;
                int i114 = i4 << 3;
                h(pp00VarF11, function12, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i114 & 57344) | (i114 & 896) | 48 | (i114 & 7168) | (i4 & 458752));
                str2 = str3;
                o7lVar3 = o7lVar4;
                ipaVar3 = ipaVarA;
                w1bVar3 = w1bVarA;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ipaVar3 = ipaVar2;
                w1bVar3 = w1bVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
            }
        }
        i4 |= 384;
        ipaVar2 = ipaVar;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & 3072) == 0) {
                w1bVar2 = w1bVar;
                if (wceVar.h(w1bVar2)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    if (wceVar.h(str)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((196608 & i2) == 0) {
                    if (wceVar.j(y3eVar)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i4 & 1, z2)) {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        ipaVarA = bpa.f(null, 3).a(bpa.d());
                    } else {
                        ipaVarA = ipaVar2;
                    }
                    if (i7 != 0) {
                        w1bVarA = bpa.k().a(bpa.g(null, 3));
                    } else {
                        w1bVarA = w1bVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    pp00 pp00VarF12 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = qa0.w;
                        wceVar.R0(objO0);
                    }
                    Function1 function13 = (Function1) objO0;
                    int i115 = i4 << 3;
                    h(pp00VarF12, function13, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i115 & 57344) | (i115 & 896) | 48 | (i115 & 7168) | (i4 & 458752));
                    str2 = str3;
                    o7lVar3 = o7lVar4;
                    ipaVar3 = ipaVarA;
                    w1bVar3 = w1bVarA;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ipaVar3 = ipaVar2;
                    w1bVar3 = w1bVar2;
                    str2 = str;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
                }
            }
            i4 |= 24576;
            if ((196608 & i2) == 0) {
                if (wceVar.j(y3eVar)) {
                    i11 = 131072;
                } else {
                    i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i11;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i12 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    ipaVarA = bpa.f(null, 3).a(bpa.d());
                } else {
                    ipaVarA = ipaVar2;
                }
                if (i7 != 0) {
                    w1bVarA = bpa.k().a(bpa.g(null, 3));
                } else {
                    w1bVarA = w1bVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                pp00 pp00VarF13 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = qa0.w;
                    wceVar.R0(objO0);
                }
                Function1 function14 = (Function1) objO0;
                int i116 = i4 << 3;
                h(pp00VarF13, function14, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i116 & 57344) | (i116 & 896) | 48 | (i116 & 7168) | (i4 & 458752));
                str2 = str3;
                o7lVar3 = o7lVar4;
                ipaVar3 = ipaVarA;
                w1bVar3 = w1bVarA;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ipaVar3 = ipaVar2;
                w1bVar3 = w1bVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
            }
        }
        i4 |= 3072;
        w1bVar2 = w1bVar;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((i2 & 24576) == 0) {
                if (wceVar.h(str)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            if ((196608 & i2) == 0) {
                if (wceVar.j(y3eVar)) {
                    i11 = 131072;
                } else {
                    i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i11;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i12 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    ipaVarA = bpa.f(null, 3).a(bpa.d());
                } else {
                    ipaVarA = ipaVar2;
                }
                if (i7 != 0) {
                    w1bVarA = bpa.k().a(bpa.g(null, 3));
                } else {
                    w1bVarA = w1bVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                pp00 pp00VarF14 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = qa0.w;
                    wceVar.R0(objO0);
                }
                Function1 function15 = (Function1) objO0;
                int i117 = i4 << 3;
                h(pp00VarF14, function15, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i117 & 57344) | (i117 & 896) | 48 | (i117 & 7168) | (i4 & 458752));
                str2 = str3;
                o7lVar3 = o7lVar4;
                ipaVar3 = ipaVarA;
                w1bVar3 = w1bVarA;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ipaVar3 = ipaVar2;
                w1bVar3 = w1bVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
            }
        }
        i4 |= 24576;
        if ((196608 & i2) == 0) {
            if (wceVar.j(y3eVar)) {
                i11 = 131072;
            } else {
                i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i11;
        }
        if ((74899 & i4) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i12 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i5 != 0) {
                ipaVarA = bpa.f(null, 3).a(bpa.d());
            } else {
                ipaVarA = ipaVar2;
            }
            if (i7 != 0) {
                w1bVarA = bpa.k().a(bpa.g(null, 3));
            } else {
                w1bVarA = w1bVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str;
            }
            pp00 pp00VarF15 = hzg.f0(Boolean.valueOf(z), str3, wceVar, (i4 & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 0);
            objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = qa0.w;
                wceVar.R0(objO0);
            }
            Function1 function16 = (Function1) objO0;
            int i118 = i4 << 3;
            h(pp00VarF15, function16, o7lVar4, ipaVarA, w1bVarA, y3eVar, wceVar, (i118 & 57344) | (i118 & 896) | 48 | (i118 & 7168) | (i4 & 458752));
            str2 = str3;
            o7lVar3 = o7lVar4;
            ipaVar3 = ipaVarA;
            w1bVar3 = w1bVarA;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            ipaVar3 = ipaVar2;
            w1bVar3 = w1bVar2;
            str2 = str;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hd1(z, o7lVar3, ipaVar3, w1bVar3, str2, y3eVar, i2, i3);
        }
    }

    public static Point g0(Point point) {
        point.getClass();
        double dLongitude = point.longitude();
        double d2 = dLongitude - 180.0d;
        if (Math.abs(d2) < 1.0E-6d) {
            dLongitude = -180.0d;
        } else {
            double d3 = dLongitude - (-180.0d);
            if ((d3 <= 1.0E-6d && Math.abs(d3) >= 1.0E-6d) || d2 >= -1.0E-6d) {
                double d4 = (d3 % 360.0d) - 180.0d;
                dLongitude = dLongitude < -180.0d ? d4 + 360.0d : d4;
            }
        }
        if (Double.isNaN(dLongitude)) {
            Point pointFromLngLat = Point.fromLngLat(point.longitude(), point.latitude());
            pointFromLngLat.getClass();
            return pointFromLngLat;
        }
        Point pointFromLngLat2 = Point.fromLngLat(dLongitude, point.latitude());
        pointFromLngLat2.getClass();
        return pointFromLngLat2;
    }

    public static final void h(pp00 pp00Var, Function1 function1, o7l o7lVar, ipa ipaVar, w1b w1bVar, y3e y3eVar, rk5 rk5Var, int i2) {
        int i3;
        ipa ipaVar2;
        w1b w1bVar2;
        y3e y3eVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1706321816);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(pp00Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            ipaVar2 = ipaVar;
            i3 |= wceVar.h(ipaVar2) ? 2048 : 1024;
        } else {
            ipaVar2 = ipaVar;
        }
        if ((i2 & 24576) == 0) {
            w1bVar2 = w1bVar;
            i3 |= wceVar.h(w1bVar2) ? 16384 : 8192;
        } else {
            w1bVar2 = w1bVar;
        }
        if ((i2 & 196608) == 0) {
            y3eVar2 = y3eVar;
            i3 |= wceVar.j(y3eVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            y3eVar2 = y3eVar;
        }
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new md1(function1, pp00Var);
                wceVar.R0(objO0);
            }
            o7l o7lVarS = vbh.S(o7lVar, (y3e) objO0);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = va1.l;
                wceVar.R0(objO1);
            }
            a(pp00Var, function1, o7lVarS, ipaVar2, w1bVar2, (Function2) objO1, y3eVar2, wceVar, 196608 | i5 | i4 | (i3 & 7168) | (57344 & i3) | ((i3 << 6) & 29360128));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gd1(pp00Var, function1, o7lVar, ipaVar, w1bVar, y3eVar, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00b8 A[Catch: all -> 0x00b4, PHI: r2
  0x00b8: PHI (r2v1 java.lang.Thread) = (r2v0 java.lang.Thread), (r2v11 java.lang.Thread) binds: [B:7:0x000c, B:47:0x00b0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:46:0x00ae, B:62:0x00e7, B:12:0x0023, B:52:0x00b7, B:53:0x00b8, B:65:0x00eb, B:54:0x00b9, B:60:0x00e5, B:59:0x00c3, B:13:0x0024, B:15:0x0031, B:25:0x004b, B:26:0x0052, B:28:0x005d, B:34:0x0072, B:35:0x0079, B:43:0x008a, B:44:0x00ac, B:18:0x0040), top: B:77:0x0003, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized ClassLoader h0() {
        ClassLoader classLoader;
        SecurityException e2;
        Thread thread;
        ThreadGroup threadGroup;
        classLoader = a;
        if (classLoader == null) {
            Thread thread2 = b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = b.getContextClassLoader();
                    } catch (SecurityException e3) {
                        String message = e3.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 41);
                        sb.append("Failed to get thread context classloader ");
                        sb.append(message);
                        Log.w("DynamiteLoaderV2CL", sb.toString());
                    }
                }
                classLoader = contextClassLoader;
                a = classLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i2 = 0;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i3];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i3++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i2 >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i2];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i2++;
                                }
                                if (thread == null) {
                                    try {
                                        b82 b82Var = new b82(threadGroup, "GmsDynamite");
                                        try {
                                            b82Var.setContextClassLoader(null);
                                            b82Var.start();
                                            thread = b82Var;
                                        } catch (SecurityException e4) {
                                            e2 = e4;
                                            thread = b82Var;
                                            String message2 = e2.getMessage();
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 39);
                                            sb2.append("Failed to enumerate thread/threadgroup ");
                                            sb2.append(message2);
                                            Log.w("DynamiteLoaderV2CL", sb2.toString());
                                        }
                                    } catch (SecurityException e5) {
                                        e2 = e5;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (SecurityException e6) {
                            e2 = e6;
                            thread = null;
                        }
                    }
                    thread2 = thread;
                }
                b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = b.getContextClassLoader();
                    }
                }
                classLoader = contextClassLoader;
                a = classLoader;
            }
        }
        return classLoader;
    }

    public static final long i(float f2, boolean z, boolean z2) {
        return (((z ? 1L : 0L) | (z2 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32);
    }

    public static final jwt j(zis zisVar, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        float f2 = zisVar.a;
        float f3 = zisVar.b;
        float f4 = zisVar.c;
        float f5 = zisVar.d;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        return new jwt(f2, f3, f4, f5, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final void k(tfg tfgVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        fqw fqwVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1761778860);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(tfgVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 16;
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.e(48.0f) ? 32 : 16;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar2.F0(-852365824);
            j39 j39Var = (j39) wceVar2.n(lm5.h);
            vlf vlfVar = vlf.u;
            float fX0 = j39Var.x0(48.0f - isg.E(uiy.Size200, wceVar2, 48));
            wceVar2.C();
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar2.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = cn3.a(0.0f);
                wceVar2.R0(objO1);
            }
            hb1 hb1Var = (hb1) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = pqw.b(new de1(hb1Var, (byte) 22));
                wceVar2.R0(objO2);
            }
            w5x w5xVar = (w5x) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = b.a(0.0f);
                wceVar2.R0(objO3);
            }
            fqw fqwVar2 = (fqw) objO3;
            boolean zJ = wceVar2.j(hb1Var) | wceVar2.e(fX0) | ((i3 & 14) == 4);
            Object objO4 = wceVar2.o0();
            if (zJ || objO4 == pk5Var) {
                fqwVar = fqwVar2;
                i5v i5vVar = new i5v(hb1Var, hqwVar, tfgVar, fqwVar, fX0, null);
                wceVar2.R0(i5vVar);
                objO4 = i5vVar;
            } else {
                fqwVar = fqwVar2;
            }
            isg.k(wceVar2, hqwVar, (Function2) objO4);
            l7l l7lVar = l7l.b;
            o7l o7lVarC = phw.c(ut3.J0(l7lVar, 4.0f, 0.0f, 0.0f, 0.0f, 14), 1.0f);
            x05 x05VarA = v05.a(al6.f, jy9.o, wceVar2, 6);
            int iHashCode = Long.hashCode(wceVar2.N());
            q2q q2qVarP = wceVar2.P();
            o7l o7lVarF = e78.F(wceVar2, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.U()) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = new um2(fqwVar, w5xVar, b2);
                wceVar2.R0(objO5);
            }
            o7l o7lVarZ = ln1.Z(l7lVar, (Function1) objO5);
            cpy cpyVar = (cpy) tfgVar.b.get(hqwVar.g());
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            vlfVar.I(cpyVar, o7lVarZ, null, o29.d, null, 0, 0, null, null, null, wceVar, 48, 0, 1012);
            wceVar.z();
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pj3(tfgVar, i2, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0100  */
    /* JADX WARN: Code duplicated, block: B:71:0x0103  */
    /* JADX WARN: Code duplicated, block: B:74:0x0109  */
    /* JADX WARN: Code duplicated, block: B:75:0x010c  */
    /* JADX WARN: Code duplicated, block: B:79:0x012c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0146  */
    /* JADX WARN: Code duplicated, block: B:83:0x0149  */
    /* JADX WARN: Code duplicated, block: B:85:0x0151  */
    /* JADX WARN: Code duplicated, block: B:86:0x0154  */
    /* JADX WARN: Code duplicated, block: B:89:0x021b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0231  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x00c9, please report this as an issue */
    public static final void l(final vly vlyVar, final Function1 function1, final o7l o7lVar, boolean z, final ioy ioyVar, Function2 function2, np20 np20Var, final fih fihVar, final dih dihVar, final boolean z2, int i2, int i3, rwv rwvVar, final mr8 mr8Var, rk5 rk5Var, final int i4, final int i5) {
        Function2 function3;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        wce wceVar;
        final boolean z4;
        final np20 np20Var2;
        final int i10;
        final int i11;
        final rwv rwvVar2;
        final Function2 function4;
        f6s f6sVarE;
        int i12;
        sn6 sn6Var;
        vn6 vn6Var;
        un6 un6Var;
        un6 un6Var2;
        un6 un6Var3;
        final rwv rwvVarB;
        int i13;
        final np20 np20Var3;
        final boolean z5;
        int i14;
        Object objO0;
        long jB;
        long j2;
        long j3;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1470183117);
        int i15 = i4 | (wceVar2.h(vlyVar) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128) | 27648 | (wceVar2.h(ioyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        int i16 = i15 | 1572864;
        int i17 = i5 & 128;
        if (i17 == 0) {
            if ((i4 & 12582912) == 0) {
                function3 = function2;
                i16 |= wceVar2.j(function3) ? 8388608 : 4194304;
            }
            i6 = i16 | 905969664;
            if (wceVar2.h(dihVar)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            int i18 = i7 | 47800758;
            if (wceVar2.h(mr8Var)) {
                i8 = 536870912;
            } else {
                i8 = 268435456;
            }
            i9 = i18 | i8;
            if ((i6 & 306783379) == 306783378 || (306783379 & i9) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i6 & 1, z3)) {
                wceVar2.y0();
                if ((i4 & 1) != 0 || wceVar2.R()) {
                    if (i17 != 0) {
                        function3 = null;
                    }
                    ea20 ea20Var = ofj.A;
                    if (z2) {
                        i12 = 1;
                    } else {
                        i12 = Integer.MAX_VALUE;
                    }
                    sn6Var = ((vxv) wceVar2.n(wxv.a)).a;
                    vn6Var = eo1.b;
                    if ((3 & 1) != 0) {
                        un6Var = sn6Var.a;
                    } else {
                        un6Var = null;
                    }
                    un6 un6Var4 = (3 & 2) != 0 ? sn6Var.b : null;
                    if ((3 & 4) != 0) {
                        un6Var2 = sn6Var.c;
                    } else {
                        un6Var2 = vn6Var;
                    }
                    if ((3 & 8) != 0) {
                        un6Var3 = sn6Var.d;
                    } else {
                        un6Var3 = vn6Var;
                    }
                    rwvVarB = sn6Var.b(un6Var, un6Var4, un6Var2, un6Var3);
                    i13 = i9 & (-235339777);
                    np20Var3 = ea20Var;
                    z5 = true;
                    i14 = 1;
                } else {
                    wceVar2.w0();
                    i13 = i9 & (-235339777);
                    z5 = z;
                    np20Var3 = np20Var;
                    i12 = i2;
                    i14 = i3;
                    rwvVarB = rwvVar;
                }
                final Function2 function5 = function3;
                wceVar2.x();
                wceVar2.F0(1852274984);
                objO0 = wceVar2.o0();
                if (objO0 == qk5.a) {
                    objO0 = u.d(wceVar2);
                }
                final lgl lglVar = (lgl) objO0;
                wceVar2.C();
                wceVar2.F0(198303233);
                jB = ioyVar.b();
                if (jB != 16) {
                    j3 = jB;
                } else {
                    wceVar2.F0(9804418);
                    if (z5) {
                        j2 = mr8Var.a;
                    } else {
                        j2 = mr8Var.b;
                    }
                    uhl uhlVarN0 = al6.N0(new vz4(j2), wceVar2);
                    wceVar2.C();
                    j3 = ((vz4) uhlVarN0.getValue()).a;
                }
                wceVar2.C();
                ioy ioyVarD = ioyVar.d(new ioy(j3, 0L, null, null, null, 0L, null, 0, 0L, null, null, 0, 16777214));
                o7l o7lVarP = e78.p(o7lVar, new y3e() { // from class: iky
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        wce wceVar3 = (wce) ((rk5) obj2);
                        wceVar3.F0(1398930845);
                        ug3 ug3Var = (ug3) vbh.e(z5, false, lglVar, mr8Var, 2.0f, 1.0f, wceVar3, 0).getValue();
                        o7l o7lVarZ = yg8.z(l7l.b, new oky(ug3Var.a, ug3Var, (byte) 1));
                        wceVar3.C();
                        return o7lVarZ;
                    }
                });
                o41.G(wceVar2, 3);
                o7l o7lVarA = phw.a(o7lVarP, 280.0f, 56.0f);
                wceVar2.F0(-1446422485);
                uhl uhlVarN1 = al6.N0(new vz4(mr8Var.c), wceVar2);
                wceVar2.C();
                final boolean z6 = z5;
                wceVar = wceVar2;
                np20 np20Var4 = np20Var3;
                int i19 = i12;
                r83.a(vlyVar, function1, o7lVarA, z6, ioyVarD, fihVar, dihVar, z2, i19, i14, np20Var4, null, lglVar, new wrw(((vz4) uhlVarN1.getValue()).a), szr.K(1565379926, wceVar2, new y3e() { // from class: vky
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Function2 function6 = (Function2) obj;
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((wce) rk5Var2).j(function6) ? 4 : 2;
                        }
                        wce wceVar3 = (wce) rk5Var2;
                        if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                            ofj.y.s(vlyVar.a.c, function6, z6, z2, np20Var3, lglVar, function5, rwvVarB, mr8Var, null, wceVar3, (iIntValue << 3) & SyslogConstants.LOG_ALERT);
                        } else {
                            wceVar3.w0();
                        }
                        return Unit.a;
                    }
                }), wceVar, (i6 & 64638) | 1572864 | ((i13 << 12) & 29360128) | 100663296, 196662);
                function4 = function5;
                rwvVar2 = rwvVarB;
                z4 = z6;
                np20Var2 = np20Var4;
                i10 = i19;
                i11 = i14;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z4 = z;
                np20Var2 = np20Var;
                i10 = i2;
                i11 = i3;
                rwvVar2 = rwvVar;
                function4 = function3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: wky
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i4 | 1);
                        vly vlyVar2 = vlyVar;
                        Function1 function6 = function1;
                        o7l o7lVar2 = o7lVar;
                        boolean z7 = z4;
                        ioy ioyVar2 = ioyVar;
                        Function2 function7 = function4;
                        np20 np20Var5 = np20Var2;
                        fih fihVar2 = fihVar;
                        dih dihVar2 = dihVar;
                        boolean z8 = z2;
                        int i20 = i10;
                        boolean z9 = i11;
                        rwv rwvVar3 = rwvVar2;
                        mr8 mr8Var2 = mr8Var;
                        int i21 = i5;
                        j740.l(vlyVar2, function6, o7lVar2, z7, ioyVar2, function7, np20Var5, fihVar2, dihVar2, z8, i20, z9 ? 1 : 0, rwvVar3, mr8Var2, (rk5) obj, iI0, i21);
                        return Unit.a;
                    }
                };
            }
        }
        i16 = 14155776 | i15;
        function3 = function2;
        i6 = i16 | 905969664;
        if (wceVar2.h(dihVar)) {
            i7 = 2048;
        } else {
            i7 = 1024;
        }
        int i110 = i7 | 47800758;
        if (wceVar2.h(mr8Var)) {
            i8 = 536870912;
        } else {
            i8 = 268435456;
        }
        i9 = i110 | i8;
        if ((i6 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (wceVar2.t0(i6 & 1, z3)) {
            wceVar2.y0();
            if ((i4 & 1) != 0) {
                if (i17 != 0) {
                    function3 = null;
                }
                ea20 ea20Var2 = ofj.A;
                if (z2) {
                    i12 = 1;
                } else {
                    i12 = Integer.MAX_VALUE;
                }
                sn6Var = ((vxv) wceVar2.n(wxv.a)).a;
                vn6Var = eo1.b;
                if ((3 & 1) != 0) {
                    un6Var = sn6Var.a;
                } else {
                    un6Var = null;
                }
                if ((3 & 2) != 0) {
                }
                if ((3 & 4) != 0) {
                    un6Var2 = sn6Var.c;
                } else {
                    un6Var2 = vn6Var;
                }
                if ((3 & 8) != 0) {
                    un6Var3 = sn6Var.d;
                } else {
                    un6Var3 = vn6Var;
                }
                rwvVarB = sn6Var.b(un6Var, un6Var4, un6Var2, un6Var3);
                i13 = i9 & (-235339777);
                np20Var3 = ea20Var2;
                z5 = true;
                i14 = 1;
            } else {
                if (i17 != 0) {
                    function3 = null;
                }
                ea20 ea20Var3 = ofj.A;
                if (z2) {
                    i12 = 1;
                } else {
                    i12 = Integer.MAX_VALUE;
                }
                sn6Var = ((vxv) wceVar2.n(wxv.a)).a;
                vn6Var = eo1.b;
                if ((3 & 1) != 0) {
                    un6Var = sn6Var.a;
                } else {
                    un6Var = null;
                }
                if ((3 & 2) != 0) {
                }
                if ((3 & 4) != 0) {
                    un6Var2 = sn6Var.c;
                } else {
                    un6Var2 = vn6Var;
                }
                if ((3 & 8) != 0) {
                    un6Var3 = sn6Var.d;
                } else {
                    un6Var3 = vn6Var;
                }
                rwvVarB = sn6Var.b(un6Var, un6Var4, un6Var2, un6Var3);
                i13 = i9 & (-235339777);
                np20Var3 = ea20Var3;
                z5 = true;
                i14 = 1;
            }
            final Function2 function6 = function3;
            wceVar2.x();
            wceVar2.F0(1852274984);
            objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar2);
            }
            final lgl lglVar2 = (lgl) objO0;
            wceVar2.C();
            wceVar2.F0(198303233);
            jB = ioyVar.b();
            if (jB != 16) {
                j3 = jB;
            } else {
                wceVar2.F0(9804418);
                if (z5) {
                    j2 = mr8Var.a;
                } else {
                    j2 = mr8Var.b;
                }
                uhl uhlVarN2 = al6.N0(new vz4(j2), wceVar2);
                wceVar2.C();
                j3 = ((vz4) uhlVarN2.getValue()).a;
            }
            wceVar2.C();
            ioy ioyVarD2 = ioyVar.d(new ioy(j3, 0L, null, null, null, 0L, null, 0, 0L, null, null, 0, 16777214));
            o7l o7lVarP2 = e78.p(o7lVar, new y3e() { // from class: iky
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    wce wceVar3 = (wce) ((rk5) obj2);
                    wceVar3.F0(1398930845);
                    ug3 ug3Var = (ug3) vbh.e(z5, false, lglVar2, mr8Var, 2.0f, 1.0f, wceVar3, 0).getValue();
                    o7l o7lVarZ = yg8.z(l7l.b, new oky(ug3Var.a, ug3Var, (byte) 1));
                    wceVar3.C();
                    return o7lVarZ;
                }
            });
            o41.G(wceVar2, 3);
            o7l o7lVarA2 = phw.a(o7lVarP2, 280.0f, 56.0f);
            wceVar2.F0(-1446422485);
            uhl uhlVarN3 = al6.N0(new vz4(mr8Var.c), wceVar2);
            wceVar2.C();
            final boolean z7 = z5;
            wceVar = wceVar2;
            np20 np20Var5 = np20Var3;
            int i111 = i12;
            r83.a(vlyVar, function1, o7lVarA2, z7, ioyVarD2, fihVar, dihVar, z2, i111, i14, np20Var5, null, lglVar2, new wrw(((vz4) uhlVarN3.getValue()).a), szr.K(1565379926, wceVar2, new y3e() { // from class: vky
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Function2 function7 = (Function2) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).j(function7) ? 4 : 2;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        ofj.y.s(vlyVar.a.c, function7, z7, z2, np20Var3, lglVar2, function6, rwvVarB, mr8Var, null, wceVar3, (iIntValue << 3) & SyslogConstants.LOG_ALERT);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, (i6 & 64638) | 1572864 | ((i13 << 12) & 29360128) | 100663296, 196662);
            function4 = function6;
            rwvVar2 = rwvVarB;
            z4 = z7;
            np20Var2 = np20Var5;
            i10 = i111;
            i11 = i14;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            z4 = z;
            np20Var2 = np20Var;
            i10 = i2;
            i11 = i3;
            rwvVar2 = rwvVar;
            function4 = function3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: wky
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i4 | 1);
                    vly vlyVar2 = vlyVar;
                    Function1 function7 = function1;
                    o7l o7lVar2 = o7lVar;
                    boolean z8 = z4;
                    ioy ioyVar2 = ioyVar;
                    Function2 function8 = function4;
                    np20 np20Var6 = np20Var2;
                    fih fihVar2 = fihVar;
                    dih dihVar2 = dihVar;
                    boolean z9 = z2;
                    int i20 = i10;
                    boolean z10 = i11;
                    rwv rwvVar3 = rwvVar2;
                    mr8 mr8Var2 = mr8Var;
                    int i21 = i5;
                    j740.l(vlyVar2, function7, o7lVar2, z8, ioyVar2, function8, np20Var6, fihVar2, dihVar2, z9, i20, z10 ? 1 : 0, rwvVar3, mr8Var2, (rk5) obj, iI0, i21);
                    return Unit.a;
                }
            };
        }
    }

    public static final void m(final o7l o7lVar, Function2 function2, Function2 function3, y3e y3eVar, final Function2 function4, final Function2 function5, final boolean z, final float f2, final aso asoVar, rk5 rk5Var, final int i2) {
        int i3;
        Function2 function6;
        y3e y3eVar2;
        final Function2 function7;
        y3e y3eVar3;
        Function2 function8;
        ka3 ka3Var;
        Function2 function9 = function2;
        ka3 ka3Var2 = jy9.c;
        ka3 ka3Var3 = jy9.g;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1595074580);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function9) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(y3eVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(function4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.e(f2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= wceVar.h(asoVar) ? 67108864 : 33554432;
        }
        if (wceVar.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            boolean z2 = ((29360128 & i3) == 8388608) | ((3670016 & i3) == 1048576) | ((234881024 & i3) == 67108864);
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new zky(z, f2, asoVar);
                wceVar.R0(objO0);
            }
            zky zkyVar = (zky) objO0;
            huh huhVar = (huh) wceVar.n(lm5.n);
            int iQ0 = al6.q0(wceVar);
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            int i4 = i3;
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, zkyVar, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            wa1 wa1Var3 = ik5.j;
            if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var3);
            }
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            l7l l7lVar = l7l.b;
            if (function4 != null) {
                wceVar.F0(-1444611617);
                o7l o7lVarH = hzg.H(l7lVar, "Leading");
                bx9 bx9Var = lvg.a;
                o7l o7lVarD = o7lVarH.d(q4l.c);
                mok mokVarC = rj3.c(ka3Var3, false);
                int iQ1 = al6.q0(wceVar);
                q2q q2qVarP2 = wceVar.P();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarD);
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ1))) {
                    u.z(iQ1, wceVar, iQ1, wa1Var3);
                }
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                function4.invoke(wceVar, Integer.valueOf((i4 >> 12) & 14));
                wceVar.z();
                wceVar.C();
            } else {
                wceVar.F0(-1444365601);
                wceVar.C();
            }
            if (function5 != null) {
                wceVar.F0(-1444322883);
                o7l o7lVarH2 = hzg.H(l7lVar, "Trailing");
                bx9 bx9Var2 = lvg.a;
                o7l o7lVarD2 = o7lVarH2.d(q4l.c);
                mok mokVarC2 = rj3.c(ka3Var3, false);
                int iQ2 = al6.q0(wceVar);
                q2q q2qVarP3 = wceVar.P();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarD2);
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, wa1Var);
                h7z.f(wceVar, q2qVarP3, wa1Var2);
                if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ2))) {
                    u.z(iQ2, wceVar, iQ2, wa1Var3);
                }
                h7z.f(wceVar, o7lVarF3, wa1Var4);
                function5.invoke(wceVar, Integer.valueOf((i4 >> 15) & 14));
                wceVar.z();
                wceVar.C();
            } else {
                wceVar.F0(-1444074945);
                wceVar.C();
            }
            float fZ = ut3.Z(asoVar, huhVar);
            float fY = ut3.Y(asoVar, huhVar);
            if (function4 != null) {
                fZ -= 12.0f;
                if (fZ < 0.0f) {
                    fZ = 0.0f;
                }
            }
            float f3 = fZ;
            if (function5 != null) {
                fY -= 12.0f;
                if (fY < 0.0f) {
                    fY = 0.0f;
                }
            }
            o7l o7lVarJ0 = ut3.J0(l7lVar, f3, 0.0f, fY, 0.0f, 10);
            if (y3eVar != null) {
                wceVar.F0(-1443222972);
                y3e y3eVar4 = y3eVar;
                y3eVar4.invoke(hzg.H(l7lVar, "Hint").d(o7lVarJ0), wceVar, Integer.valueOf((i4 >> 6) & SyslogConstants.LOG_ALERT));
                wceVar.C();
                y3eVar3 = y3eVar4;
            } else {
                y3eVar3 = y3eVar;
                wceVar.F0(-1443135521);
                wceVar.C();
            }
            if (function3 != null) {
                wceVar.F0(-1443101018);
                o7l o7lVarD3 = hzg.H(l7lVar, "Label").d(o7lVarJ0);
                ka3Var = ka3Var2;
                mok mokVarC3 = rj3.c(ka3Var, false);
                int iQ3 = al6.q0(wceVar);
                q2q q2qVarP4 = wceVar.P();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarD3);
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC3, wa1Var);
                h7z.f(wceVar, q2qVarP4, wa1Var2);
                if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ3))) {
                    u.z(iQ3, wceVar, iQ3, wa1Var3);
                }
                h7z.f(wceVar, o7lVarF4, wa1Var4);
                Function2 function10 = function3;
                function10.invoke(wceVar, Integer.valueOf((i4 >> 6) & 14));
                wceVar.z();
                wceVar.C();
                function8 = function10;
            } else {
                function8 = function3;
                ka3Var = ka3Var2;
                wceVar.F0(-1443015489);
                wceVar.C();
            }
            o7l o7lVarD4 = hzg.H(l7lVar, "TextField").d(o7lVarJ0);
            mok mokVarC4 = rj3.c(ka3Var, true);
            int iQ4 = al6.q0(wceVar);
            q2q q2qVarP5 = wceVar.P();
            o7l o7lVarF5 = e78.F(wceVar, o7lVarD4);
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC4, wa1Var);
            h7z.f(wceVar, q2qVarP5, wa1Var2);
            if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ4))) {
                u.z(iQ4, wceVar, iQ4, wa1Var3);
            }
            h7z.f(wceVar, o7lVarF5, wa1Var4);
            Function2 function11 = function2;
            function11.invoke(wceVar, Integer.valueOf((i4 >> 3) & 14));
            wceVar.z();
            wceVar.z();
            function7 = function11;
            function6 = function8;
            y3eVar2 = y3eVar3;
        } else {
            function6 = function3;
            y3eVar2 = y3eVar;
            wceVar.w0();
            function7 = function9;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final Function2 function12 = function6;
            final y3e y3eVar5 = y3eVar2;
            f6sVarE.d = new Function2() { // from class: xky
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j740.m(o7lVar, function7, function12, y3eVar5, function4, function5, z, f2, asoVar, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static DatabaseOfflineTileCache n(Context context, String str, ofy ofyVar) {
        yut yutVarB = bb20.B(context, DatabaseOfflineTileCache.class, str);
        int i2 = 4;
        yutVarB.a(new t3l(3, i2, (byte) 14));
        int i3 = 5;
        yutVarB.a(new t3l(i2, i3, HttpConstants.CR));
        int i4 = 6;
        yutVarB.a(new t3l(i3, i4, (byte) 16));
        int i5 = 7;
        yutVarB.a(new t3l(i4, i5, (byte) 15));
        int i6 = 8;
        byte b2 = 10;
        yutVarB.a(new t3l(i5, i6, b2));
        int i7 = 9;
        yutVarB.a(new t3l(i6, i7, (byte) 11));
        yutVarB.a(new t3l(i7, b2, (byte) 12));
        yutVarB.a(new jb8((byte) 23));
        yutVarB.o = false;
        yutVarB.p = true;
        yutVarB.d.add(new jd8(ofyVar, (byte) 0));
        return (DatabaseOfflineTileCache) yutVarB.b();
    }

    public static void o(long j2, fm3 fm3Var, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        ArrayList arrayList3;
        long j3;
        int i7;
        int i8 = i2;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i3 >= i4) {
            k530.l("Failed requirement.");
            return;
        }
        for (int i9 = i3; i9 < i4; i9++) {
            if (((cs3) arrayList4.get(i9)).d() < i8) {
                k530.l("Failed requirement.");
                return;
            }
        }
        cs3 cs3Var = (cs3) arrayList.get(i3);
        cs3 cs3Var2 = (cs3) arrayList4.get(i4 - 1);
        if (i8 == cs3Var.d()) {
            int iIntValue = ((Number) arrayList5.get(i3)).intValue();
            int i10 = i3 + 1;
            cs3 cs3Var3 = (cs3) arrayList4.get(i10);
            i5 = i10;
            i6 = iIntValue;
            cs3Var = cs3Var3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (cs3Var.i(i8) == cs3Var2.i(i8)) {
            int iMin = Math.min(cs3Var.d(), cs3Var2.d());
            int i11 = 0;
            for (int i12 = i8; i12 < iMin && cs3Var.i(i12) == cs3Var2.i(i12); i12++) {
                i11++;
            }
            long j4 = (fm3Var.c / 4) + j2 + 2 + ((long) i11) + 1;
            fm3Var.m418writeInt(-i11);
            fm3Var.m418writeInt(i6);
            int i13 = i8 + i11;
            while (i8 < i13) {
                fm3Var.m418writeInt(cs3Var.i(i8) & 255);
                i8++;
            }
            if (i5 + 1 == i4) {
                if (i13 == ((cs3) arrayList4.get(i5)).d()) {
                    fm3Var.m418writeInt(((Number) arrayList5.get(i5)).intValue());
                    return;
                } else {
                    k530.f("Check failed.");
                    return;
                }
            }
            fm3 fm3Var2 = new fm3();
            fm3Var.m418writeInt(((int) ((fm3Var2.c / 4) + j4)) * (-1));
            o(j4, fm3Var2, i13, arrayList4, i5, i4, arrayList5);
            fm3Var.f1(fm3Var2);
            return;
        }
        int i14 = 1;
        for (int i15 = i5 + 1; i15 < i4; i15++) {
            if (((cs3) arrayList4.get(i15 - 1)).i(i8) != ((cs3) arrayList4.get(i15)).i(i8)) {
                i14++;
            }
        }
        long j5 = (fm3Var.c / 4) + j2 + 2 + ((long) (i14 * 2));
        fm3Var.m418writeInt(i14);
        fm3Var.m418writeInt(i6);
        for (int i16 = i5; i16 < i4; i16++) {
            int i17 = ((cs3) arrayList4.get(i16)).i(i8);
            if (i16 == i5 || i17 != ((cs3) arrayList4.get(i16 - 1)).i(i8)) {
                fm3Var.m418writeInt(i17 & 255);
            }
        }
        fm3 fm3Var3 = new fm3();
        int i18 = i5;
        while (i18 < i4) {
            byte bI = ((cs3) arrayList4.get(i18)).i(i8);
            int i19 = i18 + 1;
            int i20 = i19;
            while (true) {
                if (i20 >= i4) {
                    i20 = i4;
                    break;
                } else if (bI != ((cs3) arrayList4.get(i20)).i(i8)) {
                    break;
                } else {
                    i20++;
                }
            }
            if (i19 == i20 && i8 + 1 == ((cs3) arrayList4.get(i18)).d()) {
                fm3Var.m418writeInt(((Number) arrayList5.get(i18)).intValue());
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i20;
            } else {
                fm3Var.m418writeInt(((int) ((fm3Var3.c / 4) + j5)) * (-1));
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i20;
                o(j3, fm3Var3, i8 + 1, arrayList, i18, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j5 = j3;
            i18 = i7;
            arrayList5 = arrayList3;
        }
        fm3Var.f1(fm3Var3);
    }

    public static final int p(int i2, boolean z, int i3, int i4, int i5, int i6, long j2, float f2, aso asoVar) {
        float f3 = 2.0f * f2;
        float fD = asoVar.d() * f2;
        float fA = asoVar.a() * f2;
        int iMax = Math.max(i2, i6);
        return e96.f(Math.max(gmk.b(z ? i3 + f3 + iMax + fA : fD + iMax + fA), Math.max(i4, i5)), j2);
    }

    public static final void q(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            wg3.m(d6e.l("index: ", i2, i3, ", size: "));
        }
    }

    public static final void r(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            wg3.m(d6e.l("index: ", i2, i3, ", size: "));
        }
    }

    public static final void s(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            bwm.j(i4, d6e.s(i2, i3, "fromIndex: ", ", toIndex: ", ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            k530.l(d6e.l("fromIndex: ", i2, i3, " > toIndex: "));
        }
    }

    public static final eh4 t(sm3 sm3Var) {
        return new eh4(sm3Var, true);
    }

    public static ColorStateList u(ColorStateList colorStateList) {
        int colorForState;
        int colorForState2 = 0;
        if (colorStateList != null) {
            colorForState = colorStateList.getColorForState(k, colorStateList.getDefaultColor());
        } else {
            colorForState = 0;
        }
        int iD = r05.d(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
        int[][] iArr = {l, StateSet.NOTHING};
        if (colorStateList != null) {
            colorForState2 = colorStateList.getColorForState(j, colorStateList.getDefaultColor());
        }
        return new ColorStateList(iArr, new int[]{iD, r05.d(colorForState2, Math.min(Color.alpha(colorForState2) * 2, 255))});
    }

    public static final ycd v(ycd ycdVar) {
        return ycdVar instanceof c6x ? ycdVar : w(ycdVar, f, g);
    }

    public static final dk9 w(ycd ycdVar, Function1 function1, Function2 function2) {
        if (ycdVar instanceof dk9) {
            dk9 dk9Var = (dk9) ycdVar;
            if (dk9Var.c == function1 && dk9Var.d == function2) {
                return dk9Var;
            }
        }
        return new dk9(ycdVar, function1, function2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:24:0x0053, B:28:0x0068, B:30:0x0070, B:20:0x0045, B:23:0x004f), top: B:42:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        if (r2.emit(r10, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0082 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object x(defpackage.add r7, defpackage.d3s r8, boolean r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.kdd
            if (r0 == 0) goto L13
            r0 = r10
            kdd r0 = (defpackage.kdd) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            kdd r0 = new kdd
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L37
            boolean r9 = r0.k
            lm3 r7 = r0.j
            d3s r8 = r0.i
            add r2 = r0.h
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L53
        L35:
            r7 = move-exception
            goto L8d
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r5
        L3d:
            boolean r9 = r0.k
            lm3 r7 = r0.j
            d3s r8 = r0.i
            add r2 = r0.h
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L35
            goto L68
        L49:
            defpackage.hzg.W(r10)
            defpackage.cn1.L(r7)
            lm3 r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L53:
            r0.h = r7     // Catch: java.lang.Throwable -> L35
            r0.i = r8     // Catch: java.lang.Throwable -> L35
            r0.j = r10     // Catch: java.lang.Throwable -> L35
            r0.k = r9     // Catch: java.lang.Throwable -> L35
            r0.m = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.a(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L64
            goto L84
        L64:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L68:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L85
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.h = r2     // Catch: java.lang.Throwable -> L35
            r0.i = r8     // Catch: java.lang.Throwable -> L35
            r0.j = r7     // Catch: java.lang.Throwable -> L35
            r0.k = r9     // Catch: java.lang.Throwable -> L35
            r0.m = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
        L84:
            return r1
        L85:
            if (r9 == 0) goto L8a
            r8.a(r5)
        L8a:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L8d:
            throw r7     // Catch: java.lang.Throwable -> L8e
        L8e:
            r10 = move-exception
            if (r9 == 0) goto L94
            defpackage.jq6.p(r8, r7)
        L94:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j740.x(add, d3s, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final int y(int i2, Context context) {
        context.getClass();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.data;
    }

    public static ColorStateList z(Context context, c9j c9jVar, int i2) {
        int resourceId;
        ColorStateList colorStateListV;
        TypedArray typedArray = (TypedArray) c9jVar.d;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListV = szr.v(resourceId, context)) == null) ? c9jVar.l(i2) : colorStateListV;
    }
}
