package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class idu implements mok, fdu {
    public final i42 a;
    public final ja3 b;

    public idu(i42 i42Var, ja3 ja3Var) {
        this.a = i42Var;
        this.b = ja3Var;
    }

    @Override // defpackage.mok
    public final int a(azg azgVar, List list, int i) {
        int iN = azgVar.N(this.a.c());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            znk znkVar = (znk) list.get(i3);
            float fL = uq50.L(uq50.J(znkVar));
            int iM = znkVar.M(i);
            if (fL == 0.0f) {
                i2 += iM;
            } else if (fL > 0.0f) {
                f += fL;
                iMax = Math.max(iMax, Math.round(iM / fL));
            }
        }
        return ((list.size() - 1) * iN) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        return uhj.B(this, b96.j(j), b96.i(j), b96.h(j), b96.g(j), ookVar.N(this.a.c()), ookVar, list, new jdq[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.mok
    public final int c(azg azgVar, List list, int i) {
        int iN = azgVar.N(this.a.c());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            znk znkVar = (znk) list.get(i3);
            float fL = uq50.L(uq50.J(znkVar));
            int iG = znkVar.G(i);
            if (fL == 0.0f) {
                i2 += iG;
            } else if (fL > 0.0f) {
                f += fL;
                iMax = Math.max(iMax, Math.round(iG / fL));
            }
        }
        return ((list.size() - 1) * iN) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.mok
    public final int d(azg azgVar, List list, int i) {
        int iN = azgVar.N(this.a.c());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iN, i);
        List list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            znk znkVar = (znk) list.get(i2);
            float fL = uq50.L(uq50.J(znkVar));
            if (fL == 0.0f) {
                int iMin2 = Math.min(znkVar.M(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, znkVar.c(iMin2));
            } else if (fL > 0.0f) {
                f += fL;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            znk znkVar2 = (znk) list.get(i3);
            float fL2 = uq50.L(uq50.J(znkVar2));
            if (fL2 > 0.0f) {
                iMax = Math.max(iMax, znkVar2.c(iRound != Integer.MAX_VALUE ? Math.round(iRound * fL2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.mok
    public final int e(azg azgVar, List list, int i) {
        int iN = azgVar.N(this.a.c());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iN, i);
        List list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            znk znkVar = (znk) list.get(i2);
            float fL = uq50.L(uq50.J(znkVar));
            if (fL == 0.0f) {
                int iMin2 = Math.min(znkVar.M(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, znkVar.B(iMin2));
            } else if (fL > 0.0f) {
                f += fL;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            znk znkVar2 = (znk) list.get(i3);
            float fL2 = uq50.L(uq50.J(znkVar2));
            if (fL2 > 0.0f) {
                iMax = Math.max(iMax, znkVar2.B(iRound != Integer.MAX_VALUE ? Math.round(iRound * fL2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof idu)) {
            return false;
        }
        idu iduVar = (idu) obj;
        return Intrinsics.f(this.a, iduVar.a) && Intrinsics.f(this.b, iduVar.b);
    }

    @Override // defpackage.fdu
    public final void f(int i, int[] iArr, int[] iArr2, ook ookVar) {
        this.a.f(ookVar, i, iArr, ookVar.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.fdu
    public final nok g(jdq[] jdqVarArr, ook ookVar, int i, int[] iArr, int i2, int i3, int[] iArr2, int i4, int i5, int i6) {
        return ook.w0(ookVar, i2, i3, new vth(jdqVarArr, this, i3, i, iArr));
    }

    @Override // defpackage.fdu
    public final int h(jdq jdqVar) {
        return jdqVar.c;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.fdu
    public final int i(jdq jdqVar) {
        return jdqVar.b;
    }

    @Override // defpackage.fdu
    public final long j(int i, int i2, int i3, boolean z) {
        return !z ? e96.a(i, i2, 0, i3) : a930.D(i, i2, 0, i3);
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.a + ", verticalAlignment=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
