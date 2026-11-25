package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class heb implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ vlf c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ keb g;
    public final /* synthetic */ o7l h;
    public final /* synthetic */ y3e i;
    public final /* synthetic */ int j;
    public final /* synthetic */ byte k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ heb(vlf vlfVar, int i, Function1 function1, keb kebVar, Function1 function2, o7l o7lVar, y3e y3eVar, int i2, int i3) {
        this.c = vlfVar;
        this.f = i;
        this.d = function1;
        this.g = kebVar;
        this.e = function2;
        this.h = o7lVar;
        this.i = y3eVar;
        this.j = i2;
        this.k = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                this.c.q(this.f, iI0, this.k, (rk5) obj, this.g, this.i, this.h, this.d, this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                this.c.N(this.f, iI1, this.k, (rk5) obj, this.g, this.i, this.h, this.d, this.e);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ heb(vlf vlfVar, Function1 function1, Function1 function2, int i, keb kebVar, o7l o7lVar, y3e y3eVar, int i2, int i3) {
        this.c = vlfVar;
        this.d = function1;
        this.e = function2;
        this.f = i;
        this.g = kebVar;
        this.h = o7lVar;
        this.i = y3eVar;
        this.j = i2;
        this.k = i3;
    }
}
