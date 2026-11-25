package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class zsh implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ yfg c;
    public final /* synthetic */ e1i d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ o7l g;
    public final /* synthetic */ int h;

    public /* synthetic */ zsh(yfg yfgVar, e1i e1iVar, Function1 function1, Function0 function0, o7l o7lVar, int i) {
        this.c = yfgVar;
        this.d = e1iVar;
        this.e = function1;
        this.f = function0;
        this.g = o7lVar;
        this.h = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                uf30.p(p45.i0(this.h | 1), (rk5) obj, this.c, this.d, this.g, this.f, this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                uf30.b(p45.i0(this.h | 1), (rk5) obj, this.c, this.d, this.g, this.f, this.e);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ zsh(yfg yfgVar, Function1 function1, Function0 function0, o7l o7lVar, e1i e1iVar, int i) {
        this.c = yfgVar;
        this.e = function1;
        this.f = function0;
        this.g = o7lVar;
        this.d = e1iVar;
        this.h = i;
    }
}
