package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class stb implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hvb c;

    public /* synthetic */ stb(hvb hvbVar, byte b) {
        this.b = b;
        this.c = hvbVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f7w f7wVar;
        byte b = this.b;
        hvb hvbVar = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(hvbVar.C6(f7w.Expanded, ((Float) obj).floatValue()));
            case 1:
                ((k7w) obj).getClass();
                sx5 sx5Var = hvbVar.e;
                k7w k7wVarU4 = hvbVar.U4();
                f7w f7wVar2 = hvbVar.m;
                sx5Var.getClass();
                k7wVarU4.getClass();
                if (f7wVar2 == null) {
                    f7wVar = f7w.Collapsed;
                } else {
                    f7wVar = j7w.a.containsKey(f7wVar2) ? f7wVar2 : null;
                    if (f7wVar == null) {
                        f7wVar = f7w.Collapsed;
                    }
                }
                return k7w.c(k7wVarU4, f7wVar, null, 0, 0, 0, false, 126);
            default:
                spu spuVar = hvbVar.d;
                spuVar.getClass();
                zt9 zt9Var = spuVar.b;
                Integer num = (Integer) zt9Var.h("ArgRequestedSheetState");
                f7wVar = num != null ? (f7w) f7w.getEntries().get(num.intValue()) : null;
                sx5 sx5Var2 = hvbVar.e;
                k7w k7wVarU5 = hvbVar.U4();
                Integer num2 = (Integer) zt9Var.h("ArgBottomControlsBottomPaddingPx");
                Integer num3 = (Integer) zt9Var.h("ArgTopControlsTopPaddingPx");
                sx5Var2.getClass();
                k7wVarU5.getClass();
                if (f7wVar == null) {
                    f7wVar = k7wVarU5.b;
                }
                return k7w.c(k7wVarU5, f7wVar, null, num2 != null ? num2.intValue() : k7wVarU5.e, 0, num3 != null ? num3.intValue() : k7wVarU5.g, false, 86);
        }
    }
}
