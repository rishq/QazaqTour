package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i900 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lf00 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ xje f;
    public final /* synthetic */ mf00 g;
    public final /* synthetic */ ofy h;
    public final /* synthetic */ int i;

    public /* synthetic */ i900(lf00 lf00Var, float f, boolean z, xje xjeVar, mf00 mf00Var, ofy ofyVar, int i, byte b) {
        this.b = b;
        this.c = lf00Var;
        this.d = f;
        this.e = z;
        this.f = xjeVar;
        this.g = mf00Var;
        this.h = ofyVar;
        this.i = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.i;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                iaj.D(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, p45.i0(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                iaj.J(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, p45.i0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                shj.H(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                shj.w(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}
