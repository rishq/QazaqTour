package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j8g implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ofj c;
    public final /* synthetic */ x8g d;
    public final /* synthetic */ String e;
    public final /* synthetic */ o7l f;
    public final /* synthetic */ m8g g;
    public final /* synthetic */ ufx h;
    public final /* synthetic */ int i;
    public final /* synthetic */ byte j;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j8g(ofj ofjVar, x8g x8gVar, String str, o7l o7lVar, m8g m8gVar, ufx ufxVar, int i, int i2, byte b) {
        this.b = b;
        this.c = ofjVar;
        this.d = x8gVar;
        this.e = str;
        this.f = o7lVar;
        this.g = m8gVar;
        this.h = ufxVar;
        this.i = i;
        this.j = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.i;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                this.c.o(this.d, this.e, this.f, this.g, this.h, (rk5) obj, p45.i0(i | 1), this.j);
                break;
            default:
                ((Integer) obj2).getClass();
                this.c.h(this.d, this.e, this.f, this.g, this.h, (rk5) obj, p45.i0(i | 1), this.j);
                break;
        }
        return Unit.a;
    }
}
