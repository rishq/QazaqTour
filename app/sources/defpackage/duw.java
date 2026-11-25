package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class duw implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ euw c;

    public /* synthetic */ duw(euw euwVar, byte b) {
        this.b = b;
        this.c = euwVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        euw euwVar = this.c;
        switch (b) {
            case 0:
                xme xmeVar = (xme) euwVar.c;
                return new guw((byte[]) xmeVar.c, (byte[]) xmeVar.d, ((ymg) euwVar.d).h(), false, false, (maz) ((a5x) euwVar.e).a.getValue());
            default:
                return euwVar.a();
        }
    }
}
