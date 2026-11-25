package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qyb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pyb c;
    public final /* synthetic */ long d;

    public /* synthetic */ qyb(pyb pybVar, long j, byte b) {
        this.b = b;
        this.c = pybVar;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                this.c.C1(this.d);
                break;
            case 1:
                this.c.C1(this.d);
                break;
            case 2:
                this.c.C1(this.d);
                break;
            case 3:
                this.c.V0(this.d);
                break;
            case 4:
                this.c.j1(this.d);
                break;
            case 5:
                this.c.C1(this.d);
                break;
            default:
                this.c.P5(this.d);
                break;
        }
        return Unit.a;
    }
}
