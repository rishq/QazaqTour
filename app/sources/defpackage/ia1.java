package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ia1 extends bi4 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ia1(ViewGroup viewGroup, byte b) {
        super(1);
        this.e = b;
        this.f = viewGroup;
    }

    @Override // defpackage.bi4
    public final i530 h(i530 i530Var, List list) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return ((ik20) viewGroup).l(i530Var);
            default:
                nd9 nd9Var = (nd9) viewGroup;
                if (nd9Var.n) {
                    return i530Var;
                }
                View childAt = nd9Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, nd9Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, nd9Var.getHeight() - childAt.getBottom());
                return (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) ? i530Var : i530Var.a.r(iMax, iMax2, iMax3, iMax4);
        }
    }

    @Override // defpackage.bi4
    public final z930 i(o430 o430Var, z930 z930Var) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                smg smgVar = (smg) ((ik20) viewGroup).A.G.d;
                if (!smgVar.T.o) {
                    return z930Var;
                }
                long jP = szr.P(smgVar.V(0L));
                int i = (int) (jP >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (jP & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jG = szr.t(smgVar).g();
                int i3 = (int) (jG >> 32);
                int i4 = (int) (jG & 4294967295L);
                long j = smgVar.d;
                long jP2 = szr.P(smgVar.V((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i5 = i3 - ((int) (jP2 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (jP2 & 4294967295L));
                int i7 = i6 >= 0 ? i6 : 0;
                return (i == 0 && i2 == 0 && i5 == 0 && i7 == 0) ? z930Var : new z930(ra1.k((zng) z930Var.c, i, i2, i5, i7), ra1.k((zng) z930Var.d, i, i2, i5, i7), (byte) 25);
            default:
                nd9 nd9Var = (nd9) viewGroup;
                if (nd9Var.n) {
                    return z930Var;
                }
                View childAt = nd9Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, nd9Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, nd9Var.getHeight() - childAt.getBottom());
                if (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) {
                    return z930Var;
                }
                zng zngVarC = zng.c(iMax, iMax2, iMax3, iMax4);
                int i8 = zngVarC.a;
                zng zngVar = (zng) z930Var.c;
                int i9 = zngVarC.b;
                int i10 = zngVarC.c;
                int i11 = zngVarC.d;
                return new z930(i530.e(zngVar, i8, i9, i10, i11), i530.e((zng) z930Var.d, i8, i9, i10, i11), (byte) 25);
        }
    }
}
