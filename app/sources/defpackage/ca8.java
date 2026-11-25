package defpackage;

import androidx.datastore.core.CorruptionException;
import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ca8 implements k98 {
    public final fax a;
    public final ap6 b;
    public final to6 c;
    public final cgu d;
    public final oil e;
    public int f;
    public y1x g;
    public final n030 h;
    public final gw7 i;
    public final v2y j;
    public final v2y k;
    public final q3y l;

    public ca8(fax faxVar, List list, ap6 ap6Var, to6 to6Var) {
        list.getClass();
        this.a = faxVar;
        this.b = ap6Var;
        this.c = to6Var;
        Continuation continuation = null;
        this.d = new cgu(new ia((Object) this, continuation, (byte) 15));
        this.e = uq50.f();
        this.h = new n030((byte) 16);
        this.i = new gw7(this, list);
        final byte b = 0;
        this.j = myh.b(new Function0(this) { // from class: m98
            public final /* synthetic */ ca8 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                ca8 ca8Var = this.c;
                switch (b2) {
                    case 0:
                        return ca8Var.a.a();
                    default:
                        return ((gax) ca8Var.j.getValue()).d();
                }
            }
        });
        final byte b2 = 1;
        this.k = myh.b(new Function0(this) { // from class: m98
            public final /* synthetic */ ca8 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                ca8 ca8Var = this.c;
                switch (b3) {
                    case 0:
                        return ca8Var.a.a();
                    default:
                        return ((gax) ca8Var.j.getValue()).d();
                }
            }
        });
        z64 z64Var = new z64(this, (byte) 24);
        l07 l07Var = new l07((byte) 4);
        ym7 ym7Var = new ym7(this, continuation, (byte) 14);
        q3y q3yVar = new q3y();
        q3yVar.b = to6Var;
        q3yVar.c = ym7Var;
        q3yVar.d = ut3.I(Integer.MAX_VALUE, null, null, 6);
        q3yVar.e = new kx50((byte) 4);
        m7h m7hVar = (m7h) to6Var.getCoroutineContext().get(hct.j);
        if (m7hVar != null) {
            m7hVar.m(new geb(z64Var, q3yVar, l07Var, (byte) 3));
        }
        this.l = q3yVar;
    }

    @Override // defpackage.k98
    public final Object a(Function2 function2, Continuation continuation) {
        bg10 bg10Var = (bg10) continuation.getContext().get(fb20.u);
        if (bg10Var != null) {
            bg10Var.d(this);
        }
        return ln1.K0(new bg10(bg10Var, this), new t36(this, function2, (Continuation) null, HttpConstants.CR), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        s98 s98Var;
        oil oilVar;
        if (yk6Var instanceof s98) {
            s98Var = (s98) yk6Var;
            int i = s98Var.k;
            if ((i & Level.ALL_INT) != 0) {
                s98Var.k = i - Level.ALL_INT;
            } else {
                s98Var = new s98(this, yk6Var);
            }
        } else {
            s98Var = new s98(this, yk6Var);
        }
        Object obj = s98Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = s98Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = this.e;
            s98Var.h = oilVar2;
            s98Var.k = 1;
            if (oilVar2.a(s98Var) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = s98Var.h;
            hzg.W(obj);
        }
        try {
            int i3 = this.f - 1;
            this.f = i3;
            if (i3 == 0) {
                y1x y1xVar = this.g;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                this.g = null;
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    public final rfw c() {
        return (rfw) this.k.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(j1l j1lVar, yk6 yk6Var) {
        t98 t98Var;
        ge5 ge5Var;
        if (yk6Var instanceof t98) {
            t98Var = (t98) yk6Var;
            int i = t98Var.k;
            if ((i & Level.ALL_INT) != 0) {
                t98Var.k = i - Level.ALL_INT;
            } else {
                t98Var = new t98(this, yk6Var);
            }
        } else {
            t98Var = new t98(this, yk6Var);
        }
        Object fctVar = t98Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t98Var.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(fctVar);
            ge5 ge5Var2 = j1lVar.b;
            try {
                ect ectVar = gct.c;
                CoroutineContext coroutineContextPlus = j1lVar.d.plus(t98Var.getContext());
                gw gwVar = new gw(this, j1lVar, continuation, (byte) 21);
                t98Var.h = ge5Var2;
                t98Var.k = 1;
                Object objK0 = ln1.K0(coroutineContextPlus, gwVar, t98Var);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                fctVar = objK0;
                ge5Var = ge5Var2;
            } catch (Throwable th) {
                th = th;
                ge5Var = ge5Var2;
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ge5Var = t98Var.h;
            try {
                hzg.W(fctVar);
            } catch (Throwable th2) {
                th = th2;
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
            }
        }
        ect ectVar4 = gct.c;
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            ge5Var.S(fctVar);
        } else {
            ge5Var.f0(thB);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(yk6 yk6Var) {
        u98 u98Var;
        oil oilVar;
        if (yk6Var instanceof u98) {
            u98Var = (u98) yk6Var;
            int i = u98Var.k;
            if ((i & Level.ALL_INT) != 0) {
                u98Var.k = i - Level.ALL_INT;
            } else {
                u98Var = new u98(this, yk6Var);
            }
        } else {
            u98Var = new u98(this, yk6Var);
        }
        Object obj = u98Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = u98Var.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = this.e;
            u98Var.h = oilVar2;
            u98Var.k = 1;
            if (oilVar2.a(u98Var) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = u98Var.h;
            hzg.W(obj);
        }
        try {
            int i3 = this.f + 1;
            this.f = i3;
            if (i3 == 1) {
                this.g = ln1.f0(this.c, null, null, new v98(this, continuation, (byte) 0), 3);
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r2.v(r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.yk6 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.w98
            if (r0 == 0) goto L13
            r0 = r7
            w98 r0 = (defpackage.w98) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            w98 r0 = new w98
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2e
            int r0 = r0.h
            defpackage.hzg.W(r7)     // Catch: java.lang.Throwable -> L2c
            goto L5c
        L2c:
            r7 = move-exception
            goto L63
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L35:
            defpackage.hzg.W(r7)
            goto L49
        L39:
            defpackage.hzg.W(r7)
            rfw r7 = r6.c()
            r0.k = r4
            java.lang.Integer r7 = r7.a()
            if (r7 != r1) goto L49
            goto L5b
        L49:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            gw7 r2 = r6.i     // Catch: java.lang.Throwable -> L5f
            r0.h = r7     // Catch: java.lang.Throwable -> L5f
            r0.k = r3     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r6 = r2.v(r0)     // Catch: java.lang.Throwable -> L5f
            if (r6 != r1) goto L5c
        L5b:
            return r1
        L5c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L5f:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L63:
            g0s r1 = new g0s
            r1.<init>(r7, r0)
            n030 r6 = r6.h
            r6.r(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca8.f(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        if (r12 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        if (r12 == r1) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.x98
            if (r0 == 0) goto L13
            r0 = r12
            x98 r0 = (defpackage.x98) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            x98 r0 = new x98
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            n030 r3 = r10.h
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L43
            if (r2 == r6) goto L3b
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            defpackage.hzg.W(r12)
            goto La3
        L31:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r7
        L37:
            defpackage.hzg.W(r12)
            goto L8b
        L3b:
            boolean r11 = r0.h
            s5x r2 = r0.i
            defpackage.hzg.W(r12)
            goto L5f
        L43:
            defpackage.hzg.W(r12)
            s5x r2 = r3.e()
            boolean r12 = r2 instanceof defpackage.ga10
            if (r12 != 0) goto Lb7
            rfw r12 = r10.c()
            r0.i = r2
            r0.h = r11
            r0.l = r6
            java.lang.Integer r12 = r12.a()
            if (r12 != r1) goto L5f
            goto La2
        L5f:
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            boolean r8 = r2 instanceof defpackage.a68
            if (r8 == 0) goto L6f
            r9 = r2
            a68 r9 = (defpackage.a68) r9
            int r9 = r9.a
            goto L70
        L6f:
            r9 = -1
        L70:
            if (r8 == 0) goto L75
            if (r12 != r9) goto L75
            return r2
        L75:
            if (r11 == 0) goto L8e
            rfw r11 = r10.c()
            rm7 r12 = new rm7
            r12.<init>(r10, r7, r6)
            r0.i = r7
            r0.l = r5
            java.lang.Object r12 = r11.b(r12, r0)
            if (r12 != r1) goto L8b
            goto La2
        L8b:
            kotlin.Pair r12 = (kotlin.Pair) r12
            goto La5
        L8e:
            rfw r11 = r10.c()
            y98 r12 = new y98
            r2 = 0
            r12.<init>(r10, r9, r7, r2)
            r0.i = r7
            r0.l = r4
            java.lang.Object r12 = r11.c(r12, r0)
            if (r12 != r1) goto La3
        La2:
            return r1
        La3:
            kotlin.Pair r12 = (kotlin.Pair) r12
        La5:
            java.lang.Object r10 = r12.b
            s5x r10 = (defpackage.s5x) r10
            java.lang.Object r11 = r12.c
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto Lb6
            r3.r(r10)
        Lb6:
            return r10
        Lb7:
            java.lang.String r10 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            defpackage.k530.f(r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca8.g(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.k98
    public final ycd getData() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009d A[Catch: CorruptionException -> 0x005c, TryCatch #0 {CorruptionException -> 0x005c, blocks: (B:20:0x0057, B:55:0x00f3, B:25:0x0061, B:52:0x00d8, B:33:0x0076, B:41:0x009d, B:43:0x00a3, B:37:0x0080, B:49:0x00c9), top: B:79:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x012c A[Catch: all -> 0x0155, TryCatch #1 {all -> 0x0155, blocks: (B:62:0x011a, B:64:0x012c, B:65:0x0131), top: B:80:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0131 A[Catch: all -> 0x0155, TRY_LEAVE, TryCatch #1 {all -> 0x0155, blocks: (B:62:0x011a, B:64:0x012c, B:65:0x0131), top: B:80:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0141  */
    /* JADX WARN: Code duplicated, block: B:71:0x0149  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(boolean z, yk6 yk6Var) {
        z98 z98Var;
        els elsVar;
        CorruptionException corruptionException;
        els elsVar2;
        cls clsVar;
        Throwable th;
        CorruptionException corruptionException2;
        u25 u25Var;
        Object objB;
        els elsVar3;
        cls clsVar2;
        int iHashCode;
        Integer numA;
        boolean z2;
        int i;
        Object obj;
        if (yk6Var instanceof z98) {
            z98Var = (z98) yk6Var;
            int i2 = z98Var.o;
            if ((i2 & Level.ALL_INT) != 0) {
                z98Var.o = i2 - Level.ALL_INT;
            } else {
                z98Var = new z98(this, yk6Var);
            }
        } else {
            z98Var = new z98(this, yk6Var);
        }
        z98 z98Var2 = z98Var;
        Object objA = z98Var2.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = 2;
        byte b2 = 1;
        Continuation continuation = null;
        try {
            switch (z98Var2.o) {
                case 0:
                    hzg.W(objA);
                    int i3 = 3;
                    if (z) {
                        z98Var2.h = z;
                        z98Var2.o = 1;
                        objA = ((gax) this.j.getValue()).e(new v61(i3, continuation, (byte) 21), z98Var2);
                        if (objA != vo6Var) {
                            if (objA != null) {
                                iHashCode = objA.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            rfw rfwVarC = c();
                            z98Var2.i = objA;
                            z98Var2.h = z;
                            z98Var2.l = iHashCode;
                            z98Var2.o = 2;
                            numA = rfwVarC.a();
                            if (numA != vo6Var) {
                                int i4 = iHashCode;
                                z2 = z;
                                i = i4;
                                obj = objA;
                                objA = numA;
                                return new a68(i, ((Number) objA).intValue(), obj);
                            }
                        }
                    } else {
                        rfw rfwVarC2 = c();
                        z98Var2.h = z;
                        z98Var2.o = 3;
                        objA = rfwVarC2.a();
                        if (objA != vo6Var) {
                            int iIntValue = ((Number) objA).intValue();
                            rfw rfwVarC3 = c();
                            y98 y98Var = new y98(this, iIntValue, continuation, b2);
                            z98Var2.h = z;
                            z98Var2.o = 4;
                            objA = rfwVarC3.c(y98Var, z98Var2);
                            if (objA == vo6Var) {
                            }
                            return (a68) objA;
                        }
                    }
                    return vo6Var;
                case 1:
                    z = z98Var2.h;
                    hzg.W(objA);
                    if (objA != null) {
                        iHashCode = objA.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    rfw rfwVarC4 = c();
                    z98Var2.i = objA;
                    z98Var2.h = z;
                    z98Var2.l = iHashCode;
                    z98Var2.o = 2;
                    numA = rfwVarC4.a();
                    if (numA != vo6Var) {
                        int i5 = iHashCode;
                        z2 = z;
                        i = i5;
                        obj = objA;
                        objA = numA;
                        return new a68(i, ((Number) objA).intValue(), obj);
                    }
                    return vo6Var;
                case 2:
                    i = z98Var2.l;
                    z2 = z98Var2.h;
                    obj = z98Var2.i;
                    try {
                        hzg.W(objA);
                        return new a68(i, ((Number) objA).intValue(), obj);
                    } catch (CorruptionException e) {
                        e = e;
                        z = z2;
                        els elsVar4 = new els();
                        z98Var2.i = e;
                        z98Var2.j = elsVar4;
                        z98Var2.k = elsVar4;
                        z98Var2.h = z;
                        z98Var2.o = 5;
                        Object objC = this.b.c(e);
                        if (objC != vo6Var) {
                            elsVar = elsVar4;
                            corruptionException = e;
                            objA = objC;
                            elsVar2 = elsVar;
                            elsVar2.b = objA;
                            clsVar = new cls();
                            try {
                                u25Var = new u25(elsVar, this, clsVar, continuation, (byte) 1);
                                z98Var2.i = corruptionException;
                                z98Var2.j = elsVar;
                                z98Var2.k = clsVar;
                                z98Var2.o = 6;
                                if (z) {
                                    objB = u25Var.invoke(z98Var2);
                                } else {
                                    objB = c().b(new hp2(u25Var, continuation, b), z98Var2);
                                }
                                if (objB != vo6Var) {
                                    elsVar3 = elsVar;
                                    clsVar2 = clsVar;
                                    Object obj2 = elsVar3.b;
                                    return new a68(obj2 != null ? obj2.hashCode() : 0, clsVar2.b, obj2);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                corruptionException2 = corruptionException;
                                lza.a(corruptionException2, th);
                                throw corruptionException2;
                            }
                        }
                        return vo6Var;
                    }
                case 3:
                    z = z98Var2.h;
                    hzg.W(objA);
                    int iIntValue2 = ((Number) objA).intValue();
                    rfw rfwVarC5 = c();
                    y98 y98Var2 = new y98(this, iIntValue2, continuation, b2);
                    z98Var2.h = z;
                    z98Var2.o = 4;
                    objA = rfwVarC5.c(y98Var2, z98Var2);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                    return (a68) objA;
                case 4:
                    boolean z3 = z98Var2.h;
                    hzg.W(objA);
                    return (a68) objA;
                case 5:
                    z = z98Var2.h;
                    els elsVar5 = (els) z98Var2.k;
                    els elsVar6 = z98Var2.j;
                    CorruptionException corruptionException3 = (CorruptionException) z98Var2.i;
                    hzg.W(objA);
                    elsVar = elsVar6;
                    elsVar2 = elsVar5;
                    corruptionException = corruptionException3;
                    elsVar2.b = objA;
                    clsVar = new cls();
                    u25Var = new u25(elsVar, this, clsVar, continuation, (byte) 1);
                    z98Var2.i = corruptionException;
                    z98Var2.j = elsVar;
                    z98Var2.k = clsVar;
                    z98Var2.o = 6;
                    if (z) {
                        objB = u25Var.invoke(z98Var2);
                    } else {
                        objB = c().b(new hp2(u25Var, continuation, b), z98Var2);
                    }
                    if (objB != vo6Var) {
                        elsVar3 = elsVar;
                        clsVar2 = clsVar;
                        Object obj3 = elsVar3.b;
                        return new a68(obj3 != null ? obj3.hashCode() : 0, clsVar2.b, obj3);
                    }
                    return vo6Var;
                case 6:
                    clsVar2 = (cls) z98Var2.k;
                    elsVar3 = z98Var2.j;
                    corruptionException2 = (CorruptionException) z98Var2.i;
                    try {
                        hzg.W(objA);
                        Object obj4 = elsVar3.b;
                        return new a68(obj4 != null ? obj4.hashCode() : 0, clsVar2.b, obj4);
                    } catch (Throwable th3) {
                        th = th3;
                        lza.a(corruptionException2, th);
                        throw corruptionException2;
                    }
                default:
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CorruptionException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Object obj, boolean z, yk6 yk6Var) {
        aa8 aa8Var;
        cls clsVar;
        if (yk6Var instanceof aa8) {
            aa8Var = (aa8) yk6Var;
            int i = aa8Var.k;
            if ((i & Level.ALL_INT) != 0) {
                aa8Var.k = i - Level.ALL_INT;
            } else {
                aa8Var = new aa8(this, yk6Var);
            }
        } else {
            aa8Var = new aa8(this, yk6Var);
        }
        Object obj2 = aa8Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aa8Var.k;
        if (i2 == 0) {
            hzg.W(obj2);
            cls clsVar2 = new cls();
            gax gaxVar = (gax) this.j.getValue();
            ba8 ba8Var = new ba8(clsVar2, this, obj, z, null);
            aa8Var.h = clsVar2;
            aa8Var.k = 1;
            if (gaxVar.c(ba8Var, aa8Var) == vo6Var) {
                return vo6Var;
            }
            clsVar = clsVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            clsVar = aa8Var.h;
            hzg.W(obj2);
        }
        return new Integer(clsVar.b);
    }
}
