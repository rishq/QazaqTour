package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rwr implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fb20 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ o7l f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ i42 h;
    public final /* synthetic */ twr i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ gh5 k;
    public final /* synthetic */ int l;
    public final /* synthetic */ byte m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rwr(fb20 fb20Var, boolean z, Function0 function0, o7l o7lVar, boolean z2, i42 i42Var, twr twrVar, boolean z3, gh5 gh5Var, int i, int i2, byte b) {
        this.b = b;
        this.c = fb20Var;
        this.d = z;
        this.e = function0;
        this.f = o7lVar;
        this.g = z2;
        this.h = i42Var;
        this.i = twrVar;
        this.j = z3;
        this.k = gh5Var;
        this.l = i;
        this.m = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                this.c.w(this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, (rk5) obj, iI0, this.m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                this.c.u(this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, (rk5) obj, iI1, this.m);
                break;
        }
        return Unit.a;
    }
}
