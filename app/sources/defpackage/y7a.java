package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y7a implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Map c;

    public /* synthetic */ y7a(Map map, byte b) {
        this.b = b;
        this.c = map;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Map map = this.c;
        switch (b) {
            case 0:
                vb2 vb2Var = (vb2) obj;
                vb2Var.getClass();
                hvo.I(vb2Var, map);
                return Unit.a;
            case 1:
                vb2 vb2Var2 = (vb2) obj;
                vb2Var2.getClass();
                hvo.I(vb2Var2, map);
                return Unit.a;
            case 2:
                a5c a5cVar = (a5c) obj;
                a5cVar.getClass();
                a5cVar.o();
                a5cVar.b.add(new y4c("raster-value").c());
                for (Map.Entry entry : map.entrySet()) {
                    double dDoubleValue = ((Number) entry.getKey()).doubleValue();
                    Double[] dArr = (Double[]) entry.getValue();
                    a5cVar.f(dDoubleValue);
                    a5cVar.l(dArr[0].doubleValue(), dArr[1].doubleValue(), dArr[2].doubleValue(), dArr[3].doubleValue());
                }
                return Unit.a;
            case 3:
                a5c a5cVar2 = (a5c) obj;
                a5cVar2.getClass();
                a5cVar2.o();
                a5cVar2.b.add(new y4c("raster-value").c());
                for (Map.Entry entry2 : map.entrySet()) {
                    double dDoubleValue2 = ((Number) entry2.getKey()).doubleValue();
                    Double[] dArr2 = (Double[]) entry2.getValue();
                    a5cVar2.f(dDoubleValue2);
                    a5cVar2.l(dArr2[0].doubleValue(), dArr2[1].doubleValue(), dArr2[2].doubleValue(), dArr2[3].doubleValue());
                }
                return Unit.a;
            default:
                bat batVar = (bat) obj;
                batVar.getClass();
                ggc ggcVar = szi.M(batVar).a;
                return Boolean.valueOf(ggcVar != null ? Intrinsics.f(map.get(ggcVar), Boolean.TRUE) : true);
        }
    }
}
