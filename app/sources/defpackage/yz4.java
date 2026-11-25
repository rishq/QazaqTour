package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yz4 extends jih {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz4(List list, byte b) {
        super(list);
        this.i = b;
    }

    @Override // defpackage.t33
    public final Object g(iih iihVar, float f) {
        int iIntValue;
        float f2;
        int iIntValue2;
        switch (this.i) {
            case 0:
                return Integer.valueOf(m(iihVar, f));
            default:
                Object obj = iihVar.b;
                if (obj == null) {
                    k530.f("Missing values for keyframe.");
                    return null;
                }
                Object obj2 = iihVar.c;
                if (obj2 == null) {
                    iIntValue = iihVar.k;
                    if (iIntValue == 784923401) {
                        iIntValue = ((Integer) obj).intValue();
                        iihVar.k = iIntValue;
                    }
                } else {
                    int i = iihVar.l;
                    if (i == 784923401) {
                        iIntValue = ((Integer) obj2).intValue();
                        iihVar.l = iIntValue;
                    } else {
                        iIntValue = i;
                    }
                }
                s39 s39Var = this.e;
                if (s39Var != null) {
                    f2 = f;
                    Integer num = (Integer) s39Var.E(iihVar.g, iihVar.h.floatValue(), (Integer) obj, Integer.valueOf(iIntValue), f2, e(), this.d);
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    }
                    return Integer.valueOf(iIntValue2);
                }
                f2 = f;
                int iIntValue3 = iihVar.k;
                if (iIntValue3 == 784923401) {
                    iIntValue3 = ((Integer) obj).intValue();
                    iihVar.k = iIntValue3;
                }
                PointF pointF = t4l.a;
                iIntValue2 = (int) ((f2 * (iIntValue - iIntValue3)) + iIntValue3);
                return Integer.valueOf(iIntValue2);
        }
    }

    public int m(iih iihVar, float f) {
        float f2;
        Float f3;
        Object obj = iihVar.b;
        Object obj2 = iihVar.b;
        if (obj == null || iihVar.c == null) {
            k530.f("Missing values for keyframe.");
            return 0;
        }
        s39 s39Var = this.e;
        if (s39Var == null || (f3 = iihVar.h) == null) {
            f2 = f;
        } else {
            f2 = f;
            Integer num = (Integer) s39Var.E(iihVar.g, f3.floatValue(), (Integer) obj2, (Integer) iihVar.c, f2, e(), this.d);
            if (num != null) {
                return num.intValue();
            }
        }
        return ln1.P(((Integer) obj2).intValue(), t4l.b(f2, 0.0f, 1.0f), ((Integer) iihVar.c).intValue());
    }
}
