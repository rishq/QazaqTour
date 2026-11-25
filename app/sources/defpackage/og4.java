package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class og4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bpy c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ o7l f;

    public /* synthetic */ og4(bpy bpyVar, boolean z, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = bpyVar;
        this.d = z;
        this.e = function0;
        this.f = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                cd2.i(this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                nie.l(this.c, this.d, this.e, this.f, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(1);
                cb60.l(this.c, this.d, this.e, this.f, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }
}
