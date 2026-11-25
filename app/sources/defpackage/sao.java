package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class sao {
    public static final gh5 a = new gh5(false, -1775082730, new if4(22));
    public static final gh5 b = new gh5(false, -1477063033, new xh5(3));
    public static final gh5 c = new gh5(false, -1843085600, new hi5(3));
    public static final gh5 d = new gh5(false, 1936038918, new qi5((byte) 1));
    public static final i650 e = new i650(9);

    public static final void A(snj snjVar, snj snjVar2) {
        if (qp6.a.contains(sao.class)) {
            return;
        }
        try {
            snjVar.getClass();
            int[] iArr = snjVar.a;
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            float[] fArr = snjVar.c;
            float[] fArr2 = snjVar2.c;
            if (i <= 0) {
                return;
            }
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (i2 > 0) {
                    int i6 = 0;
                    while (true) {
                        int i7 = i6 + 1;
                        if (i3 > 0) {
                            int i8 = 0;
                            while (true) {
                                int i9 = i8 + 1;
                                int i10 = (i6 * i3) + (i4 * i2 * i3) + i8;
                                fArr[i10] = fArr[i10] + fArr2[i8];
                                if (i9 >= i3) {
                                    break;
                                } else {
                                    i8 = i9;
                                }
                            }
                        }
                        if (i7 >= i2) {
                            break;
                        } else {
                            i6 = i7;
                        }
                    }
                }
                if (i5 >= i) {
                    return;
                } else {
                    i4 = i5;
                }
            }
        } catch (Throwable th) {
            qp6.a(sao.class, th);
        }
    }

    public static pb2 B(pb2 pb2Var) {
        if (pb2Var.isEmpty() || pb2Var.size() <= 128) {
            return pb2Var;
        }
        lb1 lb1Var = new lb1((byte) 1);
        int i = 0;
        for (Map.Entry entry : pb2Var.a().entrySet()) {
            if (i >= 128) {
                break;
            }
            lb1Var.n((iwg) entry.getKey(), entry.getValue());
            i++;
        }
        return lb1Var.j();
    }

    public static boolean C(Object obj, Object obj2, Object[] objArr) {
        obj.getClass();
        obj2.getClass();
        objArr.getClass();
        if (obj.equals(obj2)) {
            for (Object obj3 : objArr) {
                if (obj2.equals(obj3)) {
                }
            }
            return true;
        }
        return false;
    }

    public static final snj D(snj[] snjVarArr) {
        int i;
        if (qp6.a.contains(sao.class)) {
            return null;
        }
        int i2 = 0;
        try {
            int i3 = snjVarArr[0].a[0];
            int length = snjVarArr.length - 1;
            if (length >= 0) {
                int i4 = 0;
                i = 0;
                while (true) {
                    int i5 = i4 + 1;
                    i += snjVarArr[i4].a[1];
                    if (i5 > length) {
                        break;
                    }
                    i4 = i5;
                }
            } else {
                i = 0;
            }
            snj snjVar = new snj(new int[]{i3, i});
            float[] fArr = snjVar.c;
            if (i3 > 0) {
                int i6 = 0;
                while (true) {
                    int i7 = i6 + 1;
                    int i8 = i6 * i;
                    int length2 = snjVarArr.length - 1;
                    if (length2 >= 0) {
                        int i9 = i2;
                        while (true) {
                            int i10 = i9 + 1;
                            snj snjVar2 = snjVarArr[i9];
                            float[] fArr2 = snjVar2.c;
                            int i11 = snjVar2.a[1];
                            System.arraycopy(fArr2, i6 * i11, fArr, i8, i11);
                            i8 += i11;
                            if (i10 > length2) {
                                break;
                            }
                            i9 = i10;
                        }
                    }
                    if (i7 >= i3) {
                        break;
                    }
                    i6 = i7;
                    i2 = 0;
                }
            }
            return snjVar;
        } catch (Throwable th) {
            qp6.a(sao.class, th);
            return null;
        }
    }

    public static final snj E(snj snjVar, snj snjVar2) {
        snj snjVar3;
        float[] fArr;
        float[] fArr2;
        snj snjVar4 = null;
        if (qp6.a.contains(sao.class)) {
            return null;
        }
        try {
            snjVar.getClass();
            snjVar2.getClass();
            int[] iArr = snjVar.a;
            int i = 0;
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            int[] iArr2 = snjVar2.a;
            int i5 = iArr2[0];
            int i6 = (i3 - i5) + 1;
            int i7 = iArr2[2];
            snj snjVar5 = new snj(new int[]{i2, i6, i7});
            float[] fArr3 = snjVar.c;
            float[] fArr4 = snjVar5.c;
            float[] fArr5 = snjVar2.c;
            if (i2 > 0) {
                int i8 = 0;
                while (true) {
                    int i9 = i8 + 1;
                    if (i7 > 0) {
                        int i10 = i;
                        while (true) {
                            snjVar3 = snjVar4;
                            int i11 = i10 + 1;
                            if (i6 > 0) {
                                int i12 = i;
                                while (true) {
                                    int i13 = i12 + 1;
                                    float f = 0.0f;
                                    if (i5 > 0) {
                                        int i14 = 0;
                                        while (true) {
                                            fArr = fArr3;
                                            int i15 = i14 + 1;
                                            if (i4 > 0) {
                                                int i16 = 0;
                                                while (true) {
                                                    fArr2 = fArr5;
                                                    int i17 = i16 + 1;
                                                    try {
                                                        f = (fArr[((i14 + i12) * i4) + (i3 * i4 * i8) + i16] * fArr2[(((i14 * i4) + i16) * i7) + i10]) + f;
                                                        if (i17 >= i4) {
                                                            break;
                                                        }
                                                        i16 = i17;
                                                        fArr5 = fArr2;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        qp6.a(sao.class, th);
                                                        return snjVar3;
                                                    }
                                                }
                                            } else {
                                                fArr2 = fArr5;
                                            }
                                            if (i15 >= i5) {
                                                break;
                                            }
                                            fArr5 = fArr2;
                                            i14 = i15;
                                            fArr3 = fArr;
                                        }
                                    } else {
                                        fArr = fArr3;
                                        fArr2 = fArr5;
                                    }
                                    fArr4[(i12 * i7) + (i6 * i7 * i8) + i10] = f;
                                    if (i13 >= i6) {
                                        break;
                                    }
                                    fArr3 = fArr;
                                    fArr5 = fArr2;
                                    i12 = i13;
                                }
                            } else {
                                fArr = fArr3;
                                fArr2 = fArr5;
                            }
                            if (i11 >= i7) {
                                break;
                            }
                            fArr3 = fArr;
                            fArr5 = fArr2;
                            i10 = i11;
                            snjVar4 = snjVar3;
                            i = 0;
                        }
                    } else {
                        fArr = fArr3;
                        fArr2 = fArr5;
                        snjVar3 = snjVar4;
                    }
                    if (i9 >= i2) {
                        break;
                    }
                    fArr3 = fArr;
                    fArr5 = fArr2;
                    i8 = i9;
                    snjVar4 = snjVar3;
                    i = 0;
                }
            }
            return snjVar5;
        } catch (Throwable th2) {
            th = th2;
            snjVar3 = null;
        }
    }

    public static final /* synthetic */ yjg F() {
        return new yjg();
    }

    public static int G(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long H(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static final snj I(snj snjVar, snj snjVar2, snj snjVar3) {
        if (qp6.a.contains(sao.class)) {
            return null;
        }
        try {
            snjVar.getClass();
            snjVar2.getClass();
            int i = snjVar.a[0];
            int i2 = snjVar3.a[0];
            snj snjVarS = S(snjVar, snjVar2);
            float[] fArr = snjVar3.c;
            float[] fArr2 = snjVarS.c;
            if (i > 0) {
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    if (i2 > 0) {
                        int i5 = 0;
                        while (true) {
                            int i6 = i5 + 1;
                            int i7 = (i3 * i2) + i5;
                            fArr2[i7] = fArr2[i7] + fArr[i5];
                            if (i6 >= i2) {
                                break;
                            }
                            i5 = i6;
                        }
                    }
                    if (i4 >= i) {
                        break;
                    }
                    i3 = i4;
                }
            }
            return snjVarS;
        } catch (Throwable th) {
            qp6.a(sao.class, th);
            return null;
        }
    }

    public static final snj J(String[] strArr, snj snjVar) {
        snj snjVar2;
        snj snjVar3 = null;
        if (qp6.a.contains(sao.class)) {
            return null;
        }
        try {
            int length = strArr.length;
            int i = snjVar.a[1];
            snj snjVar4 = new snj(new int[]{length, 128, i});
            float[] fArr = snjVar4.c;
            float[] fArr2 = snjVar.c;
            if (length > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    int[] iArrH = fb20.c.H(strArr[i2]);
                    int i4 = 0;
                    while (true) {
                        int i5 = i4 + 1;
                        snjVar2 = snjVar3;
                        try {
                            System.arraycopy(fArr2, iArrH[i4] * i, fArr, (i4 * i) + (i * 128 * i2), i);
                            if (i5 >= 128) {
                                break;
                            }
                            i4 = i5;
                            snjVar3 = snjVar2;
                        } catch (Throwable th) {
                            th = th;
                            qp6.a(sao.class, th);
                            return snjVar2;
                        }
                    }
                    if (i3 >= length) {
                        break;
                    }
                    i2 = i3;
                    snjVar3 = snjVar2;
                }
            }
            return snjVar4;
        } catch (Throwable th2) {
            th = th2;
            snjVar2 = snjVar3;
        }
    }

    public static final nml K(dol dolVar) {
        Object objPrevious;
        dolVar.getClass();
        List list = (List) dolVar.b.h.b.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            objPrevious = listIterator.previous();
            String str = (String) ((nml) objPrevious).c.c.e;
            if (str != null && c.t(str, "section_photos_destination", false)) {
                return (nml) objPrevious;
            }
        }
        objPrevious = null;
        return (nml) objPrevious;
    }

    public static final void L(snj snjVar) {
        int i;
        int[] iArr;
        if (qp6.a.contains(sao.class)) {
            return;
        }
        try {
            snjVar.getClass();
            int[] iArr2 = snjVar.a;
            if (1 >= iArr2.length) {
                return;
            }
            int length = iArr2.length;
            if (1 < length) {
                int i2 = 1;
                i = 1;
                while (true) {
                    int i3 = i2 + 1;
                    iArr = snjVar.a;
                    i *= iArr[i2];
                    if (i3 >= length) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
                iArr2 = iArr;
            } else {
                i = 1;
            }
            int i4 = iArr2[0];
            snjVar.a = new int[]{i4, i};
            int i5 = i4 * i;
            float[] fArr = new float[i5];
            System.arraycopy(snjVar.c, 0, fArr, 0, Math.min(snjVar.b, i5));
            snjVar.c = fArr;
            snjVar.b = i5;
        } catch (Throwable th) {
            qp6.a(sao.class, th);
        }
    }

    public static final o7l M(o7l o7lVar) {
        return o7lVar.d(uld.c).d(end.c).d(hnd.c).d(cnd.c);
    }

    public static final String N(onx onxVar) {
        onxVar.getClass();
        if (Intrinsics.f(onxVar, jnx.INSTANCE)) {
            return "Free";
        }
        if (Intrinsics.f(onxVar, lnx.INSTANCE)) {
            return "Peak";
        }
        if (Intrinsics.f(onxVar, mnx.INSTANCE)) {
            return "Plus";
        }
        k530.a();
        return null;
    }

    public static final View O(n7l n7lVar) {
        ik20 ik20Var = ln1.y0(n7lVar.b).p;
        View interopView = ik20Var != null ? ik20Var.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        k530.f("Could not fetch interop view");
        return null;
    }

    public static y9a P() {
        return y9a.b;
    }

    public static final boolean Q(Throwable th) {
        Class<?> superclass = th.getClass();
        while (!Intrinsics.f(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static final snj R(snj snjVar, int i) {
        snj snjVar2;
        float[] fArr;
        snj snjVar3 = null;
        if (qp6.a.contains(sao.class)) {
            return null;
        }
        try {
            snjVar.getClass();
            int[] iArr = snjVar.a;
            int i2 = 0;
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = iArr[2];
            int i6 = (i4 - i) + 1;
            snj snjVar4 = new snj(new int[]{i3, i6, i5});
            float[] fArr2 = snjVar.c;
            float[] fArr3 = snjVar4.c;
            if (i3 > 0) {
                int i7 = 0;
                while (true) {
                    int i8 = i7 + 1;
                    if (i5 > 0) {
                        int i9 = i2;
                        while (true) {
                            int i10 = i9 + 1;
                            if (i6 > 0) {
                                int i11 = i2;
                                while (true) {
                                    snjVar2 = snjVar3;
                                    int i12 = i11 + 1;
                                    int i13 = i11 * i5;
                                    int i14 = (i7 * i6 * i5) + i13 + i9;
                                    int i15 = (i7 * i4 * i5) + i13 + i9;
                                    try {
                                        fArr3[i14] = Float.MIN_VALUE;
                                        if (i > 0) {
                                            int i16 = i2;
                                            while (true) {
                                                int i17 = i16 + 1;
                                                fArr = fArr2;
                                                fArr3[i14] = Math.max(fArr3[i14], fArr[(i16 * i5) + i15]);
                                                if (i17 >= i) {
                                                    break;
                                                }
                                                fArr2 = fArr;
                                                i16 = i17;
                                            }
                                        } else {
                                            fArr = fArr2;
                                        }
                                        if (i12 >= i6) {
                                            break;
                                        }
                                        fArr2 = fArr;
                                        i11 = i12;
                                        snjVar3 = snjVar2;
                                        i2 = 0;
                                    } catch (Throwable th) {
                                        th = th;
                                        qp6.a(sao.class, th);
                                        return snjVar2;
                                    }
                                }
                            } else {
                                fArr = fArr2;
                                snjVar2 = snjVar3;
                            }
                            if (i10 >= i5) {
                                break;
                            }
                            fArr2 = fArr;
                            i9 = i10;
                            snjVar3 = snjVar2;
                            i2 = 0;
                        }
                    } else {
                        fArr = fArr2;
                        snjVar2 = snjVar3;
                    }
                    if (i8 >= i3) {
                        break;
                    }
                    fArr2 = fArr;
                    i7 = i8;
                    snjVar3 = snjVar2;
                    i2 = 0;
                }
            }
            return snjVar4;
        } catch (Throwable th2) {
            th = th2;
            snjVar2 = null;
        }
    }

    public static final snj S(snj snjVar, snj snjVar2) {
        snj snjVar3;
        snj snjVar4 = null;
        if (qp6.a.contains(sao.class)) {
            return null;
        }
        try {
            snjVar.getClass();
            snjVar2.getClass();
            int i = snjVar.a[0];
            int[] iArr = snjVar2.a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            snj snjVar5 = new snj(new int[]{i, i3});
            float[] fArr = snjVar.c;
            float[] fArr2 = snjVar2.c;
            float[] fArr3 = snjVar5.c;
            if (i > 0) {
                int i4 = 0;
                while (true) {
                    int i5 = i4 + 1;
                    if (i3 > 0) {
                        int i6 = 0;
                        while (true) {
                            int i7 = i6 + 1;
                            int i8 = (i4 * i3) + i6;
                            fArr3[i8] = 0.0f;
                            if (i2 > 0) {
                                int i9 = 0;
                                while (true) {
                                    snjVar3 = snjVar4;
                                    int i10 = i9 + 1;
                                    try {
                                        fArr3[i8] = (fArr[(i4 * i2) + i9] * fArr2[(i9 * i3) + i6]) + fArr3[i8];
                                        if (i10 >= i2) {
                                            break;
                                        }
                                        i9 = i10;
                                        snjVar4 = snjVar3;
                                    } catch (Throwable th) {
                                        th = th;
                                        qp6.a(sao.class, th);
                                        return snjVar3;
                                    }
                                }
                            } else {
                                snjVar3 = snjVar4;
                            }
                            if (i7 >= i3) {
                                break;
                            }
                            i6 = i7;
                            snjVar4 = snjVar3;
                        }
                    } else {
                        snjVar3 = snjVar4;
                    }
                    if (i5 >= i) {
                        break;
                    }
                    i4 = i5;
                    snjVar4 = snjVar3;
                }
            }
            return snjVar5;
        } catch (Throwable th2) {
            th = th2;
            snjVar3 = snjVar4;
        }
    }

    public static final void T(snj snjVar) {
        if (qp6.a.contains(sao.class)) {
            return;
        }
        try {
            snjVar.getClass();
            float[] fArr = snjVar.c;
            int length = fArr.length - 1;
            if (length < 0) {
                return;
            }
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (fArr[i] < 0.0f) {
                    fArr[i] = 0.0f;
                }
                if (i2 > length) {
                    return;
                } else {
                    i = i2;
                }
            }
        } catch (Throwable th) {
            qp6.a(sao.class, th);
        }
    }

    public static final fc3 U(boolean z, boolean z2, rk5 rk5Var, int i, int i2) {
        boolean z3 = true;
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        boolean z4 = (((i & 14) ^ 6) > 4 && ((wce) rk5Var).i(z)) || (i & 6) == 4;
        if ((((i & SyslogConstants.LOG_ALERT) ^ 48) <= 32 || !((wce) rk5Var).i(z2)) && (i & 48) != 32) {
            z3 = false;
        }
        boolean z5 = z4 | z3;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (z5 || objO0 == qk5.a) {
            objO0 = new fc3(z, z2);
            wceVar.R0(objO0);
        }
        return (fc3) objO0;
    }

    public static final o7l W(Function2 function2) {
        return new gjy(function2);
    }

    public static final void X(snj snjVar) {
        if (qp6.a.contains(sao.class)) {
            return;
        }
        try {
            snjVar.getClass();
            int[] iArr = snjVar.a;
            int i = 0;
            int i2 = iArr[0];
            int i3 = iArr[1];
            float[] fArr = snjVar.c;
            if (i2 <= 0) {
                return;
            }
            while (true) {
                int i4 = i + 1;
                int i5 = i * i3;
                int i6 = i5 + i3;
                float f = Float.MIN_VALUE;
                if (i5 < i6) {
                    int i7 = i5;
                    while (true) {
                        int i8 = i7 + 1;
                        float f2 = fArr[i7];
                        if (f2 > f) {
                            f = f2;
                        }
                        if (i8 >= i6) {
                            break;
                        } else {
                            i7 = i8;
                        }
                    }
                }
                float f3 = 0.0f;
                if (i5 < i6) {
                    int i9 = i5;
                    while (true) {
                        int i10 = i9 + 1;
                        float fExp = (float) Math.exp(fArr[i9] - f);
                        fArr[i9] = fExp;
                        f3 += fExp;
                        if (i10 >= i6) {
                            break;
                        } else {
                            i9 = i10;
                        }
                    }
                }
                if (i5 < i6) {
                    while (true) {
                        int i11 = i5 + 1;
                        fArr[i5] = fArr[i5] / f3;
                        if (i11 >= i6) {
                            break;
                        } else {
                            i5 = i11;
                        }
                    }
                }
                if (i4 >= i2) {
                    return;
                } else {
                    i = i4;
                }
            }
        } catch (Throwable th) {
            qp6.a(sao.class, th);
        }
    }

    public static final tjm Y(qzi qziVar, Long l) {
        cn0 cn0Var;
        if (qziVar.equals(ozi.INSTANCE)) {
            cn0Var = cn0.NearbyTrails;
        } else if ((qziVar instanceof nzi) || (qziVar instanceof kzi) || (qziVar instanceof fzi)) {
            cn0Var = cn0.Lists;
        } else {
            cn0Var = qziVar.equals(pzi.INSTANCE) ? cn0.OfflineMaps : cn0.Unknown;
        }
        cn0 cn0Var2 = cn0Var;
        return qziVar instanceof fzi ? new tjm(l, null, null, cn0Var2, null, 46) : new tjm(null, null, null, cn0Var2, l, 15);
    }

    public static final w6f Z(to5 to5Var) {
        to5Var.getClass();
        switch (x6f.a[to5Var.ordinal()]) {
            case 1:
                mx8 mx8Var = mx8.a;
                ax8 ax8Var = ax8.k;
                mx8 mx8Var2 = zfx.a;
                return new w6f(ax8Var, u19.d, e19.d);
            case 2:
                mx8 mx8Var3 = mx8.a;
                fx8 fx8Var = fx8.I;
                mx8 mx8Var4 = zfx.a;
                return new w6f(fx8Var, u19.d, e19.d);
            case 3:
                mx8 mx8Var5 = mx8.a;
                dx8 dx8Var = dx8.x;
                mx8 mx8Var6 = zfx.a;
                return new w6f(dx8Var, v29.d, w29.d);
            case 4:
                mx8 mx8Var7 = mx8.a;
                gx8 gx8Var = gx8.r;
                mx8 mx8Var8 = zfx.a;
                return new w6f(gx8Var, v29.d, w29.d);
            case 5:
                mx8 mx8Var9 = mx8.a;
                ax8 ax8Var2 = ax8.q;
                mx8 mx8Var10 = zfx.a;
                return new w6f(ax8Var2, v29.d, w29.d);
            case 6:
                mx8 mx8Var11 = mx8.a;
                ex8 ex8Var = ex8.C;
                mx8 mx8Var12 = zfx.a;
                return new w6f(ex8Var, nz8.d, x29.d);
            case 7:
                mx8 mx8Var13 = mx8.a;
                gx8 gx8Var2 = gx8.k;
                mx8 mx8Var14 = zfx.a;
                return new w6f(gx8Var2, lz8.d, yz8.d);
            case 8:
                mx8 mx8Var15 = mx8.a;
                fx8 fx8Var2 = fx8.B;
                mx8 mx8Var16 = zfx.a;
                return new w6f(fx8Var2, lz8.d, yz8.d);
            case 9:
                mx8 mx8Var17 = mx8.a;
                ex8 ex8Var2 = ex8.B;
                mx8 mx8Var18 = zfx.a;
                return new w6f(ex8Var2, xy8.d, zy8.d);
            case 10:
                mx8 mx8Var19 = mx8.a;
                gx8 gx8Var3 = gx8.E;
                mx8 mx8Var20 = zfx.a;
                return new w6f(gx8Var3, xy8.d, zy8.d);
            case 11:
                mx8 mx8Var21 = mx8.a;
                dx8 dx8Var2 = dx8.B;
                mx8 mx8Var22 = zfx.a;
                return new w6f(dx8Var2, g19.d, v19.d);
            case 12:
                mx8 mx8Var23 = mx8.a;
                kx8 kx8Var = kx8.w;
                mx8 mx8Var24 = zfx.a;
                return new w6f(kx8Var, q19.d, r19.d);
            default:
                k530.a();
                return null;
        }
    }

    public static final void a(ql10 ql10Var, rk5 rk5Var, int i) {
        ql10Var.getClass();
        nnx nnxVar = ql10Var.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(501126424);
        int i2 = i | (wceVar.h(ql10Var) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            long jD = hz8.d.d(wceVar);
            zfx.b.getClass();
            o7l o7lVarM = uq50.m(o7lVarE, 1.0f, jD, pwt.b(y29.l));
            float f = y29.G;
            o7l o7lVarF0 = ut3.F0(o7lVarM, f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h1r h1rVar = i1r.Companion;
            i1r i1rVarZ = chj.Z(nnxVar);
            h1rVar.getClass();
            h1r.a(i1rVarZ).c(j1r.Small, wceVar, 6);
            e78.d(wceVar, phw.g(l7lVar, y29.E));
            vlf.u.y(ql10Var.c, null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            e78.d(wceVar, phw.g(l7lVar, f));
            gn1.s(ql10Var.a, nnxVar, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(ql10Var, i, (byte) 3);
        }
    }

    public static final snj a0(snj snjVar) {
        if (qp6.a.contains(sao.class)) {
            return null;
        }
        try {
            int[] iArr = snjVar.a;
            int i = iArr[0];
            int i2 = iArr[1];
            snj snjVar2 = new snj(new int[]{i2, i});
            float[] fArr = snjVar.c;
            float[] fArr2 = snjVar2.c;
            if (i > 0) {
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    if (i2 > 0) {
                        int i5 = 0;
                        while (true) {
                            int i6 = i5 + 1;
                            fArr2[(i5 * i) + i3] = fArr[(i3 * i2) + i5];
                            if (i6 >= i2) {
                                break;
                            }
                            i5 = i6;
                        }
                    }
                    if (i4 >= i) {
                        break;
                    }
                    i3 = i4;
                }
            }
            return snjVar2;
        } catch (Throwable th) {
            qp6.a(sao.class, th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(vvb vvbVar, d4y d4yVar, dhb dhbVar, boolean z, wxs wxsVar, acb acbVar, Function1 function1, boolean z2, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        pk5 pk5Var;
        Object qsVar;
        Integer num;
        int i2;
        w5x w5xVar;
        wxs wxsVar2;
        byte b2;
        vvbVar.getClass();
        d4yVar.getClass();
        wxsVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-779065247);
        int i3 = i | (wceVar2.h(vvbVar) ? 4 : 2) | (wceVar2.j(d4yVar) ? 32 : 16) | (wceVar2.h(dhbVar) ? 256 : 128) | (wceVar2.i(z) ? 2048 : 1024) | (wceVar2.h(wxsVar) ? 16384 : 8192) | (wceVar2.j(acbVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.i(z2) ? 8388608 : 4194304) | 100663296;
        if (wceVar2.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            j39 j39Var = (j39) wceVar2.n(lm5.h);
            List listC = a.c(wb00.m);
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            WeakHashMap weakHashMap = p530.x;
            float fQ = u84.Q(uq50.j(wsy.a(wceVar2).e, wceVar2).a(), wceVar2);
            boolean z3 = (i3 & 7168) == 2048;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z3 || objO0 == pk5Var2) {
                zfx.b.getClass();
                float fX0 = j39Var.x0(y29.E);
                if (z) {
                    fX0 += fQ;
                }
                objO0 = Float.valueOf(fX0);
                wceVar2.R0(objO0);
            }
            float fFloatValue = ((Number) objO0).floatValue();
            tfg tfgVar = vvbVar.a;
            boolean zH = ((i3 & 896) == 256) | wceVar2.h(tfgVar) | wceVar2.h(d4yVar);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var2) {
                pk5Var = pk5Var2;
                objO1 = pqw.b(new qd1((Object) tfgVar, (Object) context, (Object) dhbVar, z2, (Object) d4yVar, (byte) 0));
                wceVar2.R0(objO1);
            } else {
                pk5Var = pk5Var2;
            }
            w5x w5xVar2 = (w5x) objO1;
            boolean zH2 = wceVar2.h((List) w5xVar2.getValue());
            Object objO2 = wceVar2.o0();
            if (zH2 || objO2 == pk5Var) {
                objO2 = pqw.b(new rd1(w5xVar2, (byte) 0));
                wceVar2.R0(objO2);
            }
            w5x w5xVar3 = (w5x) objO2;
            boolean zH3 = wceVar2.h(e1iVarA);
            Object objO3 = wceVar2.o0();
            if (zH3 || objO3 == pk5Var) {
                objO3 = pqw.b(new sd1(e1iVarA, (byte) 0));
                wceVar2.R0(objO3);
            }
            w5x w5xVar4 = (w5x) objO3;
            Integer num2 = (Integer) w5xVar4.getValue();
            Integer numValueOf = Integer.valueOf(((Number) w5xVar3.getValue()).intValue());
            int i4 = 57344 & i3;
            boolean zH4 = (i4 == 16384) | wceVar2.h(w5xVar4) | wceVar2.h(w5xVar3);
            Object objO4 = wceVar2.o0();
            Continuation continuation = null;
            if (zH4 || objO4 == pk5Var) {
                num = numValueOf;
                i2 = i4;
                w5xVar = w5xVar2;
                qsVar = new qs(wxsVar, w5xVar4, w5xVar3, continuation, (byte) 1);
                wxsVar2 = wxsVar;
                wceVar2.R0(qsVar);
            } else {
                num = numValueOf;
                wxsVar2 = wxsVar;
                w5xVar = w5xVar2;
                i2 = i4;
                qsVar = objO4;
            }
            isg.m(num2, num, (Function2) qsVar, wceVar2);
            uhl uhlVarN0 = al6.N0(wxsVar2, wceVar2);
            Unit unit = Unit.a;
            boolean zH5 = wceVar2.h(uhlVarN0);
            Object objO5 = wceVar2.o0();
            if (zH5 || objO5 == pk5Var) {
                objO5 = new vf(uhlVarN0, (byte) 3);
                wceVar2.R0(objO5);
            }
            isg.f(unit, (Function1) objO5, wceVar2);
            int i5 = i3 & 14;
            boolean zH6 = wceVar2.h(e1iVarA) | (i5 == 4);
            Object objO6 = wceVar2.o0();
            if (zH6 || objO6 == pk5Var) {
                b2 = 0;
                objO6 = new vd1(e1iVarA, vvbVar, continuation, b2);
                wceVar2.R0(objO6);
            } else {
                b2 = 0;
            }
            isg.k(wceVar2, tfgVar, (Function2) objO6);
            v30 v30Var = new v30(vvbVar.b);
            boolean z4 = (i5 == 4 ? (byte) 1 : b2) | (wceVar2.h(e1iVarA) ? 1 : 0);
            Object objO7 = wceVar2.o0();
            if (z4 != 0 || objO7 == pk5Var) {
                objO7 = new vd1(e1iVarA, vvbVar, continuation, (byte) 1);
                wceVar2.R0(objO7);
            }
            isg.k(wceVar2, v30Var, (Function2) objO7);
            uhl uhlVarN1 = al6.N0((List) w5xVar.getValue(), wceVar2);
            boolean z5 = (wceVar2.h(e1iVarA) ? 1 : 0) | (wceVar2.h(uhlVarN1) ? 1 : 0) | (i2 != 16384 ? b2 : (byte) 1);
            Object objO8 = wceVar2.o0();
            if (z5 != 0 || objO8 == pk5Var) {
                p1 p1Var = new p1((Object) e1iVarA, (Object) uhlVarN1, (Object) wxsVar2, continuation, (byte) 5);
                wceVar2.R0(p1Var);
                objO8 = p1Var;
            }
            isg.k(wceVar2, e1iVarA, (Function2) objO8);
            List list = (List) w5xVar.getValue();
            if (list.isEmpty()) {
                list = listC;
            }
            List list2 = list;
            boolean z6 = !((List) w5xVar.getValue()).isEmpty();
            if (i2 == 16384) {
                b2 = 1;
            }
            Object objO9 = wceVar2.o0();
            if (b2 != 0 || objO9 == pk5Var) {
                objO9 = new ha(0, wxsVar, wxs.class, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 14);
                wceVar2.R0(objO9);
            }
            o7lVar2 = l7l.b;
            wceVar = wceVar2;
            r2j.h(list2, listC, o7lVar2, z6, (Function0) ((dfh) objO9), function1, szr.K(1380574740, wceVar2, new td1((byte) 0, fFloatValue, wxsVar, acbVar, e1iVarA)), wceVar, (458752 & (i3 >> 3)) | 1573312, 0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ud1(vvbVar, d4yVar, dhbVar, z, wxsVar, acbVar, function1, z2, o7lVar2, i);
        }
    }

    public static final snj b0(snj snjVar) {
        if (qp6.a.contains(sao.class)) {
            return null;
        }
        try {
            int[] iArr = snjVar.a;
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            snj snjVar2 = new snj(new int[]{i3, i2, i});
            float[] fArr = snjVar.c;
            float[] fArr2 = snjVar2.c;
            if (i > 0) {
                int i4 = 0;
                while (true) {
                    int i5 = i4 + 1;
                    if (i2 > 0) {
                        int i6 = 0;
                        while (true) {
                            int i7 = i6 + 1;
                            if (i3 > 0) {
                                int i8 = 0;
                                while (true) {
                                    int i9 = i8 + 1;
                                    fArr2[(i6 * i) + (i8 * i * i2) + i4] = fArr[(i6 * i3) + (i4 * i2 * i3) + i8];
                                    if (i9 >= i3) {
                                        break;
                                    }
                                    i8 = i9;
                                }
                            }
                            if (i7 >= i2) {
                                break;
                            }
                            i6 = i7;
                        }
                    }
                    if (i5 >= i) {
                        break;
                    }
                    i4 = i5;
                }
            }
            return snjVar2;
        } catch (Throwable th) {
            qp6.a(sao.class, th);
            return null;
        }
    }

    public static final void c(o37 o37Var, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2090039950);
        int i2 = 32;
        int i3 = (wceVar.h(o37Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            for (tz00 tz00Var : o37Var.a) {
                onx onxVar = (onx) tz00Var.b;
                String str = (String) tz00Var.c;
                String str2 = (String) tz00Var.d;
                jy9 jy9Var = jy9.r;
                apy apyVar = new apy(d6e.B("Switch to ", N(onxVar), " user"));
                boolean zH = ((i3 & SyslogConstants.LOG_ALERT) == i2) | wceVar.h(str) | wceVar.h(str2);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new ga(function1, str, str2, (byte) 19);
                    wceVar.R0(objO0);
                }
                jy9Var.y(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
                i2 = i2;
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i37(o37Var, function1, i);
        }
    }

    public static final void d(nz5 nz5Var, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar;
        byte b2;
        Object aiVar;
        int i2;
        uhl uhlVar;
        Activity activity;
        foj fojVar;
        dol dolVar;
        final nz5 nz5Var2 = nz5Var;
        nz5Var2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1087653415);
        int i3 = (wceVar2.j(nz5Var2) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        int i4 = i3;
        final byte b3 = 1;
        final byte b4 = 0;
        if (wceVar2.t0(i4 & 1, (i4 & 19) != 18)) {
            uhl uhlVarD0 = ut3.d0(nz5Var2.u, wceVar2, 0);
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            Activity activity2 = (Activity) wceVar2.n(s3j.a);
            dol dolVarP = ghj.P(new vwl[0], wceVar2);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                objO0 = b.d(aaaVar, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            xj xjVar = new xj(b3);
            int i5 = i4 & 14;
            boolean z = i5 == 4 || wceVar2.j(nz5Var2);
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new Function1() { // from class: ly5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String stringExtra;
                        String stringExtra2;
                        String stringExtra3;
                        String stringExtra4;
                        String stringExtra5;
                        Continuation continuation = null;
                        ActivityResult activityResult = (ActivityResult) obj;
                        switch (b4) {
                            case 0:
                                activityResult.getClass();
                                int i6 = activityResult.b;
                                Intent intent = activityResult.c;
                                if (i6 == -1) {
                                    hfn hfnVar = intent != null ? (hfn) w7.q(intent, "extra:requestToken", hfn.class) : null;
                                    String stringExtra6 = intent != null ? intent.getStringExtra("extra:oauthVerifier") : null;
                                    nz5 nz5Var3 = nz5Var2;
                                    ln1.f0(a930.G(nz5Var3), null, null, new gl(nz5Var3, hfnVar, stringExtra6, (oz5) nz5Var3.t.getValue(), (Continuation) null, (byte) 29), 3);
                                }
                                break;
                            case 1:
                                activityResult.getClass();
                                int i7 = activityResult.b;
                                Intent intent2 = activityResult.c;
                                nz5 nz5Var4 = nz5Var2;
                                if (i7 == -1) {
                                    ln1.f0(a930.G(nz5Var4), null, null, new gl(nz5Var4, (intent2 == null || (stringExtra2 = intent2.getStringExtra("extra:oauth2Code")) == null) ? null : stringExtra2, (intent2 == null || (stringExtra = intent2.getStringExtra("extra:callerState")) == null) ? null : stringExtra, (oz5) nz5Var4.t.getValue(), (Continuation) null, (byte) 28), 3);
                                } else if (i7 == 0) {
                                    nz5Var4.getClass();
                                    nz5Var4.I6(iy5.Garmin);
                                    ln1.f0(a930.G(nz5Var4), null, null, new dz5(nz5Var4, continuation, (byte) 7), 3);
                                }
                                break;
                            case 2:
                                activityResult.getClass();
                                int i8 = activityResult.b;
                                Intent intent3 = activityResult.c;
                                nz5 nz5Var5 = nz5Var2;
                                if (i8 == -1) {
                                    String str = (intent3 == null || (stringExtra5 = intent3.getStringExtra("extra:oauth2Code")) == null) ? null : stringExtra5;
                                    String str2 = (intent3 == null || (stringExtra4 = intent3.getStringExtra("extra:oauth2State")) == null) ? null : stringExtra4;
                                    String str3 = (intent3 == null || (stringExtra3 = intent3.getStringExtra("extra:callerState")) == null) ? null : stringExtra3;
                                    nz5Var5.getClass();
                                    nz5Var5.I6(iy5.Coros);
                                    ln1.f0(a930.G(nz5Var5), null, null, new gl(nz5Var5, str, str2, str3, (Continuation) null, (byte) 27), 3);
                                } else if (i8 == 0) {
                                    nz5Var5.getClass();
                                    nz5Var5.N6(iy5.Coros, false);
                                }
                                break;
                            default:
                                activityResult.getClass();
                                nz5Var2.F6();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(objO1);
            }
            foj fojVarT = nh60.t(xjVar, (Function1) objO1, wceVar2, 0);
            xj xjVar2 = new xj(b3);
            boolean z2 = i5 == 4 || wceVar2.j(nz5Var2);
            Object objO2 = wceVar2.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new Function1() { // from class: ly5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String stringExtra;
                        String stringExtra2;
                        String stringExtra3;
                        String stringExtra4;
                        String stringExtra5;
                        Continuation continuation = null;
                        ActivityResult activityResult = (ActivityResult) obj;
                        switch (b3) {
                            case 0:
                                activityResult.getClass();
                                int i6 = activityResult.b;
                                Intent intent = activityResult.c;
                                if (i6 == -1) {
                                    hfn hfnVar = intent != null ? (hfn) w7.q(intent, "extra:requestToken", hfn.class) : null;
                                    String stringExtra6 = intent != null ? intent.getStringExtra("extra:oauthVerifier") : null;
                                    nz5 nz5Var3 = nz5Var2;
                                    ln1.f0(a930.G(nz5Var3), null, null, new gl(nz5Var3, hfnVar, stringExtra6, (oz5) nz5Var3.t.getValue(), (Continuation) null, (byte) 29), 3);
                                }
                                break;
                            case 1:
                                activityResult.getClass();
                                int i7 = activityResult.b;
                                Intent intent2 = activityResult.c;
                                nz5 nz5Var4 = nz5Var2;
                                if (i7 == -1) {
                                    ln1.f0(a930.G(nz5Var4), null, null, new gl(nz5Var4, (intent2 == null || (stringExtra2 = intent2.getStringExtra("extra:oauth2Code")) == null) ? null : stringExtra2, (intent2 == null || (stringExtra = intent2.getStringExtra("extra:callerState")) == null) ? null : stringExtra, (oz5) nz5Var4.t.getValue(), (Continuation) null, (byte) 28), 3);
                                } else if (i7 == 0) {
                                    nz5Var4.getClass();
                                    nz5Var4.I6(iy5.Garmin);
                                    ln1.f0(a930.G(nz5Var4), null, null, new dz5(nz5Var4, continuation, (byte) 7), 3);
                                }
                                break;
                            case 2:
                                activityResult.getClass();
                                int i8 = activityResult.b;
                                Intent intent3 = activityResult.c;
                                nz5 nz5Var5 = nz5Var2;
                                if (i8 == -1) {
                                    String str = (intent3 == null || (stringExtra5 = intent3.getStringExtra("extra:oauth2Code")) == null) ? null : stringExtra5;
                                    String str2 = (intent3 == null || (stringExtra4 = intent3.getStringExtra("extra:oauth2State")) == null) ? null : stringExtra4;
                                    String str3 = (intent3 == null || (stringExtra3 = intent3.getStringExtra("extra:callerState")) == null) ? null : stringExtra3;
                                    nz5Var5.getClass();
                                    nz5Var5.I6(iy5.Coros);
                                    ln1.f0(a930.G(nz5Var5), null, null, new gl(nz5Var5, str, str2, str3, (Continuation) null, (byte) 27), 3);
                                } else if (i8 == 0) {
                                    nz5Var5.getClass();
                                    nz5Var5.N6(iy5.Coros, false);
                                }
                                break;
                            default:
                                activityResult.getClass();
                                nz5Var2.F6();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(objO2);
            }
            foj fojVarT2 = nh60.t(xjVar2, (Function1) objO2, wceVar2, 0);
            xj xjVar3 = new xj(b3);
            boolean z3 = i5 == 4 || wceVar2.j(nz5Var2);
            Object objO3 = wceVar2.o0();
            if (z3 || objO3 == pk5Var) {
                final byte b5 = 2;
                objO3 = new Function1() { // from class: ly5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String stringExtra;
                        String stringExtra2;
                        String stringExtra3;
                        String stringExtra4;
                        String stringExtra5;
                        Continuation continuation = null;
                        ActivityResult activityResult = (ActivityResult) obj;
                        switch (b5) {
                            case 0:
                                activityResult.getClass();
                                int i6 = activityResult.b;
                                Intent intent = activityResult.c;
                                if (i6 == -1) {
                                    hfn hfnVar = intent != null ? (hfn) w7.q(intent, "extra:requestToken", hfn.class) : null;
                                    String stringExtra6 = intent != null ? intent.getStringExtra("extra:oauthVerifier") : null;
                                    nz5 nz5Var3 = nz5Var2;
                                    ln1.f0(a930.G(nz5Var3), null, null, new gl(nz5Var3, hfnVar, stringExtra6, (oz5) nz5Var3.t.getValue(), (Continuation) null, (byte) 29), 3);
                                }
                                break;
                            case 1:
                                activityResult.getClass();
                                int i7 = activityResult.b;
                                Intent intent2 = activityResult.c;
                                nz5 nz5Var4 = nz5Var2;
                                if (i7 == -1) {
                                    ln1.f0(a930.G(nz5Var4), null, null, new gl(nz5Var4, (intent2 == null || (stringExtra2 = intent2.getStringExtra("extra:oauth2Code")) == null) ? null : stringExtra2, (intent2 == null || (stringExtra = intent2.getStringExtra("extra:callerState")) == null) ? null : stringExtra, (oz5) nz5Var4.t.getValue(), (Continuation) null, (byte) 28), 3);
                                } else if (i7 == 0) {
                                    nz5Var4.getClass();
                                    nz5Var4.I6(iy5.Garmin);
                                    ln1.f0(a930.G(nz5Var4), null, null, new dz5(nz5Var4, continuation, (byte) 7), 3);
                                }
                                break;
                            case 2:
                                activityResult.getClass();
                                int i8 = activityResult.b;
                                Intent intent3 = activityResult.c;
                                nz5 nz5Var5 = nz5Var2;
                                if (i8 == -1) {
                                    String str = (intent3 == null || (stringExtra5 = intent3.getStringExtra("extra:oauth2Code")) == null) ? null : stringExtra5;
                                    String str2 = (intent3 == null || (stringExtra4 = intent3.getStringExtra("extra:oauth2State")) == null) ? null : stringExtra4;
                                    String str3 = (intent3 == null || (stringExtra3 = intent3.getStringExtra("extra:callerState")) == null) ? null : stringExtra3;
                                    nz5Var5.getClass();
                                    nz5Var5.I6(iy5.Coros);
                                    ln1.f0(a930.G(nz5Var5), null, null, new gl(nz5Var5, str, str2, str3, (Continuation) null, (byte) 27), 3);
                                } else if (i8 == 0) {
                                    nz5Var5.getClass();
                                    nz5Var5.N6(iy5.Coros, false);
                                }
                                break;
                            default:
                                activityResult.getClass();
                                nz5Var2.F6();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(objO3);
            }
            foj fojVarT3 = nh60.t(xjVar3, (Function1) objO3, wceVar2, 0);
            xj xjVar4 = new xj((byte) 1);
            boolean z4 = i5 == 4 || wceVar2.j(nz5Var2);
            Object objO4 = wceVar2.o0();
            final byte b6 = 3;
            if (z4 || objO4 == pk5Var) {
                objO4 = new Function1() { // from class: ly5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String stringExtra;
                        String stringExtra2;
                        String stringExtra3;
                        String stringExtra4;
                        String stringExtra5;
                        Continuation continuation = null;
                        ActivityResult activityResult = (ActivityResult) obj;
                        switch (b6) {
                            case 0:
                                activityResult.getClass();
                                int i6 = activityResult.b;
                                Intent intent = activityResult.c;
                                if (i6 == -1) {
                                    hfn hfnVar = intent != null ? (hfn) w7.q(intent, "extra:requestToken", hfn.class) : null;
                                    String stringExtra6 = intent != null ? intent.getStringExtra("extra:oauthVerifier") : null;
                                    nz5 nz5Var3 = nz5Var2;
                                    ln1.f0(a930.G(nz5Var3), null, null, new gl(nz5Var3, hfnVar, stringExtra6, (oz5) nz5Var3.t.getValue(), (Continuation) null, (byte) 29), 3);
                                }
                                break;
                            case 1:
                                activityResult.getClass();
                                int i7 = activityResult.b;
                                Intent intent2 = activityResult.c;
                                nz5 nz5Var4 = nz5Var2;
                                if (i7 == -1) {
                                    ln1.f0(a930.G(nz5Var4), null, null, new gl(nz5Var4, (intent2 == null || (stringExtra2 = intent2.getStringExtra("extra:oauth2Code")) == null) ? null : stringExtra2, (intent2 == null || (stringExtra = intent2.getStringExtra("extra:callerState")) == null) ? null : stringExtra, (oz5) nz5Var4.t.getValue(), (Continuation) null, (byte) 28), 3);
                                } else if (i7 == 0) {
                                    nz5Var4.getClass();
                                    nz5Var4.I6(iy5.Garmin);
                                    ln1.f0(a930.G(nz5Var4), null, null, new dz5(nz5Var4, continuation, (byte) 7), 3);
                                }
                                break;
                            case 2:
                                activityResult.getClass();
                                int i8 = activityResult.b;
                                Intent intent3 = activityResult.c;
                                nz5 nz5Var5 = nz5Var2;
                                if (i8 == -1) {
                                    String str = (intent3 == null || (stringExtra5 = intent3.getStringExtra("extra:oauth2Code")) == null) ? null : stringExtra5;
                                    String str2 = (intent3 == null || (stringExtra4 = intent3.getStringExtra("extra:oauth2State")) == null) ? null : stringExtra4;
                                    String str3 = (intent3 == null || (stringExtra3 = intent3.getStringExtra("extra:callerState")) == null) ? null : stringExtra3;
                                    nz5Var5.getClass();
                                    nz5Var5.I6(iy5.Coros);
                                    ln1.f0(a930.G(nz5Var5), null, null, new gl(nz5Var5, str, str2, str3, (Continuation) null, (byte) 27), 3);
                                } else if (i8 == 0) {
                                    nz5Var5.getClass();
                                    nz5Var5.N6(iy5.Coros, false);
                                }
                                break;
                            default:
                                activityResult.getClass();
                                nz5Var2.F6();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(objO4);
            }
            foj fojVarT4 = nh60.t(xjVar4, (Function1) objO4, wceVar2, 0);
            vj xjVar5 = Build.VERSION.SDK_INT >= 34 ? new xj(b6) : new slf("com.google.android.apps.healthdata");
            boolean zJ = wceVar2.j(activity2) | wceVar2.j(fojVarT4) | (i5 == 4 || wceVar2.j(nz5Var2));
            Object objO5 = wceVar2.o0();
            if (zJ || objO5 == pk5Var) {
                i2 = i5;
                b2 = 1;
                uhlVar = uhlVar2;
                aiVar = new ai((Object) activity2, (Object) fojVarT4, (Object) nz5Var2, (Object) uhlVar, (byte) 4);
                activity = activity2;
                nz5Var2 = nz5Var2;
                fojVar = fojVarT4;
                wceVar2.R0(aiVar);
            } else {
                fojVar = fojVarT4;
                b2 = 1;
                activity = activity2;
                aiVar = objO5;
                uhlVar = uhlVar2;
                i2 = i5;
            }
            foj fojVarT5 = nh60.t(xjVar5, (Function1) aiVar, wceVar2, 0);
            m4w m4wVar = nz5Var2.w;
            boolean zJ2 = wceVar2.j(context) | wceVar2.j(fojVarT) | wceVar2.j(fojVarT2) | wceVar2.j(fojVarT3) | wceVar2.j(dolVarP) | wceVar2.j(activity) | wceVar2.j(fojVarT5) | wceVar2.j(fojVar);
            Object objO6 = wceVar2.o0();
            if (zJ2 || objO6 == pk5Var) {
                dolVar = dolVarP;
                ny5 ny5Var = new ny5(context, fojVarT, fojVarT2, fojVarT3, dolVar, activity, fojVarT5, fojVar, uhlVar, null);
                wceVar2.R0(ny5Var);
                objO6 = ny5Var;
            } else {
                dolVar = dolVarP;
            }
            v5g.j(m4wVar, (Function2) objO6, wceVar2, 0);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarD);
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
            oz5 oz5Var = (oz5) uhlVarD0.getValue();
            oz5 oz5Var2 = oz5.f;
            int i6 = i4 << 3;
            j(oz5Var, nz5Var2, function0, dolVar, wceVar2, (i6 & SyslogConstants.LOG_ALERT) | 64 | (i6 & 896));
            Integer num = ((oz5) uhlVarD0.getValue()).d;
            if (num != null) {
                wceVar2.F0(-1887750152);
                e3o e3oVar = e3o.u;
                o7l o7lVarA = fk3.a.a(o41.Z(l7lVar), jy9.j);
                bpy bpyVar = new bpy(num.intValue());
                c39 c39Var = c39.LONG;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                bx8 bx8Var = bx8.I;
                byte b7 = (i2 == 4 || wceVar2.j(nz5Var2)) ? b2 : (byte) 0;
                Object objO7 = wceVar2.o0();
                if (b7 != 0 || objO7 == pk5Var) {
                    objO7 = new jg2(0, nz5Var, nz5.class, "onErrorToastDismiss", "onErrorToastDismiss()V", 0, (byte) 20);
                    nz5Var2 = nz5Var;
                    wceVar2.R0(objO7);
                }
                e3oVar.f(bpyVar, (Function0) ((dfh) objO7), o7lVarA, c39Var, bx8Var, null, null, null, mwy.b, null, null, false, wceVar2, 100666368, 0, 3808);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                wceVar.F0(-1887329885);
                wceVar.w(false);
            }
            wceVar.w(b2);
        } else {
            function0 = function0;
            wceVar = wceVar2;
            b2 = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4(nz5Var2, function0, i, b2);
        }
    }

    public static final void e(ba9 ba9Var, nz5 nz5Var, rk5 rk5Var, int i) {
        Function0 function0;
        Function0 function1;
        int i2;
        int i3;
        nz5 nz5Var2 = nz5Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1731677552);
        int i4 = (wceVar.h(ba9Var) ? 4 : 2) | i | (wceVar.j(nz5Var2) ? 32 : 16);
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            int i5 = qy5.a[ba9Var.a.ordinal()];
            pk5 pk5Var = qk5.a;
            if (i5 == 1) {
                wceVar.F0(1554040145);
                int i6 = i4 & SyslogConstants.LOG_ALERT;
                boolean z = i6 == 32 || wceVar.j(nz5Var2);
                Object objO0 = wceVar.o0();
                if (z || objO0 == pk5Var) {
                    jg2 jg2Var = new jg2(0, nz5Var2, nz5.class, "onGarminDisconnectDialogConfirm", "onGarminDisconnectDialogConfirm()V", 0, (byte) 21);
                    wceVar.R0(jg2Var);
                    objO0 = jg2Var;
                }
                function0 = (Function0) ((dfh) objO0);
                boolean z2 = i6 == 32 || wceVar.j(nz5Var2);
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    jg2 jg2Var2 = new jg2(0, nz5Var2, nz5.class, "onAutoSendToGarminToggle", "onAutoSendToGarminToggle()V", 0, (byte) 25);
                    wceVar.R0(jg2Var2);
                    objO1 = jg2Var2;
                }
                function1 = (Function0) ((dfh) objO1);
                wceVar.w(false);
            } else {
                if (i5 != 2) {
                    throw yjx.p(wceVar, 1989790916, false);
                }
                wceVar.F0(1554236499);
                int i7 = i4 & SyslogConstants.LOG_ALERT;
                boolean z3 = i7 == 32 || wceVar.j(nz5Var2);
                Object objO2 = wceVar.o0();
                if (z3 || objO2 == pk5Var) {
                    i3 = i7;
                    jg2 jg2Var3 = new jg2(0, nz5Var2, nz5.class, "onCorosDisconnectDialogConfirm", "onCorosDisconnectDialogConfirm()V", 0, (byte) 26);
                    wceVar.R0(jg2Var3);
                    objO2 = jg2Var3;
                } else {
                    i3 = i7;
                }
                function0 = (Function0) ((dfh) objO2);
                boolean z4 = i3 == 32 || wceVar.j(nz5Var2);
                Object objO3 = wceVar.o0();
                if (z4 || objO3 == pk5Var) {
                    jg2 jg2Var4 = new jg2(0, nz5Var2, nz5.class, "onAutoSendToCorosToggle", "onAutoSendToCorosToggle()V", 0, (byte) 27);
                    wceVar.R0(jg2Var4);
                    objO3 = jg2Var4;
                }
                function1 = (Function0) ((dfh) objO3);
                wceVar.w(false);
            }
            Function0 function2 = function1;
            int i8 = i4 & SyslogConstants.LOG_ALERT;
            boolean z5 = i8 == 32 || wceVar.j(nz5Var2);
            Object objO4 = wceVar.o0();
            if (z5 || objO4 == pk5Var) {
                i2 = i8;
                jg2 jg2Var5 = new jg2(0, nz5Var2, nz5.class, "onLaunchGarminAuth", "onLaunchGarminAuth()V", 0, (byte) 28);
                wceVar.R0(jg2Var5);
                objO4 = jg2Var5;
            } else {
                i2 = i8;
            }
            Function0 function3 = (Function0) ((dfh) objO4);
            boolean z6 = i2 == 32 || wceVar.j(nz5Var2);
            Object objO5 = wceVar.o0();
            if (z6 || objO5 == pk5Var) {
                jg2 jg2Var6 = new jg2(0, nz5Var2, nz5.class, "onDisconnectClick", "onDisconnectClick()V", 0, (byte) 29);
                wceVar.R0(jg2Var6);
                objO5 = jg2Var6;
            }
            Function0 function4 = (Function0) ((dfh) objO5);
            boolean z7 = i2 == 32 || wceVar.j(nz5Var2);
            Object objO6 = wceVar.o0();
            if (z7 || objO6 == pk5Var) {
                oy5 oy5Var = new oy5(0, nz5Var2, nz5.class, "onDisconnectDialogDismiss", "onDisconnectDialogDismiss()V", 0, (byte) 0);
                wceVar.R0(oy5Var);
                objO6 = oy5Var;
            }
            Function0 function5 = (Function0) ((dfh) objO6);
            boolean z8 = i2 == 32 || wceVar.j(nz5Var2);
            Object objO7 = wceVar.o0();
            if (z8 || objO7 == pk5Var) {
                ft4 ft4Var = new ft4(1, nz5Var2, nz5.class, "onUpdateCorosUploadActivitiesPermission", "onUpdateCorosUploadActivitiesPermission(Z)V", 0, (byte) 10);
                wceVar.R0(ft4Var);
                objO7 = ft4Var;
            }
            Function1 function6 = (Function1) ((dfh) objO7);
            boolean z9 = i2 == 32 || wceVar.j(nz5Var2);
            Object objO8 = wceVar.o0();
            if (z9 || objO8 == pk5Var) {
                ft4 ft4Var2 = new ft4(1, nz5Var2, nz5.class, "onUpdateCorosSendCoursesPermission", "onUpdateCorosSendCoursesPermission(Z)V", 0, (byte) 11);
                wceVar.R0(ft4Var2);
                objO8 = ft4Var2;
            }
            Function1 function7 = (Function1) ((dfh) objO8);
            boolean z10 = i2 == 32 || wceVar.j(nz5Var2);
            Object objO9 = wceVar.o0();
            if (z10 || objO9 == pk5Var) {
                jg2 jg2Var7 = new jg2(0, nz5Var2, nz5.class, "onAutoSendDialogShow", "onAutoSendDialogShow()V", 0, (byte) 22);
                wceVar.R0(jg2Var7);
                objO9 = jg2Var7;
            }
            Function0 function8 = (Function0) ((dfh) objO9);
            boolean z11 = i2 == 32 || wceVar.j(nz5Var2);
            Object objO10 = wceVar.o0();
            if (z11 || objO10 == pk5Var) {
                jg2 jg2Var8 = new jg2(0, nz5Var2, nz5.class, "onAutoSendDialogDismiss", "onAutoSendDialogDismiss()V", 0, (byte) 23);
                wceVar.R0(jg2Var8);
                objO10 = jg2Var8;
            }
            Function0 function9 = (Function0) ((dfh) objO10);
            boolean z12 = i2 == 32 || wceVar.j(nz5Var2);
            Object objO11 = wceVar.o0();
            if (z12 || objO11 == pk5Var) {
                objO11 = new jg2(0, nz5Var2, nz5.class, "onUpgradeClick", "onUpgradeClick()V", 0, (byte) 24);
                wceVar.R0(objO11);
            }
            hvo.d(ba9Var, function3, function4, function0, function5, function6, function7, function2, function8, function9, (Function0) ((dfh) objO11), wceVar, i4 & 14);
        } else {
            nz5Var2 = nz5Var2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(ba9Var, nz5Var2, i, (byte) 17);
        }
    }

    public static final void f(n37 n37Var, m37 m37Var, o37 o37Var, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1393489510);
        int i2 = i | (wceVar.h(n37Var) ? 4 : 2) | (wceVar.h(m37Var) ? 32 : 16) | (wceVar.h(o37Var) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            chg.y.C(new apy("Current User Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(1011149795, wceVar, new kzh((Object) n37Var, (Object) function1, (Object) o37Var, (Object) m37Var, (byte) 6)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) n37Var, (Object) m37Var, (Object) o37Var, (Object) function1, i, (byte) 20);
        }
    }

    public static final void g(g99 g99Var, Function0 function0, o7l o7lVar, Function0 function1, Function0 function2, String str, String str2, float f, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        o7l o7lVar2;
        g99Var.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1363453831);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(g99Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar2.h(str) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i3 |= wceVar2.h(str2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= wceVar2.e(f) ? 8388608 : 4194304;
        }
        byte b2 = 0;
        if (wceVar2.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            pcg pcgVar = new pcg((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = g99Var.a;
            pcgVar.g = g99Var.b;
            pcgVar.d(g99Var.c);
            rcg rcgVarA = pcgVar.a();
            gh5 gh5VarK = szr.K(-651910194, wceVar2, new b99(f, b2));
            gh5 gh5VarK2 = szr.K(-1886508888, wceVar2, new c99(function0, str, str2, f));
            boolean z = (i3 & 7168) == 2048;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new qk(function1, (byte) 11);
                wceVar2.R0(objO0);
            }
            Function1 function3 = (Function1) objO0;
            boolean z2 = (57344 & i3) == 16384;
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new qk(function2, (byte) 12);
                wceVar2.R0(objO1);
            }
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            thj.s(rcgVarA, null, l7lVar, gh5VarK, gh5VarK2, null, null, function3, (Function1) objO1, null, wceVar, (i3 & 896) | 221232, 0, 130248);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d99(g99Var, function0, o7lVar2, function1, function2, str, str2, f, i);
        }
    }

    public static final void h(ea9 ea9Var, nz5 nz5Var, rk5 rk5Var, int i) {
        wce wceVar;
        pk5 pk5Var;
        int i2;
        nz5 nz5Var2 = nz5Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1354202691);
        int i3 = (wceVar2.h(ea9Var) ? 4 : 2) | i | (wceVar2.j(nz5Var2) ? 32 : 16);
        if (!wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            nz5Var2 = nz5Var2;
            wceVar = wceVar2;
            wceVar.w0();
        } else if (ea9Var instanceof ca9) {
            wceVar2.F0(13700754);
            b3j.b(wceVar2, 0);
            wceVar2.w(false);
            nz5Var2 = nz5Var2;
            wceVar = wceVar2;
        } else if (ea9Var instanceof da9) {
            wceVar2.F0(13702867);
            da9 da9Var = (da9) ea9Var;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = i4 == 32 || wceVar2.j(nz5Var2);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                i2 = i4;
                oy5 oy5Var = new oy5(0, nz5Var2, nz5.class, "onLaunchGarminAuth", "onLaunchGarminAuth()V", 0, (byte) 1);
                wceVar2.R0(oy5Var);
                objO0 = oy5Var;
            } else {
                i2 = i4;
                pk5Var = pk5Var2;
            }
            Function0 function0 = (Function0) ((dfh) objO0);
            boolean z2 = i2 == 32 || wceVar2.j(nz5Var2);
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                oy5 oy5Var2 = new oy5(0, nz5Var2, nz5.class, "onLaunchCorosAuth", "onLaunchCorosAuth()V", 0, (byte) 2);
                wceVar2.R0(oy5Var2);
                objO1 = oy5Var2;
            }
            Function0 function1 = (Function0) ((dfh) objO1);
            boolean z3 = i2 == 32 || wceVar2.j(nz5Var2);
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new oy5(0, nz5Var2, nz5.class, "onLaunchGarminUpdate", "onLaunchGarminUpdate()V", 0, (byte) 3);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            y(da9Var, function0, function1, (Function0) ((dfh) objO2), wceVar, i3 & 14);
            wceVar.w(false);
        } else {
            nz5Var2 = nz5Var2;
            wceVar = wceVar2;
            if (!(ea9Var instanceof ba9)) {
                throw yjx.p(wceVar, 13699358, false);
            }
            wceVar.F0(13709830);
            e((ba9) ea9Var, nz5Var2, wceVar, (i3 & 14) | 64 | (i3 & SyslogConstants.LOG_ALERT));
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(ea9Var, nz5Var2, i, (byte) 16);
        }
    }

    public static final void i(sb9 sb9Var, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2023353353);
        int i2 = i | (wceVar.h(sb9Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (!wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.w0();
        } else if (sb9Var.equals(qb9.a)) {
            wceVar.F0(-1177605768);
            b3j.b(wceVar, 0);
            wceVar.w(false);
        } else {
            if (!(sb9Var instanceof rb9)) {
                throw yjx.p(wceVar, -1177606889, false);
            }
            wceVar.F0(-1177603423);
            rb9 rb9Var = (rb9) sb9Var;
            mwr.k(rb9Var.a, rb9Var.b, rb9Var.c, rb9Var.d, function0, function1, function2, ut3.F0(phw.d(l7l.b, 1.0f), y29.G), false, wceVar, 4186112 & (i2 << 9), 256);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) sb9Var, function0, (b4e) function1, (Object) function2, i, (byte) 15);
        }
    }

    public static final void j(oz5 oz5Var, nz5 nz5Var, Function0 function0, dol dolVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-751340440);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(oz5Var) : wceVar.j(oz5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(nz5Var) : wceVar.j(nz5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(dolVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Object obj = function0 == null ? ub9.INSTANCE : tb9.INSTANCE;
            boolean zJ = ((i2 & 14) == 4 || ((i2 & 8) != 0 && wceVar.j(oz5Var))) | ((i2 & SyslogConstants.LOG_ALERT) == 32 || ((i2 & 64) != 0 && wceVar.j(nz5Var))) | wceVar.j(dolVar) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new ai(oz5Var, nz5Var, dolVar, function0);
                wceVar.R0(objO0);
            }
            p45.h(dolVar, obj, null, null, null, null, null, null, null, (Function1) objO0, wceVar, (i2 >> 9) & 14, 2044);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) oz5Var, (Object) nz5Var, (Object) function0, (Object) dolVar, i, (byte) 9);
        }
    }

    public static final void k(int i, rk5 rk5Var, o7l o7lVar, String str, boolean z) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1932950883);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.f, jy9.o, wceVar, 6);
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
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, null, null, n29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            if (z) {
                vlfVar.I(yjx.h(1917384352, R.string.tagalong_drawer_owner, wceVar), null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
                wceVar.w(false);
            } else {
                wceVar.F0(1917583279);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dt9(str, z, o7lVar, i);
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
    public static final void l(m37 m37Var, Function1 function1, rk5 rk5Var, int i) {
        pk5 pk5Var;
        byte b2;
        Function1 function2 = function1;
        vlf vlfVar = vlf.u;
        ja3 ja3Var = jy9.m;
        h42 h42Var = al6.c;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1459605337);
        int i2 = i | (wceVar.h(m37Var) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            l7l l7lVar2 = l7lVar;
            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 54);
            ja3 ja3Var2 = ja3Var;
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h42 h42Var2 = h42Var;
            vlfVar.I(new apy("Enable Mocked Entitlements"), sh5.c(wceVar, o7lVarF2, wa1Var4, 1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
            evg evgVar = evg.t;
            boolean z = m37Var.a;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z2 = i3 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z2 || objO0 == pk5Var2) {
                objO0 = new qq(function2, (byte) 22);
                wceVar.R0(objO0);
            }
            evgVar.j(z, (Function1) objO0, null, wceVar, 0, 4);
            boolean z3 = true;
            wceVar.w(true);
            wceVar.F0(-1119592437);
            bge.Companion.getClass();
            for (bge bgeVar : see.c) {
                boolean zContains = m37Var.b.contains(bgeVar);
                l7l l7lVar3 = l7lVar2;
                o7l o7lVarE2 = phw.e(l7lVar3, 1.0f);
                ja3 ja3Var3 = ja3Var2;
                h42 h42Var3 = h42Var2;
                idu iduVarA2 = hdu.a(h42Var3, ja3Var3, wceVar, 54);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarE2);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA2, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                uvh uvhVarC = sh5.c(wceVar, o7lVarF3, ik5.d, 1.0f, true);
                bge.Companion.getClass();
                bgeVar.getClass();
                int i4 = i3;
                l7lVar2 = l7lVar3;
                ja3Var2 = ja3Var3;
                h42Var2 = h42Var3;
                pk5 pk5Var3 = pk5Var2;
                vlfVar.I(new apy("Is entitled to ".concat(bgeVar.getSerializedName())), uvhVarC, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
                egc egcVar = egc.z;
                boolean z4 = m37Var.a;
                boolean zI = (i4 == 32) | wceVar.i(zContains) | wceVar.j(bgeVar);
                Object objO1 = wceVar.o0();
                if (zI) {
                    pk5Var = pk5Var3;
                } else {
                    pk5Var = pk5Var3;
                    if (objO1 != pk5Var) {
                        b2 = 2;
                    }
                    wce wceVar2 = wceVar;
                    function2 = function1;
                    egcVar.i("", zContains, null, z4, (Function0) objO1, null, wceVar2, 6, 36);
                    wceVar = wceVar2;
                    wceVar.w(true);
                    i3 = i4;
                    pk5Var2 = pk5Var;
                    z3 = true;
                }
                b2 = 2;
                objO1 = new rb2(function1, zContains, bgeVar, b2);
                wceVar.R0(objO1);
                wce wceVar3 = wceVar;
                function2 = function1;
                egcVar.i("", zContains, null, z4, (Function0) objO1, null, wceVar3, 6, 36);
                wceVar = wceVar3;
                wceVar.w(true);
                i3 = i4;
                pk5Var2 = pk5Var;
                z3 = true;
            }
            wceVar.w(false);
            wceVar.w(z3);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h37(m37Var, function2, i);
        }
    }

    public static final z5c m(Function1 function1) {
        z5c z5cVar = new z5c();
        function1.invoke(z5cVar);
        return new z5c(z5cVar);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public static final void n(boolean z, Function0 function0, float f, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        boolean z2;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-102456221);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(fk3.a) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.e(f) ? 2048 : 1024;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i3 & 1, z2)) {
                if (i4 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                b39.a(z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(2134346733, wceVar, new xt4(o7lVar4, f, z, function0)), wceVar, 3120, 4);
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new tcd(z, function0, f, o7lVar3, i, i2);
            }
        }
        i3 |= 24576;
        o7lVar2 = o7lVar;
        if ((i3 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i3 & 1, z2)) {
            if (i4 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            b39.a(z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(2134346733, wceVar, new xt4(o7lVar4, f, z, function0)), wceVar, 3120, 4);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tcd(z, function0, f, o7lVar3, i, i2);
        }
    }

    public static final void o(cpy cpyVar, riy riyVar, boolean z, o7l o7lVar, int i, rk5 rk5Var, int i2) {
        cpy cpyVar2;
        int i3;
        wce wceVar;
        cpyVar.getClass();
        riyVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1328155810);
        if ((i2 & 6) == 0) {
            cpyVar2 = cpyVar;
            i3 = (wceVar2.h(cpyVar2) ? 4 : 2) | i2;
        } else {
            cpyVar2 = cpyVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.f(riyVar.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.f(i) ? 16384 : 8192;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar = wceVar2;
            vlf.u.y(cpyVar2, o7lVar, null, z ? f29.d : l29.d, riyVar, null, null, 2, i, null, wceVar, (i3 & 14) | 12582912 | ((i3 >> 6) & SyslogConstants.LOG_ALERT) | ((i3 << 9) & 57344) | ((i3 << 12) & 234881024), 0, 612);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pb9(cpyVar, riyVar, z, o7lVar, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:60:0x0107  */
    /* JADX WARN: Code duplicated, block: B:62:0x0187  */
    /* JADX WARN: Code duplicated, block: B:65:0x0191  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void p(final gqf gqfVar, final riy riyVar, o7l o7lVar, int i, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        final o7l o7lVar2;
        int i5;
        int i6;
        int i7;
        boolean z;
        final int i8;
        f6s f6sVarE;
        l7l l7lVar;
        int i9;
        vuh vuhVar;
        Object objO0;
        pk5 pk5Var;
        uhl uhlVar;
        Object objO1;
        riyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2078008746);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(gqfVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.f(riyVar.ordinal()) ? 32 : 16;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    i6 = i;
                    if (wceVar.f(i6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                if ((i4 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    l7lVar = l7l.b;
                    if (i10 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i5 != 0) {
                        i9 = Integer.MAX_VALUE;
                    } else {
                        i9 = i6;
                    }
                    o7l o7lVarI = hzg.i(o7lVar2, pwt.b(4.0f));
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarI);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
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
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = b.d(Boolean.FALSE, vlf.t);
                        wceVar.R0(objO0);
                    }
                    uhlVar = (uhl) objO0;
                    String strE = gqfVar.e();
                    yh6 yh6Var = ofj.g;
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    gh5 gh5Var = iym.e;
                    gh5 gh5Var2 = iym.f;
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new edc(uhlVar, (byte) 5);
                        wceVar.R0(objO1);
                    }
                    int i11 = i4;
                    thj.s(strE, null, o7lVarD, gh5Var, null, gh5Var2, null, (Function1) objO1, null, yh6Var, wceVar, 102261168, 48, 128680);
                    j740.g(((Boolean) uhlVar.getValue()).booleanValue(), null, bpa.f(null, 3), bpa.g(null, 3), null, iym.g, wceVar, 200064, 18);
                    int i12 = i9;
                    wceVar = wceVar;
                    o(gqfVar.b(), riyVar, ((Boolean) uhlVar.getValue()).booleanValue(), ut3.G0(fk3.a.a(l7lVar, jy9.i), 24.0f, 24.0f), i12, wceVar, (i11 & SyslogConstants.LOG_ALERT) | (57344 & (i11 << 3)));
                    wceVar.w(true);
                    i8 = i12;
                } else {
                    wceVar.w0();
                    i8 = i6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: cqf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            sao.p(gqfVar, riyVar, o7lVar2, i8, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            i6 = i;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                l7lVar = l7l.b;
                if (i10 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i5 != 0) {
                    i9 = Integer.MAX_VALUE;
                } else {
                    i9 = i6;
                }
                o7l o7lVarI2 = hzg.i(o7lVar2, pwt.b(4.0f));
                mok mokVarC2 = rj3.c(jy9.c, false);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarI2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = b.d(Boolean.FALSE, vlf.t);
                    wceVar.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                String strE2 = gqfVar.e();
                yh6 yh6Var2 = ofj.g;
                o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
                gh5 gh5Var3 = iym.e;
                gh5 gh5Var4 = iym.f;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new edc(uhlVar, (byte) 5);
                    wceVar.R0(objO1);
                }
                int i13 = i4;
                thj.s(strE2, null, o7lVarD2, gh5Var3, null, gh5Var4, null, (Function1) objO1, null, yh6Var2, wceVar, 102261168, 48, 128680);
                j740.g(((Boolean) uhlVar.getValue()).booleanValue(), null, bpa.f(null, 3), bpa.g(null, 3), null, iym.g, wceVar, 200064, 18);
                int i14 = i9;
                wceVar = wceVar;
                o(gqfVar.b(), riyVar, ((Boolean) uhlVar.getValue()).booleanValue(), ut3.G0(fk3.a.a(l7lVar, jy9.i), 24.0f, 24.0f), i14, wceVar, (i13 & SyslogConstants.LOG_ALERT) | (57344 & (i13 << 3)));
                wceVar.w(true);
                i8 = i14;
            } else {
                wceVar.w0();
                i8 = i6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: cqf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        sao.p(gqfVar, riyVar, o7lVar2, i8, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                i6 = i;
                if (wceVar.f(i6)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                l7lVar = l7l.b;
                if (i10 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i5 != 0) {
                    i9 = Integer.MAX_VALUE;
                } else {
                    i9 = i6;
                }
                o7l o7lVarI3 = hzg.i(o7lVar2, pwt.b(4.0f));
                mok mokVarC3 = rj3.c(jy9.c, false);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarI3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC3, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = b.d(Boolean.FALSE, vlf.t);
                    wceVar.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                String strE3 = gqfVar.e();
                yh6 yh6Var3 = ofj.g;
                o7l o7lVarD3 = phw.d(l7lVar, 1.0f);
                gh5 gh5Var5 = iym.e;
                gh5 gh5Var6 = iym.f;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new edc(uhlVar, (byte) 5);
                    wceVar.R0(objO1);
                }
                int i15 = i4;
                thj.s(strE3, null, o7lVarD3, gh5Var5, null, gh5Var6, null, (Function1) objO1, null, yh6Var3, wceVar, 102261168, 48, 128680);
                j740.g(((Boolean) uhlVar.getValue()).booleanValue(), null, bpa.f(null, 3), bpa.g(null, 3), null, iym.g, wceVar, 200064, 18);
                int i16 = i9;
                wceVar = wceVar;
                o(gqfVar.b(), riyVar, ((Boolean) uhlVar.getValue()).booleanValue(), ut3.G0(fk3.a.a(l7lVar, jy9.i), 24.0f, 24.0f), i16, wceVar, (i15 & SyslogConstants.LOG_ALERT) | (57344 & (i15 << 3)));
                wceVar.w(true);
                i8 = i16;
            } else {
                wceVar.w0();
                i8 = i6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: cqf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        sao.p(gqfVar, riyVar, o7lVar2, i8, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 3072;
        i6 = i;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            l7lVar = l7l.b;
            if (i10 != 0) {
                o7lVar2 = l7lVar;
            }
            if (i5 != 0) {
                i9 = Integer.MAX_VALUE;
            } else {
                i9 = i6;
            }
            o7l o7lVarI4 = hzg.i(o7lVar2, pwt.b(4.0f));
            mok mokVarC4 = rj3.c(jy9.c, false);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarI4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC4, ik5.g);
            h7z.f(wceVar, q2qVarP4, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF4, ik5.d);
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            String strE4 = gqfVar.e();
            yh6 yh6Var4 = ofj.g;
            o7l o7lVarD4 = phw.d(l7lVar, 1.0f);
            gh5 gh5Var7 = iym.e;
            gh5 gh5Var8 = iym.f;
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new edc(uhlVar, (byte) 5);
                wceVar.R0(objO1);
            }
            int i17 = i4;
            thj.s(strE4, null, o7lVarD4, gh5Var7, null, gh5Var8, null, (Function1) objO1, null, yh6Var4, wceVar, 102261168, 48, 128680);
            j740.g(((Boolean) uhlVar.getValue()).booleanValue(), null, bpa.f(null, 3), bpa.g(null, 3), null, iym.g, wceVar, 200064, 18);
            int i18 = i9;
            wceVar = wceVar;
            o(gqfVar.b(), riyVar, ((Boolean) uhlVar.getValue()).booleanValue(), ut3.G0(fk3.a.a(l7lVar, jy9.i), 24.0f, 24.0f), i18, wceVar, (i17 & SyslogConstants.LOG_ALERT) | (57344 & (i17 << 3)));
            wceVar.w(true);
            i8 = i18;
        } else {
            wceVar.w0();
            i8 = i6;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: cqf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    sao.p(gqfVar, riyVar, o7lVar2, i8, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void q(az1 az1Var, os1 os1Var, Function1 function1, rk5 rk5Var, int i) {
        az1Var.getClass();
        os1Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-751557845);
        int i2 = (wceVar.h(az1Var) ? 4 : 2) | i | (wceVar.h(os1Var) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new fsf(function1, (byte) 7);
                wceVar.R0(objO0);
            }
            dl5.j((Function0) objO0, new vd9(3), szr.K(1880611636, wceVar, new woh(os1Var, function1, az1Var)), wceVar, 432, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new woh(az1Var, os1Var, function1, i);
        }
    }

    public static final void r(Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1050919261);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Unit unit = Unit.a;
            byte b2 = 14;
            boolean zJ = wceVar.j(context) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new qx5(context, function1, null, b2);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new de(function1, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0154  */
    /* JADX WARN: Code duplicated, block: B:37:0x0156  */
    /* JADX WARN: Code duplicated, block: B:43:0x0166  */
    /* JADX WARN: Code duplicated, block: B:46:0x0198  */
    /* JADX WARN: Code duplicated, block: B:48:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x01d1  */
    public static final void s(Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        pk5 pk5Var;
        pk5 pk5Var2;
        boolean z;
        Object objO0;
        byte b2;
        Object objO1;
        uhl uhlVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-361734055);
        int i2 = i | (wceVar.j(function1) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Object objO2 = wceVar.o0();
            pk5 pk5Var3 = qk5.a;
            if (objO2 == pk5Var3) {
                objO2 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO2);
            }
            uhl uhlVar2 = (uhl) objO2;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(new j42(4.0f, true, new b31((byte) 25)), jy9.l, wceVar, 6);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            jy9 jy9Var = jy9.r;
            kdu kduVar = kdu.a;
            o7l o7lVarA = kduVar.a(1.0f, l7lVar, true);
            apy apyVar = new apy("Delete Account");
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var3) {
                objO3 = new k9(uhlVar2, (byte) 23);
                wceVar.R0(objO3);
            }
            jy9Var.y(apyVar, null, (Function0) objO3, o7lVarA, null, false, false, null, null, 0, 0, wceVar, 432, 4080);
            o7l o7lVarA2 = kduVar.a(1.0f, l7lVar, true);
            apy apyVar2 = new apy("Void Auth Token");
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object objO4 = wceVar.o0();
            if (z2) {
                pk5Var = pk5Var3;
            } else {
                pk5Var = pk5Var3;
                if (objO4 == pk5Var) {
                }
                pk5Var2 = pk5Var;
                jy9Var.y(apyVar2, null, (Function0) objO4, o7lVarA2, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                o7l o7lVarA3 = kduVar.a(1.0f, l7lVar, true);
                apy apyVar3 = new apy("Logout");
                if (i3 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objO0 = wceVar.o0();
                if (!z || objO0 == pk5Var2) {
                    b2 = 6;
                    objO0 = new kp5(function1, b2);
                    wceVar.R0(objO0);
                } else {
                    b2 = 6;
                }
                jy9Var.y(apyVar3, null, (Function0) objO0, o7lVarA3, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                wceVar.w(true);
                if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                    wceVar.F0(-345199266);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var2) {
                        uhlVar = uhlVar2;
                        objO1 = new k9(uhlVar, (byte) 25);
                        wceVar.R0(objO1);
                    } else {
                        uhlVar = uhlVar2;
                    }
                    function2 = function1;
                    dl5.j((Function0) objO1, null, szr.K(880147339, wceVar, new j37(function2, uhlVar, (byte) 0)), wceVar, 390, 2);
                    wceVar.w(false);
                } else {
                    function2 = function1;
                    wceVar.F0(-343743351);
                    wceVar.w(false);
                }
            }
            objO4 = new kp5(function1, (byte) 5);
            wceVar.R0(objO4);
            pk5Var2 = pk5Var;
            jy9Var.y(apyVar2, null, (Function0) objO4, o7lVarA2, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
            o7l o7lVarA4 = kduVar.a(1.0f, l7lVar, true);
            apy apyVar4 = new apy("Logout");
            if (i3 == 4) {
                z = true;
            } else {
                z = false;
            }
            objO0 = wceVar.o0();
            if (z) {
                b2 = 6;
                objO0 = new kp5(function1, b2);
                wceVar.R0(objO0);
            } else {
                b2 = 6;
                objO0 = new kp5(function1, b2);
                wceVar.R0(objO0);
            }
            jy9Var.y(apyVar4, null, (Function0) objO0, o7lVarA4, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
            wceVar.w(true);
            if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                wceVar.F0(-345199266);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var2) {
                    uhlVar = uhlVar2;
                    objO1 = new k9(uhlVar, (byte) 25);
                    wceVar.R0(objO1);
                } else {
                    uhlVar = uhlVar2;
                }
                function2 = function1;
                dl5.j((Function0) objO1, null, szr.K(880147339, wceVar, new j37(function2, uhlVar, (byte) 0)), wceVar, 390, 2);
                wceVar.w(false);
            } else {
                function2 = function1;
                wceVar.F0(-343743351);
                wceVar.w(false);
            }
        } else {
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new de(function2, i, (byte) 6);
        }
    }

    public static final void t(onx onxVar, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        boolean z;
        l7l l7lVar;
        int i2;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-624445144);
        int i3 = i | (wceVar.h(onxVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            if (onxVar != null) {
                boolean z2 = onxVar instanceof nnx;
                l7l l7lVar2 = l7l.b;
                if (z2) {
                    wceVar.F0(-1341718133);
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7lVar2);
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
                    l7lVar = l7lVar2;
                    i2 = 6;
                    vlfVar.I(new apy("User Subscription Tier:"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                    e78.d(wceVar, phw.r(l7lVar, 8.0f));
                    h1r h1rVar = i1r.Companion;
                    i1r i1rVarZ = chj.Z((nnx) onxVar);
                    h1rVar.getClass();
                    h1r.a(i1rVarZ).e(k1r.Large, wceVar, 6);
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    l7lVar = l7lVar2;
                    i2 = 6;
                    if (onxVar instanceof jnx) {
                        vlfVar.I(jg3.d(wceVar, -1341263084, "User Subscription Tier: Free"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                        wceVar.w(false);
                    } else {
                        z = false;
                    }
                }
                nn3.Companion.getClass();
                if (mn3.a().hasNetworkAlpha()) {
                    vlfVar.I(jg3.d(wceVar, -1341056128, "Alpha Only: "), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    idu iduVarA2 = hdu.a(new j42(4.0f, true, new b31((byte) 25)), jy9.l, wceVar, i2);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar2);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA2, ik5.g);
                    h7z.f(wceVar, q2qVarP2, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF2, ik5.d);
                    wceVar.F0(-202861918);
                    onx.Companion.getClass();
                    List listC = a.c(jnx.INSTANCE);
                    nnx.Companion.getClass();
                    for (onx onxVar2 : CollectionsKt.s0(listC, knx.a())) {
                        jy9 jy9Var = jy9.r;
                        uvh uvhVar = new uvh(1.0f, true);
                        apy apyVar = new apy("Change to ".concat(N(onxVar2)));
                        boolean zJ = ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(onxVar2);
                        Object objO0 = wceVar.o0();
                        if (zJ || objO0 == qk5.a) {
                            objO0 = new bp5((byte) 10, (Object) onxVar2, function1);
                            wceVar.R0(objO0);
                        }
                        wce wceVar2 = wceVar;
                        jy9Var.y(apyVar, null, (Function0) objO0, uvhVar, null, false, false, null, null, 0, 0, wceVar2, 48, 4080);
                        wceVar = wceVar2;
                    }
                    function2 = function1;
                    jwo.r(wceVar, false, true, false);
                } else {
                    function2 = function1;
                    wceVar.F0(-1340385350);
                    wceVar.w(false);
                }
            } else {
                z = false;
            }
            throw yjx.p(wceVar, 1203642952, z);
        }
        function2 = function1;
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(onxVar, function2, i, (byte) 24);
        }
    }

    public static final void u(f47 f47Var, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(659404622);
        int i2 = (wceVar2.j(f47Var) ? 4 : 2) | i;
        byte b2 = 1;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            Unit unit = Unit.a;
            int i3 = i2 & 14;
            boolean zJ = (i3 == 4 || wceVar2.j(f47Var)) | wceVar2.j(context);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new l26((Object) f47Var, (Object) context, (Continuation) null, (byte) 19);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, unit, (Function2) objO0);
            boolean z = i3 == 4 || wceVar2.j(f47Var);
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new z64(f47Var, (byte) 20);
                wceVar2.R0(objO1);
            }
            r((Function1) objO1, wceVar2, 0);
            uhl uhlVarD0 = ut3.d0(f47Var.p, wceVar2, 0);
            uhl uhlVarD1 = ut3.d0(f47Var.q, wceVar2, 0);
            uhl uhlVarD2 = ut3.d0(f47Var.s, wceVar2, 0);
            n37 n37Var = (n37) uhlVarD0.getValue();
            m37 m37Var = (m37) uhlVarD1.getValue();
            o37 o37Var = (o37) uhlVarD2.getValue();
            boolean z2 = i3 == 4 || wceVar2.j(f47Var);
            Object objO2 = wceVar2.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new ft4(1, f47Var, f47.class, "onAction", "onAction(Lcom/qazaqtour/debug/drawer/toolboxes/currentuser/CurrentUserToolboxViewModel$Action;)V", 0, (byte) 18);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            f(n37Var, m37Var, o37Var, (Function1) ((dfh) objO2), wceVar, 0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(f47Var, i, b2);
        }
    }

    public static final void v(int i, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(78728855);
        byte b2 = 2;
        int i3 = (wceVar.f(i) ? 4 : 2) | i2;
        byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            Object objN = wceVar.n(s3j.a);
            Continuation continuation = null;
            mk1 mk1Var = objN instanceof mk1 ? (mk1) objN : null;
            Integer numValueOf = Integer.valueOf(i);
            boolean zJ = wceVar.j(mk1Var) | ((i3 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new go3(mk1Var, i, continuation, b3);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, numValueOf, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i, i2, b2);
        }
    }

    public static final void w(b2p b2pVar, Function0 function0, o7l o7lVar, String str, String str2, float f, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1283099936);
        byte b2 = 16;
        int i2 = i | (wceVar.j(b2pVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384 | (wceVar.h(str) ? 2048 : 1024) | (wceVar.h(str2) ? 16384 : 8192) | (wceVar.e(f) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            owt owtVarB = pwt.b(y29.m);
            l7l l7lVar = l7l.b;
            o7l o7lVarN = jq6.n(f, phw.e(hzg.i(l7lVar, owtVarB), 1.0f), false);
            boolean z = (i2 & 7168) == 2048;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new uk(str, (byte) 19);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarN, false, (Function1) objO0);
            boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new aj(function0, b2);
                wceVar.R0(objO1);
            }
            o7l o7lVarC2 = androidx.compose.foundation.b.c(o7lVarC, false, str2, null, (Function0) objO1, 13);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            oo3.h(b2pVar, null, phw.d(l7lVar, 1.0f), null, ofj.g, 0.0f, null, wceVar, 25016 | (i2 & 14), SyslogConstants.LOG_AUDIT);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hq3(b2pVar, function0, o7lVar2, str, str2, f, i);
        }
    }

    public static final void x(n37 n37Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1175545206);
        int i2 = i | (wceVar.h(n37Var) ? 4 : 2);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf.u.I(new apy("Text is selectable. Long press to copy"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wgj.t(48, szr.K(591519091, wceVar, new k37(n37Var, b2)), wceVar, null);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k37(n37Var, i);
        }
    }

    public static final void y(da9 da9Var, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        Function0 function3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1649454108);
        int i2 = (wceVar.h(da9Var) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = qy5.a[da9Var.a.ordinal()];
            if (i3 == 1) {
                function3 = function0;
            } else {
                if (i3 != 2) {
                    k530.a();
                    return;
                }
                function3 = function1;
            }
            scj.r(da9Var.a, da9Var.b, function3, function2, wceVar, i2 & 7168);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) da9Var, function0, (b4e) function1, (Object) function2, i, (byte) 16);
        }
    }

    public static final k8 z(Context context) {
        context.getClass();
        return new k8(new c9(context, (byte) 0));
    }

    public static final void V(Throwable th) throws Throwable {
        throw th;
    }
}
