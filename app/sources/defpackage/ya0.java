package defpackage;

import android.location.Location;
import io.netty.handler.codec.http.HttpConstants;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ya0 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ya0(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                ya0 ya0Var = new ya0(obj2, continuation, (byte) 0);
                ya0Var.i = obj;
                return ya0Var;
            case 1:
                return new ya0((va0) this.i, (z930) obj2, continuation, (byte) 1);
            case 2:
                ya0 ya0Var2 = new ya0(obj2, continuation, (byte) 2);
                ya0Var2.i = obj;
                return ya0Var2;
            case 3:
                ya0 ya0Var3 = new ya0(continuation, (b4e) obj2, (byte) 3);
                ya0Var3.i = obj;
                return ya0Var3;
            case 4:
                return new ya0((yp8) this.i, (uhl) obj2, continuation, (byte) 4);
            case 5:
                ya0 ya0Var4 = new ya0(obj2, continuation, (byte) 5);
                ya0Var4.i = obj;
                return ya0Var4;
            case 6:
                ya0 ya0Var5 = new ya0(obj2, continuation, (byte) 6);
                ya0Var5.i = obj;
                return ya0Var5;
            case 7:
                ya0 ya0Var6 = new ya0(obj2, continuation, (byte) 7);
                ya0Var6.i = obj;
                return ya0Var6;
            case 8:
                ya0 ya0Var7 = new ya0(obj2, continuation, (byte) 8);
                ya0Var7.i = obj;
                return ya0Var7;
            case 9:
                ya0 ya0Var8 = new ya0(obj2, continuation, (byte) 9);
                ya0Var8.i = obj;
                return ya0Var8;
            case 10:
                ya0 ya0Var9 = new ya0(obj2, continuation, (byte) 10);
                ya0Var9.i = obj;
                return ya0Var9;
            case 11:
                ya0 ya0Var10 = new ya0(obj2, continuation, (byte) 11);
                ya0Var10.i = obj;
                return ya0Var10;
            case 12:
                ya0 ya0Var11 = new ya0(continuation, (b4e) obj2, (byte) 12);
                ya0Var11.i = obj;
                return ya0Var11;
            default:
                return new ya0((OutputStream) this.i, (ct10) obj2, continuation, HttpConstants.CR);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ya0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ya0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ya0) create((rm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ya0) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ya0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ya0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ya0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ya0) create((jri) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((ya0) create((nvi) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((ya0) create((Location) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((ya0) create((Boolean) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((ya0) create((nsy) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((ya0) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ya0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x029b, code lost:
    
        if (r0.hasTransport(0) == false) goto L130;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ya0(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ya0(Continuation continuation, b4e b4eVar, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = b4eVar;
    }
}
