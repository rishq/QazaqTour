package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.gms.common.api.Status;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class wsy {
    public static p530 a(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
        p530 p530VarC = c(view);
        boolean zJ = wceVar.j(p530VarC) | wceVar.j(view);
        Object objO0 = wceVar.o0();
        if (zJ || objO0 == qk5.a) {
            objO0 = new um2(p530VarC, view, (byte) 28);
            wceVar.R0(objO0);
        }
        isg.f(p530VarC, (Function1) objO0, wceVar);
        return p530VarC;
    }

    public static final float b(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static p530 c(View view) {
        p530 p530Var;
        WeakHashMap weakHashMap = p530.x;
        synchronized (weakHashMap) {
            try {
                Object p530Var2 = weakHashMap.get(view);
                if (p530Var2 == null) {
                    p530Var2 = new p530(view);
                    weakHashMap.put(view, p530Var2);
                }
                p530Var = (p530) p530Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p530Var;
    }

    public static final void d(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            gmg.a("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            fArr8.getClass();
            fArr7.getClass();
            System.arraycopy(fArr8, 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr9 = fArr5[i10];
                float fB = b(fArr7, fArr9);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr9[i11] * fB);
                }
            }
            float fSqrt = (float) Math.sqrt(b(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f = 1.0f / fSqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr10 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr10[i13] = i13 < i9 ? 0.0f : b(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float fB2 = b(fArr5[i14], fArr2);
            float[] fArr11 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    fB2 -= fArr11[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = fB2 / fArr11[i14];
        }
    }

    public static final Object e(fxu fxuVar, boolean z, Object obj, Function2 function2) {
        Object gf5Var;
        Object objT;
        try {
            if (function2 instanceof x23) {
                p310.e(2, function2);
                gf5Var = function2.invoke(obj, fxuVar);
            } else {
                gf5Var = ozg.c(function2, obj, fxuVar);
            }
        } catch (DispatchException e) {
            fxuVar.S(new gf5(e.getB(), false));
            throw e.getB();
        } catch (Throwable th) {
            gf5Var = new gf5(th, false);
        }
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (gf5Var == vo6Var || (objT = fxuVar.T(gf5Var)) == al6.m) {
            return vo6Var;
        }
        fxuVar.h0();
        if (!(objT instanceof gf5)) {
            return al6.Y0(objT);
        }
        if (!z) {
            Throwable th2 = ((gf5) objT).a;
            if ((th2 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th2).b == fxuVar) {
                if (gf5Var instanceof gf5) {
                    throw ((gf5) gf5Var).a;
                }
                return gf5Var;
            }
        }
        throw ((gf5) objT).a;
    }

    public static String f(int i) {
        if (i == 0) {
            return "Clamp";
        }
        if (i == 1) {
            return "Repeated";
        }
        if (i == 2) {
            return "Mirror";
        }
        return i == 3 ? "Decal" : "Unknown";
    }

    public static fc20 g(int i, String str) {
        return new fc20(new hog(0, 0, 0, 0), str);
    }

    public static Status h(int i) {
        String strB;
        switch (i) {
            case 4000:
                strB = "TARGET_NODE_NOT_CONNECTED";
                break;
            case 4001:
                strB = "DUPLICATE_LISTENER";
                break;
            case 4002:
                strB = "UNKNOWN_LISTENER";
                break;
            case 4003:
                strB = "DATA_ITEM_TOO_LARGE";
                break;
            case 4004:
                strB = "INVALID_TARGET_NODE";
                break;
            case 4005:
                strB = "ASSET_UNAVAILABLE";
                break;
            case 4006:
                strB = "DUPLICATE_CAPABILITY";
                break;
            case 4007:
                strB = "UNKNOWN_CAPABILITY";
                break;
            case 4008:
                strB = "WIFI_CREDENTIAL_SYNC_NO_CREDENTIAL_FETCHED";
                break;
            case 4009:
                strB = "UNSUPPORTED_BY_TARGET";
                break;
            case 4010:
                strB = "ACCOUNT_KEY_CREATION_FAILED";
                break;
            case 4011:
            default:
                strB = koy.b(i);
                break;
            case 4012:
                strB = "MIGRATION_NOT_CANCELLABLE";
                break;
            case 4013:
                strB = "NO_MIGRATION_FOUND_TO_CANCEL";
                break;
            case 4014:
                strB = "FEATURE_DISABLED";
                break;
            case 4015:
                strB = "WIFI_CONNECTION_FAILED";
                break;
        }
        return new Status(i, strB, null, null);
    }
}
