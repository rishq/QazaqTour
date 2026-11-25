package defpackage;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qp3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ cpy d;
    public final /* synthetic */ cpy e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ o7l g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ Serializable k;
    public final /* synthetic */ Serializable l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;
    public final /* synthetic */ short p;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qp3(s2l s2lVar, Function0 function0, ufx ufxVar, cpy cpyVar, o7l o7lVar, cpy cpyVar2, fu9 fu9Var, boolean z, hu9 hu9Var, boolean z2, boolean z3, int i, int i2, int i3) {
        this.b = (byte) 2;
        l29 l29Var = l29.d;
        this.c = s2lVar;
        this.f = function0;
        this.h = ufxVar;
        this.d = cpyVar;
        this.g = o7lVar;
        this.e = cpyVar2;
        this.k = fu9Var;
        this.i = z;
        this.l = hu9Var;
        this.j = z2;
        this.m = z3;
        this.n = i;
        this.o = i2;
        this.p = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.o;
        Serializable serializable = this.l;
        Serializable serializable2 = this.k;
        Object obj3 = this.h;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                cpy cpyVar = this.d;
                cpy cpyVar2 = this.e;
                Function0 function0 = this.f;
                o7l o7lVar = this.g;
                boolean z = this.i;
                boolean z2 = this.j;
                boolean z3 = this.m;
                int i2 = this.n;
                short s = this.p;
                ((jy9) obj4).E(cpyVar, cpyVar2, function0, o7lVar, (xp3) obj3, z, z2, (e9g) serializable2, (x8g) serializable, z3 ? 1 : 0, i2, (rk5) obj, iI0, s);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                cpy cpyVar3 = this.d;
                cpy cpyVar4 = this.e;
                Function0 function1 = this.f;
                o7l o7lVar2 = this.g;
                boolean z4 = this.i;
                boolean z5 = this.j;
                boolean z6 = this.m;
                int i3 = this.n;
                short s2 = this.p;
                ((jy9) obj4).y(cpyVar3, cpyVar4, function1, o7lVar2, (xp3) obj3, z4, z5, (e9g) serializable2, (x8g) serializable, z6 ? 1 : 0, i3, (rk5) obj, iI1, s2);
                break;
            default:
                l29 l29Var = l29.d;
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(this.n | 1);
                int iI3 = p45.i0(i);
                ((s2l) obj4).g(this.f, (ufx) obj3, this.d, this.g, this.e, (fu9) serializable2, this.i, (hu9) serializable, this.j, this.m, (rk5) obj, iI2, iI3, this.p);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qp3(jy9 jy9Var, cpy cpyVar, cpy cpyVar2, Function0 function0, o7l o7lVar, xp3 xp3Var, boolean z, boolean z2, e9g e9gVar, x8g x8gVar, int i, int i2, int i3, int i4, byte b) {
        this.b = b;
        this.c = jy9Var;
        this.d = cpyVar;
        this.e = cpyVar2;
        this.f = function0;
        this.g = o7lVar;
        this.h = xp3Var;
        this.i = z;
        this.j = z2;
        this.k = e9gVar;
        this.l = x8gVar;
        this.m = i;
        this.n = i2;
        this.o = i3;
        this.p = i4;
    }
}
