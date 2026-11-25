package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t36 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t36(re6 re6Var, nzi nziVar, boolean z, goi goiVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.j = re6Var;
        this.k = nziVar;
        this.i = z;
        this.l = goiVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new t36((ycd) this.j, continuation, (pl40) this.k, (tuc) obj2);
            case 1:
                return new t36((re6) this.j, (nzi) this.k, this.i, (goi) obj2, continuation);
            case 2:
                return new t36(this.k, obj2, continuation, (byte) 2);
            case 3:
                return new t36(this.j, this.k, obj2, continuation, (byte) 3);
            case 4:
                t36 t36Var = new t36((ka7) obj2, continuation, (byte) 4);
                t36Var.k = obj;
                return t36Var;
            case 5:
                return new t36(this.j, this.k, obj2, continuation, (byte) 5);
            case 6:
                return new t36(this.j, this.k, obj2, continuation, (byte) 6);
            case 7:
                t36 t36Var2 = new t36(this.k, obj2, continuation, (byte) 7);
                t36Var2.j = obj;
                return t36Var2;
            case 8:
                t36 t36Var3 = new t36(this.k, obj2, continuation, (byte) 8);
                t36Var3.j = obj;
                return t36Var3;
            case 9:
                return new t36(this.j, this.k, obj2, continuation, (byte) 9);
            case 10:
                return new t36(this.j, this.k, obj2, continuation, (byte) 10);
            case 11:
                t36 t36Var4 = new t36(this.k, obj2, continuation, (byte) 11);
                t36Var4.j = obj;
                return t36Var4;
            case 12:
                t36 t36Var5 = new t36(this.k, obj2, continuation, (byte) 12);
                t36Var5.j = obj;
                return t36Var5;
            case 13:
                t36 t36Var6 = new t36((ca8) this.k, (Function2) obj2, continuation, HttpConstants.CR);
                t36Var6.j = obj;
                return t36Var6;
            case 14:
                t36 t36Var7 = new t36((ed8) obj2, continuation, (byte) 14);
                t36Var7.k = obj;
                return t36Var7;
            case 15:
                t36 t36Var8 = new t36(this.k, obj2, continuation, (byte) 15);
                t36Var8.j = obj;
                return t36Var8;
            case 16:
                return new t36(this.j, this.k, obj2, continuation, (byte) 16);
            case 17:
                t36 t36Var9 = new t36(this.k, obj2, continuation, (byte) 17);
                t36Var9.j = obj;
                return t36Var9;
            case 18:
                return new t36(this.j, this.k, obj2, continuation, (byte) 18);
            case 19:
                t36 t36Var10 = new t36(this.k, obj2, continuation, (byte) 19);
                t36Var10.j = obj;
                return t36Var10;
            case 20:
                t36 t36Var11 = new t36(this.k, obj2, continuation, (byte) 20);
                t36Var11.j = obj;
                return t36Var11;
            case 21:
                t36 t36Var12 = new t36(this.j, this.k, obj2, continuation, (byte) 21);
                t36Var12.i = ((Boolean) obj).booleanValue();
                return t36Var12;
            case 22:
                return new t36(this.j, this.k, obj2, continuation, (byte) 22);
            case 23:
                t36 t36Var13 = new t36((w07) obj2, continuation, (byte) 23);
                t36Var13.k = obj;
                return t36Var13;
            case 24:
                return new t36(this.j, this.k, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new t36(this.j, this.k, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new t36((nbb) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                t36 t36Var14 = new t36(this.k, obj2, continuation, (byte) 27);
                t36Var14.j = obj;
                return t36Var14;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new t36(this.j, this.k, obj2, continuation, (byte) 28);
            default:
                t36 t36Var15 = new t36(this.k, obj2, continuation, (byte) 29);
                t36Var15.j = obj;
                return t36Var15;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((t36) create((fs8) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((t36) create((pbt) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((t36) create((er9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((t36) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((t36) create((quq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((t36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((t36) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:215:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:218:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:225:0x04d3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:214:0x04a9 -> B:210:0x048b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 2750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t36.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t36(ycd ycdVar, Continuation continuation, pl40 pl40Var, tuc tucVar) {
        super(2, continuation);
        this.h = (byte) 0;
        this.j = ycdVar;
        this.k = pl40Var;
        this.l = tucVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t36(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t36(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t36(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
    }
}
