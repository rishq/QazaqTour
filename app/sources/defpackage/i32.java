package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i32 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ i32(String str, int i, int i2, int i3, String str2) {
        this.b = (byte) 2;
        this.c = i;
        this.e = str;
        this.f = str2;
        this.d = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = this.d;
        int i = this.c;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                v5g.b((b42) obj4, (ahz) obj3, i, (rk5) obj, p45.i0(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                oie.b((x8g) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1), b2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                ghj.z(this.c, (String) obj4, (String) obj3, (rk5) obj, iI0, this.d);
                break;
            case 3:
                ((Integer) obj2).getClass();
                mbj.m((tfg) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1), b2);
                break;
            case 4:
                ((Integer) obj2).getClass();
                l8p.b((y8p) obj4, (ahz) obj3, i, (rk5) obj, p45.i0(b2 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                y9r.a((String) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1), b2);
                break;
            default:
                ((Integer) obj2).getClass();
                b3j.j((sux) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1), b2);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ i32(byte b, int i, int i2, Object obj, Object obj2) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.c = i;
        this.d = i2;
    }
}
