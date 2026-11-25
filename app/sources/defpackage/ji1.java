package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ji1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ long k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji1(ijc ijcVar, long j, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 10;
        this.l = ijcVar;
        this.k = j;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                ji1 ji1Var = new ji1(this.k, obj2, continuation, (byte) 0);
                ji1Var.j = obj;
                return ji1Var;
            case 1:
                ji1 ji1Var2 = new ji1(this.k, obj2, continuation, (byte) 1);
                ji1Var2.j = obj;
                return ji1Var2;
            case 2:
                return new ji1(this.j, obj2, this.k, continuation, (byte) 2);
            case 3:
                ji1 ji1Var3 = new ji1(obj2, this.k, continuation, (byte) 3);
                ji1Var3.j = obj;
                return ji1Var3;
            case 4:
                ji1 ji1Var4 = new ji1(obj2, this.k, continuation, (byte) 4);
                ji1Var4.j = obj;
                return ji1Var4;
            case 5:
                ji1 ji1Var5 = new ji1(obj2, this.k, continuation, (byte) 5);
                ji1Var5.j = obj;
                return ji1Var5;
            case 6:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 6);
            case 7:
                ji1 ji1Var6 = new ji1(obj2, this.k, continuation, (byte) 7);
                ji1Var6.j = obj;
                return ji1Var6;
            case 8:
                ji1 ji1Var7 = new ji1(obj2, this.k, continuation, (byte) 8);
                ji1Var7.j = obj;
                return ji1Var7;
            case 9:
                return new ji1((idf) this.j, continuation, this.k, (String) obj2);
            case 10:
                ji1 ji1Var8 = new ji1((ijc) obj2, this.k, this.i, continuation);
                ji1Var8.j = obj;
                return ji1Var8;
            case 11:
                ji1 ji1Var9 = new ji1(obj2, this.k, continuation, (byte) 11);
                ji1Var9.j = obj;
                return ji1Var9;
            case 12:
                ji1 ji1Var10 = new ji1(obj2, this.k, continuation, (byte) 12);
                ji1Var10.j = obj;
                return ji1Var10;
            case 13:
                return new ji1((vyi) this.j, this.k, (String) obj2, continuation, HttpConstants.CR);
            case 14:
                ji1 ji1Var11 = new ji1(obj2, this.k, continuation, (byte) 14);
                ji1Var11.j = obj;
                return ji1Var11;
            case 15:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 15);
            case 16:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 16);
            case 17:
                return new ji1(this.k, this.j, obj2, continuation, (byte) 17);
            case 18:
                ji1 ji1Var12 = new ji1(this.k, obj2, continuation, (byte) 18);
                ji1Var12.j = obj;
                return ji1Var12;
            case 19:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 19);
            case 20:
                return new ji1(this.k, this.j, obj2, continuation, (byte) 20);
            case 21:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 21);
            case 22:
                return new ji1(this.j, obj2, this.k, continuation, (byte) 22);
            case 23:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 23);
            case 24:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ji1 ji1Var13 = new ji1(obj2, this.k, continuation, (byte) 26);
                ji1Var13.j = obj;
                return ji1Var13;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 28);
            default:
                return new ji1(this.j, this.k, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ji1) create((uz5) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ji1) create((uz5) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((ji1) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((ji1) create((lvw) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((ji1) create((fvp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((ji1) create((fs8) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ji1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:226:0x04a6, code lost:
    
        if (r1 == r0) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0634, code lost:
    
        if (r8.h(r6, r29) == r0) goto L292;
     */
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
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 2690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji1(long j, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = j;
        this.l = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji1(long j, Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = j;
        this.j = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji1(idf idfVar, Continuation continuation, long j, String str) {
        super(2, continuation);
        this.h = (byte) 9;
        this.j = idfVar;
        this.k = j;
        this.l = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji1(Object obj, long j, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = j;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji1(Object obj, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.k = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji1(Object obj, Object obj2, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.l = obj2;
        this.k = j;
    }
}
