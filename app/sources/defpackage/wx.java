package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wx implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jdq c;
    public final /* synthetic */ int d;
    public final /* synthetic */ jdq e;
    public final /* synthetic */ int f;

    public /* synthetic */ wx(jdq jdqVar, jdq jdqVar2, int i, int i2) {
        this.b = (byte) 2;
        this.c = jdqVar;
        this.e = jdqVar2;
        this.d = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.f;
        int i2 = this.d;
        jdq jdqVar = this.e;
        jdq jdqVar2 = this.c;
        idq idqVar = (idq) obj;
        switch (b) {
            case 0:
                if (jdqVar2 != null) {
                    idqVar.h(jdqVar2, 0, i2, 0.0f);
                }
                if (jdqVar != null) {
                    idqVar.h(jdqVar, 0, i, 0.0f);
                }
                break;
            case 1:
                idqVar.getClass();
                idqVar.r(jdqVar2, (i2 - jdqVar2.b) / 2, 0, 0.0f);
                idqVar.r(jdqVar, (i2 - jdqVar.b) / 2, jdqVar2.c + i, 0.0f);
                break;
            default:
                idqVar.getClass();
                idqVar.r(jdqVar2, 0, 0, 0.0f);
                idqVar.r(jdqVar, i2 + i, 0, 0.0f);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wx(jdq jdqVar, int i, jdq jdqVar2, int i2, byte b) {
        this.b = b;
        this.c = jdqVar;
        this.d = i;
        this.e = jdqVar2;
        this.f = i2;
    }
}
