package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class unf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public unf(uhl uhlVar, Function1 function1, j39 j39Var, Function1 function2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 12;
        this.l = uhlVar;
        this.j = function1;
        this.k = j39Var;
        this.m = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new unf(this.j, this.k, this.l, obj2, continuation, (byte) 0);
            case 1:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 1);
            case 2:
                return new unf(this.k, this.l, obj2, continuation, (byte) 2);
            case 3:
                return new unf(this.k, this.l, obj2, continuation, (byte) 3);
            case 4:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 4);
            case 5:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 5);
            case 6:
                return new unf(this.j, this.k, this.l, obj2, continuation, (byte) 6);
            case 7:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 7);
            case 8:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 8);
            case 9:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 9);
            case 10:
                return new unf(this.k, this.l, obj2, continuation, (byte) 10);
            case 11:
                return new unf((bl20) this.j, continuation, this.k, this.l, obj2, (byte) 11);
            case 12:
                return new unf((uhl) this.l, (Function1) this.j, (j39) this.k, (Function1) obj2, continuation);
            case 13:
                return new unf((ejd) this.j, (Function1) this.k, (uhl) this.l, (uhl) obj2, continuation, HttpConstants.CR);
            case 14:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 14);
            case 15:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 15);
            case 16:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 16);
            case 17:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 17);
            case 18:
                return new unf(this.j, this.k, this.l, obj2, continuation, (byte) 18);
            case 19:
                return new unf(this.j, this.k, this.l, obj2, continuation, (byte) 19);
            case 20:
                return new unf((aum) obj2, continuation);
            case 21:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 21);
            case 22:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 22);
            case 23:
                return new unf(this.j, this.k, this.l, obj2, continuation, (byte) 23);
            case 24:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new unf(this.j, this.k, this.l, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                unf unfVar = new unf((e6x) this.k, (ycd) this.l, continuation, (vge) obj2);
                unfVar.j = obj;
                return unfVar;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                unf unfVar2 = new unf(this.k, this.l, obj2, continuation, (byte) 27);
                unfVar2.j = obj;
                return unfVar2;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new unf((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 28);
            default:
                return new unf((bl20) this.j, continuation, this.k, this.l, obj2, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((unf) create((qcw) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((unf) create((qcw) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((unf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e3 A[Catch: all -> 0x02b2, TryCatch #1 {all -> 0x02b2, blocks: (B:107:0x02ac, B:117:0x02db, B:119:0x02e3, B:114:0x02cb, B:120:0x02ed, B:113:0x02c5), top: B:375:0x029c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r15v64 */
    /* JADX WARN: Type inference failed for: r15v65 */
    /* JADX WARN: Type inference failed for: r15v66 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v53, types: [d3s] */
    /* JADX WARN: Type inference failed for: r3v56, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v57, types: [d3s] */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x02d7 -> B:117:0x02db). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 2420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.unf.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ unf(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public unf(aum aumVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 20;
        this.m = aumVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public unf(e6x e6xVar, ycd ycdVar, Continuation continuation, vge vgeVar) {
        super(2, continuation);
        this.h = (byte) 26;
        this.k = e6xVar;
        this.l = ycdVar;
        this.m = vgeVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ unf(bl20 bl20Var, Continuation continuation, Object obj, Object obj2, Object obj3, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = bl20Var;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ unf(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ unf(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }
}
