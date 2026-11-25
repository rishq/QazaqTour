package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z4s implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ tfg d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ z4s(tfg tfgVar, Function1 function1, Function1 function2) {
        this.d = tfgVar;
        this.c = function1;
        this.e = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        m0i m0iVar = (m0i) obj;
        switch (this.b) {
            case 0:
                m0iVar.getClass();
                wwp wwpVar = new wwp((byte) 26);
                tfg tfgVar = this.d;
                m0iVar.f(tfgVar.b.size(), new z5(wwpVar, tfgVar, (byte) 28), new dlp(tfgVar, (byte) 5), new gh5(true, 2039820996, new f64(tfgVar, this.c, this.e, tfgVar, (byte) 3)));
                break;
            default:
                m0iVar.getClass();
                this.c.invoke(m0iVar);
                tfg tfgVar2 = this.d;
                m0i.g(m0iVar, tfgVar2.b.size(), null, new gh5(true, -62750081, new j57(tfgVar2, this.e)), 6);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ z4s(Function1 function1, tfg tfgVar, Function1 function2) {
        this.c = function1;
        this.d = tfgVar;
        this.e = function2;
    }
}
