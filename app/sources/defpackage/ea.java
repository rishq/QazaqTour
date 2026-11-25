package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.NavigatorActivity;
import com.qazaqtour.qazaqtour.ui.navigator.a;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ea extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (r15.emit(defpackage.z2w.a, r14) == r1) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object b(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.j
            ok00 r0 = (defpackage.ok00) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r14.i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L1f
            if (r2 == r4) goto L1b
            if (r2 != r3) goto L15
            defpackage.hzg.W(r15)
            goto L5e
        L15:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            return r5
        L1b:
            defpackage.hzg.W(r15)
            goto L38
        L1f:
            defpackage.hzg.W(r15)
            dl r15 = r0.d
            long r6 = r0.g
            r14.i = r4
            java.lang.Object r2 = r15.k
            io6 r2 = (defpackage.io6) r2
            sk00 r4 = new sk00
            r4.<init>(r15, r6, r5)
            java.lang.Object r15 = defpackage.ln1.K0(r2, r4, r14)
            if (r15 != r1) goto L38
            goto L5d
        L38:
            r6 = r15
            qk00 r6 = (defpackage.qk00) r6
            if (r6 != 0) goto L61
            tfj r7 = r0.f
            long r4 = r0.c
            java.lang.String r15 = "Unable to load trail share data for trailRemoteId: "
            java.lang.String r9 = defpackage.d6e.i(r4, r15)
            r12 = 0
            r13 = 28
            java.lang.String r8 = "TrailShareViewModel"
            r10 = 0
            r11 = 0
            defpackage.tfj.k(r7, r8, r9, r10, r11, r12, r13)
            m4w r15 = r0.k
            r14.i = r3
            z2w r0 = defpackage.z2w.a
            java.lang.Object r14 = r15.emit(r0, r14)
            if (r14 != r1) goto L5e
        L5d:
            return r1
        L5e:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        L61:
            e6x r14 = r0.i
            zj00 r11 = r0.h
            r12 = 63
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            qk00 r15 = defpackage.qk00.a(r6, r7, r8, r9, r10, r11, r12)
            r14.getClass()
            r14.m(r5, r15)
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea.b(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (r6.s(r5) == r1) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object e(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.j
            uw00 r0 = (defpackage.uw00) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r5.i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1f
            if (r2 == r4) goto L1b
            if (r2 != r3) goto L14
            defpackage.hzg.W(r6)
            goto L3a
        L14:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L1b:
            defpackage.hzg.W(r6)
            goto L2f
        L1f:
            defpackage.hzg.W(r6)
            sm3 r6 = r0.t
            r5.i = r4
            gw00 r2 = defpackage.gw00.a
            java.lang.Object r6 = r6.send(r2, r5)
            if (r6 != r1) goto L2f
            goto L39
        L2f:
            euw r6 = r0.f
            r5.i = r3
            java.lang.Object r5 = r6.s(r5)
            if (r5 != r1) goto L3a
        L39:
            return r1
        L3a:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea.e(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = 2;
        switch (this.h) {
            case 0:
                return new ea((fa) this.j, continuation, (byte) 0);
            case 1:
                return new ea((ks) this.j, continuation, (byte) 1);
            case 2:
                return new ea((bw4) this.j, continuation, b);
            case 3:
                return new ea((ka7) this.j, continuation, (byte) 3);
            case 4:
                return new ea((ekb) this.j, continuation, (byte) 4);
            case 5:
                return new ea((mfc) this.j, continuation, (byte) 5);
            case 6:
                ea eaVar = new ea(b, continuation);
                eaVar.j = obj;
                return eaVar;
            case 7:
                return new ea((s2d) this.j, continuation, (byte) 7);
            case 8:
                return new ea((b9e) this.j, continuation, (byte) 8);
            case 9:
                return new ea((vge) this.j, continuation, (byte) 9);
            case 10:
                return new ea((gvi) this.j, continuation, (byte) 10);
            case 11:
                return new ea((u8j) this.j, continuation, (byte) 11);
            case 12:
                return new ea((qaj) this.j, continuation, (byte) 12);
            case 13:
                return new ea((znj) this.j, continuation, HttpConstants.CR);
            case 14:
                return new ea((NavigatorActivity) this.j, continuation, (byte) 14);
            case 15:
                return new ea((a) this.j, continuation, (byte) 15);
            case 16:
                return new ea((x8p) this.j, continuation, (byte) 16);
            case 17:
                return new ea((ov9) this.j, continuation, (byte) 17);
            case 18:
                return new ea((j4r) this.j, continuation, (byte) 18);
            case 19:
                return new ea((b9s) this.j, continuation, (byte) 19);
            case 20:
                return new ea((hb1) this.j, continuation, (byte) 20);
            case 21:
                return new ea((blv) this.j, continuation, (byte) 21);
            case 22:
                return new ea((y0x) this.j, continuation, (byte) 22);
            case 23:
                return new ea((ixx) this.j, continuation, (byte) 23);
            case 24:
                return new ea((pcz) this.j, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new ea((odz) this.j, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ea((w200) this.j, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new ea((ok00) this.j, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new ea((uw00) this.j, continuation, (byte) 28);
            default:
                return new ea((i710) this.j, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((ea) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ea) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ea) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:307:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:309:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:312:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:314:0x05e4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v106, types: [i710] */
    /* JADX WARN: Type inference failed for: r0v108, types: [rt60] */
    /* JADX WARN: Type inference failed for: r0v13, types: [bl20, ka7] */
    /* JADX WARN: Type inference failed for: r0v20, types: [add, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [rf2] */
    /* JADX WARN: Type inference failed for: r0v31, types: [yvx] */
    /* JADX WARN: Type inference failed for: r0v34, types: [gvi] */
    /* JADX WARN: Type inference failed for: r0v38, types: [ywe] */
    /* JADX WARN: Type inference failed for: r0v54, types: [tnl] */
    /* JADX WARN: Type inference failed for: r0v59, types: [r7s] */
    /* JADX WARN: Type inference failed for: r0v65, types: [ov9] */
    /* JADX WARN: Type inference failed for: r0v70, types: [j4r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v84, types: [hb1] */
    /* JADX WARN: Type inference failed for: r0v97, types: [odz] */
    /* JADX WARN: Type inference failed for: r1v0, types: [ea, kotlin.coroutines.Continuation, lwx, yk6] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v102, types: [pcz] */
    /* JADX WARN: Type inference failed for: r2v18, types: [j6b] */
    /* JADX WARN: Type inference failed for: r2v22, types: [ov9] */
    /* JADX WARN: Type inference failed for: r2v52, types: [j6b] */
    /* JADX WARN: Type inference failed for: r2v59, types: [qaj] */
    /* JADX WARN: Type inference failed for: r2v66, types: [jh4, oh4] */
    /* JADX WARN: Type inference failed for: r2v84, types: [hgc] */
    /* JADX WARN: Type inference failed for: r2v89, types: [zt9] */
    /* JADX WARN: Type inference failed for: r2v9, types: [ks] */
    /* JADX WARN: Type inference failed for: r4v16, types: [dg10] */
    /* JADX WARN: Type inference failed for: r4v2, types: [en2] */
    /* JADX WARN: Type inference failed for: r4v22, types: [dg10] */
    /* JADX WARN: Type inference failed for: r4v49, types: [hgc] */
    /* JADX WARN: Type inference failed for: r4v56, types: [j6b] */
    /* JADX WARN: Type inference failed for: r4v77, types: [sm3] */
    /* JADX WARN: Type inference failed for: r4v84, types: [i3m] */
    /* JADX WARN: Type inference failed for: r5v23, types: [java.lang.Object, ybp] */
    /* JADX WARN: Type inference failed for: r6v29, types: [hbr] */
    /* JADX WARN: Type inference failed for: r6v3, types: [xs4] */
    /* JADX WARN: Type inference failed for: r6v44, types: [ycd] */
    /* JADX WARN: Type inference failed for: r7v10, types: [lal] */
    /* JADX WARN: Type inference failed for: r7v35, types: [hgc] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:313:0x05e2 -> B:307:0x05d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:315:0x05ff -> B:318:0x0603). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 2840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea(int i, Continuation continuation) {
        super(i, continuation);
        this.h = (byte) 6;
    }
}
