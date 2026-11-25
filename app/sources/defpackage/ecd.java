package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ecd extends jih {
    @Override // defpackage.t33
    public final Object g(iih iihVar, float f) {
        return Float.valueOf(n(iihVar, f));
    }

    public final float m() {
        return n(b(), d());
    }

    public final float n(iih iihVar, float f) {
        float f2;
        Object obj = iihVar.b;
        Object obj2 = iihVar.b;
        if (obj == null || iihVar.c == null) {
            k530.f("Missing values for keyframe.");
            return 0.0f;
        }
        s39 s39Var = this.e;
        if (s39Var != null) {
            f2 = f;
            Float f3 = (Float) s39Var.E(iihVar.g, iihVar.h.floatValue(), (Float) obj2, (Float) iihVar.c, f2, e(), this.d);
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        float fFloatValue = iihVar.i;
        if (fFloatValue == -3987645.8f) {
            fFloatValue = ((Float) obj2).floatValue();
            iihVar.i = fFloatValue;
        }
        float fFloatValue2 = iihVar.j;
        if (fFloatValue2 == -3987645.8f) {
            fFloatValue2 = ((Float) iihVar.c).floatValue();
            iihVar.j = fFloatValue2;
        }
        return t4l.f(fFloatValue, fFloatValue2, f2);
    }
}
