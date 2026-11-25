package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u7g implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vlf c;
    public final /* synthetic */ x8g d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ o7l g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ a8g i;
    public final /* synthetic */ e9g j;
    public final /* synthetic */ z7g k;
    public final /* synthetic */ Function0 l;
    public final /* synthetic */ int m;
    public final /* synthetic */ short n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u7g(vlf vlfVar, x8g x8gVar, String str, String str2, o7l o7lVar, boolean z, a8g a8gVar, e9g e9gVar, z7g z7gVar, Function0 function0, int i, int i2, byte b) {
        this.b = b;
        this.c = vlfVar;
        this.d = x8gVar;
        this.e = str;
        this.f = str2;
        this.g = o7lVar;
        this.h = z;
        this.i = a8gVar;
        this.j = e9gVar;
        this.k = z7gVar;
        this.l = function0;
        this.m = i;
        this.n = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                this.c.x(this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, (rk5) obj, iI0, this.n);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                this.c.r(this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, (rk5) obj, iI1, this.n);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                this.c.G(this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, (rk5) obj, iI2, this.n);
                break;
        }
        return Unit.a;
    }
}
