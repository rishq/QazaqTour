package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k41 implements ViewTranslationCallback {
    public static final k41 a = new k41();

    public final boolean onClearTranslation(View view) {
        Function0 function0;
        view.getClass();
        x41 contentCaptureManager$ui = ((a41) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f = q41.SHOW_ORIGINAL;
        kug kugVarD = contentCaptureManager$ui.d();
        Object[] objArr = kugVarD.c;
        long[] jArr = kugVarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        nhl nhlVar = ((eiv) objArr[(i << 3) + i3]).a.d.b;
                        Object objG = nhlVar.g(hiv.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = nhlVar.g(vhv.n);
                            j7 j7Var = (j7) (objG2 != null ? objG2 : null);
                            if (j7Var != null && (function0 = (Function0) j7Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        Function1 function1;
        view.getClass();
        x41 contentCaptureManager$ui = ((a41) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f = q41.SHOW_ORIGINAL;
        kug kugVarD = contentCaptureManager$ui.d();
        Object[] objArr = kugVarD.c;
        long[] jArr = kugVarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        nhl nhlVar = ((eiv) objArr[(i << 3) + i3]).a.d.b;
                        Object objG = nhlVar.g(hiv.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (Intrinsics.f(objG, Boolean.TRUE)) {
                            Object objG2 = nhlVar.g(vhv.m);
                            j7 j7Var = (j7) (objG2 != null ? objG2 : null);
                            if (j7Var != null && (function1 = (Function1) j7Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        Function1 function1;
        view.getClass();
        x41 contentCaptureManager$ui = ((a41) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f = q41.SHOW_TRANSLATED;
        kug kugVarD = contentCaptureManager$ui.d();
        Object[] objArr = kugVarD.c;
        long[] jArr = kugVarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        nhl nhlVar = ((eiv) objArr[(i << 3) + i3]).a.d.b;
                        Object objG = nhlVar.g(hiv.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (Intrinsics.f(objG, Boolean.FALSE)) {
                            Object objG2 = nhlVar.g(vhv.m);
                            j7 j7Var = (j7) (objG2 != null ? objG2 : null);
                            if (j7Var != null && (function1 = (Function1) j7Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
