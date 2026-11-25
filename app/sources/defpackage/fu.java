package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.trails.data.legacy.EvacuateLegacyTrailsToContentDatabaseWorker;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fu extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, Object obj, Object obj2, bl20 bl20Var, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = obj;
        this.n = obj2;
        this.o = bl20Var;
    }

    private final Object b(Object obj) {
        wsq wsqVar = (wsq) this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            ndy ndyVar = new ndy((to6) this.j, new a4r(wsqVar), (Function1) this.l, (Function1) this.m, (y3e) this.n, (Function1) this.o, null);
            this.i = true;
            if (bb20.j(wsqVar, ndyVar, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    private final Object e(Object obj) {
        uhl uhlVar = (uhl) this.o;
        uhl uhlVar2 = (uhl) this.n;
        l9z l9zVar = (l9z) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            if (l9zVar.b >= 1) {
                if (!((Boolean) uhlVar2.getValue()).booleanValue() && l9zVar.b == 1) {
                    uhlVar2.setValue(Boolean.TRUE);
                    long jM42getInitialDurationUwyO8pc = c2r.PhotoTour.m42getInitialDurationUwyO8pc();
                    this.i = true;
                    if (cn1.J(jM42getInitialDurationUwyO8pc, this) == vo6Var) {
                        return vo6Var;
                    }
                }
                uhlVar.setValue(Boolean.valueOf(l9zVar.d));
            }
            Function1 function1 = (Function1) this.m;
            Boolean bool = (Boolean) uhlVar.getValue();
            bool.booleanValue();
            function1.invoke(bool);
            return Unit.a;
        }
        if (!z) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        if (l9zVar.d) {
            ((Function1) this.k).invoke(chq.a);
            ((Function0) this.l).invoke();
        }
        uhlVar.setValue(Boolean.valueOf(l9zVar.d));
        Function1 function2 = (Function1) this.m;
        Boolean bool2 = (Boolean) uhlVar.getValue();
        bool2.booleanValue();
        function2.invoke(bool2);
        return Unit.a;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                return new fu((List) obj2, (iu) this.k, (SaveToListItem) this.m, continuation);
            case 1:
                return new fu(this.n, obj2, continuation, (byte) 1);
            case 2:
                fu fuVar = new fu((g1s) this.k, (zq1) this.l, (ycd) this.m, (ycd) this.n, (MapPageContext) obj2, continuation, (byte) 2);
                fuVar.j = obj;
                return fuVar;
            case 3:
                return new fu(this.j, this.k, this.l, this.m, this.n, obj2, continuation, (byte) 3);
            case 4:
                return new fu((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, this.m, this.n, (bl20) obj2, (byte) 4);
            case 5:
                return new fu((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, this.m, this.n, (bl20) obj2, (byte) 5);
            case 6:
                return new fu((laz) this.m, (xe7) this.n, (List) obj2, continuation);
            case 7:
                return new fu((EvacuateLegacyTrailsToContentDatabaseWorker) obj2, continuation);
            case 8:
                return new fu(this.j, this.k, this.l, this.m, this.n, obj2, continuation, (byte) 8);
            case 9:
                return new fu(this.j, (tfg) this.k, (List) obj2, (List) this.l, (List) this.m, this.n, continuation, (byte) 9);
            case 10:
                return new fu(this.j, (tfg) this.k, (List) obj2, (List) this.l, (List) this.m, this.n, continuation, (byte) 10);
            case 11:
                fu fuVar2 = new fu(this.n, obj2, continuation, (byte) 11);
                fuVar2.m = obj;
                return fuVar2;
            case 12:
                return new fu((List) obj2, (i7m) this.l, (laz) this.m, continuation);
            case 13:
                return new fu((wpn) this.j, (Function0) this.k, (Function1) this.l, (Function0) this.m, (y3e) this.n, (Function0) obj2, continuation, HttpConstants.CR);
            case 14:
                return new fu(this.n, obj2, continuation, (byte) 14);
            case 15:
                return new fu(this.j, this.k, this.l, this.m, this.n, obj2, continuation, (byte) 15);
            case 16:
                return new fu(this.j, this.k, this.l, this.m, this.n, obj2, continuation, (byte) 16);
            case 17:
                return new fu(this.j, this.k, this.l, this.m, this.n, obj2, continuation, (byte) 17);
            case 18:
                return new fu(this.n, obj2, continuation, (byte) 18);
            case 19:
                fu fuVar3 = new fu((wsq) this.k, (Function1) this.l, (Function1) this.m, (y3e) this.n, (Function1) obj2, continuation, (byte) 19);
                fuVar3.j = obj;
                return fuVar3;
            case 20:
                return new fu(this.j, this.k, this.l, this.m, this.n, obj2, continuation, (byte) 20);
            default:
                return new fu(this.j, this.k, this.l, this.m, this.n, obj2, continuation, (byte) 21);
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
        }
        return ((fu) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:385:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:387:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:388:0x0a55  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:388:0x0a55 -> B:389:0x0a57). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0141 -> B:65:0x0145). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 2702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(laz lazVar, xe7 xe7Var, List list, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 6;
        this.m = lazVar;
        this.n = xe7Var;
        this.o = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(EvacuateLegacyTrailsToContentDatabaseWorker evacuateLegacyTrailsToContentDatabaseWorker, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 7;
        this.o = evacuateLegacyTrailsToContentDatabaseWorker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu(Object obj, tfg tfgVar, List list, List list2, List list3, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = tfgVar;
        this.o = list;
        this.l = list2;
        this.m = list3;
        this.n = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
        this.n = obj5;
        this.o = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
        this.n = obj4;
        this.o = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.n = obj;
        this.o = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(List list, iu iuVar, SaveToListItem saveToListItem, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.o = list;
        this.k = iuVar;
        this.m = saveToListItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(List list, i7m i7mVar, laz lazVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 12;
        this.o = list;
        this.l = i7mVar;
        this.m = lazVar;
    }
}
