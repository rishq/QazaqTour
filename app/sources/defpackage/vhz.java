package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vhz implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ float c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vhz(hm00 hm00Var, hoz hozVar, float f, o7l o7lVar, boolean z, int i, int i2) {
        this.h = hm00Var;
        this.i = hozVar;
        this.c = f;
        this.d = o7lVar;
        this.e = z;
        this.f = i;
        this.g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        Object obj3 = this.i;
        Object obj4 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                waj.B((String) obj4, (cpy) obj3, this.e, this.d, this.c, (rk5) obj, p45.i0(i | 1), this.g);
                break;
            default:
                ((Integer) obj2).getClass();
                syi.u((hm00) obj4, (hoz) obj3, this.c, this.d, this.e, (rk5) obj, p45.i0(i | 1), this.g);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vhz(String str, cpy cpyVar, boolean z, o7l o7lVar, float f, int i, int i2) {
        this.h = str;
        this.i = cpyVar;
        this.e = z;
        this.d = o7lVar;
        this.c = f;
        this.f = i;
        this.g = i2;
    }
}
