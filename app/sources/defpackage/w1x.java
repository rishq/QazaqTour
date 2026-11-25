package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w1x implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w1x(v1x v1xVar, boolean z, o7l o7lVar, int i, int i2) {
        this.g = v1xVar;
        this.d = z;
        this.c = o7lVar;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                fti.z((v1x) this.g, this.d, this.c, (rk5) obj, p45.i0(this.e | 1), this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                q2j.F((List) this.g, this.c, this.d, (rk5) obj, p45.i0(this.e | 1), this.f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w1x(List list, o7l o7lVar, boolean z, int i, int i2) {
        this.g = list;
        this.c = o7lVar;
        this.d = z;
        this.e = i;
        this.f = i2;
    }
}
