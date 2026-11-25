package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uj3 implements mok {
    public final zy a;
    public final boolean b;

    public uj3(zy zyVar, boolean z) {
        this.a = zyVar;
        this.b = z;
    }

    @Override // defpackage.mok
    public final nok b(final ook ookVar, final List list, long j) {
        int iJ;
        int i;
        jdq jdqVarS;
        if (list.isEmpty()) {
            return ook.w0(ookVar, b96.j(j), b96.i(j), new ij((byte) 14));
        }
        long j2 = this.b ? j : j & (-8589934589L);
        if (list.size() == 1) {
            final znk znkVar = (znk) list.get(0);
            Object objR = znkVar.r();
            oj3 oj3Var = objR instanceof oj3 ? (oj3) objR : null;
            if (oj3Var != null ? oj3Var.q : false) {
                iJ = b96.j(j);
                i = b96.i(j);
                int iJ2 = b96.j(j);
                int i2 = b96.i(j);
                if (!((i2 >= 0) & (iJ2 >= 0))) {
                    img.a("width and height must be >= 0");
                }
                jdqVarS = znkVar.S(e96.h(iJ2, iJ2, i2, i2));
            } else {
                jdqVarS = znkVar.S(j2);
                iJ = Math.max(b96.j(j), jdqVarS.b);
                i = Math.max(b96.i(j), jdqVarS.c);
            }
            final int i3 = i;
            final int i4 = iJ;
            final jdq jdqVar = jdqVarS;
            return ook.w0(ookVar, i4, i3, new Function1() { // from class: sj3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    rj3.d((idq) obj, jdqVar, znkVar, ookVar.getLayoutDirection(), i4, i3, this.a);
                    return Unit.a;
                }
            });
        }
        final jdq[] jdqVarArr = new jdq[list.size()];
        final cls clsVar = new cls();
        clsVar.b = b96.j(j);
        final cls clsVar2 = new cls();
        clsVar2.b = b96.i(j);
        List list2 = list;
        int size = list2.size();
        boolean z = false;
        for (int i5 = 0; i5 < size; i5++) {
            znk znkVar2 = (znk) list.get(i5);
            Object objR2 = znkVar2.r();
            oj3 oj3Var2 = objR2 instanceof oj3 ? (oj3) objR2 : null;
            if (oj3Var2 != null ? oj3Var2.q : false) {
                z = true;
            } else {
                jdq jdqVarS2 = znkVar2.S(j2);
                jdqVarArr[i5] = jdqVarS2;
                clsVar.b = Math.max(clsVar.b, jdqVarS2.b);
                clsVar2.b = Math.max(clsVar2.b, jdqVarS2.c);
            }
        }
        if (z) {
            int i6 = clsVar.b;
            int i7 = i6 != Integer.MAX_VALUE ? i6 : 0;
            int i8 = clsVar2.b;
            long jA = e96.a(i7, i6, i8 != Integer.MAX_VALUE ? i8 : 0, i8);
            int size2 = list2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                znk znkVar3 = (znk) list.get(i9);
                Object objR3 = znkVar3.r();
                oj3 oj3Var3 = objR3 instanceof oj3 ? (oj3) objR3 : null;
                if (oj3Var3 != null ? oj3Var3.q : false) {
                    jdqVarArr[i9] = znkVar3.S(jA);
                }
            }
        }
        return ook.w0(ookVar, clsVar.b, clsVar2.b, new Function1() { // from class: tj3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                idq idqVar = (idq) obj;
                jdq[] jdqVarArr2 = jdqVarArr;
                int length = jdqVarArr2.length;
                int i10 = 0;
                int i11 = 0;
                while (i11 < length) {
                    int i12 = i10;
                    jdq jdqVar2 = jdqVarArr2[i11];
                    jdqVar2.getClass();
                    rj3.d(idqVar, jdqVar2, (znk) list.get(i12), ookVar.getLayoutDirection(), clsVar.b, clsVar2.b, this.a);
                    i11++;
                    i10 = i12 + 1;
                }
                return Unit.a;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj3)) {
            return false;
        }
        uj3 uj3Var = (uj3) obj;
        return Intrinsics.f(this.a, uj3Var.a) && this.b == uj3Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb.append(this.a);
        sb.append(", propagateMinConstraints=");
        return fbu.n(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
