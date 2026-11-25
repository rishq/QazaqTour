package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kdi implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ int i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ int k;
    public final /* synthetic */ byte l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kdi(a0t a0tVar, tfg tfgVar, int i, Function1 function1, o7l o7lVar, d5y d5yVar, boolean z, zyu zyuVar, int i2, int i3) {
        this.b = (byte) 2;
        this.c = a0tVar;
        this.d = tfgVar;
        this.i = i;
        this.f = function1;
        this.e = o7lVar;
        this.g = d5yVar;
        this.j = z;
        this.h = zyuVar;
        this.k = i2;
        this.l = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.k;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                o7l o7lVar = this.e;
                int i2 = this.i;
                boolean z = this.j;
                byte b2 = this.l;
                ((egc) obj7).x((cpy) obj6, o7lVar, (uhy) obj5, (yiy) obj4, (Function0) obj3, i2, z ? 1 : 0, (rk5) obj, iI0, b2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                o7l o7lVar2 = this.e;
                int i3 = this.i;
                boolean z2 = this.j;
                byte b3 = this.l;
                ((egc) obj7).u((cpy) obj6, o7lVar2, (uhy) obj5, (yiy) obj4, (Function0) obj3, i3, z2 ? 1 : 0, (rk5) obj, iI1, b3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                ((a0t) obj7).Y((tfg) obj6, this.i, (Function1) obj5, this.e, (d5y) obj4, this.j, (zyu) obj3, (rk5) obj, iI2, this.l);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kdi(egc egcVar, cpy cpyVar, o7l o7lVar, uhy uhyVar, yiy yiyVar, Function0 function0, int i, int i2, int i3, int i4, byte b) {
        this.b = b;
        this.c = egcVar;
        this.d = cpyVar;
        this.e = o7lVar;
        this.f = uhyVar;
        this.g = yiyVar;
        this.h = function0;
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = i4;
    }
}
