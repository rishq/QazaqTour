package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eae implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ dol d;

    public /* synthetic */ eae(List list, dol dolVar, byte b) {
        this.b = b;
        this.c = list;
        this.d = dolVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        dol dolVar = this.d;
        List list = this.c;
        w9v w9vVar = (w9v) obj;
        switch (b) {
            case 0:
                w9vVar.getClass();
                int iIndexOf = list.indexOf(w9vVar);
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                String strQ = c.q("swipeable_photos_destination?InitialPageIndexArg={InitialPageIndexArg}", "{InitialPageIndexArg}", String.valueOf(iIndexOf), false);
                m1e m1eVar = new m1e((byte) 8);
                dolVar.getClass();
                dolVar.b.A(strQ, m1eVar);
                break;
            default:
                w9vVar.getClass();
                int iIndexOf2 = list.indexOf(w9vVar);
                if (iIndexOf2 < 0) {
                    iIndexOf2 = 0;
                }
                String strQ2 = c.q("swipeable_photos_destination?InitialPageIndexArg={InitialPageIndexArg}", "{InitialPageIndexArg}", String.valueOf(iIndexOf2), false);
                c4p c4pVar = new c4p((byte) 10);
                dolVar.getClass();
                dolVar.b.A(strQ2, c4pVar);
                break;
        }
        return Unit.a;
    }
}
