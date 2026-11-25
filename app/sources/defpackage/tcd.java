package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tcd implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ float d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ byte g;
    public final /* synthetic */ b4e h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tcd(o7l o7lVar, float f, Function1 function1, boolean z, int i, int i2) {
        this.c = o7lVar;
        this.d = f;
        this.h = function1;
        this.e = z;
        this.f = i;
        this.g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                sao.n(this.e, (Function0) this.h, this.d, this.c, (rk5) obj, p45.i0(this.f | 1), this.g);
                break;
            default:
                ((Integer) obj2).getClass();
                b0f.e(this.c, this.d, (Function1) this.h, this.e, (rk5) obj, p45.i0(this.f | 1), this.g);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tcd(boolean z, Function0 function0, float f, o7l o7lVar, int i, int i2) {
        this.e = z;
        this.h = function0;
        this.d = f;
        this.c = o7lVar;
        this.f = i;
        this.g = i2;
    }
}
