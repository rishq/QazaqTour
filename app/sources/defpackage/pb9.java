package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pb9 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ pb9(x8g x8gVar, int i, boolean z, Function0 function0, o7l o7lVar, int i2) {
        this.f = x8gVar;
        this.d = i;
        this.c = z;
        this.h = function0;
        this.g = o7lVar;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.g;
        Object obj4 = this.h;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                boolean z = this.c;
                int i2 = this.d;
                mwr.j(z, (bpy) obj5, (bpy) obj3, i2, (Function0) obj4, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                boolean z2 = this.c;
                sao.o((cpy) obj5, (riy) obj3, z2, (o7l) obj4, this.d, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                int i3 = this.d;
                boolean z3 = this.c;
                h1q.i((x8g) obj5, i3, z3, (Function0) obj4, (o7l) obj3, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pb9(cpy cpyVar, riy riyVar, boolean z, o7l o7lVar, int i, int i2) {
        this.f = cpyVar;
        this.g = riyVar;
        this.c = z;
        this.h = o7lVar;
        this.d = i;
        this.e = i2;
    }

    public /* synthetic */ pb9(boolean z, bpy bpyVar, bpy bpyVar2, int i, Function0 function0, int i2) {
        this.c = z;
        this.f = bpyVar;
        this.g = bpyVar2;
        this.d = i;
        this.h = function0;
        this.e = i2;
    }
}
