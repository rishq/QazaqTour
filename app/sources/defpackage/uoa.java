package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uoa extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ipa i;
    public final /* synthetic */ w1b j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uoa(ipa ipaVar, w1b w1bVar, byte b) {
        super(1);
        this.h = b;
        this.i = ipaVar;
        this.j = w1bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u2d u2dVar;
        u2d u2dVar2;
        u2d u2dVar3;
        u2d u2dVar4;
        byte b = this.h;
        float f = 1.0f;
        ipa ipaVar = this.i;
        w1b w1bVar = this.j;
        switch (b) {
            case 0:
                gp00 gp00Var = (gp00) obj;
                roa roaVar = roa.PreEnter;
                roa roaVar2 = roa.Visible;
                if (gp00Var.c(roaVar, roaVar2)) {
                    k9c k9cVar = ipaVar.a.a;
                    return (k9cVar == null || (u2dVar2 = k9cVar.b) == null) ? bpa.b : u2dVar2;
                }
                if (!gp00Var.c(roaVar2, roa.PostExit)) {
                    return bpa.b;
                }
                k9c k9cVar2 = w1bVar.a.a;
                return (k9cVar2 == null || (u2dVar = k9cVar2.b) == null) ? bpa.b : u2dVar;
            case 1:
                int i = voa.a[((roa) obj).ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        k9c k9cVar3 = ipaVar.a.a;
                        if (k9cVar3 != null) {
                            f = k9cVar3.a;
                        }
                    } else {
                        if (i != 3) {
                            k530.a();
                            return null;
                        }
                        k9c k9cVar4 = w1bVar.a.a;
                        if (k9cVar4 != null) {
                            f = k9cVar4.a;
                        }
                    }
                }
                return Float.valueOf(f);
            case 2:
                gp00 gp00Var2 = (gp00) obj;
                roa roaVar3 = roa.PreEnter;
                roa roaVar4 = roa.Visible;
                if (gp00Var2.c(roaVar3, roaVar4)) {
                    ytu ytuVar = ipaVar.a.d;
                    return (ytuVar == null || (u2dVar4 = ytuVar.c) == null) ? bpa.b : u2dVar4;
                }
                if (!gp00Var2.c(roaVar4, roa.PostExit)) {
                    return bpa.b;
                }
                ytu ytuVar2 = w1bVar.a.d;
                return (ytuVar2 == null || (u2dVar3 = ytuVar2.c) == null) ? bpa.b : u2dVar3;
            default:
                int i2 = woa.a[((roa) obj).ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        ytu ytuVar3 = ipaVar.a.d;
                        if (ytuVar3 != null) {
                            f = ytuVar3.a;
                        }
                    } else {
                        if (i2 != 3) {
                            k530.a();
                            return null;
                        }
                        ytu ytuVar4 = w1bVar.a.d;
                        if (ytuVar4 != null) {
                            f = ytuVar4.a;
                        }
                    }
                }
                return Float.valueOf(f);
        }
    }
}
