package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ft20 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gt20 c;
    public final /* synthetic */ long d;

    public /* synthetic */ ft20(gt20 gt20Var, long j, byte b) {
        this.b = b;
        this.c = gt20Var;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        long j = this.d;
        gt20 gt20Var = this.c;
        ht20 ht20Var = (ht20) obj;
        switch (b) {
            case 0:
                ht20Var.getClass();
                ht20 ht20VarU4 = gt20Var.U4();
                ht20VarU4.getClass();
                LinkedHashMap linkedHashMap = ht20VarU4.b;
                vs20 vs20Var = (vs20) linkedHashMap.get(Long.valueOf(j));
                if (vs20Var == null) {
                    return ht20VarU4;
                }
                su20 su20Var = vs20Var.d;
                linkedHashMap.put(Long.valueOf(j), vs20.a(vs20Var, su20.a(su20Var, null, null, null, null, f9j.J(su20Var.f), false, 95)));
                return ht20.c(ht20VarU4, linkedHashMap);
            case 1:
                ht20Var.getClass();
                ht20 ht20VarU5 = gt20Var.U4();
                ht20VarU5.getClass();
                LinkedHashMap linkedHashMap2 = ht20VarU5.b;
                vs20 vs20Var2 = (vs20) linkedHashMap2.get(Long.valueOf(j));
                if (vs20Var2 == null) {
                    return ht20VarU5;
                }
                linkedHashMap2.put(Long.valueOf(j), vs20.a(vs20Var2, su20.a(vs20Var2.d, null, null, null, null, b610.DisplayOriginalText, false, 31)));
                return ht20.c(ht20VarU5, linkedHashMap2);
            default:
                ht20Var.getClass();
                ht20 ht20VarU6 = gt20Var.U4();
                ht20VarU6.getClass();
                LinkedHashMap linkedHashMap3 = ht20VarU6.b;
                vs20 vs20Var3 = (vs20) linkedHashMap3.get(Long.valueOf(j));
                if (vs20Var3 == null) {
                    return ht20VarU6;
                }
                linkedHashMap3.put(Long.valueOf(j), vs20.a(vs20Var3, su20.a(vs20Var3.d, null, null, null, null, null, true, 63)));
                return ht20.c(ht20VarU6, linkedHashMap3);
        }
    }
}
