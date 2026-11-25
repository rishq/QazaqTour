package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cf5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nf5 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ o7l f;
    public final /* synthetic */ int g;

    public /* synthetic */ cf5(nf5 nf5Var, boolean z, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = nf5Var;
        this.d = z;
        this.e = function0;
        this.f = o7lVar;
        this.g = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                oo3.d(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(this.g | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                shz.a(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(this.g | 1));
                break;
        }
        return Unit.a;
    }
}
