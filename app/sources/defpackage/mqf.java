package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mqf implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sqw c;
    public final /* synthetic */ m1i d;

    public /* synthetic */ mqf(sqw sqwVar, m1i m1iVar, byte b) {
        this.b = b;
        this.c = sqwVar;
        this.d = m1iVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        String strC;
        byte b = this.b;
        sqw sqwVar = this.c;
        m1i m1iVar = this.d;
        switch (b) {
            case 0:
                gqf gqfVar = (gqf) CollectionsKt.W(((Number) obj).intValue(), m1iVar.d().e);
                strC = gqfVar != null ? gqfVar.c() : null;
                if (strC != null) {
                    sqwVar.put(strC, Unit.a);
                }
                break;
            default:
                Object objW = CollectionsKt.W(((Number) obj).intValue(), m1iVar.d());
                w9v w9vVar = objW instanceof w9v ? (w9v) objW : null;
                strC = w9vVar != null ? w9vVar.c() : null;
                if (strC != null) {
                    sqwVar.put(strC, Unit.a);
                }
                break;
        }
        return Unit.a;
    }
}
