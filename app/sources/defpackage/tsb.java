package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tsb implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ vzf c;
    public final /* synthetic */ c d;
    public final /* synthetic */ z7b e;

    public /* synthetic */ tsb(vzf vzfVar, c cVar, z7b z7bVar) {
        this.c = vzfVar;
        this.d = cVar;
        this.e = z7bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        z7b z7bVar = this.e;
        c cVar = this.d;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                j7v j7vVar = (j7v) obj2;
                j7vVar.getClass();
                ExploreHeaderViewState exploreHeaderViewState = (ExploreHeaderViewState) cVar.d.d.b.getValue();
                vzf.F6(this.c, exploreHeaderViewState.b, j7vVar, iIntValue, (es0) z7bVar.invoke(), exploreHeaderViewState.i, 16);
                break;
            default:
                j7v j7vVar2 = (j7v) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                j7vVar2.getClass();
                vzf.F6(this.c, ((ExploreHeaderViewState) cVar.d.d.b.getValue()).b, j7vVar2, iIntValue2, (es0) z7bVar.invoke(), null, 32);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ tsb(c cVar, vzf vzfVar, z7b z7bVar) {
        this.d = cVar;
        this.c = vzfVar;
        this.e = z7bVar;
    }
}
