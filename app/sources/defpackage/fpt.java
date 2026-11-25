package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fpt implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a0t c;
    public final /* synthetic */ float d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ Function1 f;

    public /* synthetic */ fpt(a0t a0tVar, float f, o7l o7lVar, Function1 function1, int i, byte b) {
        this.b = b;
        this.c = a0tVar;
        this.d = f;
        this.e = o7lVar;
        this.f = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                this.c.D(this.d, this.e, this.f, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(49);
                this.c.C(this.d, this.e, this.f, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }
}
