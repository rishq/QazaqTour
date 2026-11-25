package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r51 extends act implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r51(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                r51 r51Var = new r51((t51) obj2, continuation, (byte) 0);
                r51Var.j = obj;
                return r51Var;
            case 1:
                r51 r51Var2 = new r51((dni) obj2, continuation, (byte) 1);
                r51Var2.j = obj;
                return r51Var2;
            case 2:
                r51 r51Var3 = new r51((Function1) obj2, continuation, (byte) 2);
                r51Var3.j = obj;
                return r51Var3;
            default:
                r51 r51Var4 = new r51((ck00) obj2, continuation, (byte) 3);
                r51Var4.j = obj;
                return r51Var4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((r51) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((r51) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((r51) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((r51) create((plv) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0171  */
    /* JADX WARN: Code duplicated, block: B:80:0x0183 A[LOOP:1: B:76:0x016f->B:80:0x0183, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x013e -> B:69:0x0142). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r51.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
