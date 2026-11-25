package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.MatchResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class igv implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zks c;

    public /* synthetic */ igv(zks zksVar, byte b) {
        this.b = b;
        this.c = zksVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        zks zksVar = this.c;
        switch (b) {
            case 0:
                if (((bev) obj).f.a.a.c.length() > 0) {
                    zksVar.b = false;
                }
                return Unit.a;
            default:
                ((MatchResult) obj).getClass();
                if (zksVar.b) {
                    zksVar.b = false;
                    return "<b>";
                }
                zksVar.b = true;
                return "</b>";
        }
    }
}
