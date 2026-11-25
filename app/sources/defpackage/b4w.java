package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b4w implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ int f;

    public /* synthetic */ b4w(String str, Function1 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = function1;
        this.e = o7lVar;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                s9j.h(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
            default:
                mri.t(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
        }
        return Unit.a;
    }
}
