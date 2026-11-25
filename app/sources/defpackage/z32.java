package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z32 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ long j;
    public /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z32(long j, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = j;
        this.k = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new z32(this.k, this.j, continuation, (byte) 0);
            case 1:
                return new z32(this.k, this.j, continuation, (byte) 1);
            case 2:
                z32 z32Var = new z32(this.j, continuation);
                z32Var.k = obj;
                return z32Var;
            case 3:
                return new z32(this.k, this.j, continuation, (byte) 3);
            case 4:
                return new z32(this.k, this.j, continuation, (byte) 4);
            case 5:
                return new z32(this.k, this.j, continuation, (byte) 5);
            case 6:
                return new z32(this.k, this.j, continuation, (byte) 6);
            case 7:
                return new z32(this.k, this.j, continuation, (byte) 7);
            case 8:
                return new z32(this.j, this.k, continuation, (byte) 8);
            case 9:
                return new z32(this.k, this.j, continuation, (byte) 9);
            case 10:
                return new z32(this.j, this.k, continuation, (byte) 10);
            case 11:
                return new z32(this.k, this.j, continuation, (byte) 11);
            case 12:
                return new z32(this.k, this.j, continuation, (byte) 12);
            case 13:
                return new z32(this.j, (gt20) this.k, continuation, HttpConstants.CR);
            default:
                return new z32(this.k, this.j, continuation, (byte) 14);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((z32) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((z32) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:311:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:314:0x05eb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:315:0x05f3 -> B:311:0x05d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 1804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z32.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z32(long j, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z32(Object obj, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = j;
    }
}
