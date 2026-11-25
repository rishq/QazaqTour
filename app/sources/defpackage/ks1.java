package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ks1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ float d;
    public final /* synthetic */ int e;

    public /* synthetic */ ks1(o7l o7lVar, float f, int i) {
        this.b = (byte) 1;
        this.c = o7lVar;
        this.d = f;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                wv7.a(this.d, p45.i0(this.e | 1), rk5Var, this.c);
                break;
            case 1:
                hvo.f(this.d, p45.i0(this.e | 1), rk5Var, this.c);
                break;
            default:
                gfj.l(this.d, p45.i0(this.e | 1), rk5Var, this.c);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ks1(float f, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = f;
        this.c = o7lVar;
        this.e = i;
    }
}
