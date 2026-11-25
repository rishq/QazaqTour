package defpackage;

import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j6p implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ k6p c;

    public /* synthetic */ j6p(k6p k6pVar, byte b) {
        this.b = b;
        this.c = k6pVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        k6p k6pVar = this.c;
        switch (b) {
            case 0:
                tfj.b(k6pVar.j.a(), "ParkAndAreaToolboxViewModel", "Trails in Yosemite: " + ((Set) obj), null, 12);
                break;
            default:
                tfj.b(k6pVar.j.a(), "ParkAndAreaToolboxViewModel", "Trail download state: " + ((k9p) obj), null, 12);
                break;
        }
        return Unit.a;
    }
}
