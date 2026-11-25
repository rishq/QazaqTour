package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ce1 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ byte c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ce1(ncf ncfVar, boolean z, o7l o7lVar, int i) {
        this.e = ncfVar;
        this.d = z;
        this.f = o7lVar;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = this.c;
        boolean z = this.d;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((a0t) obj4).F((vie) obj3, z, (rk5) obj, p45.i0(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(b2 | 1);
                int i = z ? 1 : 0;
                ((owm) obj4).X(iI0, i, (rk5) obj, (o7l) obj3);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                p9q.n((n6p) obj4, (o7l) obj3, this.d, (rk5) obj, iI1, this.c);
                break;
            case 3:
                ((Integer) obj2).getClass();
                e250.u((ncf) obj4, z, (o7l) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(49);
                syi.a((ivz) obj4, this.d, (o7l) obj3, (rk5) obj, iI2, this.c);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ce1(owm owmVar, o7l o7lVar, int i, int i2) {
        this.e = owmVar;
        this.f = o7lVar;
        this.c = i;
        this.d = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ce1(n6p n6pVar, o7l o7lVar, boolean z, int i, int i2) {
        this.e = n6pVar;
        this.f = o7lVar;
        this.d = z;
        this.c = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ce1(a0t a0tVar, vie vieVar, boolean z, int i) {
        this.e = a0tVar;
        this.f = vieVar;
        this.d = z;
        this.c = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ce1(ivz ivzVar, boolean z, o7l o7lVar, int i, int i2) {
        this.e = ivzVar;
        this.d = z;
        this.f = o7lVar;
        this.c = i2;
    }
}
