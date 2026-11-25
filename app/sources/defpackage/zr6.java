package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zr6 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Function0 f;

    public /* synthetic */ zr6(o7l o7lVar, boolean z, String str, Function0 function0, int i) {
        this.c = o7lVar;
        this.d = z;
        this.e = str;
        this.f = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                ml6.o(p45.i0(1), (rk5) obj, this.c, this.e, this.f, this.d);
                break;
            default:
                ((Integer) obj2).getClass();
                f9j.c(p45.i0(1), (rk5) obj, this.c, this.e, this.f, this.d);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ zr6(String str, boolean z, Function0 function0, o7l o7lVar, int i) {
        this.e = str;
        this.d = z;
        this.f = function0;
        this.c = o7lVar;
    }
}
