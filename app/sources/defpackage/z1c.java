package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z1c extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z1c(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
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
                z1c z1cVar = new z1c((h50) this.k, (q3c) obj2, continuation, (byte) 0);
                z1cVar.j = obj;
                return z1cVar;
            case 1:
                return new z1c(this.j, continuation, this.k, obj2, (byte) 1);
            case 2:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 2);
            case 3:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 3);
            case 4:
                z1c z1cVar2 = new z1c((s2d) obj2, continuation, (byte) 4);
                z1cVar2.j = obj;
                return z1cVar2;
            case 5:
                return new z1c(this.j, continuation, this.k, obj2, (byte) 5);
            case 6:
                return new z1c((uad) obj2, continuation, (byte) 6);
            case 7:
                z1c z1cVar3 = new z1c((y3e) this.k, (w8) obj2, continuation, (byte) 7);
                z1cVar3.j = obj;
                return z1cVar3;
            case 8:
                z1c z1cVar4 = new z1c((add) obj2, continuation, (byte) 8);
                z1cVar4.k = ((sh4) obj).a;
                return z1cVar4;
            case 9:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 9);
            case 10:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 10);
            case 11:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 11);
            case 12:
                z1c z1cVar5 = new z1c((skd) obj2, continuation, (byte) 12);
                z1cVar5.j = obj;
                return z1cVar5;
            case 13:
                return new z1c((xme) this.j, (List) this.k, (pau) obj2, continuation, HttpConstants.CR);
            case 14:
                z1c z1cVar6 = new z1c((mze) this.k, (sq20) obj2, continuation, (byte) 14);
                z1cVar6.j = obj;
                return z1cVar6;
            case 15:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 15);
            case 16:
                return new z1c(this.j, continuation, this.k, obj2, (byte) 16);
            case 17:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 17);
            case 18:
                z1c z1cVar7 = new z1c((hkf) obj2, continuation, (byte) 18);
                z1cVar7.j = obj;
                return z1cVar7;
            case 19:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 19);
            case 20:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 20);
            case 21:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 21);
            case 22:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 22);
            case 23:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 23);
            case 24:
                z1c z1cVar8 = new z1c((a4i) this.k, (s3i) obj2, continuation, (byte) 24);
                z1cVar8.j = obj;
                return z1cVar8;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new z1c(this.j, this.k, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                z1c z1cVar9 = new z1c((i60) this.k, (uad) obj2, continuation, (byte) 27);
                z1cVar9.j = obj;
                return z1cVar9;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                z1c z1cVar10 = new z1c((kxi) this.k, (jri) obj2, continuation, (byte) 28);
                z1cVar10.j = obj;
                return z1cVar10;
            default:
                z1c z1cVar11 = new z1c((o0j) this.k, (String) obj2, continuation, (byte) 29);
                z1cVar11.j = obj;
                return z1cVar11;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((z1c) create((eez) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((z1c) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                Object obj3 = ((sh4) obj).a;
                z1c z1cVar = new z1c((add) this.l, (Continuation) obj2, (byte) 8);
                z1cVar.k = obj3;
                return z1cVar.invokeSuspend(Unit.a);
            case 9:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((z1c) create((zfa) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((z1c) create((k98) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((z1c) create((ybr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((z1c) create((f3r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((z1c) create((h0k) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((z1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:285:0x063e  */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01fe, code lost:
    
        if ((r3 instanceof defpackage.c3r) != false) goto L98;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v69 */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z1c.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z1c(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z1c(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z1c(Object obj, Continuation continuation, Object obj2, Object obj3, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }
}
