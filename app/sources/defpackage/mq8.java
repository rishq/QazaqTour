package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mq8 implements xyu {
    public final /* synthetic */ nq8 a;

    public mq8(nq8 nq8Var) {
        this.a = nq8Var;
    }

    @Override // defpackage.xyu
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        nq8 nq8Var = this.a;
        float fFloatValue = ((Number) nq8Var.a.invoke(Float.valueOf(f))).floatValue();
        ((nqw) nq8Var.e).setValue(Boolean.valueOf(fFloatValue > 0.0f));
        ((nqw) nq8Var.f).setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
