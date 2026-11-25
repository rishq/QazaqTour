package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b21 implements er9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b21(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.er9
    public final void a(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                d21 d21Var = (d21) obj;
                y11 y11Var = d21Var.m;
                float f2 = d21Var.f(f);
                d21 d21Var2 = y11Var.a;
                d21Var2.i.h(f2);
                d21Var2.j.h(0.0f);
                break;
            default:
                ((im8) obj).a.invoke(Float.valueOf(f));
                break;
        }
    }
}
