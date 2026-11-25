package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ouj implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ouj(int i, int i2, o7l o7lVar, boolean z) {
        this.c = i;
        this.d = z;
        this.f = o7lVar;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                Function0 function0 = (Function0) this.f;
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(this.e | 1);
                l3j.l(this.c, iI0, (rk5) obj, function0, this.d);
                break;
            default:
                o7l o7lVar = (o7l) this.f;
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(this.e | 1);
                wgj.v(this.c, iI1, (rk5) obj, o7lVar, this.d);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ouj(int i, int i2, Function0 function0, boolean z) {
        this.f = function0;
        this.c = i;
        this.d = z;
        this.e = i2;
    }
}
