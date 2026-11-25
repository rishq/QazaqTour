package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.textclassifier.TextClassifier;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yz0 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz0(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r2.F6(r1, r0, r9) == r8) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0155, code lost:
    
        if (r2.D6(r3, r10, r0, r6, r9) == r8) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x015f, code lost:
    
        if (r2.B6(r1, r10, r0, r9) == r8) goto L97;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object b(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.b(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (defpackage.gbv.q0(r9, r10, r14) == r11) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b9, code lost:
    
        if (defpackage.cn3.r(r1, r7, r2, r5, r14, 4) == r11) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00bb, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object e(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.m
            pp00 r0 = (defpackage.pp00) r0
            java.lang.Object r1 = r14.l
            r10 = r1
            nuu r10 = (defpackage.nuu) r10
            java.lang.Object r1 = r14.k
            r9 = r1
            gbv r9 = (defpackage.gbv) r9
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r14.i
            r2 = 0
            r3 = 2
            r5 = 1
            if (r1 == 0) goto L27
            if (r1 == r5) goto L22
            if (r1 != r3) goto L1c
            goto L22
        L1c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r2
        L22:
            defpackage.hzg.W(r15)
            goto Lbc
        L27:
            defpackage.hzg.W(r15)
            java.lang.Object r1 = r14.j
            r8 = r1
            to6 r8 = (defpackage.to6) r8
            uhl r1 = r9.e
            nqw r1 = (defpackage.nqw) r1
            java.lang.Object r1 = r1.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.f(r1, r10)
            if (r1 != 0) goto L47
            r14.i = r5
            java.lang.Object r0 = defpackage.gbv.q0(r9, r10, r14)
            if (r0 != r11) goto Lbc
            goto Lbb
        L47:
            long r5 = r0.g()
            r12 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = r5 / r12
            uhl r0 = r0.d
            nqw r0 = (defpackage.nqw) r0
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.f(r0, r10)
            if (r0 == 0) goto L77
            java.lang.Float r0 = new java.lang.Float
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1)
            float r7 = r9.s0()
            float r1 = r1 - r7
            float r5 = (float) r5
            float r1 = r1 * r5
            int r1 = (int) r1
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r1)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r5)
            goto L8e
        L77:
            java.lang.Float r0 = new java.lang.Float
            r1 = 0
            r0.<init>(r1)
            float r1 = r9.s0()
            float r5 = (float) r5
            float r1 = r1 * r5
            int r1 = (int) r1
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r1)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r5)
        L8e:
            java.lang.Object r0 = r1.b
            java.lang.Number r0 = (java.lang.Number) r0
            float r7 = r0.floatValue()
            java.lang.Object r0 = r1.c
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            float r1 = r9.s0()
            r5 = 0
            r6 = 6
            j210 r2 = defpackage.uq50.o0(r0, r5, r2, r6)
            wrh r5 = new wrh
            r6 = 2
            r5.<init>(r6, r7, r8, r9, r10)
            r14.i = r3
            r3 = r5
            r5 = 4
            r4 = r14
            r0 = r1
            r1 = r7
            java.lang.Object r0 = defpackage.cn3.r(r0, r1, r2, r3, r4, r5)
            if (r0 != r11) goto Lbc
        Lbb:
            return r11
        Lbc:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.e(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        if (defpackage.gbv.q0(r1, r0, r14) == r2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        if (defpackage.cn3.r(r8, 0.0f, r10, r11, r14, 4) == r2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006d, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.l
            nml r0 = (defpackage.nml) r0
            java.lang.Object r1 = r14.k
            gbv r1 = (defpackage.gbv) r1
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r14.i
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L20
            if (r3 == r6) goto L1c
            if (r3 != r5) goto L16
            goto L1c
        L16:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            return r4
        L1c:
            defpackage.hzg.W(r15)
            goto L6e
        L20:
            defpackage.hzg.W(r15)
            java.lang.Object r15 = r14.j
            to6 r15 = (defpackage.to6) r15
            uhl r3 = r1.e
            nqw r3 = (defpackage.nqw) r3
            java.lang.Object r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.Intrinsics.f(r3, r0)
            if (r3 != 0) goto L3e
            r14.i = r6
            java.lang.Object r14 = defpackage.gbv.q0(r1, r0, r14)
            if (r14 != r2) goto L6e
            goto L6d
        L3e:
            java.lang.Object r3 = r14.m
            pp00 r3 = (defpackage.pp00) r3
            long r6 = r3.g()
            r8 = 1000000(0xf4240, double:4.940656E-318)
            long r6 = r6 / r8
            float r8 = r1.s0()
            float r3 = r1.s0()
            float r6 = (float) r6
            float r3 = r3 * r6
            int r3 = (int) r3
            r6 = 0
            r7 = 6
            j210 r10 = defpackage.uq50.o0(r3, r6, r4, r7)
            psi r11 = new psi
            r3 = 8
            r11.<init>(r15, r1, r0, r3)
            r14.i = r5
            r9 = 0
            r13 = 4
            r12 = r14
            java.lang.Object r14 = defpackage.cn3.r(r8, r9, r10, r11, r12, r13)
            if (r14 != r2) goto L6e
        L6d:
            return r2
        L6e:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.f(java.lang.Object):java.lang.Object");
    }

    private final Object g(Object obj) {
        b40 map;
        h40 h40Var;
        dsm dsmVar;
        dsm dsmVar2 = (dsm) this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        if (b != 0) {
            if (b == 1) {
                h40 h40Var2 = (h40) this.k;
                dsm dsmVar3 = (dsm) this.j;
                hzg.W(obj);
                h40Var = h40Var2;
                dsmVar2 = dsmVar3;
            } else {
                if (b != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dsmVar = (dsm) this.j;
                hzg.W(obj);
            }
            dsmVar.h.B6(kzl.b);
            return Unit.a;
        }
        hzg.W(obj);
        bf20 bf20Var = dsmVar2.h.U1;
        if (bf20Var != null && (map = bf20Var.getMap()) != null) {
            MapIdentifier mapIdentifier = (MapIdentifier) this.m;
            dsmVar2.h.B6(new yzl(true));
            h40 h40VarD = a5i.d(map);
            Long mapRemoteId = mapIdentifier.getMapRemoteId();
            if (mapRemoteId != null) {
                h40VarD = h40.a(h40VarD, mapRemoteId.longValue());
            }
            lzv lzvVar = dsmVar2.t;
            this.j = dsmVar2;
            this.k = h40VarD;
            this.i = (byte) 1;
            Object objA = ((ozv) lzvVar).a(h40VarD, this);
            if (objA != vo6Var) {
                h40Var = h40VarD;
                obj = objA;
            }
            return vo6Var;
        }
        return Unit.a;
        kzv kzvVar = (kzv) obj;
        if (Intrinsics.f(kzvVar, jzv.a)) {
            dsmVar2.h.B6(new yzl(false));
        } else {
            if (Intrinsics.f(kzvVar, izv.a)) {
                dsmVar2.h.B6(new yzl(false));
                a aVar = dsmVar2.h;
                this.j = dsmVar2;
                this.k = null;
                this.i = (byte) 2;
                if (aVar.j.b(h40Var, this) != vo6Var) {
                    dsmVar = dsmVar2;
                    dsmVar.h.B6(kzl.b);
                }
                return vo6Var;
            }
            if (!Intrinsics.f(kzvVar, hzv.a)) {
                k530.a();
                return null;
            }
            dsmVar2.h.B6(new yzl(false));
        }
        return Unit.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
    
        if (r0.g(r9) == r2) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object h(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.l
            ipo r0 = (defpackage.ipo) r0
            java.lang.Object r1 = r9.k
            to6 r1 = (defpackage.to6) r1
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r9.i
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L27
            if (r3 == r5) goto L1f
            if (r3 != r4) goto L19
            defpackage.hzg.W(r10)
            goto L5c
        L19:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r6
        L1f:
            java.lang.Object r0 = r9.j
            et8 r0 = (defpackage.et8) r0
            defpackage.hzg.W(r10)
            goto L4f
        L27:
            defpackage.hzg.W(r10)
            xko r10 = new xko
            java.lang.Object r3 = r9.m
            jmo r3 = (defpackage.jmo) r3
            r10.<init>(r0, r3, r6, r4)
            r3 = 3
            et8 r10 = defpackage.ln1.i(r1, r6, r10, r3)
            rno r7 = new rno
            r8 = 0
            r7.<init>(r8, r0, r6)
            et8 r0 = defpackage.ln1.i(r1, r6, r7, r3)
            r9.k = r6
            r9.j = r0
            r9.i = r5
            java.lang.Object r10 = r10.s(r9)
            if (r10 != r2) goto L4f
            goto L5b
        L4f:
            r9.k = r6
            r9.j = r6
            r9.i = r4
            java.lang.Object r9 = r0.g(r9)
            if (r9 != r2) goto L5c
        L5b:
            return r2
        L5c:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.h(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0063, code lost:
    
        if (r1.emit(r3, r6) == r0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object j(java.lang.Object r7) {
        /*
            r6 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r6.i
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L27
            if (r1 == r3) goto L17
            if (r1 != r2) goto L11
            defpackage.hzg.W(r7)
            goto L66
        L11:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r4
        L17:
            java.lang.Object r1 = r6.k
            add r1 = (defpackage.add) r1
            java.lang.Object r3 = r6.j
            oil r3 = (defpackage.oil) r3
            java.lang.Object r5 = r6.l
            tto r5 = (defpackage.tto) r5
            defpackage.hzg.W(r7)
            goto L47
        L27:
            defpackage.hzg.W(r7)
            java.lang.Object r7 = r6.l
            r1 = r7
            add r1 = (defpackage.add) r1
            java.lang.Object r7 = r6.m
            sto r7 = (defpackage.sto) r7
            tto r5 = r7.l
            oil r7 = r5.a
            r6.l = r5
            r6.j = r7
            r6.k = r1
            r6.i = r3
            java.lang.Object r3 = r7.a(r6)
            if (r3 != r0) goto L46
            goto L65
        L46:
            r3 = r7
        L47:
            wto r7 = r5.b     // Catch: java.lang.Throwable -> L69
            vge r7 = r7.m     // Catch: java.lang.Throwable -> L69
            e1j r7 = r7.I()     // Catch: java.lang.Throwable -> L69
            r3.c(r4)
            oso r3 = new oso
            r3.<init>(r7, r4)
            r6.l = r4
            r6.j = r4
            r6.k = r4
            r6.i = r2
            java.lang.Object r6 = r1.emit(r3, r6)
            if (r6 != r0) goto L66
        L65:
            return r0
        L66:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L69:
            r6 = move-exception
            r3.c(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.j(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00db, please report this as an issue */
    private final Object k(Object obj) {
        Object objJ;
        q4q q4qVar;
        q4q q4qVar2;
        Object value;
        q4q q4qVar3;
        Object obj2;
        g5q g5qVar;
        Throwable thB;
        boolean zBooleanValue;
        g5q g5qVar2 = (g5q) this.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        if (b == 0) {
            hzg.W(obj);
            e6x e6xVar = g5qVar2.k;
            e6x e6xVar2 = g5qVar2.k;
            Object value2 = e6xVar.getValue();
            q4q q4qVar4 = value2 instanceof q4q ? (q4q) value2 : null;
            if (q4qVar4 == null) {
                return Unit.a;
            }
            Uri uri = q4qVar4.b;
            String str = q4qVar4.a;
            if (StringsKt.T(str) || uri == null) {
                q4q q4qVarA = q4q.a(q4qVar4, null, null, false, true, 7);
                e6xVar2.getClass();
                e6xVar2.m(null, q4qVarA);
                return Unit.a;
            }
            q4q q4qVarA2 = q4q.a(q4qVar4, null, null, true, false, 11);
            e6xVar2.getClass();
            e6xVar2.m(null, q4qVarA2);
            sb60 sb60Var = g5qVar2.c;
            o0o o0oVar = new o0o(g5qVar2, uri, (byte) 17);
            this.j = q4qVar4;
            this.i = (byte) 1;
            objJ = sb60Var.j(str, o0oVar, this);
            if (objJ != vo6Var) {
                q4qVar = q4qVar4;
            }
            return vo6Var;
        }
        if (b == 1) {
            q4qVar = (q4q) this.j;
            hzg.W(obj);
            objJ = ((gct) obj).b;
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g5qVar = (g5q) this.l;
            obj2 = this.k;
            q4qVar3 = (q4q) this.j;
            hzg.W(obj);
        }
        zBooleanValue = ((Boolean) obj).booleanValue();
        g5qVar.g.b(new y7y(g5qVar.B6(), q4qVar3.a, zBooleanValue));
        if (zBooleanValue) {
            g5qVar.E6();
        }
        q4qVar2 = q4qVar3;
        objJ = obj2;
        thB = gct.b(objJ);
        if (thB != null) {
            e6x e6xVar3 = g5qVar2.k;
            q4q q4qVarA3 = q4q.a(q4qVar2, null, null, false, false, 11);
            e6xVar3.getClass();
            e6xVar3.m(null, q4qVarA3);
            g5qVar2.G6("Error creating pet profile, " + thB);
        }
        return Unit.a;
        ect ectVar = gct.c;
        if (!(objJ instanceof fct)) {
            a4q a4qVar = (a4q) objJ;
            e6x e6xVar4 = g5qVar2.i;
            do {
                value = e6xVar4.getValue();
            } while (!e6xVar4.k(value, CollectionsKt.t0((List) value, g5qVar2.J6(a4qVar))));
            long j = a4qVar.a;
            this.j = q4qVar;
            this.k = objJ;
            this.l = g5qVar2;
            this.i = (byte) 2;
            Object objI6 = g5qVar2.I6(j, this);
            if (objI6 != vo6Var) {
                Object obj3 = objJ;
                obj = objI6;
                q4qVar3 = q4qVar;
                obj2 = obj3;
                g5qVar = g5qVar2;
                zBooleanValue = ((Boolean) obj).booleanValue();
                g5qVar.g.b(new y7y(g5qVar.B6(), q4qVar3.a, zBooleanValue));
                if (zBooleanValue) {
                    g5qVar.E6();
                }
                q4qVar2 = q4qVar3;
                objJ = obj2;
            }
            return vo6Var;
        }
        q4qVar2 = q4qVar;
        thB = gct.b(objJ);
        if (thB != null) {
            e6x e6xVar5 = g5qVar2.k;
            q4q q4qVarA4 = q4q.a(q4qVar2, null, null, false, false, 11);
            e6xVar5.getClass();
            e6xVar5.m(null, q4qVarA4);
            g5qVar2.G6("Error creating pet profile, " + thB);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0090 A[RETURN] */
    private final Object l(Object obj) throws Throwable {
        pfq pfqVar;
        mil milVar;
        mil milVar2;
        TextClassifier textClassifier;
        Object objZ;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        Continuation continuation = null;
        try {
            if (b == 0) {
                hzg.W(obj);
                pfqVar = (pfq) this.l;
                milVar = pfqVar.e;
                this.j = milVar;
                this.k = pfqVar;
                this.i = (byte) 1;
                if (milVar.a(this) != vo6Var) {
                }
                return vo6Var;
            }
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar2 = (mil) this.j;
                try {
                    hzg.W(obj);
                    textClassifier = (TextClassifier) obj;
                    milVar = milVar2;
                    milVar.c(null);
                    xko xkoVar = new xko((Object) textClassifier, this.m, continuation, (byte) 28);
                    this.j = null;
                    this.k = null;
                    this.i = (byte) 3;
                    objZ = isi.Z(200L, xkoVar, this);
                    if (objZ == vo6Var) {
                        return vo6Var;
                    }
                    return objZ;
                } catch (Throwable th) {
                    th = th;
                    milVar2.c(null);
                    throw th;
                }
            }
            pfqVar = (pfq) this.k;
            mil milVar3 = (mil) this.j;
            hzg.W(obj);
            milVar = milVar3;
            textClassifier = pfqVar.f;
            if (textClassifier == null || textClassifier.isDestroyed()) {
                sno snoVar = new sno(pfqVar, continuation, (byte) 4);
                this.j = milVar;
                this.k = null;
                this.i = (byte) 2;
                Object objZ2 = isi.Z(300L, snoVar, this);
                if (objZ2 != vo6Var) {
                    milVar2 = milVar;
                    obj = objZ2;
                    textClassifier = (TextClassifier) obj;
                    milVar = milVar2;
                    milVar.c(null);
                    xko xkoVar2 = new xko((Object) textClassifier, this.m, continuation, (byte) 28);
                    this.j = null;
                    this.k = null;
                    this.i = (byte) 3;
                    objZ = isi.Z(200L, xkoVar2, this);
                    if (objZ == vo6Var) {
                        return objZ;
                    }
                }
            } else {
                milVar.c(null);
                xko xkoVar3 = new xko((Object) textClassifier, this.m, continuation, (byte) 28);
                this.j = null;
                this.k = null;
                this.i = (byte) 3;
                objZ = isi.Z(200L, xkoVar3, this);
                if (objZ == vo6Var) {
                    return objZ;
                }
            }
            return vo6Var;
        } catch (Throwable th2) {
            th = th2;
            milVar2 = milVar;
            milVar2.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00e0 A[LOOP:0: B:25:0x00da->B:27:0x00e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0104 A[RETURN] */
    private final Object m(Object obj) {
        List list;
        List list2;
        dl dlVar;
        ArrayList arrayList;
        Iterator it;
        hmq hmqVar = (hmq) this.m;
        dtq dtqVar = (dtq) this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        if (b == 0) {
            hzg.W(obj);
            Pair pairA = dtqVar.a(hmqVar.g);
            List list3 = (List) pairA.b;
            List list4 = (List) pairA.c;
            dl dlVar2 = hmqVar.j;
            this.l = null;
            this.j = list3;
            this.k = list4;
            this.i = (byte) 1;
            if (dlVar2.E(list3, this) != vo6Var) {
                list = list3;
                list2 = list4;
            }
            return vo6Var;
        }
        if (b == 1) {
            list2 = (List) this.k;
            list = (List) this.j;
            hzg.W(obj);
        } else {
            if (b != 2) {
                if (b != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                List list5 = (List) this.j;
                hzg.W(obj);
                return list5;
            }
            list2 = (List) this.k;
            list = (List) this.j;
            hzg.W(obj);
        }
        dlVar = hmqVar.j;
        List list6 = list2;
        arrayList = new ArrayList(jz4.q(10, list6));
        it = list6.iterator();
        while (it.hasNext()) {
            phd.g(((Number) ((Pair) it.next()).b).longValue(), arrayList);
        }
        this.l = null;
        this.j = list;
        this.k = null;
        this.i = (byte) 3;
        if (dlVar.G(arrayList, this) != vo6Var) {
            return vo6Var;
        }
        return list;
        dl dlVar3 = hmqVar.j;
        List<Pair> list7 = list2;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list7));
        for (Pair pair : list7) {
            long jLongValue = ((Number) pair.b).longValue();
            arrayList2.add(new Pair(new Long(jLongValue), (List) pair.c));
        }
        this.l = null;
        this.j = list;
        this.k = list2;
        this.i = (byte) 2;
        if (dlVar3.F(arrayList2, this) != vo6Var) {
            dlVar = hmqVar.j;
            List list8 = list2;
            arrayList = new ArrayList(jz4.q(10, list8));
            it = list8.iterator();
            while (it.hasNext()) {
                phd.g(((Number) ((Pair) it.next()).b).longValue(), arrayList);
            }
            this.l = null;
            this.j = list;
            this.k = null;
            this.i = (byte) 3;
            if (dlVar.G(arrayList, this) != vo6Var) {
                return list;
            }
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0050 A[PHI: r3 r4
  0x0050: PHI (r3v7 b40) = (r3v5 b40), (r3v18 b40) binds: [B:21:0x00c6, B:10:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r4v11 java.lang.Object) = (r4v10 java.lang.Object), (r4v15 java.lang.Object) binds: [B:21:0x00c6, B:10:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x009c A[LOOP:2: B:17:0x0096->B:19:0x009c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0108  */
    /* JADX WARN: Code duplicated, block: B:29:0x010e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0123  */
    /* JADX WARN: Code duplicated, block: B:39:0x013e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0168 A[PHI: r3 r4
  0x0168: PHI (r3v22 b40) = (r3v19 b40), (r3v26 b40) binds: [B:46:0x0165, B:8:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0168: PHI (r4v19 b40) = (r4v16 b40), (r4v21 b40) binds: [B:46:0x0165, B:8:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0184  */
    /* JADX WARN: Code duplicated, block: B:54:0x018e  */
    /* JADX WARN: Code duplicated, block: B:62:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0138 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01c6, code lost:
    
        if (defpackage.p45.m(r1, r19) == r2) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object o(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x008f, code lost:
    
        if (r13.emit(r0, r12) == r4) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object p(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.l
            dfs r0 = (defpackage.dfs) r0
            ofy r1 = r0.m
            java.lang.String r2 = "Creating map on server: "
            java.lang.Object r3 = r12.k
            to6 r3 = (defpackage.to6) r3
            vo6 r4 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r5 = r12.i
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r5 == 0) goto L3b
            if (r5 == r8) goto L37
            if (r5 == r7) goto L2f
            if (r5 != r6) goto L29
            java.lang.Object r12 = r12.j
            dfs r12 = (defpackage.dfs) r12
            to6 r12 = (defpackage.to6) r12
            defpackage.hzg.W(r13)     // Catch: java.lang.Throwable -> L26
            goto L92
        L26:
            r0 = move-exception
            r12 = r0
            goto L97
        L29:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r9
        L2f:
            java.lang.Object r0 = r12.j
            dfs r0 = (defpackage.dfs) r0
            defpackage.hzg.W(r13)     // Catch: java.lang.Throwable -> L26
            goto L81
        L37:
            defpackage.hzg.W(r13)
            goto L4d
        L3b:
            defpackage.hzg.W(r13)
            java.lang.Object r13 = r12.m
            b40 r13 = (defpackage.b40) r13
            r12.k = r3
            r12.i = r8
            java.lang.Object r13 = r0.N6(r13, r12)
            if (r13 != r4) goto L4d
            goto L91
        L4d:
            b40 r13 = (defpackage.b40) r13
            ect r3 = defpackage.gct.c     // Catch: java.lang.Throwable -> L26
            tfj r3 = r1.a()     // Catch: java.lang.Throwable -> L26
            java.lang.String r5 = "RecordingDetailViewModel"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L26
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L26
            r8.append(r13)     // Catch: java.lang.Throwable -> L26
            java.lang.String r2 = r8.toString()     // Catch: java.lang.Throwable -> L26
            r8 = 12
            defpackage.tfj.b(r3, r5, r2, r9, r8)     // Catch: java.lang.Throwable -> L26
            sfk r2 = r0.k     // Catch: java.lang.Throwable -> L26
            long r10 = r13.getLocalId()     // Catch: java.lang.Throwable -> L26
            qhn r13 = defpackage.sfk.a0(r2, r10)     // Catch: java.lang.Throwable -> L26
            r12.k = r9     // Catch: java.lang.Throwable -> L26
            r12.j = r0     // Catch: java.lang.Throwable -> L26
            r12.i = r7     // Catch: java.lang.Throwable -> L26
            k6l r2 = defpackage.k6l.FIRST     // Catch: java.lang.Throwable -> L26
            java.lang.Object r13 = defpackage.p45.o(r13, r2, r12)     // Catch: java.lang.Throwable -> L26
            if (r13 != r4) goto L81
            goto L91
        L81:
            m4w r13 = r0.z     // Catch: java.lang.Throwable -> L26
            gds r0 = defpackage.gds.a     // Catch: java.lang.Throwable -> L26
            r12.k = r9     // Catch: java.lang.Throwable -> L26
            r12.j = r9     // Catch: java.lang.Throwable -> L26
            r12.i = r6     // Catch: java.lang.Throwable -> L26
            java.lang.Object r12 = r13.emit(r0, r12)     // Catch: java.lang.Throwable -> L26
            if (r12 != r4) goto L92
        L91:
            return r4
        L92:
            kotlin.Unit r12 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L26
            ect r13 = defpackage.gct.c     // Catch: java.lang.Throwable -> L26
            goto L9f
        L97:
            ect r13 = defpackage.gct.c
            fct r13 = new fct
            r13.<init>(r12)
            r12 = r13
        L9f:
            java.lang.Throwable r5 = defpackage.gct.b(r12)
            if (r5 == 0) goto Lb4
            tfj r2 = r1.a()
            r7 = 0
            r8 = 24
            java.lang.String r3 = "RecordingDetailViewModel"
            java.lang.String r4 = "Map creation to server failed!"
            r6 = 0
            defpackage.tfj.h(r2, r3, r4, r5, r6, r7, r8)
        Lb4:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.p(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125 A[LOOP:3: B:44:0x011f->B:46:0x0125, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x015d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0172  */
    /* JADX WARN: Code duplicated, block: B:60:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x010c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00fb A[SYNTHETIC] */
    private final Object q(Object obj) throws Throwable {
        Object next;
        String str;
        b40 b40Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        Object objA;
        List list;
        b40 b40Var2;
        ArrayList arrayList3;
        mgs mgsVar = (mgs) this.m;
        b40 b40Var3 = (b40) this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        ggz ggzVar = null;
        Object obj2 = null;
        if (b != 0) {
            if (b == 1) {
                b40Var = (b40) this.k;
                str = (String) ((Serializable) this.j);
                hzg.W(obj);
            } else {
                if (b != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b40Var2 = (b40) this.k;
                list = (List) ((Serializable) this.j);
                hzg.W(obj);
            }
            arrayList3 = new ArrayList();
            for (Object obj3 : (Iterable) obj) {
                if (list.contains(((ggz) obj3).getUid())) {
                    arrayList3.add(obj3);
                }
            }
            b40Var2.setObstacles(new ArrayList(arrayList3));
            b40Var3.setMarkedForSync(true);
            return b40Var3;
        }
        hzg.W(obj);
        e6x e6xVar = mgsVar.l;
        e6x e6xVar2 = mgsVar.l;
        b40Var3.setName(((ngs) e6xVar.getValue()).a);
        b40Var3.setDescription(((ngs) e6xVar2.getValue()).d);
        b40Var3.setDescriptionSource("");
        if (Intrinsics.f(b40Var3.getPresentationType(), "track")) {
            Iterator it2 = ((ngs) e6xVar2.getValue()).b.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((v0g) next).c);
            v0g v0gVar = (v0g) next;
            str = v0gVar != null ? v0gVar.a : null;
            if (str == null) {
                b40Var = b40Var3;
                b40Var.setActivity(ggzVar);
                List list2 = ((ngs) mgsVar.l.getValue()).c;
                arrayList = new ArrayList();
                for (Object obj4 : list2) {
                    if (((v0g) obj4).c) {
                        arrayList.add(obj4);
                    }
                }
                arrayList2 = new ArrayList(jz4.q(10, arrayList));
                it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((v0g) it.next()).a);
                }
                ta2 ta2Var = mgsVar.f;
                this.l = b40Var3;
                this.j = arrayList2;
                this.k = b40Var3;
                this.i = (byte) 2;
                ta2Var.getClass();
                bgu bguVar = new bgu(ozg.b(this));
                ect ectVar = gct.c;
                bguVar.resumeWith(ta2Var.b0().d());
                objA = bguVar.a();
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                if (objA != vo6Var) {
                    obj = objA;
                    list = arrayList2;
                    b40Var2 = b40Var3;
                    arrayList3 = new ArrayList();
                    while (r11.hasNext()) {
                        if (list.contains(((ggz) obj3).getUid())) {
                            arrayList3.add(obj3);
                        }
                    }
                    b40Var2.setObstacles(new ArrayList(arrayList3));
                    b40Var3.setMarkedForSync(true);
                    return b40Var3;
                }
            } else {
                ta2 ta2Var2 = mgsVar.f;
                this.l = b40Var3;
                this.j = str;
                this.k = b40Var3;
                this.i = (byte) 1;
                ta2Var2.getClass();
                bgu bguVar2 = new bgu(ozg.b(this));
                ect ectVar2 = gct.c;
                bguVar2.resumeWith(ta2Var2.W().d());
                obj = bguVar2.a();
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                if (obj != vo6Var) {
                    b40Var = b40Var3;
                }
            }
        } else {
            List list3 = ((ngs) mgsVar.l.getValue()).c;
            arrayList = new ArrayList();
            while (r11.hasNext()) {
                if (((v0g) obj4).c) {
                    arrayList.add(obj4);
                }
            }
            arrayList2 = new ArrayList(jz4.q(10, arrayList));
            it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((v0g) it.next()).a);
            }
            ta2 ta2Var3 = mgsVar.f;
            this.l = b40Var3;
            this.j = arrayList2;
            this.k = b40Var3;
            this.i = (byte) 2;
            ta2Var3.getClass();
            bgu bguVar3 = new bgu(ozg.b(this));
            ect ectVar3 = gct.c;
            bguVar3.resumeWith(ta2Var3.b0().d());
            objA = bguVar3.a();
            vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
            if (objA != vo6Var) {
                obj = objA;
                list = arrayList2;
                b40Var2 = b40Var3;
                arrayList3 = new ArrayList();
                while (r11.hasNext()) {
                    if (list.contains(((ggz) obj3).getUid())) {
                        arrayList3.add(obj3);
                    }
                }
                b40Var2.setObstacles(new ArrayList(arrayList3));
                b40Var3.setMarkedForSync(true);
                return b40Var3;
            }
        }
        return vo6Var;
        for (Object obj5 : (Iterable) obj) {
            if (Intrinsics.f(((ggz) obj5).getUid(), str)) {
                obj2 = obj5;
                break;
            }
        }
        ggzVar = (ggz) obj2;
        b40Var.setActivity(ggzVar);
        List list4 = ((ngs) mgsVar.l.getValue()).c;
        arrayList = new ArrayList();
        while (r11.hasNext()) {
            if (((v0g) obj4).c) {
                arrayList.add(obj4);
            }
        }
        arrayList2 = new ArrayList(jz4.q(10, arrayList));
        it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((v0g) it.next()).a);
        }
        ta2 ta2Var4 = mgsVar.f;
        this.l = b40Var3;
        this.j = arrayList2;
        this.k = b40Var3;
        this.i = (byte) 2;
        ta2Var4.getClass();
        bgu bguVar4 = new bgu(ozg.b(this));
        ect ectVar4 = gct.c;
        bguVar4.resumeWith(ta2Var4.b0().d());
        objA = bguVar4.a();
        vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
        if (objA != vo6Var) {
            obj = objA;
            list = arrayList2;
            b40Var2 = b40Var3;
            arrayList3 = new ArrayList();
            while (r11.hasNext()) {
                if (list.contains(((ggz) obj3).getUid())) {
                    arrayList3.add(obj3);
                }
            }
            b40Var2.setObstacles(new ArrayList(arrayList3));
            b40Var3.setMarkedForSync(true);
            return b40Var3;
        }
        return vo6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d4, code lost:
    
        if (r8 == r2) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object s(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.s(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0120 A[PHI: r0 r1
  0x0120: PHI (r0v11 els) = (r0v7 els), (r0v7 els), (r0v13 els) binds: [B:47:0x00fc, B:52:0x011c, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x0120: PHI (r1v11 els) = (r1v6 els), (r1v6 els), (r1v16 els) binds: [B:47:0x00fc, B:52:0x011c, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x0142  */
    /* JADX WARN: Code duplicated, block: B:62:0x0148 A[PHI: r0
  0x0148: PHI (r0v14 els) = (r0v11 els), (r0v11 els), (r0v19 els) binds: [B:55:0x0124, B:60:0x0144, B:9:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0172  */
    /* JADX WARN: Code duplicated, block: B:73:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x0195  */
    /* JADX WARN: Code duplicated, block: B:79:0x019a  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bb  */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016c, code lost:
    
        if (r14 == r5) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01bd, code lost:
    
        if (r13 == r5) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object t(java.lang.Object r14) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c7, code lost:
    
        if (r0.invoke(r9, r8) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00da, code lost:
    
        if (r0.invoke(r2, r8) == r1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object u(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.u(java.lang.Object):java.lang.Object");
    }

    private final Object w(Object obj) throws Throwable {
        hsv hsvVar;
        Throwable th;
        hsv hsvVar2;
        Function2 function2;
        AtomicReference atomicReference = (AtomicReference) this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        try {
            try {
                if (b == 0) {
                    hzg.W(obj);
                    to6 to6Var = (to6) this.j;
                    hsvVar = new hsv(cn3.U(to6Var.getCoroutineContext()), ((Function1) this.k).invoke(to6Var));
                    hsv hsvVar3 = (hsv) atomicReference.getAndSet(hsvVar);
                    if (hsvVar3 != null) {
                        m7h m7hVar = hsvVar3.a;
                        this.j = hsvVar;
                        this.i = (byte) 1;
                        if (cn3.z(m7hVar, this) != vo6Var) {
                        }
                    }
                    return vo6Var;
                }
                if (b != 1) {
                    if (b != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hsvVar2 = (hsv) this.j;
                    try {
                        hzg.W(obj);
                        while (!atomicReference.compareAndSet(hsvVar2, null) && atomicReference.get() == hsvVar2) {
                        }
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        while (!atomicReference.compareAndSet(hsvVar2, null) && atomicReference.get() == hsvVar2) {
                        }
                        throw th;
                    }
                }
                hsvVar = (hsv) this.j;
                hzg.W(obj);
                Object obj2 = hsvVar.b;
                this.j = hsvVar;
                this.i = (byte) 2;
                obj = function2.invoke(obj2, this);
                if (obj != vo6Var) {
                    hsvVar2 = hsvVar;
                    while (!atomicReference.compareAndSet(hsvVar2, null)) {
                    }
                    return obj;
                }
                return vo6Var;
            } catch (Throwable th3) {
                th = th3;
                hsvVar2 = hsvVar;
                while (!atomicReference.compareAndSet(hsvVar2, null)) {
                }
                throw th;
            }
            function2 = (Function2) this.m;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (r13 == r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        if (r13 == r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object y(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.k
            r1 = r0
            zt9 r1 = (defpackage.zt9) r1
            java.lang.Object r0 = r13.j
            to6 r0 = (defpackage.to6) r0
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r0 = r13.i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L24
            if (r0 == r4) goto L16
            if (r0 != r3) goto L1e
        L16:
            defpackage.hzg.W(r14)
            gct r14 = (defpackage.gct) r14
            java.lang.Object r13 = r14.b
            goto L81
        L1e:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r5
        L24:
            defpackage.hzg.W(r14)
            java.lang.Object r14 = r13.l
            hfn r14 = (defpackage.hfn) r14
            java.lang.Object r0 = r13.m
            java.lang.String r0 = (java.lang.String) r0
            ect r6 = defpackage.gct.c     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r6 = r1.f     // Catch: java.lang.Throwable -> L3a
            dfn r6 = (defpackage.dfn) r6     // Catch: java.lang.Throwable -> L3a
            efn r14 = r6.e(r14, r0)     // Catch: java.lang.Throwable -> L3a
            goto L44
        L3a:
            r0 = move-exception
            r14 = r0
            ect r0 = defpackage.gct.c
            fct r0 = new fct
            r0.<init>(r14)
            r14 = r0
        L44:
            java.lang.Throwable r9 = defpackage.gct.b(r14)
            if (r9 != 0) goto L87
            efn r14 = (defpackage.efn) r14
            java.lang.String r0 = r14.b
            java.lang.String r14 = r14.c
            java.lang.Object r6 = r1.c
            ede r6 = (defpackage.ede) r6
            dde r6 = r6.a()
            boolean r6 = r6.getUsesTokenSecret()
            java.lang.Object r1 = r1.e
            wde r1 = (defpackage.wde) r1
            if (r6 == 0) goto L73
            r0.getClass()
            r14.getClass()
            r13.j = r5
            r13.i = r4
            java.lang.Object r13 = r1.e(r0, r14, r13)
            if (r13 != r2) goto L81
            goto L80
        L73:
            r0.getClass()
            r13.j = r5
            r13.i = r3
            java.lang.Object r13 = r1.f(r0, r13)
            if (r13 != r2) goto L81
        L80:
            return r2
        L81:
            gct r14 = new gct
            r14.<init>(r13)
            return r14
        L87:
            java.lang.Object r13 = r1.g
            ofy r13 = (defpackage.ofy) r13
            tfj r6 = r13.a()
            r11 = 0
            r12 = 24
            java.lang.String r7 = "SetGarminAuthorizationTokenUseCase"
            java.lang.String r8 = "Error setting Garmin authorization token"
            r10 = 0
            defpackage.tfj.k(r6, r7, r8, r9, r10, r11, r12)
            fct r13 = new fct
            r13.<init>(r9)
            gct r14 = new gct
            r14.<init>(r13)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.y(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new yz0((b01) this.k, continuation, (b01) this.l);
            case 1:
                return new yz0((hs6) this.k, (fs6) this.l, (qsf) this.m, continuation, (byte) 1);
            case 2:
                yz0 yz0Var = new yz0(this.m, continuation, (byte) 2);
                yz0Var.l = obj;
                return yz0Var;
            case 3:
                yz0 yz0Var2 = new yz0((ced) this.l, (yso) this.m, continuation, (byte) 3);
                yz0Var2.k = obj;
                return yz0Var2;
            case 4:
                return new yz0((g1s) this.j, (klz) this.k, (vge) this.l, (j3h) this.m, continuation, (byte) 4);
            case 5:
                return new yz0((Long) this.j, (String) this.k, (HomepageActivity) this.l, (rib) this.m, continuation, (byte) 5);
            case 6:
                yz0 yz0Var3 = new yz0(this.m, continuation, (byte) 6);
                yz0Var3.l = obj;
                return yz0Var3;
            case 7:
                return new yz0((String) this.j, (uqg) this.k, (String) this.l, (grg) this.m, continuation, (byte) 7);
            case 8:
                yz0 yz0Var4 = new yz0((hti) this.k, (dti) this.l, (List) this.m, continuation, (byte) 8);
                yz0Var4.j = obj;
                return yz0Var4;
            case 9:
                return new yz0((rwi) this.l, (String) this.m, continuation, (byte) 9);
            case 10:
                yz0 yz0Var5 = new yz0(this.m, continuation, (byte) 10);
                yz0Var5.l = obj;
                return yz0Var5;
            case 11:
                return new yz0((qn10) this.j, (List) this.k, (qlo) this.l, (f7k) this.m, continuation, (byte) 11);
            case 12:
                return new yz0((qlo) this.j, (f7k) this.k, (v6k) this.l, (MapPageContext) this.m, continuation, (byte) 12);
            case 13:
                yz0 yz0Var6 = new yz0((gbv) this.k, (nuu) this.l, (pp00) this.m, continuation, HttpConstants.CR);
                yz0Var6.j = obj;
                return yz0Var6;
            case 14:
                yz0 yz0Var7 = new yz0((gbv) this.k, (nml) this.l, (pp00) this.m, continuation, (byte) 14);
                yz0Var7.j = obj;
                return yz0Var7;
            case 15:
                return new yz0((dsm) this.l, (MapIdentifier) this.m, continuation, (byte) 15);
            case 16:
                yz0 yz0Var8 = new yz0((ipo) this.l, (jmo) this.m, continuation, (byte) 16);
                yz0Var8.k = obj;
                return yz0Var8;
            case 17:
                yz0 yz0Var9 = new yz0(this.m, continuation, (byte) 17);
                yz0Var9.l = obj;
                return yz0Var9;
            case 18:
                return new yz0(this.m, continuation, (byte) 18);
            case 19:
                return new yz0((pfq) this.l, (Function2) this.m, continuation, (byte) 19);
            case 20:
                yz0 yz0Var10 = new yz0(this.m, continuation, (byte) 20);
                yz0Var10.l = obj;
                return yz0Var10;
            case 21:
                return new yz0((RecordingDetailActivity) this.l, (oit) this.m, continuation, (byte) 21);
            case 22:
                yz0 yz0Var11 = new yz0((dfs) this.l, (b40) this.m, continuation, (byte) 22);
                yz0Var11.k = obj;
                return yz0Var11;
            case 23:
                yz0 yz0Var12 = new yz0(this.m, continuation, (byte) 23);
                yz0Var12.l = obj;
                return yz0Var12;
            case 24:
                return new yz0((drs) this.j, (String) this.k, (String) this.l, (String) this.m, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                yz0 yz0Var13 = new yz0(this.m, continuation, (byte) 25);
                yz0Var13.l = obj;
                return yz0Var13;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new yz0((c9j) this.j, (Map) this.k, (yz0) this.l, (lpn) this.m, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                yz0 yz0Var14 = new yz0((Function1) this.k, (AtomicReference) this.l, (Function2) this.m, continuation, (byte) 27);
                yz0Var14.j = obj;
                return yz0Var14;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                yz0 yz0Var15 = new yz0((zt9) this.k, (hfn) this.l, (String) this.m, continuation, (byte) 28);
                yz0Var15.j = obj;
                return yz0Var15;
            default:
                return new yz0((p1w) this.k, (Bitmap) this.l, (Bitmap) this.m, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((yz0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((yz0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((yz0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((yz0) create((dtq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((yz0) create((b40) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((yz0) create((JSONObject) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((yz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:331:0x0691 A[PHI: r4 r5
  0x0691: PHI (r4v27 els) = (r4v19 els), (r4v34 els) binds: [B:330:0x068e, B:354:0x0711] A[DONT_GENERATE, DONT_INLINE]
  0x0691: PHI (r5v22 to6) = (r5v19 to6), (r5v24 to6) binds: [B:330:0x068e, B:354:0x0711] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:337:0x06c0 A[PHI: r8
  0x06c0: PHI (r8v24 to6) = (r8v18 to6), (r8v18 to6), (r8v18 to6), (r8v22 to6), (r8v27 to6) binds: [B:363:0x072d, B:365:0x0739, B:359:0x0726, B:370:0x074a, B:336:0x06bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:339:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:341:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:344:0x06df  */
    /* JADX WARN: Code duplicated, block: B:349:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:352:0x0700  */
    /* JADX WARN: Code duplicated, block: B:362:0x072b A[Catch: CancellationException -> 0x0729, TryCatch #3 {CancellationException -> 0x0729, blocks: (B:356:0x0714, B:358:0x071a, B:362:0x072b, B:364:0x072f), top: B:488:0x0714 }] */
    /* JADX WARN: Code duplicated, block: B:364:0x072f A[Catch: CancellationException -> 0x0729, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0729, blocks: (B:356:0x0714, B:358:0x071a, B:362:0x072b, B:364:0x072f), top: B:488:0x0714 }] */
    /* JADX WARN: Code duplicated, block: B:441:0x089c  */
    /* JADX WARN: Code duplicated, block: B:443:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:444:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:447:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:474:0x0961 A[Catch: all -> 0x08e3, TryCatch #0 {all -> 0x08e3, blocks: (B:456:0x08de, B:472:0x095b, B:474:0x0961, B:477:0x0995, B:465:0x0908, B:466:0x0931, B:468:0x0937, B:470:0x0947, B:471:0x0953), top: B:483:0x08d0 }] */
    /* JADX WARN: Code duplicated, block: B:497:0x0993 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:? A[LOOP:0: B:472:0x095b->B:499:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v46, types: [dab] */
    /* JADX WARN: Type inference failed for: r3v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v2, types: [mil] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, mil] */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r4v54, types: [veb] */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v82 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:359:0x0726 -> B:337:0x06c0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:363:0x072d -> B:337:0x06c0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:365:0x0739 -> B:337:0x06c0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:368:0x0746 -> B:336:0x06bf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:370:0x074a -> B:337:0x06c0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 2570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz0(b01 b01Var, Continuation continuation, b01 b01Var2) {
        super(2, continuation);
        this.h = (byte) 0;
        this.k = b01Var;
        this.l = b01Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz0(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz0(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.m = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz0(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
    }
}
