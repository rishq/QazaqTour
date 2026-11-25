package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class iv00 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ int e;
    public final /* synthetic */ byte f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iv00(o7l o7lVar, Function0 function0, int i, int i2) {
        this.d = o7lVar;
        this.c = function0;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                jv00.a(p45.i0(this.e | 1), this.f, rk5Var, this.d, this.c);
                break;
            default:
                f6j.z(p45.i0(this.e | 1), this.f, rk5Var, this.d, this.c);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iv00(Function0 function0, o7l o7lVar, int i, int i2) {
        this.c = function0;
        this.d = o7lVar;
        this.e = i;
        this.f = i2;
    }
}
