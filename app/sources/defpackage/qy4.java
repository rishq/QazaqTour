package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qy4 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uex c;
    public final /* synthetic */ uex d;
    public final /* synthetic */ uex e;
    public final /* synthetic */ uex f;
    public final /* synthetic */ uex g;

    public /* synthetic */ qy4(uex uexVar, uex uexVar2, uex uexVar3, uex uexVar4, uex uexVar5, byte b) {
        this.b = b;
        this.c = uexVar;
        this.d = uexVar2;
        this.e = uexVar3;
        this.f = uexVar4;
        this.g = uexVar5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uex uexVar = this.g;
        uex uexVar2 = this.f;
        uex uexVar3 = this.e;
        uex uexVar4 = this.d;
        uex uexVar5 = this.c;
        switch (b) {
            case 0:
                cyx cyxVar = (cyx) obj;
                cyxVar.getClass();
                ((nqw) cyxVar.e).setValue(new peg(yg8.b0(new qy4(this.c, this.d, this.e, this.f, this.g, (byte) 1)), null));
                break;
            case 1:
                y4c y4cVar = (y4c) obj;
                y4cVar.getClass();
                y4cVar.d(new xi4((byte) 8));
                y4cVar.h(uexVar5.a);
                y4cVar.d(new xi4((byte) 9));
                y4cVar.h(uexVar4.a);
                y4cVar.d(new xi4((byte) 10));
                y4cVar.h(uexVar3.a);
                y4cVar.d(new xi4((byte) 11));
                y4cVar.h(uexVar2.a);
                y4cVar.h(uexVar.a);
                break;
            default:
                y4c y4cVar2 = (y4c) obj;
                y4cVar2.getClass();
                y4cVar2.d(new j900((byte) 14));
                y4cVar2.h(uexVar5.a);
                y4cVar2.d(new j900((byte) 15));
                y4cVar2.h(uexVar4.a);
                y4cVar2.d(new j900((byte) 16));
                y4cVar2.h(uexVar3.a);
                y4cVar2.d(new j900((byte) 17));
                y4cVar2.h(uexVar2.a);
                y4cVar2.h(uexVar.a);
                break;
        }
        return Unit.a;
    }
}
