package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class em9 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ evg c;
    public final /* synthetic */ jm9 d;
    public final /* synthetic */ m8g e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ o7l g;
    public final /* synthetic */ int h;

    public /* synthetic */ em9(evg evgVar, jm9 jm9Var, m8g m8gVar, o7l o7lVar, boolean z, int i) {
        this.c = evgVar;
        this.d = jm9Var;
        this.e = m8gVar;
        this.g = o7lVar;
        this.f = z;
        this.h = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                this.c.A(iI0, (rk5) obj, this.d, this.e, this.g, this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                this.c.p(iI1, (rk5) obj, this.d, this.e, this.g, this.f);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ em9(evg evgVar, jm9 jm9Var, m8g m8gVar, boolean z, o7l o7lVar, int i) {
        this.c = evgVar;
        this.d = jm9Var;
        this.e = m8gVar;
        this.f = z;
        this.g = o7lVar;
        this.h = i;
    }
}
