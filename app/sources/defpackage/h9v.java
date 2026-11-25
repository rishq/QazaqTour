package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h9v implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ long c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ int e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h9v(j9v j9vVar, cpy cpyVar, long j, o7l o7lVar, x8g x8gVar, int i, int i2) {
        this.g = j9vVar;
        this.h = cpyVar;
        this.c = j;
        this.d = o7lVar;
        this.i = x8gVar;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((j9v) obj5).a((cpy) obj4, this.c, this.d, (x8g) obj3, (rk5) obj, iI0, this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                nat.l((em00) obj5, (Function1) obj4, (ufx) obj3, this.c, this.d, (rk5) obj, iI1, this.f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h9v(em00 em00Var, Function1 function1, ufx ufxVar, long j, o7l o7lVar, int i, int i2) {
        this.g = em00Var;
        this.h = function1;
        this.i = ufxVar;
        this.c = j;
        this.d = o7lVar;
        this.e = i;
        this.f = i2;
    }
}
