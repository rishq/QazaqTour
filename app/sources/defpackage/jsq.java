package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jsq extends jih {
    public final /* synthetic */ byte i;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jsq(List list, byte b) {
        super(list);
        this.i = b;
        switch (b) {
            case 1:
                super(list);
                this.j = new huu();
                break;
            default:
                this.j = new PointF();
                break;
        }
    }

    @Override // defpackage.t33
    public final Object g(iih iihVar, float f) {
        Object obj;
        float f2;
        switch (this.i) {
            case 0:
                return m(iihVar, f, f, f);
            default:
                huu huuVar = (huu) this.j;
                Object obj2 = iihVar.b;
                if (obj2 == null || (obj = iihVar.c) == null) {
                    k530.f("Missing values for keyframe.");
                    return null;
                }
                huu huuVar2 = (huu) obj2;
                huu huuVar3 = (huu) obj;
                s39 s39Var = this.e;
                if (s39Var != null) {
                    f2 = f;
                    huu huuVar4 = (huu) s39Var.E(iihVar.g, iihVar.h.floatValue(), huuVar2, huuVar3, f2, e(), this.d);
                    if (huuVar4 != null) {
                        return huuVar4;
                    }
                } else {
                    f2 = f;
                }
                float f3 = t4l.f(huuVar2.a, huuVar3.a, f2);
                float f4 = t4l.f(huuVar2.b, huuVar3.b, f2);
                huuVar.a = f3;
                huuVar.b = f4;
                return huuVar;
        }
    }

    @Override // defpackage.t33
    public /* bridge */ /* synthetic */ Object h(iih iihVar, float f, float f2, float f3) {
        switch (this.i) {
            case 0:
                return m(iihVar, f, f2, f3);
            default:
                return super.h(iihVar, f, f2, f3);
        }
    }

    public PointF m(iih iihVar, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        PointF pointF2 = (PointF) this.j;
        Object obj2 = iihVar.b;
        if (obj2 == null || (obj = iihVar.c) == null) {
            k530.f("Missing values for keyframe.");
            return null;
        }
        PointF pointF3 = (PointF) obj2;
        PointF pointF4 = (PointF) obj;
        s39 s39Var = this.e;
        if (s39Var != null && (pointF = (PointF) s39Var.E(iihVar.g, iihVar.h.floatValue(), pointF3, pointF4, f, e(), this.d)) != null) {
            return pointF;
        }
        float f4 = pointF3.x;
        float fA = u.a(pointF4.x, f4, f2, f4);
        float f5 = pointF3.y;
        pointF2.set(fA, u.a(pointF4.y, f5, f3, f5));
        return pointF2;
    }
}
