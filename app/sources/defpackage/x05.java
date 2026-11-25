package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x05 implements mok, fdu {
    public final l42 a;
    public final yy b;

    public x05(l42 l42Var, yy yyVar) {
        this.a = l42Var;
        this.b = yyVar;
    }

    @Override // defpackage.mok
    public final int a(azg azgVar, List list, int i) {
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
                int iMin2 = Math.min(znkVar.c(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, znkVar.M(iMin2));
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
                iMax = Math.max(iMax, znkVar2.M(iRound != Integer.MAX_VALUE ? Math.round(iRound * fL2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        return uhj.B(this, b96.i(j), b96.j(j), b96.g(j), b96.h(j), ookVar.N(this.a.c()), ookVar, list, new jdq[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.mok
    public final int c(azg azgVar, List list, int i) {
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
                int iMin2 = Math.min(znkVar.c(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, znkVar.G(iMin2));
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
                iMax = Math.max(iMax, znkVar2.G(iRound != Integer.MAX_VALUE ? Math.round(iRound * fL2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.mok
    public final int d(azg azgVar, List list, int i) {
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
            int iC = znkVar.c(i);
            if (fL == 0.0f) {
                i2 += iC;
            } else if (fL > 0.0f) {
                f += fL;
                iMax = Math.max(iMax, Math.round(iC / fL));
            }
        }
        return ((list.size() - 1) * iN) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.mok
    public final int e(azg azgVar, List list, int i) {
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
            int iB = znkVar.B(i);
            if (fL == 0.0f) {
                i2 += iB;
            } else if (fL > 0.0f) {
                f += fL;
                iMax = Math.max(iMax, Math.round(iB / fL));
            }
        }
        return ((list.size() - 1) * iN) + Math.round(iMax * f) + i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x05)) {
            return false;
        }
        x05 x05Var = (x05) obj;
        return this.a.equals(x05Var.a) && Intrinsics.f(this.b, x05Var.b);
    }

    @Override // defpackage.fdu
    public final void f(int i, int[] iArr, int[] iArr2, ook ookVar) {
        this.a.m(ookVar, i, iArr, iArr2);
    }

    @Override // defpackage.fdu
    public final nok g(final jdq[] jdqVarArr, final ook ookVar, final int i, final int[] iArr, int i2, final int i3, int[] iArr2, int i4, int i5, int i6) {
        return ook.w0(ookVar, i3, i2, new Function1() { // from class: w05
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                idq idqVar = (idq) obj;
                jdq[] jdqVarArr2 = jdqVarArr;
                int length = jdqVarArr2.length;
                int i7 = 0;
                int i8 = 0;
                while (i7 < length) {
                    jdq jdqVar = jdqVarArr2[i7];
                    int i9 = i8 + 1;
                    jdqVar.getClass();
                    Object objR = jdqVar.r();
                    gdu gduVar = objR instanceof gdu ? (gdu) objR : null;
                    huh layoutDirection = ookVar.getLayoutDirection();
                    e78 e78Var = gduVar != null ? gduVar.c : null;
                    int i10 = i3;
                    idqVar.h(jdqVar, e78Var != null ? e78Var.f(i10, jdqVar.b, layoutDirection, jdqVar, i) : ((ia3) this.b).a(jdqVar.b, i10, layoutDirection), iArr[i8], 0.0f);
                    i7++;
                    i8 = i9;
                }
                return Unit.a;
            }
        });
    }

    @Override // defpackage.fdu
    public final int h(jdq jdqVar) {
        return jdqVar.b;
    }

    public final int hashCode() {
        return Float.hashCode(((ia3) this.b).a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.fdu
    public final int i(jdq jdqVar) {
        return jdqVar.c;
    }

    @Override // defpackage.fdu
    public final long j(int i, int i2, int i3, boolean z) {
        return !z ? e96.a(0, i3, i, i2) : a930.C(0, i3, i, i2);
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
