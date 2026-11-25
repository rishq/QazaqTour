package defpackage;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rml implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dol c;

    public /* synthetic */ rml(dol dolVar, byte b) {
        this.b = b;
        this.c = dolVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i;
        byte b = this.b;
        dol dolVar = this.c;
        switch (b) {
            case 0:
                tml tmlVar = dolVar.f;
                boolean z = false;
                if (dolVar.g) {
                    x42 x42VarH = dolVar.b.h();
                    if (x42VarH == null || !x42VarH.isEmpty()) {
                        Iterator it = x42VarH.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (!(((nml) it.next()).c instanceof unl) && (i = i + 1) < 0) {
                                iz4.o();
                                throw null;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (i > 1) {
                        z = true;
                    }
                }
                tmlVar.f(z);
                return Unit.a;
            default:
                return new iol(dolVar.a, dolVar.b.t());
        }
    }
}
