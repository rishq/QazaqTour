package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ang implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ss4 c;
    public final /* synthetic */ tfg d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ cpy f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ gng h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ int j;
    public final /* synthetic */ byte k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ang(ss4 ss4Var, tfg tfgVar, o7l o7lVar, cpy cpyVar, boolean z, gng gngVar, Function1 function1, int i, int i2, byte b) {
        this.b = b;
        this.c = ss4Var;
        this.d = tfgVar;
        this.e = o7lVar;
        this.f = cpyVar;
        this.g = z;
        this.h = gngVar;
        this.i = function1;
        this.j = i;
        this.k = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                this.c.t(this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, p45.i0(i | 1), this.k);
                break;
            case 1:
                ((Integer) obj2).getClass();
                this.c.r(this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, p45.i0(i | 1), this.k);
                break;
            default:
                ((Integer) obj2).getClass();
                this.c.r(this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, p45.i0(i | 1), this.k);
                break;
        }
        return Unit.a;
    }
}
