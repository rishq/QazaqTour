package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kzu implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nzu c;

    public /* synthetic */ kzu(nzu nzuVar, byte b) {
        this.b = b;
        this.c = nzuVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        nzu nzuVar = this.c;
        switch (b) {
            case 0:
                return Boolean.valueOf(nzuVar.o);
            default:
                gnd gndVar = nzuVar.Q;
                if (!gndVar.b.o) {
                    return null;
                }
                and andVarH1 = gndVar.h1();
                if (!andVarH1.getHasFocus()) {
                    return null;
                }
                if (andVarH1.isFocused()) {
                    return gndVar.f1(null);
                }
                gnd gndVarG = ((omd) ((a41) ln1.z0(gndVar)).getFocusOwner()).g();
                if (gndVarG != null) {
                    return gndVarG.f1(ln1.x0(gndVar));
                }
                return null;
        }
    }
}
