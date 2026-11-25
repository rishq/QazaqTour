package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tag implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ short e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Enum i;
    public final /* synthetic */ Object j;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tag(Object obj, Object obj2, String str, o7l o7lVar, Enum r5, Object obj3, int i, int i2, byte b) {
        this.b = b;
        this.g = obj;
        this.h = obj2;
        this.c = str;
        this.d = o7lVar;
        this.i = r5;
        this.j = obj3;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.e;
        Object obj3 = this.j;
        Enum r4 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(s | 1);
                ((elv) obj5).D((x8g) obj4, this.c, this.d, (n8g) r4, (ufx) obj3, (rk5) obj, iI0, this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(s | 1);
                mri.o((oeg) obj5, (cdg) obj4, this.c, this.d, (ddg) r4, (y3e) obj3, (rk5) obj, iI1, this.f);
                break;
        }
        return Unit.a;
    }
}
