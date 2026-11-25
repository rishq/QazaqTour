package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t6f implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ o7l f;
    public final /* synthetic */ int g;

    public /* synthetic */ t6f(boolean z, Function0 function0, Function0 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = function0;
        this.e = function1;
        this.f = o7lVar;
        this.g = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                u8o.j(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(this.g | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                qej.s(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(this.g | 1));
                break;
        }
        return Unit.a;
    }
}
