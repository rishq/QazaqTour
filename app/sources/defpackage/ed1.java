package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ed1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ed1(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                ed1 ed1Var = new ed1((pp00) this.k, (uhl) obj2, continuation, (byte) 0);
                ed1Var.j = obj;
                return ed1Var;
            case 1:
                return new ed1((pk2) this.j, (String) this.k, (String) obj2, continuation, (byte) 1);
            case 2:
                ed1 ed1Var2 = new ed1((add) this.k, (gh4) obj2, continuation, (byte) 2);
                ed1Var2.j = obj;
                return ed1Var2;
            case 3:
                return new ed1((im8) this.j, (fil) this.k, (Function2) obj2, continuation, (byte) 3);
            case 4:
                ed1 ed1Var3 = new ed1((nq8) this.k, (Function2) obj2, continuation, (byte) 4);
                ed1Var3.j = obj;
                return ed1Var3;
            case 5:
                return new ed1((nq8) this.j, (fil) this.k, (Function2) obj2, continuation, (byte) 5);
            case 6:
                return new ed1((ggc[]) this.j, (j6b) this.k, (um2) obj2, continuation, (byte) 6);
            case 7:
                ed1 ed1Var4 = new ed1((y3e) this.k, (add) obj2, continuation, (byte) 7);
                ed1Var4.j = obj;
                return ed1Var4;
            case 8:
                return new ed1((sm3) obj2, continuation);
            case 9:
                return new ed1((l8i) this.j, (jhk) this.k, (String) obj2, continuation, (byte) 9);
            case 10:
                ed1 ed1Var5 = new ed1((ycd) this.k, (ihn) obj2, continuation, (byte) 10);
                ed1Var5.j = obj;
                return ed1Var5;
            case 11:
                ed1 ed1Var6 = new ed1((w5x) this.k, (hb1) obj2, continuation, (byte) 11);
                ed1Var6.j = obj;
                return ed1Var6;
            case 12:
                return new ed1((c9j) this.j, (String) this.k, (Map) obj2, continuation, (byte) 12);
            case 13:
                return new ed1((bly) this.j, (a4r) this.k, (ssq) obj2, continuation, HttpConstants.CR);
            case 14:
                return new ed1((m930) this.j, (ct10) this.k, (em2) obj2, continuation, (byte) 14);
            case 15:
                return new ed1((l8i) this.j, (ycd) this.k, (c9j) obj2, continuation, (byte) 15);
            default:
                return new ed1((p410) this.j, (t930) this.k, (t4o) obj2, continuation, (byte) 16);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ed1) create((ybr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ed1) create((xyu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ed1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x028a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0294 A[Catch: all -> 0x0267, TryCatch #1 {all -> 0x0267, blocks: (B:110:0x0263, B:120:0x028c, B:122:0x0294, B:123:0x02a1, B:130:0x02b1, B:117:0x027e, B:132:0x02b4, B:135:0x02ba, B:136:0x02bb, B:137:0x02bc, B:116:0x0278, B:124:0x02a2, B:126:0x02a8), top: B:238:0x0257, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02a8 A[Catch: all -> 0x02b8, TRY_LEAVE, TryCatch #2 {, blocks: (B:124:0x02a2, B:126:0x02a8), top: B:239:0x02a2, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02b4 A[Catch: all -> 0x0267, TryCatch #1 {all -> 0x0267, blocks: (B:110:0x0263, B:120:0x028c, B:122:0x0294, B:123:0x02a1, B:130:0x02b1, B:117:0x027e, B:132:0x02b4, B:135:0x02ba, B:136:0x02bb, B:137:0x02bc, B:116:0x0278, B:124:0x02a2, B:126:0x02a8), top: B:238:0x0257, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x02a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:126:0x02a8, B:129:0x02b0], limit reached: 281 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x0288 -> B:120:0x028c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed1(sm3 sm3Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 8;
        this.l = sm3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ed1(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }
}
