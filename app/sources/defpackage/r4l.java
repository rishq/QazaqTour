package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r4l implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ jdq c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ r4l(int i, jdq jdqVar, int i2) {
        this.d = i;
        this.c = jdqVar;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.e;
        int i2 = this.d;
        jdq jdqVar = this.c;
        idq idqVar = (idq) obj;
        switch (b) {
            case 0:
                idqVar.h(jdqVar, gmk.b((i2 - jdqVar.b) / 2.0f), gmk.b((i - jdqVar.c) / 2.0f), 0.0f);
                break;
            default:
                idqVar.h(jdqVar, i2, i, 0.0f);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ r4l(jdq jdqVar, int i, int i2) {
        this.c = jdqVar;
        this.d = i;
        this.e = i2;
    }
}
