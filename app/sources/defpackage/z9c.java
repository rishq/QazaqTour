package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z9c implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ short e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ z9c(bpy bpyVar, bpy bpyVar2, o7l o7lVar, int i, int i2) {
        this.b = (byte) 1;
        this.c = bpyVar;
        this.g = bpyVar2;
        this.d = o7lVar;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cac.a((tfg) obj4, (bpy) obj3, this.d, (rk5) obj, p45.i0(s | 1), this.f);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(s | 1);
                bti.j((bpy) obj3, (bpy) obj4, this.d, (rk5) obj, iI0, this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                p2j.b((apy) obj4, (lzq) obj3, this.d, (rk5) obj, p45.i0(s | 1), this.f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ z9c(byte b, int i, int i2, o7l o7lVar, Object obj, Object obj2) {
        this.b = b;
        this.g = obj;
        this.c = obj2;
        this.d = o7lVar;
        this.e = i;
        this.f = i2;
    }
}
