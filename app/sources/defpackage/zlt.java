package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zlt implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ ykt c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zlt(ykt yktVar, Function1 function1, int i, boolean z, y3e y3eVar, int i2, int i3) {
        this.c = yktVar;
        this.e = function1;
        this.f = i;
        this.d = z;
        this.i = y3eVar;
        this.g = i2;
        this.h = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                shj.q(this.c, this.e, this.f, this.d, (y3e) this.i, (rk5) obj, p45.i0(this.g | 1), this.h);
                break;
            default:
                ((Integer) obj2).getClass();
                mri.m(this.c, this.d, this.e, (pjt) this.i, this.f, (rk5) obj, p45.i0(this.g | 1), this.h);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zlt(ykt yktVar, boolean z, Function1 function1, pjt pjtVar, int i, int i2, int i3) {
        this.c = yktVar;
        this.d = z;
        this.e = function1;
        this.i = pjtVar;
        this.f = i;
        this.g = i2;
        this.h = i3;
    }
}
