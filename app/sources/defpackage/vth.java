package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vth implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ vth(int i, int i2, s6w s6wVar, uhl uhlVar, uhl uhlVar2) {
        this.c = i;
        this.d = i2;
        this.e = s6wVar;
        this.f = uhlVar;
        this.g = uhlVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.d;
        final int i2 = this.c;
        int i3 = 0;
        Object[] objArr = 0;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                wuc wucVar = (wuc) obj4;
                final Function2 function2 = (Function2) obj2;
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.c(mivVar, null, new wth((Function1) obj3, i2, (byte) 0));
                String str = wucVar.a;
                final Object[] objArr2 = objArr == true ? 1 : 0;
                r47 r47Var = new r47(str, new Function0() { // from class: xth
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b2 = objArr2;
                        int i4 = i2;
                        Function2 function3 = function2;
                        switch (b2) {
                            case 0:
                                function3.invoke(Integer.valueOf(i4), Integer.valueOf(i4 - 1));
                                break;
                            default:
                                function3.invoke(Integer.valueOf(i4), Integer.valueOf(i4 + 1));
                                break;
                        }
                        return Boolean.TRUE;
                    }
                });
                if (i2 <= 0) {
                    r47Var = null;
                }
                String str2 = wucVar.b;
                final byte b2 = 1;
                jiv.h(mivVar, w52.v(new r47[]{r47Var, i2 < i - 1 ? new r47(str2, new Function0() { // from class: xth
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        int i4 = i2;
                        Function2 function3 = function2;
                        switch (b3) {
                            case 0:
                                function3.invoke(Integer.valueOf(i4), Integer.valueOf(i4 - 1));
                                break;
                            default:
                                function3.invoke(Integer.valueOf(i4), Integer.valueOf(i4 + 1));
                                break;
                        }
                        return Boolean.TRUE;
                    }
                }) : null}));
                break;
            case 1:
                s6w s6wVar = (s6w) obj4;
                uhl uhlVar = (uhl) obj3;
                uhl uhlVar2 = (uhl) obj2;
                guh guhVar = (guh) obj;
                guhVar.getClass();
                if (((int) (guhVar.g() & 4294967295L)) > 0 && !((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.TRUE);
                    int iG = ((int) (guhVar.g() & 4294967295L)) + i2 + i;
                    int iE = (int) s6wVar.e();
                    if (iG > iE) {
                        iG = iE;
                    }
                    uhlVar2.setValue(Integer.valueOf(iG));
                }
                break;
            default:
                jdq[] jdqVarArr = (jdq[]) obj4;
                idu iduVar = (idu) obj3;
                int[] iArr = (int[]) obj2;
                idq idqVar = (idq) obj;
                int length = jdqVarArr.length;
                int i4 = 0;
                while (i3 < length) {
                    jdq jdqVar = jdqVarArr[i3];
                    int i5 = i4 + 1;
                    jdqVar.getClass();
                    Object objR = jdqVar.r();
                    gdu gduVar = objR instanceof gdu ? (gdu) objR : null;
                    e78 e78Var = gduVar != null ? gduVar.c : null;
                    int i6 = this.c;
                    idqVar.h(jdqVar, iArr[i4], e78Var != null ? e78Var.f(i6, jdqVar.c, huh.Ltr, jdqVar, this.d) : iduVar.b.a(jdqVar.c, i6), 0.0f);
                    i3++;
                    i4 = i5;
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ vth(wuc wucVar, Function1 function1, int i, Function2 function2, int i2) {
        this.e = wucVar;
        this.f = function1;
        this.c = i;
        this.g = function2;
        this.d = i2;
    }

    public /* synthetic */ vth(jdq[] jdqVarArr, idu iduVar, int i, int i2, int[] iArr) {
        this.e = jdqVarArr;
        this.f = iduVar;
        this.c = i;
        this.d = i2;
        this.g = iArr;
    }
}
