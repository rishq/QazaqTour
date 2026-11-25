package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cdm implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a c;

    public /* synthetic */ cdm(a aVar, byte b) {
        this.b = b;
        this.c = aVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        b40 map;
        byte b = this.b;
        a aVar = this.c;
        switch (b) {
            case 0:
                aVar.D.a.m(null, Long.valueOf(((v30) obj).a));
                break;
            default:
                bf20 bf20Var = aVar.U1;
                if (bf20Var != null && (map = bf20Var.getMap()) != null) {
                    aVar.k.u(map);
                }
                break;
        }
        return Unit.a;
    }
}
