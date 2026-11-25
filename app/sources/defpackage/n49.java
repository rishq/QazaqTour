package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n49 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n49(tfg tfgVar, Integer num, uab uabVar, o7l o7lVar, int i, int i2) {
        this.b = (byte) 1;
        this.e = tfgVar;
        this.f = num;
        this.g = uabVar;
        this.c = o7lVar;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.c;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                nie.m((wt20) obj6, (o7l) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1), this.d);
                break;
            case 1:
                ((Integer) obj2).getClass();
                hbb.l((tfg) obj6, (Integer) obj4, (uab) obj3, (o7l) obj5, (rk5) obj, p45.i0(1), this.d);
                break;
            case 2:
                ((Integer) obj2).getClass();
                wq60.l((bti) obj6, (Function0) obj4, (o7l) obj5, (Function0) obj3, (rk5) obj, p45.i0(1), this.d);
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((e0t) obj6).h((p2v) obj5, (i2v) obj4, (vmd) obj3, (rk5) obj, p45.i0(this.d | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                syi.m((cpy) obj6, (cpy) obj5, (ufx) obj4, (ufx) obj3, (rk5) obj, p45.i0(1), this.d);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n49(byte b, int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.b = b;
        this.e = obj;
        this.c = obj2;
        this.f = obj3;
        this.g = obj4;
        this.d = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n49(bti btiVar, Function0 function0, o7l o7lVar, Function0 function1, int i, int i2) {
        this.b = (byte) 2;
        this.e = btiVar;
        this.f = function0;
        this.c = o7lVar;
        this.g = function1;
        this.d = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n49(e0t e0tVar, p2v p2vVar, i2v i2vVar, vmd vmdVar, int i) {
        this.b = (byte) 3;
        this.e = e0tVar;
        this.c = p2vVar;
        this.f = i2vVar;
        this.g = vmdVar;
        this.d = i;
    }
}
