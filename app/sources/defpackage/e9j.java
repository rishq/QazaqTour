package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Parcel;
import android.text.Layout;
import android.view.ViewGroup;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.maps.MapView;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.a;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e9j {
    public static final /* synthetic */ int a = 0;
    public static boolean b = true;

    public static final void A(tfg tfgVar, Function2 function2, final Function2 function3, final Function2 function4, o7l o7lVar, rk5 rk5Var, int i) {
        tfgVar.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2117660846);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16) | (wceVar.j(function3) ? 256 : 128) | (wceVar.j(function4) ? 2048 : 1024);
        final byte b2 = 0;
        final byte b3 = 1;
        if (!wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.w0();
        } else if (tfgVar.b.size() == 1) {
            wceVar.F0(-1539994325);
            final nhi nhiVar = (nhi) CollectionsKt.x0(tfgVar);
            boolean zH = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(nhiVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new qh10(function2, nhiVar, null, (byte) 5);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, nhiVar, (Function2) objO0);
            boolean zH2 = ((i2 & 896) == 256) | wceVar.h(nhiVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new Function0() { // from class: o020
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b2;
                        nhi nhiVar2 = nhiVar;
                        Function2 function5 = function3;
                        switch (b4) {
                            case 0:
                                function5.invoke(nhiVar2, 0);
                                break;
                            default:
                                function5.invoke(nhiVar2, 0);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            boolean zH3 = ((i2 & 7168) == 2048) | wceVar.h(nhiVar);
            Object objO2 = wceVar.o0();
            if (zH3 || objO2 == pk5Var) {
                objO2 = new Function0() { // from class: o020
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b3;
                        nhi nhiVar2 = nhiVar;
                        Function2 function5 = function4;
                        switch (b4) {
                            case 0:
                                function5.invoke(nhiVar2, 0);
                                break;
                            default:
                                function5.invoke(nhiVar2, 0);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO2);
            }
            zfx.b.getClass();
            c5q.o(nhiVar, function0, (Function0) objO2, ut3.H0(o7lVar, y29.G, 0.0f, 2), wceVar, 0);
            wceVar.w(false);
        } else {
            wceVar.F0(-1539537695);
            e250.c(o7lVar, null, false, szr.K(1892764840, wceVar, new xy10(tfgVar, function3, function4, function2, (byte) 1)), wceVar, 3078, 6);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlx((Object) tfgVar, (Object) function2, (Object) function3, (Object) function4, (Object) o7lVar, i, (byte) 11);
        }
    }

    public static String B(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b2 = bArr2[i10][i11];
                    byte[] bArr3 = ua20.a;
                    int i13 = b2 & 255;
                    z = z2;
                    i3 = i13;
                }
                byte b3 = bArr[i7 + i12];
                byte[] bArr4 = ua20.a;
                i4 = i3 - (b3 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    int length3 = bArr2.length;
                    for (int i15 = i10 + 1; i15 < length3; i15++) {
                        length2 += bArr2[i15].length;
                    }
                    if (length2 >= i14) {
                        if (length2 <= i14) {
                            Charset charset = StandardCharsets.UTF_8;
                            charset.getClass();
                            return new String(bArr, i7, i9, charset);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    public static Typeface C(Typeface typeface, int i, boolean z) {
        return Typeface.create(typeface, i, z);
    }

    public static final double D(int i, int i2) {
        return ((((long) i) << 27) + ((long) i2)) / 9.007199254740992E15d;
    }

    public static final float E(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    public static dez F() {
        return dez.n;
    }

    public static final int[] G(bny bnyVar, Layout layout, g7 g7Var, RectF rectF, int i, r0 r0Var) {
        dcv j4fVar;
        int i2;
        if (i == 1) {
            j4fVar = new g620((Object) bnyVar.f.getText(), (Object) bnyVar.j(), (byte) 2);
        } else {
            CharSequence text = bnyVar.f.getText();
            j4fVar = Build.VERSION.SDK_INT >= 29 ? new j4f(text, bnyVar.a) : new k4f(text);
        }
        dcv dcvVar = j4fVar;
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > bnyVar.e(lineForVertical) && (lineForVertical = lineForVertical + 1) >= bnyVar.g) {
            return null;
        }
        int i3 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < bnyVar.g(0)) {
            return null;
        }
        int iH = H(bnyVar, layout, g7Var, i3, rectF, dcvVar, r0Var, true);
        while (true) {
            i2 = i3;
            if (iH != -1 || i2 >= lineForVertical2) {
                break;
            }
            i3 = i2 + 1;
            iH = H(bnyVar, layout, g7Var, i3, rectF, dcvVar, r0Var, true);
        }
        if (iH == -1) {
            return null;
        }
        int iH2 = H(bnyVar, layout, g7Var, lineForVertical2, rectF, dcvVar, r0Var, false);
        while (iH2 == -1 && i2 < lineForVertical2) {
            int i4 = lineForVertical2 - 1;
            iH2 = H(bnyVar, layout, g7Var, i4, rectF, dcvVar, r0Var, false);
            lineForVertical2 = i4;
        }
        if (iH2 == -1) {
            return null;
        }
        return new int[]{dcvVar.d(iH + 1), dcvVar.e(iH2 - 1)};
    }

    /* JADX WARN: Code duplicated, block: B:144:0x025b A[EDGE_INSN: B:144:0x025b->B:171:0x02b8 BREAK  A[LOOP:5: B:154:0x0277->B:206:0x0277]] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a3  */
    public static final int H(bny bnyVar, Layout layout, g7 g7Var, int i, RectF rectF, dcv dcvVar, r0 r0Var, boolean z) {
        juh[] juhVarArr;
        juh[] juhVarArr2;
        int i2;
        int i3;
        int iE;
        int i4;
        int i5;
        int iD;
        Bidi bidiCreateLineBidi;
        float fA;
        float fA2;
        float fA3;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i6 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i6];
        Layout layout2 = bnyVar.f;
        int lineStart2 = layout2.getLineStart(i);
        int iF = bnyVar.f(i);
        if (i6 < (iF - lineStart2) * 2) {
            hmg.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        q0g q0gVar = new q0g(bnyVar);
        boolean z2 = false;
        boolean z3 = layout2.getParagraphDirection(i) == 1;
        int i7 = 0;
        while (lineStart2 < iF) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z3 && !zIsRtlCharAt) {
                fA = q0gVar.a(z2, z2, lineStart2, true);
                fA3 = q0gVar.a(true, true, lineStart2 + 1, true);
            } else if (z3 && zIsRtlCharAt) {
                fA3 = q0gVar.a(false, false, lineStart2, false);
                fA = q0gVar.a(true, true, lineStart2 + 1, false);
            } else {
                if (zIsRtlCharAt) {
                    fA2 = q0gVar.a(false, false, lineStart2, true);
                    fA = q0gVar.a(true, true, lineStart2 + 1, true);
                } else {
                    fA = q0gVar.a(false, false, lineStart2, false);
                    fA2 = q0gVar.a(true, true, lineStart2 + 1, false);
                }
                fA3 = fA2;
            }
            fArr[i7] = fA;
            fArr[i7 + 1] = fA3;
            i7 += 2;
            lineStart2++;
            z3 = z3;
            z2 = false;
        }
        Layout layout3 = (Layout) g7Var.b;
        int lineStart3 = layout3.getLineStart(i);
        int lineEnd2 = layout3.getLineEnd(i);
        int iK = g7Var.k(lineStart3, false);
        int iL = g7Var.l(iK);
        int i8 = lineStart3 - iL;
        int i9 = lineEnd2 - iL;
        Bidi bidiG = g7Var.g(iK);
        if (bidiG == null || (bidiCreateLineBidi = bidiG.createLineBidi(i8, i9)) == null) {
            juhVarArr = new juh[]{new juh(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            juhVarArr = new juh[runCount];
            int i10 = 0;
            while (i10 < runCount) {
                int i11 = runCount;
                juhVarArr[i10] = new juh(bidiCreateLineBidi.getRunStart(i10) + lineStart3, bidiCreateLineBidi.getRunLimit(i10) + lineStart3, bidiCreateLineBidi.getRunLevel(i10) % 2 == 1);
                i10++;
                runCount = i11;
            }
        }
        a intRange = z ? new IntRange(0, juhVarArr.length - 1, 1) : ixr.j(juhVarArr.length - 1, 0);
        int i12 = intRange.b;
        int i13 = intRange.c;
        int i14 = intRange.d;
        if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
            return -1;
        }
        while (true) {
            juh juhVar = juhVarArr[i12];
            boolean z4 = juhVar.c;
            int iA = juhVar.a;
            int iH = juhVar.b;
            float f = z4 ? fArr[((iH - 1) - lineStart) * 2] : fArr[(iA - lineStart) * 2];
            float fE = z4 ? E(iA, lineStart, fArr) : E(iH - 1, lineStart, fArr);
            float f2 = rectF.left;
            int i15 = i14;
            if (!z) {
                juhVarArr2 = juhVarArr;
                if (fE < f2) {
                    i2 = -1;
                    break;
                }
                float f3 = rectF.right;
                if (f <= f3) {
                    if ((z4 || f3 < fE) && (!z4 || f2 > f)) {
                        int i16 = iH;
                        int i17 = iA;
                        while (i16 - i17 > 1) {
                            int i18 = (i16 + i17) / 2;
                            float f4 = fArr[(i18 - lineStart) * 2];
                            int i19 = i16;
                            if ((z4 || f4 <= rectF.right) && (!z4 || f4 >= rectF.left)) {
                                i16 = i19;
                                i17 = i18;
                            } else {
                                i16 = i18;
                            }
                        }
                        i3 = z4 ? i16 : i17;
                    } else {
                        i3 = iH - 1;
                    }
                    int iD2 = dcvVar.d(i3 + 1);
                    if (iD2 == -1 || (iE = dcvVar.e(iD2)) <= iA) {
                        i2 = -1;
                        break;
                    }
                    if (iD2 < iA) {
                        iD2 = iA;
                    }
                    if (iE <= iH) {
                        iH = iE;
                    }
                    RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                    int iD3 = iD2;
                    while (true) {
                        rectF2.left = z4 ? fArr[((iH - 1) - lineStart) * 2] : fArr[(iD3 - lineStart) * 2];
                        rectF2.right = z4 ? E(iD3, lineStart, fArr) : E(iH - 1, lineStart, fArr);
                        if (((Boolean) r0Var.invoke(rectF2, rectF)).booleanValue()) {
                            i2 = iH;
                            break;
                        }
                        iH = dcvVar.h(iH);
                        if (iH == -1 || iH <= iA) {
                            i2 = -1;
                            break;
                        }
                        iD3 = dcvVar.d(iH);
                        if (iD3 < iA) {
                            iD3 = iA;
                        }
                    }
                } else {
                    i2 = -1;
                    break;
                }
                iA = i2;
            } else {
                if (fE < f2) {
                    juhVarArr2 = juhVarArr;
                    iA = -1;
                    break;
                }
                float f5 = rectF.right;
                if (f <= f5) {
                    if ((z4 || f2 > f) && (!z4 || f5 < fE)) {
                        int i20 = iH;
                        int i21 = iA;
                        while (true) {
                            i4 = i20;
                            if (i20 - i21 <= 1) {
                                break;
                            }
                            int i22 = (i4 + i21) / 2;
                            float f6 = fArr[(i22 - lineStart) * 2];
                            if ((z4 || f6 <= rectF.left) && (!z4 || f6 >= rectF.right)) {
                                i20 = i4;
                                i21 = i22;
                            } else {
                                i20 = i22;
                            }
                        }
                        i5 = z4 ? i4 : i21;
                    } else {
                        i5 = iA;
                    }
                    int iE2 = dcvVar.e(i5);
                    if (iE2 != -1 && (iD = dcvVar.d(iE2)) < iH) {
                        if (iD >= iA) {
                            iA = iD;
                        }
                        if (iE2 > iH) {
                            iE2 = iH;
                        }
                        juhVarArr2 = juhVarArr;
                        RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                        int iE3 = iE2;
                        while (true) {
                            rectF3.left = z4 ? fArr[((iE3 - 1) - lineStart) * 2] : fArr[(iA - lineStart) * 2];
                            rectF3.right = z4 ? E(iA, lineStart, fArr) : E(iE3 - 1, lineStart, fArr);
                            if (((Boolean) r0Var.invoke(rectF3, rectF)).booleanValue()) {
                                break;
                            }
                            iA = dcvVar.a(iA);
                            if (iA != -1 && iA < iH) {
                                iE3 = dcvVar.e(iA);
                                if (iE3 > iH) {
                                    iE3 = iH;
                                }
                            }
                        }
                    } else {
                        juhVarArr2 = juhVarArr;
                    }
                    iA = -1;
                    break;
                } else {
                    juhVarArr2 = juhVarArr;
                    iA = -1;
                    break;
                }
            }
            if (iA >= 0) {
                return iA;
            }
            if (i12 == i13) {
                return -1;
            }
            i12 += i15;
            i14 = i15;
            juhVarArr = juhVarArr2;
        }
    }

    public static final boolean I(xtw xtwVar, q6a q6aVar) {
        xtwVar.getClass();
        q6aVar.getClass();
        String value = q6aVar.getValue();
        List list = xtwVar.i;
        String str = null;
        if (list != null) {
            Iterator it = list.iterator();
            boolean z = false;
            Object obj = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Object next = it.next();
                if (Intrinsics.f(((ka2) next).a, q6aVar.getKey())) {
                    if (!z) {
                        z = true;
                        obj = next;
                    }
                }
                obj = null;
                break;
            }
            ka2 ka2Var = (ka2) obj;
            if (ka2Var != null) {
                str = ka2Var.b;
            }
        }
        return Intrinsics.f(value, str);
    }

    public static final ti9 J(String str, String str2) {
        if (str2 == null) {
            str2 = null;
        }
        return new ti9(118, str, null, str2, null, false);
    }

    public static void K(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static void L(b9j b9jVar, double[] dArr) {
        b9jVar.getClass();
        saj sajVar = b9jVar.d;
        if (sajVar != null) {
            saj.d(sajVar, Arrays.copyOf(dArr, dArr.length), 4);
        }
    }

    public static void M(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(fbu.f(i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }

    public static void N(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            j61.x0(viewGroup, z);
        } else if (b) {
            try {
                j61.x0(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                b = false;
            }
        }
    }

    public static final Object O(m7i m7iVar, k7i k7iVar, boolean z, zhf zhfVar, Function0 function0, yk6 yk6Var) {
        byte b2 = 1;
        d74 d74Var = new d74(1, ozg.b(yk6Var));
        d74Var.q();
        k730 k730Var = new k730(k7iVar, m7iVar, d74Var, function0);
        if (z) {
            zhfVar.dispatch(h.b, new d660(m7iVar, k730Var, (byte) 12));
        } else {
            m7iVar.a(k730Var);
        }
        d74Var.i(new y6b(zhfVar, m7iVar, k730Var, b2));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static final mjx P(xps xpsVar) {
        return new mjx(xpsVar.getPackageName(), xpsVar.getPurchaseToken());
    }

    public static final php Q(Parcel parcel) {
        long j = parcel.readLong();
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        return new php(j, string, new es3(parcel.readDouble()), parcel.readLong());
    }

    public static final vtq R(ruq ruqVar) {
        if (ruqVar == null) {
            return null;
        }
        return new vtq(Long.valueOf(ruqVar.a), ruqVar.b, ruqVar.c, ruqVar.d);
    }

    public static final ruq S(vtq vtqVar, b40 b40Var) {
        b40Var.getClass();
        if (vtqVar == null) {
            return null;
        }
        ruq ruqVar = new ruq();
        Long localId = vtqVar.getLocalId();
        ruqVar.a = localId != null ? localId.longValue() : 0L;
        ruqVar.e = b40Var.getLocalId();
        ruqVar.b = vtqVar.getPointsData();
        ruqVar.c = vtqVar.getIndexedElevationData();
        ruqVar.d = vtqVar.getNdimensionalData();
        return ruqVar;
    }

    public static final void T(Parcel parcel, php phpVar) {
        parcel.writeLong(phpVar.a);
        parcel.writeString(phpVar.b);
        parcel.writeDouble(phpVar.c.a);
        parcel.writeLong(phpVar.d);
    }

    public static final k9h U(u8h u8hVar, Object obj, egh eghVar) {
        u8hVar.getClass();
        eghVar.getClass();
        els elsVar = new els();
        new jah(u8hVar, (Function1) new f3b(elsVar, (byte) 4), (byte) 1).v(eghVar, obj);
        Object obj2 = elsVar.b;
        if (obj2 != null) {
            return (k9h) obj2;
        }
        Intrinsics.l("result");
        throw null;
    }

    public static gy30 V(gy30 gy30Var, String[] strArr, Map map) {
        int length;
        int i = 0;
        if (gy30Var == null) {
            if (strArr == null) {
                return null;
            }
            int length2 = strArr.length;
            if (length2 == 1) {
                return (gy30) map.get(strArr[0]);
            }
            if (length2 > 1) {
                gy30 gy30Var2 = new gy30();
                while (i < length2) {
                    gy30Var2.a((gy30) map.get(strArr[i]));
                    i++;
                }
                return gy30Var2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                gy30Var.a((gy30) map.get(strArr[0]));
                return gy30Var;
            }
            if (strArr != null && (length = strArr.length) > 1) {
                while (i < length) {
                    gy30Var.a((gy30) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return gy30Var;
    }

    public static final void a(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-495703815);
        int i2 = (wceVar.h(o7lVar) ? 32 : 16) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            e3o.u.f(new bpy(R.string.map_layer_menu_checkbox_group_toast), function0, e78.T(o7lVar, "MapLayerMenu.ExcessItemCheckedToast"), c39.LONG, null, null, null, null, null, null, null, false, wceVar, 3120, 0, 4080);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i, (byte) 11);
        }
    }

    public static final void b(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-383747870);
        byte b2 = 2;
        int i2 = i | (wceVar.j(function0) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bqj bqjVar = new bqj();
            bqjVar.put(f7w.Expanded, new o6w(0.9f));
            f7w f7wVar = f7w.MidExpanded;
            bqjVar.put(f7wVar, n6w.b);
            bqjVar.put(f7w.Hidden, m6w.b);
            bqj bqjVarB = bqjVar.b();
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = b.d(f7wVar, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            egc.w.j(e78.T(l7l.b, "MapLayerMenu.HeatmapInfoContainer"), szr.K(1747284166, wceVar, new ay2(uhlVar, b2)), bqjVarB, false, (f7w) uhlVar.getValue(), null, null, null, null, null, function0, null, null, wceVar, 54, i2 & 14, 7144);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function0, i, (byte) 23);
        }
    }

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
    public static final void c(int i, int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-148981798);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i | (wceVar.h(o7lVar2) ? 4 : 2);
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar3 = i4 != 0 ? l7lVar : o7lVar2;
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            o7l o7lVarE = phw.e(ut3.H0(o7lVar3, 24.0f, 0.0f, 2), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            zfx.b.getClass();
            float f = y29.C;
            o7l o7lVar4 = o7lVar3;
            o7l o7lVarE2 = phw.e(ut3.H0(l7lVar, 0.0f, f, 1), 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.l, wceVar, 54);
            int i5 = i3;
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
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
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.map_layer_menu_option_conditions_about_heatmaps_title), ut3.J0(new uvh(1.0f, true), 0.0f, 0.0f, f, 0.0f, 11), null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            vlf vlfVar2 = vlf.j;
            mx8 mx8Var = mx8.a;
            byte b2 = 0;
            vlfVar2.r(bx8.D, "Close", "Close Heatmap Info", null, false, a8g.SMALL, null, null, function0, wceVar, ((i5 << 21) & 234881024) | 197040, 216);
            wceVar.w(true);
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, f2, 1);
            voy voyVarG = dpy.g(R.string.map_layer_menu_option_conditions_about_heatmaps_html, new bpy(R.string.link_your_account_privacy_options));
            tiy tiyVar = tiy.Size200;
            boolean zJ = wceVar.j(context);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new k2k(context, b2);
                wceVar.R0(objO0);
            }
            vlfVar.z(voyVarG, tiyVar, o7lVarH0, null, null, 0, 0, (Function2) objO0, null, null, wceVar, 48, 1912);
            wceVar = wceVar;
            vlfVar.C(new bpy(R.string.map_layer_menu_option_conditions_about_heatmaps_paragraph), tiyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f2, 7), null, null, null, 0, 0, null, wceVar, 48, 0, 1016);
            wceVar.w(true);
            o7lVar2 = o7lVar4;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a91(o7lVar2, function0, i, i2);
        }
    }

    public static final void d(h4k h4kVar, boolean z, Function1 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i) {
        Function1 function3;
        o7l o7lVar2;
        l7l l7lVar;
        boolean z2;
        l7l l7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-993569494);
        int i2 = (wceVar.j(h4kVar) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function3 = function2;
            i2 |= wceVar.j(function3) ? 2048 : 1024;
        } else {
            function3 = function2;
        }
        int i3 = i2 | 24576;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar3 = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar3);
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
            if (h4kVar.s.b.size() > 1) {
                wceVar.F0(-1028982498);
                owt owtVar = qdv.a;
                elv elvVar = elv.q;
                zfx.b.getClass();
                l7lVar = l7lVar3;
                z2 = false;
                elvVar.N(h4kVar.s, h4kVar.c, function1, phw.e(ut3.H0(l7lVar3, y29.I, 0.0f, 2), 1.0f), false, false, false, null, wceVar, i3 & 896, 240);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                l7lVar = l7lVar3;
                z2 = false;
                wceVar.F0(-1028649682);
                wceVar.w(false);
            }
            if (h4kVar.v) {
                wceVar.F0(-1028588023);
                s2l s2lVar = s2l.f;
                e60 e60Var = h4kVar.h;
                String str = e60Var != null ? e60Var.a.b : null;
                List list = h4kVar.j;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((l22) it.next()).a.b);
                }
                zfx.b.getClass();
                float f = y29.G;
                l7l l7lVar4 = l7lVar;
                l7lVar2 = l7lVar4;
                wce wceVar2 = wceVar;
                s2lVar.b(str, arrayList, function3, ut3.J0(l7lVar4, f, y29.D, f, 0.0f, 8), wceVar2, ((i3 >> 3) & 896) | 24576);
                wceVar = wceVar2;
                wceVar.w(z2);
            } else {
                l7lVar2 = l7lVar;
                wceVar.F0(-1028121938);
                wceVar.w(z2);
            }
            zfx.b.getClass();
            l7l l7lVar5 = l7lVar2;
            o7lVar2 = l7lVar5;
            e78.d(wceVar, ut3.J0(l7lVar5, 0.0f, y29.D, 0.0f, 0.0f, 13));
            if (z) {
                wceVar.F0(-1027997938);
                b0f.e(phw.g(phw.e(o7lVar2, 1.0f), 5.0f), 0.06f, null, true, wceVar, 3126, 4);
                wceVar.w(z2);
            } else {
                wceVar.F0(-1027764353);
                e78.d(wceVar, ut3.F0(o7lVar2, 5.0f));
                wceVar.w(z2);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mkb(h4kVar, z, function1, function2, o7lVar2, i);
        }
    }

    public static final void e(Function0 function0, Function0 function1, boolean z, i1r i1rVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        boolean z2;
        function0.getClass();
        function1.getClass();
        i1rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-322599481);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z2 = z;
            i2 |= wceVar.i(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.f(i1rVar.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.valueOf(z2), vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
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
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 8.0f, 0.0f, 8.0f, 0.0f, 10);
            int i3 = i2;
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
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
            idu iduVarA2 = hdu.a(new j42(8.0f, true, new b31((byte) 25)), ja3Var, wceVar, 54);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            vlf.u.J(new bpy(R.string.map_layer_menu_switch_title_3d), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
            wceVar = wceVar;
            evg evgVar = evg.t;
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            boolean z3 = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new h2k(uhlVar, function1, function0);
                wceVar.R0(objO1);
            }
            evgVar.j(zBooleanValue, (Function1) objO1, null, wceVar, 0, 4);
            wceVar.w(true);
            i1r.Companion.getClass();
            h1r.a(i1rVar).e(k1r.Small, wceVar, 6);
            wceVar.w(true);
            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
            jwo.t(l7lVar, y29.G, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5((Object) function0, (Object) function1, z, (Object) i1rVar, (Object) o7lVar, i, (byte) 7);
        }
    }

    public static final void f(b3k b3kVar, Function0 function0, Function0 function1, boolean z, i1r i1rVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function2;
        Function0 function3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-262641633);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(b3kVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function2 = function0;
            i2 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function0;
        }
        if ((i & 384) == 0) {
            function3 = function1;
            i2 |= wceVar.j(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.f(i1rVar.ordinal()) ? 16384 : 8192;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.w0();
        } else if (b3kVar.a == n5y.BaseMap) {
            wceVar.F0(1073760893);
            float f = y29.G;
            e(function2, function3, z, i1rVar, ut3.J0(l7l.b, f, 0.0f, f, 0.0f, 10), wceVar, (i2 >> 3) & 8190);
            wceVar.w(false);
        } else {
            wceVar.F0(1074043427);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5((Object) b3kVar, function0, function1, z, (Object) i1rVar, i, (byte) 6);
        }
    }

    public static final void g(final int i, rk5 rk5Var, final a2k a2kVar, final h4k h4kVar, o7l o7lVar, final u1o u1oVar, final i1r i1rVar, final Function0 function0, final Function0 function1, final Function1 function2, final boolean z, final boolean z2) {
        wce wceVar;
        final o7l o7lVar2;
        o7l o7lVar3;
        gh5 gh5VarK;
        a2kVar.getClass();
        h4kVar.getClass();
        i1rVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1329061370);
        int i2 = (wceVar2.j(function2) ? 536870912 : 268435456) | i | (wceVar2.j(a2kVar) ? 4 : 2) | (wceVar2.j(h4kVar) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.i(z2) ? 2048 : 1024) | (wceVar2.f(i1rVar.ordinal()) ? 16384 : 8192) | 196608 | (wceVar2.j(u1oVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function0) ? 8388608 : 4194304) | (wceVar2.j(function1) ? 67108864 : 33554432);
        boolean z3 = true;
        if (wceVar2.t0(i2 & 1, (306783379 & i2) != 306783378)) {
            wceVar2.y0();
            if ((i & 1) == 0 || wceVar2.R()) {
                o7lVar3 = l7l.b;
            } else {
                wceVar2.w0();
                o7lVar3 = o7lVar;
            }
            wceVar2.x();
            if (!h4kVar.o) {
                f6s f6sVarE = wceVar2.E();
                if (f6sVarE != null) {
                    final o7l o7lVar4 = o7lVar3;
                    final byte b2 = 0;
                    f6sVarE.d = new Function2(a2kVar, h4kVar, z, z2, i1rVar, o7lVar4, u1oVar, function0, function1, function2, i, b2) { // from class: i2k
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ a2k c;
                        public final /* synthetic */ h4k d;
                        public final /* synthetic */ boolean e;
                        public final /* synthetic */ boolean f;
                        public final /* synthetic */ i1r g;
                        public final /* synthetic */ o7l h;
                        public final /* synthetic */ u1o i;
                        public final /* synthetic */ Function0 j;
                        public final /* synthetic */ Function0 k;
                        public final /* synthetic */ Function1 l;

                        {
                            this.b = b2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.b) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    e9j.g(p45.i0(73), (rk5) obj, this.c, this.d, this.h, this.i, this.g, this.j, this.k, this.l, this.e, this.f);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    e9j.g(p45.i0(73), (rk5) obj, this.c, this.d, this.h, this.i, this.g, this.j, this.k, this.l, this.e, this.f);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    e9j.g(p45.i0(73), (rk5) obj, this.c, this.d, this.h, this.i, this.g, this.j, this.k, this.l, this.e, this.f);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            final o7l o7lVar5 = o7lVar3;
            if (h4kVar.p) {
                wceVar2.F0(1236949185);
                if ((i2 & 14) != 4 && !wceVar2.j(a2kVar)) {
                    z3 = false;
                }
                Object objO0 = wceVar2.o0();
                if (z3 || objO0 == qk5.a) {
                    objO0 = new eej(0, a2kVar, a2k.class, "onOverlayLimitDialogDismissed", "onOverlayLimitDialogDismissed()V", 0, (byte) 9);
                    wceVar2.R0(objO0);
                }
                m((Function0) ((dfh) objO0), wceVar2, 0);
                wceVar2.w(false);
            } else {
                z2 = z2;
                wceVar2.F0(1237036636);
                wceVar2.w(false);
            }
            o5f o5fVar = h4kVar.r;
            if (o5fVar != null) {
                wceVar2.F0(1237126040);
                if (z) {
                    wceVar2.F0(1237312598);
                    gh5VarK = szr.K(-1765278757, wceVar2, new k6f(function0, function1, z2, i1rVar));
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1237417688);
                    wceVar2.w(false);
                    gh5VarK = null;
                }
                gh5 gh5Var = gh5VarK;
                h4k h4kVar2 = h4k.w;
                uks.a(h4kVar, o5fVar, a2kVar, u1oVar, function2, o7lVar5, gh5Var, wceVar2, (57344 & (i2 >> 15)) | 8 | ((i2 >> 3) & 14) | ((i2 << 6) & 896) | ((i2 >> 9) & 7168) | 196608);
                wceVar2.w(false);
                f6s f6sVarE2 = wceVar2.E();
                if (f6sVarE2 != null) {
                    final byte b3 = 1;
                    final boolean z4 = z2;
                    f6sVarE2.d = new Function2(a2kVar, h4kVar, z, z4, i1rVar, o7lVar5, u1oVar, function0, function1, function2, i, b3) { // from class: i2k
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ a2k c;
                        public final /* synthetic */ h4k d;
                        public final /* synthetic */ boolean e;
                        public final /* synthetic */ boolean f;
                        public final /* synthetic */ i1r g;
                        public final /* synthetic */ o7l h;
                        public final /* synthetic */ u1o i;
                        public final /* synthetic */ Function0 j;
                        public final /* synthetic */ Function0 k;
                        public final /* synthetic */ Function1 l;

                        {
                            this.b = b3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.b) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    e9j.g(p45.i0(73), (rk5) obj, this.c, this.d, this.h, this.i, this.g, this.j, this.k, this.l, this.e, this.f);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    e9j.g(p45.i0(73), (rk5) obj, this.c, this.d, this.h, this.i, this.g, this.j, this.k, this.l, this.e, this.f);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    e9j.g(p45.i0(73), (rk5) obj, this.c, this.d, this.h, this.i, this.g, this.j, this.k, this.l, this.e, this.f);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            wceVar2.F0(1237621916);
            wceVar2.w(false);
            h4k h4kVar3 = h4k.w;
            int i3 = i2 >> 6;
            h((57344 & i2) | ((i2 >> 3) & 14) | 8 | ((i2 << 3) & SyslogConstants.LOG_ALERT) | (i2 & 896) | (i2 & 7168) | (458752 & i3) | (i3 & 3670016) | 12582912 | ((i2 << 6) & 234881024) | (1879048192 & i2), wceVar2, a2kVar, h4kVar, o7lVar5, u1oVar, i1rVar, function0, function1, function2, z, z2);
            wceVar = wceVar2;
            o7lVar2 = o7lVar5;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE3 = wceVar.E();
        if (f6sVarE3 != null) {
            final byte b4 = 2;
            f6sVarE3.d = new Function2(a2kVar, h4kVar, z, z2, i1rVar, o7lVar2, u1oVar, function0, function1, function2, i, b4) { // from class: i2k
                public final /* synthetic */ byte b;
                public final /* synthetic */ a2k c;
                public final /* synthetic */ h4k d;
                public final /* synthetic */ boolean e;
                public final /* synthetic */ boolean f;
                public final /* synthetic */ i1r g;
                public final /* synthetic */ o7l h;
                public final /* synthetic */ u1o i;
                public final /* synthetic */ Function0 j;
                public final /* synthetic */ Function0 k;
                public final /* synthetic */ Function1 l;

                {
                    this.b = b4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj2).getClass();
                            e9j.g(p45.i0(73), (rk5) obj, this.c, this.d, this.h, this.i, this.g, this.j, this.k, this.l, this.e, this.f);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            e9j.g(p45.i0(73), (rk5) obj, this.c, this.d, this.h, this.i, this.g, this.j, this.k, this.l, this.e, this.f);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            e9j.g(p45.i0(73), (rk5) obj, this.c, this.d, this.h, this.i, this.g, this.j, this.k, this.l, this.e, this.f);
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r9v5, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public static final void h(int i, rk5 rk5Var, final a2k a2kVar, h4k h4kVar, o7l o7lVar, final u1o u1oVar, final i1r i1rVar, final Function0 function0, final Function0 function1, final Function1 function2, final boolean z, final boolean z2) {
        int i2;
        ?? r9;
        f7w f7wVar;
        int i3;
        ?? r11;
        byte b2;
        final h4k h4kVar2 = h4kVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2070966849);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(h4kVar2) : wceVar.j(h4kVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(a2kVar) : wceVar.j(a2kVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.f(i1rVar.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= wceVar.j(u1oVar) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= wceVar.j(function2) ? 536870912 : 268435456;
        }
        int i4 = i2;
        if (wceVar.t0(i4 & 1, (i4 & 306783379) != 306783378)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            bqj bqjVar = new bqj();
            bqjVar.put(f7w.Expanded, new o6w(0.9f));
            bqjVar.put(f7w.MidExpanded, n6w.b);
            bqjVar.put(f7w.Hidden, m6w.b);
            bqj bqjVarB = bqjVar.b();
            egc egcVar = egc.w;
            o7l o7lVarT = e78.T(o7lVar, "MapLayerMenu.SheetContainer");
            f7w f7wVar2 = h4kVar2.m;
            int i5 = i4 & SyslogConstants.LOG_ALERT;
            boolean z3 = i5 == 32 || ((i4 & 64) != 0 && wceVar.j(a2kVar));
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z3 || objO0 == pk5Var) {
                f7wVar = f7wVar2;
                i3 = i5;
                r11 = 0;
                eej eejVar = new eej(0, a2kVar, a2k.class, "onLayerMenuDismissed", "onLayerMenuDismissed()V", 0, (byte) 10);
                wceVar.R0(eejVar);
                objO0 = eejVar;
            } else {
                f7wVar = f7wVar2;
                i3 = i5;
                r11 = 0;
            }
            dfh dfhVar = (dfh) objO0;
            y3e y3eVar = new y3e() { // from class: j2k
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((s6w) obj).getClass();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        a2k a2kVar2 = a2kVar;
                        boolean zJ = wceVar2.j(a2kVar2);
                        Object objO1 = wceVar2.o0();
                        pk5 pk5Var2 = qk5.a;
                        if (zJ || objO1 == pk5Var2) {
                            objO1 = new aaj(1, a2kVar2, a2k.class, "onTabSelected", "onTabSelected(I)V", 0, (byte) 17);
                            wceVar2.R0(objO1);
                        }
                        dfh dfhVar2 = (dfh) objO1;
                        boolean zJ2 = wceVar2.j(a2kVar2);
                        Object objO2 = wceVar2.o0();
                        if (zJ2 || objO2 == pk5Var2) {
                            aaj aajVar = new aaj(1, a2kVar2, a2k.class, "onEndContentClick", "onEndContentClick(Lcom/qazaqtour/infra/ui/compose/map/layer/menu/component/layermenuitem/EndContentType;)V", 0, (byte) 18);
                            wceVar2.R0(aajVar);
                            objO2 = aajVar;
                        }
                        dfh dfhVar3 = (dfh) objO2;
                        boolean zJ3 = wceVar2.j(a2kVar2);
                        Object objO3 = wceVar2.o0();
                        if (zJ3 || objO3 == pk5Var2) {
                            aaj aajVar2 = new aaj(1, a2kVar2, a2k.class, "onBaseLayerSelected", "onBaseLayerSelected(Ljava/lang/String;)V", 0, (byte) 19);
                            wceVar2.R0(aajVar2);
                            objO3 = aajVar2;
                        }
                        dfh dfhVar4 = (dfh) objO3;
                        boolean zJ4 = wceVar2.j(a2kVar2);
                        Object objO4 = wceVar2.o0();
                        if (zJ4 || objO4 == pk5Var2) {
                            aaj aajVar3 = new aaj(1, a2kVar2, a2k.class, "onConditionSelected", "onConditionSelected(Lcom/qazaqtour/infra/ui/compose/map/layer/menu/component/options/BaseConditionsOption;)V", 0, (byte) 20);
                            wceVar2.R0(aajVar3);
                            objO4 = aajVar3;
                        }
                        dfh dfhVar5 = (dfh) objO4;
                        boolean zJ5 = wceVar2.j(a2kVar2);
                        Object objO5 = wceVar2.o0();
                        if (zJ5 || objO5 == pk5Var2) {
                            eej eejVar2 = new eej(0, a2kVar2, a2k.class, "onHideOfflineToast", "onHideOfflineToast()V", 0, HttpConstants.CR);
                            wceVar2.R0(eejVar2);
                            objO5 = eejVar2;
                        }
                        dfh dfhVar6 = (dfh) objO5;
                        boolean zJ6 = wceVar2.j(a2kVar2);
                        Object objO6 = wceVar2.o0();
                        if (zJ6 || objO6 == pk5Var2) {
                            eej eejVar3 = new eej(0, a2kVar2, a2k.class, "onRetryConnectionClicked", "onRetryConnectionClicked()V", 0, (byte) 14);
                            wceVar2.R0(eejVar3);
                            objO6 = eejVar3;
                        }
                        dfh dfhVar7 = (dfh) objO6;
                        boolean zJ7 = wceVar2.j(a2kVar2);
                        Object objO7 = wceVar2.o0();
                        if (zJ7 || objO7 == pk5Var2) {
                            aaj aajVar4 = new aaj(1, a2kVar2, a2k.class, "onAlertClick", "onAlertClick(Lcom/qazaqtour/infra/ui/compose/map/layer/menu/component/ComponentExistsInOtherDownloads$AlertType;)V", 0, (byte) 21);
                            wceVar2.R0(aajVar4);
                            objO7 = aajVar4;
                        }
                        dfh dfhVar8 = (dfh) objO7;
                        boolean zJ8 = wceVar2.j(a2kVar2);
                        Object objO8 = wceVar2.o0();
                        if (zJ8 || objO8 == pk5Var2) {
                            eej eejVar4 = new eej(0, a2kVar2, a2k.class, "onInfoIconClick", "onInfoIconClick()V", 0, (byte) 15);
                            wceVar2.R0(eejVar4);
                            objO8 = eejVar4;
                        }
                        dfh dfhVar9 = (dfh) objO8;
                        WeakHashMap weakHashMap = p530.x;
                        o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).a(), 7);
                        boolean zJ9 = wceVar2.j(a2kVar2);
                        Object objO9 = wceVar2.o0();
                        if (zJ9 || objO9 == pk5Var2) {
                            eej eejVar5 = new eej(0, a2kVar2, a2k.class, "onLandmarkInfoIconClick", "onLandmarkInfoIconClick()V", 0, (byte) 16);
                            wceVar2.R0(eejVar5);
                            objO9 = eejVar5;
                        }
                        dfh dfhVar10 = (dfh) objO9;
                        boolean zJ10 = wceVar2.j(a2kVar2);
                        Object objO10 = wceVar2.o0();
                        if (zJ10 || objO10 == pk5Var2) {
                            eej eejVar6 = new eej(0, a2kVar2, a2k.class, "onLandmarkDownloadButtonClick", "onLandmarkDownloadButtonClick()V", 0, (byte) 11);
                            wceVar2.R0(eejVar6);
                            objO10 = eejVar6;
                        }
                        dfh dfhVar11 = (dfh) objO10;
                        boolean zJ11 = wceVar2.j(a2kVar2);
                        Object objO11 = wceVar2.o0();
                        if (zJ11 || objO11 == pk5Var2) {
                            eej eejVar7 = new eej(0, a2kVar2, a2k.class, "onOverlaysTabViewed", "onOverlaysTabViewed()V", 0, (byte) 12);
                            wceVar2.R0(eejVar7);
                            objO11 = eejVar7;
                        }
                        h4k h4kVar3 = h4k.w;
                        e9j.w(h4kVar2, (Function1) dfhVar2, (Function1) dfhVar4, (Function1) dfhVar5, (Function1) dfhVar3, (Function1) dfhVar8, (Function0) dfhVar6, z, z2, i1rVar, (Function0) dfhVar10, (Function0) dfhVar11, o7lVarJ0, u1oVar, (Function0) dfhVar7, (Function0) dfhVar9, function0, function1, (Function0) ((dfh) objO11), function2, wceVar2, 8);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            };
            h4kVar2 = h4kVar2;
            gh5 gh5VarK = szr.K(-119076571, wceVar, y3eVar);
            ?? r6 = (i3 == 32 || ((i4 & 64) != 0 && wceVar.j(a2kVar))) ? 1 : r11;
            Object objO1 = wceVar.o0();
            if (r6 != 0 || objO1 == pk5Var) {
                b2 = 1;
                objO1 = new qyj(a2kVar, b2);
                wceVar.R0(objO1);
            } else {
                b2 = 1;
            }
            egcVar.j(o7lVarT, gh5VarK, bqjVarB, false, f7wVar, null, null, (Function1) objO1, null, null, (Function0) dfhVar, null, null, wceVar, 48, 0, 7016);
            ?? r10 = wceVar;
            if (h4kVar2.f) {
                r10.F0(-1029385116);
                ?? r7 = (i3 == 32 || ((i4 & 64) != 0 && r10.j(a2kVar))) ? b2 : r11;
                Object objO2 = r10.o0();
                if (r7 != 0 || objO2 == pk5Var) {
                    objO2 = new eej(0, a2kVar, a2k.class, "onInfoClose", "onInfoClose()V", 0, (byte) 17);
                    r10.R0(objO2);
                }
                b((Function0) ((dfh) objO2), r10, r11);
                r10.w(r11);
                r9 = r10;
            } else {
                r10.F0(-1029326495);
                r10.w(r11);
                r9 = r10;
            }
        } else {
            wce wceVar2 = wceVar;
            wceVar2.w0();
            r9 = wceVar2;
        }
        f6s f6sVarE = r9.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l2k(h4kVar2, a2kVar, z, z2, i1rVar, function0, function1, o7lVar, u1oVar, function2, i);
        }
    }

    public static final void i(int i, rk5 rk5Var, o7l o7lVar, String str, Function0 function0, Function0 function1) {
        wce wceVar;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1659166267);
        int i2 = i | (wceVar2.h(str) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | 3072;
        byte b2 = 1;
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            egc egcVar = egc.w;
            l7l l7lVar = l7l.b;
            o7l o7lVarO = o41.O(l7lVar);
            f7w f7wVar = f7w.Expanded;
            wceVar = wceVar2;
            egcVar.j(o7lVarO, szr.K(-2115701663, wceVar2, new gnf(str, function1, b2)), sjk.e(new Pair(f7wVar, new o6w(0.47f)), new Pair(f7w.Hidden, m6w.b)), false, f7wVar, null, null, null, null, null, function0, null, null, wceVar, 25136, (i2 >> 3) & 14, 7144);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sdl(str, function0, function1, o7lVar2, i, (byte) 0);
        }
    }

    public static final void j(bs bsVar, final npm npmVar, final jom jomVar, final p90 p90Var, final p1a p1aVar, final kpl kplVar, final lwl lwlVar, final boolean z, final boolean z2, final ks ksVar, final dpm dpmVar, final t6m t6mVar, final Function1 function1, final Function1 function2, final Function1 function3, rk5 rk5Var, final int i) {
        int i2;
        bs bsVar2;
        wce wceVar;
        npmVar.getClass();
        jomVar.getClass();
        p90Var.getClass();
        p1aVar.getClass();
        kplVar.getClass();
        lwlVar.getClass();
        t6mVar.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1504838706);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(bsVar) : wceVar2.j(bsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(npmVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(jomVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(p90Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(p1aVar) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= wceVar2.h(kplVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i2 |= (i & 2097152) == 0 ? wceVar2.h(lwlVar) : wceVar2.j(lwlVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar2.i(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar2.i(z2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= wceVar2.h(ksVar) ? 536870912 : 268435456;
        }
        int i3 = i2;
        boolean z3 = true;
        if (wceVar2.t0(i3 & 1, ((i3 & 306783379) == 306783378 && ((((((wceVar2.h(dpmVar) ? (char) 4 : (char) 2) | (wceVar2.h(t6mVar) ? ' ' : (char) 16)) | (wceVar2.j(function1) ? (char) 256 : (char) 128)) | (wceVar2.j(function2) ? (char) 2048 : (char) 1024)) | (wceVar2.j(function3) ? (char) 16384 : (char) 8192)) & 9363) == 9362) ? false : true)) {
            boolean z4 = npmVar.c != null;
            if (!(jomVar instanceof iom) && ((!jomVar.b() || z || p90Var.g.b.isEmpty()) && !tsi.L(kplVar))) {
                z3 = false;
            }
            boolean z5 = z3;
            boolean z6 = z4;
            gh5 gh5VarK = szr.K(-1423849817, wceVar2, new hk7(jomVar, function2, z4, z5, z2, dpmVar, function3, npmVar, t6mVar));
            if (z6) {
                wceVar2.F0(220931820);
                WeakHashMap weakHashMap = p530.x;
                wceVar = wceVar2;
                bsVar.a(new p9v(uq50.j(wsy.a(wceVar2).e, wceVar2).a()), null, null, null, szr.K(-118177267, wceVar2, new ux(gh5VarK, (byte) 27)), wceVar, 1572864 | ((i3 << 21) & 29360128), 62);
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                wceVar.F0(221150308);
                bsVar.a(null, szr.K(277391456, wceVar, new ux(gh5VarK, (byte) 28)), null, null, szr.K(-139165340, wceVar, new k4m(npmVar, t6mVar, (byte) 5)), wceVar, 1573248 | ((i3 << 21) & 29360128), 59);
                wceVar.w(false);
            }
            bsVar.d(null, null, null, null, szr.K(1692630268, wceVar, new wk(z6, p1aVar, ksVar, t6mVar, function2)), wceVar, 24576 | ((i3 << 15) & 458752), 15);
            bsVar2 = bsVar;
            wceVar2 = wceVar;
            if (z5) {
                wceVar2.F0(222567907);
                bsVar2.b(cpm.b(wceVar2), szr.K(1824999060, wceVar2, new njm(npmVar, jomVar, p90Var, z, kplVar, lwlVar, t6mVar, function1, function2)), wceVar2, ((i3 << 9) & 7168) | 384);
                wceVar2.w(false);
            } else {
                wceVar2.F0(223291540);
                wceVar2.w(false);
            }
        } else {
            bsVar2 = bsVar;
            wceVar2.w0();
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            final bs bsVar3 = bsVar2;
            f6sVarE.d = new Function2() { // from class: ojm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    e9j.j(bsVar3, npmVar, jomVar, p90Var, p1aVar, kplVar, lwlVar, z, z2, ksVar, dpmVar, t6mVar, function1, function2, function3, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void k(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1287464516);
        int i2 = i | 6 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            owt owtVar = pwt.a;
            o7lVar2 = l7l.b;
            o7l o7lVarG = phw.g(isg.X(o7lVar2, 8.0f, owtVar, false, 28), 48.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarG, py8.d.d(wceVar), owtVar);
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new k6k(function0, (byte) 11);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = u2j.C(ut3.F0(androidx.compose.foundation.b.c(o7lVarN, false, null, null, (Function0) objO0, 15), 12.0f), "plant_id_button", wceVar);
            mok mokVarC = rj3.c(jy9.c, false);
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
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(gx8.j, "Plant ID", null, null, l29.d, wceVar, 24624, 12);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(o7lVar2, function0, i, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0288  */
    /* JADX WARN: Code duplicated, block: B:124:0x028a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0291  */
    /* JADX WARN: Code duplicated, block: B:128:0x0293  */
    /* JADX WARN: Code duplicated, block: B:131:0x029b  */
    /* JADX WARN: Code duplicated, block: B:132:0x029d  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:139:0x02af  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:144:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:154:0x02dd  */
    public static final void l(final b3k b3kVar, final e1i e1iVar, final Function1 function1, final Function1 function2, final Function1 function3, final boolean z, final boolean z2, final i1r i1rVar, final o7l o7lVar, final Function0 function0, final Function0 function4, final Function0 function5, final Function0 function6, final Function0 function7, rk5 rk5Var, final int i, final int i2) {
        Function0 function8;
        int i3;
        wce wceVar;
        boolean z3;
        b3k b3kVar2;
        pk5 pk5Var;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objO0;
        boolean z12;
        wce wceVar2;
        boolean z13;
        int i4;
        l7l l7lVar;
        boolean z14;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(793746266);
        int i5 = i | (wceVar3.h(b3kVar) ? 4 : 2) | (wceVar3.h(e1iVar) ? 32 : 16) | (wceVar3.j(function1) ? 256 : 128) | (wceVar3.j(function2) ? 2048 : 1024) | (wceVar3.j(function3) ? 16384 : 8192);
        if ((i & 196608) == 0) {
            i5 |= wceVar3.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i5 |= wceVar3.i(z2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i5 |= wceVar3.f(i1rVar.ordinal()) ? 8388608 : 4194304;
        }
        int i6 = i5 | (wceVar3.h(o7lVar) ? 67108864 : 33554432);
        if ((i & 805306368) == 0) {
            function8 = function0;
            i6 |= wceVar3.j(function8) ? 536870912 : 268435456;
        } else {
            function8 = function0;
        }
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar3.j(function4) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar3.j(function5) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar3.j(function6) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar3.j(function7) ? 2048 : 1024;
        }
        int i7 = i3;
        int i8 = i6;
        if (wceVar3.t0(i8 & 1, ((i8 & 306783379) == 306783378 && (i7 & 1171) == 1170) ? false : true)) {
            Object objO1 = wceVar3.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO1 == pk5Var2) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar3.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            if (z) {
                wceVar3.F0(-1594120545);
                int i9 = i8 >> 9;
                int i10 = (i9 & 57344) | (i8 & 14) | ((i8 >> 24) & SyslogConstants.LOG_ALERT) | ((i7 << 6) & 896) | (i9 & 7168);
                pk5Var = pk5Var2;
                b3kVar2 = b3kVar;
                f(b3kVar2, function8, function4, z2, i1rVar, wceVar3, i10);
                wceVar = wceVar3;
                z3 = false;
                wceVar.w(false);
            } else {
                z3 = false;
                b3kVar2 = b3kVar;
                pk5Var = pk5Var2;
                wceVar = wceVar3;
                wceVar.F0(-1593896632);
                wceVar.w(false);
            }
            mok mokVarC = rj3.c(jy9.c, z3);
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
            yfg yfgVar = b3kVar2.i;
            Map map = yfgVar.b;
            Map map2 = yfgVar.b;
            boolean zIsEmpty = map.isEmpty();
            l7l l7lVar2 = l7l.b;
            if (zIsEmpty) {
                wceVar.F0(248286507);
                o7l o7lVarT = e78.T(l7lVar2, "MapLayerMenu.LayerMenuOptionsList");
                zfx.b.getClass();
                j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
                cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, y29.G, 7);
                swf swfVar = new swf(wceVar);
                if ((i8 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i8 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z15 = z5 | z4;
                if ((i8 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z16 = z15 | z6;
                if ((i7 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z17 = z16 | z7;
                if ((i7 & SyslogConstants.LOG_ALERT) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z18 = z17 | z8;
                if ((i7 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z19 = z18 | z9;
                if ((i8 & 57344) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z19 | z10;
                objO0 = wceVar.o0();
                if (!z11 || objO0 == pk5Var) {
                    z12 = false;
                    wceVar2 = wceVar;
                    tx4 tx4Var = new tx4(b3kVar, function1, function2, function6, function5, function7, function3);
                    wceVar2.R0(tx4Var);
                    objO0 = tx4Var;
                } else {
                    wceVar2 = wceVar;
                    z12 = false;
                }
                wceVar = wceVar2;
                z13 = true;
                i4 = 6;
                l7lVar = l7lVar2;
                z14 = z12;
                p45.d(o7lVarT, e1iVar, csoVarN, j42Var, null, swfVar, false, null, (Function1) objO0, wceVar, (i8 & SyslogConstants.LOG_ALERT) | 6, 424);
                wceVar.w(z14);
            } else {
                if (!map2.isEmpty()) {
                    Iterator it = map2.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!(((ith) ((Map.Entry) it.next()).getValue()).c() instanceof fba)) {
                                wceVar.F0(248286507);
                                o7l o7lVarT2 = e78.T(l7lVar2, "MapLayerMenu.LayerMenuOptionsList");
                                zfx.b.getClass();
                                j42 j42Var2 = new j42(y29.D, true, new b31((byte) 25));
                                cso csoVarN2 = ut3.N(0.0f, 0.0f, 0.0f, y29.G, 7);
                                swf swfVar2 = new swf(wceVar);
                                if ((i8 & 14) == 4) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if ((i8 & 896) == 256) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                boolean z110 = z5 | z4;
                                if ((i8 & 7168) == 2048) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                boolean z111 = z110 | z6;
                                if ((i7 & 896) == 256) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                boolean z112 = z111 | z7;
                                if ((i7 & SyslogConstants.LOG_ALERT) == 32) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                boolean z113 = z112 | z8;
                                if ((i7 & 7168) == 2048) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean z114 = z113 | z9;
                                if ((i8 & 57344) == 16384) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = z114 | z10;
                                objO0 = wceVar.o0();
                                if (z11) {
                                    z12 = false;
                                    wceVar2 = wceVar;
                                    tx4 tx4Var2 = new tx4(b3kVar, function1, function2, function6, function5, function7, function3);
                                    wceVar2.R0(tx4Var2);
                                    objO0 = tx4Var2;
                                } else {
                                    z12 = false;
                                    wceVar2 = wceVar;
                                    tx4 tx4Var3 = new tx4(b3kVar, function1, function2, function6, function5, function7, function3);
                                    wceVar2.R0(tx4Var3);
                                    objO0 = tx4Var3;
                                }
                                wceVar = wceVar2;
                                z13 = true;
                                i4 = 6;
                                l7lVar = l7lVar2;
                                z14 = z12;
                                p45.d(o7lVarT2, e1iVar, csoVarN2, j42Var2, null, swfVar2, false, null, (Function1) objO0, wceVar, (i8 & SyslogConstants.LOG_ALERT) | 6, 424);
                                wceVar.w(z14);
                            }
                        }
                    }
                }
                wceVar.F0(247830776);
                o7l o7lVarT3 = e78.T(l7lVar2, "MapLayerMenu.LayerMenuCheckboxGroup");
                yfg yfgVar2 = b3kVar2.i;
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new dmf(uhlVar, HttpConstants.CR);
                    wceVar.R0(objO2);
                }
                i4 = 6;
                uf30.p(((i8 >> 9) & SyslogConstants.LOG_ALERT) | 3456 | ((i8 << 9) & 57344), wceVar, yfgVar2, e1iVar, o7lVarT3, (Function0) objO2, function3);
                wceVar.w(false);
                z14 = false;
                l7lVar = l7lVar2;
                z13 = true;
            }
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(251366729);
                o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
                Object objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new dmf(uhlVar, (byte) 14);
                    wceVar.R0(objO3);
                }
                a(i4, wceVar, o7lVarA, (Function0) objO3);
                wceVar.w(z14);
            } else {
                wceVar.F0(251535214);
                wceVar.w(z14);
            }
            wceVar.w(z13);
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: n2k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    e9j.l(b3kVar, e1iVar, function1, function2, function3, z, z2, i1rVar, o7lVar, function0, function4, function5, function6, function7, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void m(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1719453261);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4.i.e(new bpy(R.string.map_overlay_limit_dialog_title), null, new bpy(R.string.map_overlay_limit_dialog_message), null, szr.K(1651123211, wceVar, new zw(function0, (byte) 21)), null, null, function0, null, null, wceVar, ((i2 << 21) & 29360128) | 24576, 0, 874);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function0, i, (byte) 22);
        }
    }

    public static final void n(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1399786177);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            String strH = cy3.h(R.string.permit_information_close_content_description, 0, wceVar);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            l7l l7lVar = l7l.b;
            vlfVar.r(bx8.D, strH, strH, l7lVar, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 6) & 7168) | 196608 | ((i3 << 24) & 234881024), 208);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i, (byte) 15);
        }
    }

    public static final void o(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1429862134);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarE, f, 0.0f, 2), 0.0f, f, 0.0f, y29.E, 5);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.y(new bpy(R.string.permit_information_title), new uvh(1.0f, true), null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            n(i2 & 14, wceVar, null, function0);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar2, i, (byte) 19);
        }
    }

    public static final void p(int i, rk5 rk5Var, o7l o7lVar, String str, Function0 function0) {
        wce wceVar;
        str.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(343314669);
        int i2 = (wceVar2.h(str) ? 4 : 2) | i | (wceVar2.h(o7lVar) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVar, false, null, null, function0, 15);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            wceVar = wceVar2;
            p45.c(str, null, hzg.i(fk3.a.a(phw.n(l7l.b, 48.0f), jy9.g), pwt.a), null, ofj.g, wceVar, (i2 & 14) | 1572912, 4024);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vdf(str, o7lVar, function0, i);
        }
    }

    public static final void q(int i, rk5 rk5Var, o7l o7lVar, String str, Function0 function0, Function0 function1) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1403922183);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            String strC = dpy.e(R.string.route_assistant_gtm_sheet_body, dpy.f(str)).c(wceVar, 0);
            vlf vlfVar = vlf.u;
            nvw nvwVarT = vlf.T(viy.Size200, wceVar);
            StringBuilder sb = new StringBuilder(16);
            new ArrayList();
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            sb.append(strC);
            int iR = StringsKt.R(strC, str, 0, false, 6);
            if (iR >= 0) {
                arrayList.add(new sf1(nvwVarT, iR, str.length() + iR, 8));
            }
            String string = sb.toString();
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList2.add(((sf1) arrayList.get(i3)).a(sb.length()));
            }
            vf1 vf1Var = new vf1(string, arrayList2);
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            l7l l7lVar = l7l.b;
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarF0 = ut3.F0(o7lVarE2, f);
            ia3 ia3Var = jy9.p;
            float f2 = y29.E;
            x05 x05VarA = v05.a(new j42(f2, true, new b31((byte) 25)), ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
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
            oo3.h(cn3.o0(2131230940, wceVar, 0), uq50.d0(wceVar, R.string.backpacking_card_illustration_content_description), phw.n(l7lVar, 110.0f), null, null, 0.0f, null, wceVar, 392, SyslogConstants.LOG_CLOCK);
            vlfVar.y(new bpy(R.string.route_assistant_gtm_sheet_title), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlfVar.C(new toy(vf1Var), tiy.Size200, null, null, new uhy(3), o29.d, 0, 0, null, wceVar, 48, 0, 972);
            e78.d(wceVar, phw.g(l7lVar, f2));
            jy9.r.t(new bpy(R.string.route_assistant_gtm_sheet_cta), new bpy(R.string.route_assistant_gtm_sheet_cta), function0, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 3072, 0, 4080);
            wceVar = wceVar;
            wceVar.w(true);
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar2.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), ut3.J0(fk3.a.a(l7lVar, jy9.e), 0.0f, y29.C, f, 0.0f, 9), false, a8g.SMALL, null, null, function1, wceVar, ((i2 << 18) & 234881024) | 196608, 208);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sdl(str, function0, function1, o7lVar, i, (byte) 2);
        }
    }

    public static final void r(txt txtVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        txtVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1162083860);
        int i2 = i | (wceVar.h(txtVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            WeakHashMap weakHashMap = p530.x;
            int iG0 = (int) ln1.G0(uq50.j(wsy.a(wceVar).e, wceVar).a(), wceVar);
            zfx.b.getClass();
            int iG1 = (int) ln1.G0(y29.G, wceVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO1);
            }
            egc egcVar = egc.w;
            f7w f7wVar = f7w.Expanded;
            Map mapB = rjk.b(new Pair(f7wVar, new l6w(ln1.s0(wceVar, hqwVar.g()))));
            l7l l7lVar = l7l.b;
            egcVar.j(l7lVar, szr.K(2001817224, wceVar, new e6r(txtVar, function0, function1, iG1, iG0, hqwVar, (uhl) objO1)), mapB, false, f7wVar, null, null, null, null, null, function1, null, null, wceVar, 24630, (i2 >> 6) & 14, 7144);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) txtVar, function0, function1, o7lVar2, i, (byte) 10);
        }
    }

    public static final void s(you youVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        youVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1693526815);
        int i2 = i | (wceVar.h(youVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarC = androidx.compose.foundation.b.c(phw.e(l7lVar, 1.0f), false, null, new put(0), function0, 11);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarC, y29.G, y29.E);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            fos.q(youVar.d, null, null, null, wceVar, 0, 30);
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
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
            vlf vlfVar = vlf.u;
            wceVar = wceVar;
            o7lVar = l7lVar;
            vlfVar.I(youVar.b, null, null, null, null, 2, 1, null, null, null, wceVar, 1769472, 0, 926);
            vlfVar.I(youVar.c, null, null, o29.d, uiy.Size100, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) youVar, (Object) function0, (Object) o7lVar2, i, (byte) 1);
        }
    }

    public static final void t(t9v t9vVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-602349257);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(t9vVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            WeakHashMap weakHashMap = p530.x;
            float fM10getAccessibleSizeD9Ej5fM = a8g.SMALL.m10getAccessibleSizeD9Ej5fM() + uq50.j(wsy.a(wceVar).g, wceVar).d() + 16.0f;
            zfx.b.getClass();
            o7l o7lVarI0 = ut3.I0(yg8.n(a930.o(phw.e(l7l.b, 1.0f)), py8.d.d(wceVar), bb20.k), 26.0f, fM10getAccessibleSizeD9Ej5fM + y29.E, 46.0f, 24.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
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
            vlf.u.y(new apy(t9vVar.b), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(t9vVar, i, (byte) 27);
        }
    }

    public static final void u(float f, vbx vbxVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1238089942);
        if ((i & 6) == 0) {
            i2 = (wceVar.e(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(vbxVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarI = hzg.i(phw.g(o7lVar, 3.0f), pwt.a);
            long j = vbxVar.b;
            ejs ejsVar = bb20.k;
            o7l o7lVarN = yg8.n(o7lVarI, j, ejsVar);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            e78.d(wceVar, yg8.n(phw.c(phw.e(l7l.b, f), 1.0f), vbxVar.a, ejsVar));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gc4(f, (Object) vbxVar, o7lVar, i, (byte) 8);
        }
    }

    public static final void v(o7l o7lVar, fyv fyvVar, Function1 function1, gh5 gh5Var, gh5 gh5Var2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1926438503);
        int i2 = i | (wceVar.h(fyvVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(2127878429, wceVar, new n3w(o7lVar, gh5Var, fyvVar, function1, gh5Var2)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n3w(o7lVar, fyvVar, function1, gh5Var, gh5Var2, i);
        }
    }

    public static final void w(h4k h4kVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function0 function0, boolean z, boolean z2, i1r i1rVar, Function0 function6, Function0 function7, o7l o7lVar, u1o u1oVar, Function0 function8, Function0 function9, Function0 function10, Function0 function11, Function0 function12, Function1 function13, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(301964565);
        int i2 = i | (wceVar2.j(h4kVar) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.j(function2) ? 256 : 128) | (wceVar2.j(function3) ? 2048 : 1024) | (wceVar2.j(function4) ? 16384 : 8192);
        boolean zJ = wceVar2.j(function5);
        int i3 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        int i4 = i2 | (zJ ? 131072 : 65536);
        boolean zJ2 = wceVar2.j(function0);
        int i5 = ByteChannelKt.CHANNEL_MAX_SIZE;
        int i6 = i4 | (zJ2 ? 1048576 : 524288) | (wceVar2.i(z) ? 8388608 : 4194304) | (wceVar2.i(z2) ? 67108864 : 33554432) | (wceVar2.f(i1rVar.ordinal()) ? 536870912 : 268435456);
        int i7 = (wceVar2.j(function6) ? 4 : 2) | (wceVar2.j(function7) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128) | (wceVar2.j(u1oVar) ? 2048 : 1024) | (wceVar2.j(function8) ? 16384 : 8192);
        if (wceVar2.j(function9)) {
            i3 = 131072;
        }
        int i8 = i7 | i3;
        if (!wceVar2.j(function10)) {
            i5 = 524288;
        }
        int i9 = i8 | i5 | (wceVar2.j(function11) ? 8388608 : 4194304) | (wceVar2.j(function12) ? 67108864 : 33554432) | (wceVar2.j(function13) ? 536870912 : 268435456);
        if (wceVar2.t0(i6 & 1, ((i6 & 306783379) == 306783378 && (i9 & 306783379) == 306783378) ? false : true)) {
            wceVar2.y0();
            if ((i & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            int i10 = i9 >> 6;
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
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
            wceVar2.A0(1467851156, h4kVar.t.a);
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            wceVar2.w(false);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            boolean zC = e1iVarA.c();
            h4k h4kVar2 = h4k.w;
            int i11 = i6 >> 6;
            d(h4kVar, zC, function1, function5, null, wceVar2, (i6 & 14) | 8 | ((i6 << 3) & 896) | (i11 & 7168));
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarJ0 = ut3.J0(l7lVar, f, 0.0f, f, 0.0f, 10);
            if (h4kVar.t.a == n5y.Conditions) {
                o7lVarJ0 = oy2.C(o7lVarJ0, null, new kk6(function12, (byte) 4));
            }
            int i12 = i9 << 3;
            l(h4kVar.t, e1iVarA, function2, function3, function4, z, z2, i1rVar, o7lVarJ0, function10, function11, function6, function7, function9, wceVar2, (i6 & 65408) | (458752 & i11) | (3670016 & i11) | (i11 & 29360128) | ((i9 << 9) & 1879048192), ((i9 >> 21) & 14) | (i12 & SyslogConstants.LOG_ALERT) | (i12 & 896) | (i10 & 7168));
            wceVar = wceVar2;
            wceVar.w(true);
            tsi.h(h4kVar.e || u1oVar.c, function0, fk3.a.a(l7lVar, jy9.j), false, h4kVar.g, u1oVar.b ? function8 : null, null, function13, wceVar, ((i6 >> 15) & SyslogConstants.LOG_ALERT) | (29360128 & i10), 72);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new m2k(h4kVar, function1, function2, function3, function4, function5, function0, z, z2, i1rVar, function6, function7, o7lVar, u1oVar, function8, function9, function10, function11, function12, function13, i);
        }
    }

    public static final void x(final int i, final int i2, final float f, final o7l o7lVar, final vbx vbxVar, rk5 rk5Var, final int i3) {
        int i4;
        float f2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1958007682);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.f(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.e(f) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar.h(vbxVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            wceVar.y0();
            if ((i3 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            int i5 = i4 >> 9;
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            wceVar.F0(-121455189);
            int i6 = 0;
            while (i6 < i) {
                if (i6 < i2) {
                    f2 = 1.0f;
                } else {
                    f2 = i6 == i2 ? f : 0.0f;
                }
                u(f2, vbxVar, new uvh(1.0f, true), wceVar, i5 & SyslogConstants.LOG_ALERT);
                i6++;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: wbx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e9j.x(i, i2, f, o7lVar, vbxVar, (rk5) obj, p45.i0(i3 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void y(qbx qbxVar, o7l o7lVar, vbx vbxVar, rk5 rk5Var, int i) {
        int i2;
        vbx vbxVar2;
        int i3;
        vbx vbxVar3;
        qbxVar.getClass();
        h0p h0pVar = qbxVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-426921294);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(qbxVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                mx8 mx8Var = zfx.a;
                e19 e19Var = e19.d;
                long jD = e19Var.d(wceVar);
                wceVar.F0(159288136);
                long jC = vz4.c(e19Var.a(wceVar, 0).a, 0.4f);
                wceVar.w(false);
                i3 = i2 & (-897);
                vbxVar3 = new vbx(jD, jC);
            } else {
                wceVar.w0();
                i3 = i2 & (-897);
                vbxVar3 = vbxVar;
            }
            wceVar.x();
            x(h0pVar.m(), h0pVar.p(), qbxVar.a(), o7lVar, vbxVar3, wceVar, (i3 << 6) & 64512);
            vbxVar2 = vbxVar3;
        } else {
            wceVar.w0();
            vbxVar2 = vbxVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) qbxVar, (Object) o7lVar, (Object) vbxVar2, i, (byte) 20);
        }
    }

    public static final void z(ntw ntwVar, String str, cyx cyxVar, rk5 rk5Var, int i) {
        ntwVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1867927635);
        b1 b1Var = wceVar.a;
        boolean z = b1Var instanceof toj;
        toj tojVar = z ? (toj) b1Var : null;
        if (tojVar == null) {
            k530.f("Illegal use of SymbolLayer inside unsupported composable function");
            return;
        }
        MapView mapView = tojVar.f;
        Object objD = d6e.d(773894976, -492369756, wceVar);
        pk5 pk5Var = qk5.a;
        if (objD == pk5Var) {
            mm5 mm5Var = new mm5(isg.y(h.b, wceVar));
            wceVar.R0(mm5Var);
            objD = mm5Var;
        }
        wceVar.w(false);
        to6 to6Var = ((mm5) objD).b;
        wceVar.w(false);
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        if (objO0 == pk5Var) {
            objO0 = new nth(mapView.getMapboxMapDeprecated(), "symbol", str, ntwVar, to6Var);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        nth nthVar = (nth) objO0;
        wceVar.G0(1157296644);
        boolean zH = wceVar.h(nthVar);
        Object objO1 = wceVar.o0();
        byte b2 = 4;
        if (zH || objO1 == pk5Var) {
            objO1 = new hm4(nthVar, b2);
            wceVar.R0(objO1);
        }
        wceVar.w(false);
        Function0 function0 = (Function0) objO1;
        wceVar.G0(-548224868);
        if (!z) {
            al6.s0();
            throw null;
        }
        wceVar.B0();
        if (wceVar.S) {
            wceVar.o(function0);
        } else {
            wceVar.U0();
        }
        h7z.h(wceVar, ntwVar, new hyc(ntwVar, (byte) 3));
        h7z.h(wceVar, str, new jm4(str, b2));
        wceVar.G0(645340506);
        wceVar.A0(-509979564, cyxVar);
        cyxVar.a(nthVar, wceVar, ((i >> 3) & SyslogConstants.LOG_ALERT) | 6);
        uhl uhlVar = cyxVar.a;
        wceVar.w(false);
        wceVar.w(false);
        wceVar.w(true);
        wceVar.w(false);
        ntwVar.a(wceVar, 8);
        wceVar.A0(1700954667, (vsh) ((nqw) uhlVar).getValue());
        ((vsh) ((nqw) uhlVar).getValue()).f(mapView.getMapboxMapDeprecated(), str, wceVar, 8 | (i & SyslogConstants.LOG_ALERT));
        wceVar.w(false);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lj9(ntwVar, str, cyxVar, i, (byte) 8);
    }
}
