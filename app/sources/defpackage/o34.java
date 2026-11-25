package defpackage;

import android.content.Context;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o34 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public Object i;
    public boolean j;
    public Object k;
    public Object l;
    public Object m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o34(htn htnVar, Function1 function1, Function1 function2, Function0 function0, Function2 function3, Function0 function4, Function0 function5, Function0 function6, Context context, Continuation continuation) {
        super(2, continuation);
        this.k = htnVar;
        this.n = function1;
        this.l = function2;
        this.m = function0;
        this.o = function3;
        this.p = function4;
        this.q = function5;
        this.r = function6;
        this.i = context;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.r;
        Object obj3 = this.q;
        Object obj4 = this.p;
        Object obj5 = this.o;
        switch (b) {
            case 0:
                return new o34((Context) this.i, (Function1) this.n, (l8i) obj5, (dgn) obj4, (h4r) obj3, (h44) obj2, (uhl) this.l, (uhl) this.m, continuation);
            case 1:
                o34 o34Var = new o34((Pair) obj5, (xi50) obj4, (lvw) obj3, (Context) obj2, continuation);
                o34Var.n = obj;
                return o34Var;
            case 2:
                return new o34((un8) this.k, (k7i) this.l, (ycd) this.m, continuation, (ContentListFragment) this.i, (els) this.n, (els) obj5, (b8v) obj4, (els) obj3, (b8v) obj2);
            default:
                return new o34((htn) this.k, (Function1) this.n, (Function1) this.l, (Function0) this.m, (Function2) obj5, (Function0) obj4, (Function0) obj3, (Function0) obj2, (Context) this.i, continuation);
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
            case 2:
                break;
        }
        return ((o34) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:34:0x0107 A[LOOP:0: B:30:0x00ec->B:34:0x0107, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0126  */
    /* JADX WARN: Code duplicated, block: B:38:0x0128  */
    /* JADX WARN: Code duplicated, block: B:90:0x022b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0128 -> B:39:0x012b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o34.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o34(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, ContentListFragment contentListFragment, els elsVar, els elsVar2, b8v b8vVar, els elsVar3, b8v b8vVar2) {
        super(2, continuation);
        this.k = un8Var;
        this.l = k7iVar;
        this.m = ycdVar;
        this.i = contentListFragment;
        this.n = elsVar;
        this.o = elsVar2;
        this.p = b8vVar;
        this.q = elsVar3;
        this.r = b8vVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o34(Context context, Function1 function1, l8i l8iVar, dgn dgnVar, h4r h4rVar, h44 h44Var, uhl uhlVar, uhl uhlVar2, Continuation continuation) {
        super(2, continuation);
        this.i = context;
        this.n = function1;
        this.o = l8iVar;
        this.p = dgnVar;
        this.q = h4rVar;
        this.r = h44Var;
        this.l = uhlVar;
        this.m = uhlVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o34(Pair pair, xi50 xi50Var, lvw lvwVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.o = pair;
        this.p = xi50Var;
        this.q = lvwVar;
        this.r = context;
    }
}
