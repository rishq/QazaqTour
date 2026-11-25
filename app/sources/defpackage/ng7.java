package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ng7 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ float d;

    public /* synthetic */ ng7(float f, uhl uhlVar) {
        this.b = (byte) 0;
        this.d = f;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        float f = this.d;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                rok rokVar = (rok) obj;
                rokVar.getClass();
                float f2 = rokVar.a + f;
                zfx.b.getClass();
                uhlVar.setValue(new fp9(f2 + y29.G));
                break;
            case 1:
                ((Function1) uhlVar.getValue()).invoke(new or4(((Float) obj).floatValue(), f));
                break;
            default:
                ((Function1) uhlVar.getValue()).invoke(new or4(f, ((Float) obj).floatValue()));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ng7(uhl uhlVar, float f, byte b) {
        this.b = b;
        this.c = uhlVar;
        this.d = f;
    }
}
