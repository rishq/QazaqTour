package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bk7 implements mok {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uhl b;
    public final /* synthetic */ xok c;
    public final /* synthetic */ n86 d;
    public final /* synthetic */ uhl e;

    public /* synthetic */ bk7(uhl uhlVar, xok xokVar, n86 n86Var, uhl uhlVar2, byte b) {
        this.a = b;
        this.b = uhlVar;
        this.c = xokVar;
        this.d = n86Var;
        this.e = uhlVar2;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        byte b = this.a;
        xok xokVar = this.c;
        uhl uhlVar = this.e;
        uhl uhlVar2 = this.b;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                uhlVar2.getValue();
                long jF = this.c.f(j, ookVar.getLayoutDirection(), this.d, list, linkedHashMap);
                uhlVar.getValue();
                return ook.w0(ookVar, (int) (jF >> 32), (int) (jF & 4294967295L), new ak7(xokVar, list, linkedHashMap, (byte) 0));
            case 1:
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                uhlVar2.getValue();
                long jF2 = this.c.f(j, ookVar.getLayoutDirection(), this.d, list, linkedHashMap2);
                uhlVar.getValue();
                return ook.w0(ookVar, (int) (jF2 >> 32), (int) (jF2 & 4294967295L), new ak7(xokVar, list, linkedHashMap2, (byte) 1));
            case 2:
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                uhlVar2.getValue();
                long jF3 = this.c.f(j, ookVar.getLayoutDirection(), this.d, list, linkedHashMap3);
                uhlVar.getValue();
                return ook.w0(ookVar, (int) (jF3 >> 32), (int) (jF3 & 4294967295L), new ak7(xokVar, list, linkedHashMap3, (byte) 2));
            default:
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                uhlVar2.getValue();
                long jF4 = this.c.f(j, ookVar.getLayoutDirection(), this.d, list, linkedHashMap4);
                uhlVar.getValue();
                return ook.w0(ookVar, (int) (jF4 >> 32), (int) (jF4 & 4294967295L), new ak7(xokVar, list, linkedHashMap4, (byte) 3));
        }
    }
}
