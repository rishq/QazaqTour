package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h900 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uex c;
    public final /* synthetic */ uex d;
    public final /* synthetic */ uex e;
    public final /* synthetic */ uex f;

    public /* synthetic */ h900(uex uexVar, uex uexVar2, uex uexVar3, uex uexVar4, byte b) {
        this.b = b;
        this.c = uexVar;
        this.d = uexVar2;
        this.e = uexVar3;
        this.f = uexVar4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uex uexVar = this.f;
        uex uexVar2 = this.e;
        uex uexVar3 = this.d;
        uex uexVar4 = this.c;
        y4c y4cVar = (y4c) obj;
        switch (b) {
            case 0:
                y4cVar.getClass();
                y4cVar.d(new ttz((byte) 24));
                y4cVar.h(uexVar4.a);
                y4cVar.d(new ttz((byte) 25));
                y4cVar.h(uexVar3.a);
                y4cVar.d(new ttz((byte) 26));
                y4cVar.h(uexVar2.a);
                y4cVar.h(uexVar.a);
                break;
            case 1:
                y4cVar.getClass();
                y4cVar.d(new ttz((byte) 27));
                y4cVar.h(uexVar4.a);
                y4cVar.d(new ttz((byte) 28));
                y4cVar.h(uexVar3.a);
                y4cVar.d(new ttz((byte) 29));
                y4cVar.h(uexVar2.a);
                y4cVar.h(uexVar.a);
                break;
            case 2:
                y4cVar.getClass();
                y4cVar.d(new ttz((byte) 17));
                y4cVar.h(uexVar4.a);
                y4cVar.d(new ttz((byte) 18));
                y4cVar.h(uexVar3.a);
                y4cVar.d(new ttz((byte) 19));
                y4cVar.h(uexVar2.a);
                y4cVar.h(uexVar.a);
                break;
            case 3:
                y4cVar.getClass();
                y4cVar.d(new j900((byte) 18));
                y4cVar.h(uexVar4.a);
                y4cVar.d(new j900((byte) 19));
                y4cVar.h(uexVar3.a);
                y4cVar.d(new j900((byte) 20));
                y4cVar.h(uexVar2.a);
                y4cVar.h(uexVar.a);
                break;
            default:
                y4cVar.getClass();
                y4cVar.d(new j900((byte) 21));
                y4cVar.h(uexVar4.a);
                y4cVar.d(new j900((byte) 22));
                y4cVar.h(uexVar3.a);
                y4cVar.d(new j900((byte) 23));
                y4cVar.h(uexVar2.a);
                y4cVar.h(uexVar.a);
                break;
        }
        return Unit.a;
    }
}
