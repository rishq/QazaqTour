package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g34 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g34(x8g x8gVar, a8g a8gVar, Function0 function0, String str, String str2, o7l o7lVar, int i, int i2) {
        this.b = (byte) 0;
        this.e = x8gVar;
        this.f = a8gVar;
        this.c = function0;
        this.g = str;
        this.h = str2;
        this.i = o7lVar;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = this.d;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        Object obj7 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(49);
                v5g.f((x8g) obj7, (a8g) obj6, this.c, (String) obj5, (String) obj4, (o7l) obj3, (rk5) obj, iI0, this.d);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(b2 | 1);
                j61.h((s9e) obj7, (zbe) obj6, this.c, (aqu) obj5, (el20) obj4, (doj) obj3, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(b2 | 1);
                bxz.b((h000) obj7, (z340) obj6, this.c, (d000) obj5, (baw) obj4, (o7l) obj3, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g34(Object obj, Object obj2, Function0 function0, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.c = function0;
        this.g = obj3;
        this.h = obj4;
        this.i = obj5;
        this.d = i;
    }
}
