package defpackage;

import com.alltrails.cmty.saving.ui.SaveToListItem;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rs extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public byte i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;
    public final /* synthetic */ Object q;
    public Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs(n5o n5oVar, g60 g60Var, Function1 function1, Function2 function2, Function1 function3, Function1 function4, Continuation continuation) {
        super(2, continuation);
        this.o = n5oVar;
        this.p = g60Var;
        this.q = function1;
        this.r = function2;
        this.s = function3;
        this.t = function4;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.t;
        Object obj3 = this.s;
        Object obj4 = this.q;
        switch (b) {
            case 0:
                return new rs((diu) obj3, (ts) this.k, (SaveToListItem) this.m, (to6) obj4, (cu) obj2, continuation);
            case 1:
                return new rs((n5o) this.o, (g60) this.p, (Function1) obj4, (Function2) this.r, (Function1) obj3, (Function1) obj2, continuation);
            default:
                return new rs((p12) obj4, (tb60) this.r, (m700) obj3, (owm) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((rs) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0262  */
    /* JADX WARN: Code duplicated, block: B:102:0x0265  */
    /* JADX WARN: Code duplicated, block: B:105:0x027b  */
    /* JADX WARN: Code duplicated, block: B:107:0x027e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0291  */
    /* JADX WARN: Code duplicated, block: B:112:0x0295 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0297  */
    /* JADX WARN: Code duplicated, block: B:114:0x029b  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:149:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:152:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:154:0x03db  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e8 A[Catch: Exception -> 0x0132, TryCatch #3 {Exception -> 0x0132, blocks: (B:32:0x00e0, B:34:0x00e8, B:40:0x0121, B:37:0x011c, B:28:0x00ab), top: B:163:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:36:0x011b  */
    /* JADX WARN: Code duplicated, block: B:37:0x011c A[Catch: Exception -> 0x0132, TryCatch #3 {Exception -> 0x0132, blocks: (B:32:0x00e0, B:34:0x00e8, B:40:0x0121, B:37:0x011c, B:28:0x00ab), top: B:163:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0120  */
    /* JADX WARN: Code duplicated, block: B:40:0x0121 A[Catch: Exception -> 0x0132, TRY_LEAVE, TryCatch #3 {Exception -> 0x0132, blocks: (B:32:0x00e0, B:34:0x00e8, B:40:0x0121, B:37:0x011c, B:28:0x00ab), top: B:163:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0127  */
    /* JADX WARN: Code duplicated, block: B:49:0x0134  */
    /* JADX WARN: Code duplicated, block: B:53:0x0141  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:88:0x0227  */
    /* JADX WARN: Code duplicated, block: B:90:0x022d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0233  */
    /* JADX WARN: Code duplicated, block: B:93:0x023a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0258  */
    /* JADX WARN: Code duplicated, block: B:99:0x025d  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0093, code lost:
    
        if (r0.K(0, r24) == r12) goto L42;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs(p12 p12Var, tb60 tb60Var, m700 m700Var, owm owmVar, Continuation continuation) {
        super(2, continuation);
        this.q = p12Var;
        this.r = tb60Var;
        this.s = m700Var;
        this.t = owmVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs(diu diuVar, ts tsVar, SaveToListItem saveToListItem, to6 to6Var, cu cuVar, Continuation continuation) {
        super(2, continuation);
        this.s = diuVar;
        this.k = tsVar;
        this.m = saveToListItem;
        this.q = to6Var;
        this.t = cuVar;
    }
}
