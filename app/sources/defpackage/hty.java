package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hty implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qty c;
    public final /* synthetic */ long d;

    public /* synthetic */ hty(qty qtyVar, long j, byte b) {
        this.b = b;
        this.c = qtyVar;
        this.d = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws q2 {
        byte b = this.b;
        long j = this.d;
        qty qtyVar = this.c;
        switch (b) {
            case 0:
                if (uq50.p(qtyVar.e)) {
                    return (s0k) khg.x0(qtyVar.d().z().a, true, false, new n9(j, HttpConstants.CR));
                }
                throw new q2((byte) 10);
            case 1:
                khg.x0(qtyVar.d().z().a, false, true, new n9(j, (byte) 15));
                i58 i58Var = (i58) CollectionsKt.firstOrNull((List) khg.x0(qtyVar.d().z().a, true, true, new n9(j, (byte) 14)));
                if (i58Var == null) {
                    return null;
                }
                i1k i1kVar = new i1k(i58Var.c, i58Var.a, i58Var.d);
                i1kVar.e = Float.valueOf(i58Var.e);
                i1kVar.d = Integer.valueOf(i58Var.b);
                return i1kVar;
            default:
                if (uq50.p(qtyVar.e)) {
                    return (List) khg.x0(qtyVar.d().z().a, true, false, new n9(j, (byte) 17));
                }
                throw new q2((byte) 10);
        }
    }
}
