package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ico implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lco c;
    public final /* synthetic */ l44 d;
    public final /* synthetic */ xp30 e;

    public /* synthetic */ ico(lco lcoVar, l44 l44Var, xp30 xp30Var, byte b) {
        this.b = b;
        this.c = lcoVar;
        this.d = l44Var;
        this.e = xp30Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        xp30 xp30Var = this.e;
        l44 l44Var = this.d;
        lco lcoVar = this.c;
        switch (b) {
            case 0:
                return new y3a((y8o) lcoVar.d.getValue(), new ico(lcoVar, l44Var, xp30Var, (byte) 1));
            default:
                return new gw7((y8o) lcoVar.d.getValue(), l44Var, xp30Var);
        }
    }
}
