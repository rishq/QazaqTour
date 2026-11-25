package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bsk implements Function0 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ to6 c;
    public final /* synthetic */ ry7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ pg2 f;
    public final /* synthetic */ double g;
    public final /* synthetic */ double h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ boolean j;

    public /* synthetic */ bsk(to6 to6Var, ry7 ry7Var, String str, double d, double d2, boolean z, boolean z2, pg2 pg2Var) {
        this.c = to6Var;
        this.d = ry7Var;
        this.e = str;
        this.g = d;
        this.h = d2;
        this.i = z;
        this.j = z2;
        this.f = pg2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        to6 to6Var = this.c;
        switch (b) {
            case 0:
                pi9 pi9Var = pi9.a;
                ln1.f0(to6Var, boj.a, null, new csk(this.g, this.h, this.f, this.d, this.e, null, this.i, this.j), 2);
                break;
            default:
                ln1.f0(to6Var, null, null, new dsk(this.g, this.h, this.f, this.d, this.e, null, this.i, this.j), 3);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bsk(to6 to6Var, ry7 ry7Var, String str, pg2 pg2Var, double d, double d2, boolean z, boolean z2) {
        this.c = to6Var;
        this.d = ry7Var;
        this.e = str;
        this.f = pg2Var;
        this.g = d;
        this.h = d2;
        this.i = z;
        this.j = z2;
    }
}
