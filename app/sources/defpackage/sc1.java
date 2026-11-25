package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class sc1 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ long c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ int e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sc1(long j, x8g x8gVar, m8g m8gVar, o7l o7lVar, int i, int i2) {
        this.c = j;
        this.g = x8gVar;
        this.h = m8gVar;
        this.d = o7lVar;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.h;
        Object obj4 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                u8o.b((Function0) obj4, this.d, this.c, (gh5) obj3, (rk5) obj, p45.i0(i | 1), this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                long j = this.c;
                u8o.r(j, (x8g) obj4, (m8g) obj3, this.d, (rk5) obj, iI0, this.f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sc1(Function0 function0, o7l o7lVar, long j, gh5 gh5Var, int i, int i2) {
        this.g = function0;
        this.d = o7lVar;
        this.c = j;
        this.h = gh5Var;
        this.e = i;
        this.f = i2;
    }
}
