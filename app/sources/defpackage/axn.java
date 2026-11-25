package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class axn implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ float d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ axn(agj agjVar, boolean z, float f, int i) {
        this.f = agjVar;
        this.c = z;
        this.d = f;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).intValue();
                int iI0 = p45.i0(this.e | 1);
                j61.n((agj) this.f, this.c, this.d, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(this.e | 1);
                waj.y(this.c, (o7l) this.f, this.d, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ axn(boolean z, o7l o7lVar, float f, int i) {
        this.c = z;
        this.f = o7lVar;
        this.d = f;
        this.e = i;
    }
}
