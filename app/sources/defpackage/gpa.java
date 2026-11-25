package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gpa extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ hpa i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gpa(hpa hpaVar, byte b) {
        super(1);
        this.h = b;
        this.i = hpaVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u2d u2dVar;
        u2d u2dVar2;
        byte b = this.h;
        hpa hpaVar = this.i;
        switch (b) {
            case 0:
                gp00 gp00Var = (gp00) obj;
                roa roaVar = roa.PreEnter;
                roa roaVar2 = roa.Visible;
                Object obj2 = null;
                if (gp00Var.c(roaVar, roaVar2)) {
                    ah4 ah4Var = hpaVar.u.a.c;
                    if (ah4Var != null) {
                        obj2 = ah4Var.c;
                    }
                } else if (gp00Var.c(roaVar2, roa.PostExit)) {
                    ah4 ah4Var2 = hpaVar.v.a.c;
                    if (ah4Var2 != null) {
                        obj2 = ah4Var2.c;
                    }
                } else {
                    obj2 = bpa.d;
                }
                return obj2 == null ? bpa.d : obj2;
            default:
                gp00 gp00Var2 = (gp00) obj;
                roa roaVar3 = roa.PreEnter;
                roa roaVar4 = roa.Visible;
                if (gp00Var2.c(roaVar3, roaVar4)) {
                    miw miwVar = hpaVar.u.a.b;
                    return (miwVar == null || (u2dVar2 = miwVar.b) == null) ? bpa.c : u2dVar2;
                }
                if (!gp00Var2.c(roaVar4, roa.PostExit)) {
                    return bpa.c;
                }
                miw miwVar2 = hpaVar.v.a.b;
                return (miwVar2 == null || (u2dVar = miwVar2.b) == null) ? bpa.c : u2dVar;
        }
    }
}
