package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f4k extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4k(g4k g4kVar, w23 w23Var, boolean z, Continuation continuation) {
        super(1, continuation);
        this.h = (byte) 0;
        this.j = g4kVar;
        this.k = w23Var;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.k;
        switch (b) {
            case 0:
                return new f4k((g4k) this.j, (w23) obj, this.i, continuation);
            case 1:
                return new f4k(this.j, obj, continuation, (byte) 1);
            case 2:
                return new f4k(this.j, obj, continuation, (byte) 2);
            case 3:
                return new f4k(this.j, obj, continuation, (byte) 3);
            case 4:
                return new f4k(this.j, obj, continuation, (byte) 4);
            case 5:
                return new f4k(this.j, obj, continuation, (byte) 5);
            case 6:
                return new f4k(this.j, obj, continuation, (byte) 6);
            case 7:
                return new f4k(this.j, obj, continuation, (byte) 7);
            case 8:
                return new f4k(this.j, obj, continuation, (byte) 8);
            case 9:
                return new f4k(this.j, obj, continuation, (byte) 9);
            case 10:
                return new f4k(this.j, obj, continuation, (byte) 10);
            case 11:
                return new f4k(this.j, obj, continuation, (byte) 11);
            case 12:
                return new f4k(this.j, obj, continuation, (byte) 12);
            case 13:
                return new f4k((i4s) this.j, (Integer) obj, continuation, HttpConstants.CR);
            case 14:
                return new f4k((szs) obj, continuation);
            case 15:
                return new f4k(this.j, obj, continuation, (byte) 15);
            case 16:
                return new f4k(this.j, obj, continuation, (byte) 16);
            case 17:
                return new f4k(this.j, obj, continuation, (byte) 17);
            case 18:
                return new f4k(this.j, obj, continuation, (byte) 18);
            case 19:
                return new f4k(this.j, obj, continuation, (byte) 19);
            case 20:
                return new f4k(this.j, obj, continuation, (byte) 20);
            case 21:
                return new f4k(this.j, obj, continuation, (byte) 21);
            case 22:
                return new f4k(this.j, obj, continuation, (byte) 22);
            case 23:
                return new f4k(this.j, obj, continuation, (byte) 23);
            case 24:
                return new f4k(this.j, obj, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new f4k(this.j, obj, continuation, (byte) 25);
            default:
                return new f4k(this.j, obj, continuation, (byte) 26);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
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
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                break;
        }
        return ((f4k) create(continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:158:0x031f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0323  */
    /* JADX WARN: Code duplicated, block: B:161:0x033b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0343  */
    /* JADX WARN: Code duplicated, block: B:168:0x035b A[Catch: all -> 0x0373, TryCatch #1 {, blocks: (B:166:0x0350, B:168:0x035b, B:169:0x0360), top: B:383:0x0350 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0376  */
    /* JADX WARN: Code duplicated, block: B:177:0x037a  */
    /* JADX WARN: Code duplicated, block: B:185:0x03af  */
    /* JADX WARN: Code duplicated, block: B:381:0x0305 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:383:0x0350 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x0387 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x0339 -> B:162:0x033d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 2018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f4k.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4k(szs szsVar, Continuation continuation) {
        super(1, continuation);
        this.h = (byte) 14;
        this.k = szsVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f4k(Object obj, Object obj2, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }
}
