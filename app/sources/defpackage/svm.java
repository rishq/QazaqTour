package defpackage;

import android.view.View;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class svm implements nvm {
    public final View b;
    public final yvm c;
    public final int[] d;

    public svm(View view) {
        this.b = view;
        yvm yvmVar = new yvm(view);
        yvmVar.g(true);
        this.c = yvmVar;
        this.d = new int[2];
        WeakHashMap weakHashMap = tj20.a;
        view.setNestedScrollingEnabled(true);
    }

    @Override // defpackage.nvm
    public final long A(int i, long j) {
        int iY = ln1.Y(j);
        int i2 = !aij.y(i, 1) ? 1 : 0;
        yvm yvmVar = this.c;
        if (!yvmVar.h(iY, i2)) {
            return 0L;
        }
        int[] iArr = this.d;
        Arrays.fill(iArr, 0, iArr.length, 0);
        int iK = ln1.K(Float.intBitsToFloat((int) (j >> 32)));
        int iK2 = ln1.K(Float.intBitsToFloat((int) (4294967295L & j)));
        yvmVar.c(iArr, iK, iK2, null, !aij.y(i, 1) ? 1 : 0);
        return ln1.F0(j, iK, iArr, iK2);
    }

    @Override // defpackage.nvm
    public final long h0(long j, int i, long j2) {
        int iY = ln1.Y(j2);
        int i2 = !aij.y(i, 1) ? 1 : 0;
        yvm yvmVar = this.c;
        if (!yvmVar.h(iY, i2)) {
            return 0L;
        }
        int[] iArr = this.d;
        Arrays.fill(iArr, 0, iArr.length, 0);
        int iK = ln1.K(Float.intBitsToFloat((int) (j2 >> 32)));
        int iK2 = ln1.K(Float.intBitsToFloat((int) (j2 & 4294967295L)));
        yvmVar.d(ln1.K(Float.intBitsToFloat((int) (j >> 32))), ln1.K(Float.intBitsToFloat((int) (4294967295L & j))), iK, iK2, null, !aij.y(i, 1) ? 1 : 0, iArr);
        return ln1.F0(j2, iK, iArr, iK2);
    }

    @Override // defpackage.nvm
    public final Object n(long j, long j2, Continuation continuation) {
        yvm yvmVar = this.c;
        if (yvmVar.f(0)) {
            yvmVar.i(0);
        }
        if (yvmVar.f(1)) {
            yvmVar.i(1);
        }
        return ge20.a(0L);
    }

    @Override // defpackage.nvm
    public final Object v0(long j, yk6 yk6Var) {
        float fD = ge20.d(j) * (-1.0f);
        float fE = ge20.e(j) * (-1.0f);
        yvm yvmVar = this.c;
        if (!yvmVar.b(fD, fE) && !yvmVar.a(ge20.d(j) * (-1.0f), ge20.e(j) * (-1.0f), true)) {
            j = 0;
        }
        return ge20.a(j);
    }
}
