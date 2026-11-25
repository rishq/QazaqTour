package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.SurfaceView;
import ch.qos.logback.classic.Level;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import io.netty.handler.codec.http.HttpConstants;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pm implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public pm(add addVar, g2k g2kVar, qlo qloVar, Boolean bool) {
        this.b = (byte) 19;
        this.c = addVar;
        this.d = qloVar;
        this.e = bool;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0195  */
    /* JADX WARN: Code duplicated, block: B:48:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:56:0x0216  */
    /* JADX WARN: Code duplicated, block: B:59:0x021f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:84:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:85:0x02e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x02f1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x02b3 -> B:76:0x02b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x02d6 -> B:88:0x02ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x02e2 -> B:88:0x02ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object e(java.lang.Object r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instruction units count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm.e(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        if (r9.emit(r10, r1) == r2) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.d
            p5j r0 = (defpackage.p5j) r0
            boolean r1 = r11 instanceof defpackage.m5j
            if (r1 == 0) goto L17
            r1 = r11
            m5j r1 = (defpackage.m5j) r1
            int r2 = r1.i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.i = r2
            goto L1c
        L17:
            m5j r1 = new m5j
            r1.<init>(r9, r11)
        L1c:
            java.lang.Object r11 = r1.h
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.i
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L3c
            if (r3 == r5) goto L36
            if (r3 != r4) goto L30
            defpackage.hzg.W(r11)
            goto Lae
        L30:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r6
        L36:
            add r9 = r1.j
            defpackage.hzg.W(r11)
            goto L59
        L3c:
            defpackage.hzg.W(r11)
            java.lang.Object r11 = r9.c
            add r11 = (defpackage.add) r11
            android.location.Location r10 = (android.location.Location) r10
            n4j r3 = r0.f
            java.lang.Object r9 = r9.e
            java.lang.String r9 = (java.lang.String) r9
            r1.j = r11
            r1.i = r5
            java.lang.Object r9 = r3.a(r9, r10, r1)
            if (r9 != r2) goto L56
            goto Lad
        L56:
            r8 = r11
            r11 = r9
            r9 = r8
        L59:
            l4j r11 = (defpackage.l4j) r11
            if (r11 == 0) goto Lb1
            boolean r10 = r11 instanceof defpackage.j4j
            if (r10 == 0) goto L96
            j4j r11 = (defpackage.j4j) r11
            java.util.ArrayList r10 = r11.a
            java.util.ArrayList r11 = new java.util.ArrayList
            r3 = 10
            int r3 = defpackage.jz4.q(r3, r10)
            r11.<init>(r3)
            java.util.Iterator r10 = r10.iterator()
        L74:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto L90
            java.lang.Object r3 = r10.next()
            yob r3 = (defpackage.yob) r3
            j7v r5 = new j7v
            y45 r7 = r0.h
            y3v r3 = r7.a(r3)
            r7 = 0
            r5.<init>(r3, r7, r6)
            r11.add(r5)
            goto L74
        L90:
            g5j r10 = new g5j
            r10.<init>(r11)
            goto La3
        L96:
            boolean r10 = r11 instanceof defpackage.k4j
            if (r10 == 0) goto L9d
            i5j r10 = defpackage.i5j.a
            goto La3
        L9d:
            boolean r10 = r11 instanceof defpackage.i4j
            if (r10 == 0) goto Lb1
            f5j r10 = defpackage.f5j.a
        La3:
            r1.j = r6
            r1.i = r4
            java.lang.Object r9 = r9.emit(r10, r1)
            if (r9 != r2) goto Lae
        Lad:
            return r2
        Lae:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        Lb1:
            defpackage.k530.a()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm.f(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    private final Object g(Object obj, Continuation continuation) {
        d2k d2kVar;
        boolean zBooleanValue;
        qlo qloVar = (qlo) this.d;
        if (continuation instanceof d2k) {
            d2kVar = (d2k) continuation;
            int i = d2kVar.i;
            if ((i & Level.ALL_INT) != 0) {
                d2kVar.i = i - Level.ALL_INT;
            } else {
                d2kVar = new d2k(this, continuation);
            }
        } else {
            d2kVar = new d2k(this, continuation);
        }
        Object obj2 = d2kVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d2kVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            Boolean bool = (Boolean) ((ghl) obj).c(g2k.b(qloVar));
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Boolean bool2 = (Boolean) this.e;
                zBooleanValue = bool2 != null ? bool2.booleanValue() : g2k.a(qloVar);
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            d2kVar.i = 1;
            if (addVar.emit(boolValueOf, d2kVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    private final Object h(Object obj, Continuation continuation) {
        Value valueNullValue;
        khy khyVar = (khy) this.d;
        MapboxMap mapboxMap = ((ack) this.e).c;
        lxr lxrVar = ((khy) this.c).a.a;
        if (lxrVar != null) {
            lxrVar.f(mapboxMap, "mapbox-terrain-" + lxrVar.a);
        }
        lxr lxrVar2 = khyVar.a.a;
        if (lxrVar2 != null) {
            lxrVar2.c(mapboxMap, "mapbox-terrain-" + lxrVar2.a);
        }
        mhy mhyVar = khyVar.a;
        lxr lxrVar3 = mhyVar.a;
        mapboxMap.getClass();
        if (!mhyVar.b) {
            if (lxrVar3 != null) {
                HashMap map = new HashMap();
                map.put("source", new Value(lxrVar3.a));
                List<Pair> listB = mhyVar.e.b();
                int iA = rjk.a(jz4.q(10, listB));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Pair pair : listB) {
                    linkedHashMap.put(pair.b, ((e6x) ((vhl) pair.c)).getValue());
                }
                map.putAll(linkedHashMap);
                MapboxLogger.logD("TerrainStateApplier", "Setting all properties in one go: " + map);
                valueNullValue = new Value((HashMap<String, Value>) map);
                MapboxLogger.logD("TerrainStateApplier", "Adding terrain: " + mhyVar);
            } else {
                valueNullValue = Value.nullValue();
                MapboxLogger.logD("TerrainStateApplier", "Removing terrain: " + mhyVar);
                valueNullValue.getClass();
            }
            mapboxMap.setStyleTerrain(valueNullValue).onError(new gww(HttpConstants.CR)).onValue(new s3x(mhyVar, HttpConstants.CR));
            mhyVar.d.add(ln1.f0(mhyVar.c, null, null, new sey((Object) mhyVar, (Object) mapboxMap, (Continuation) null, (byte) 2), 3));
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object i(Object obj, Continuation continuation) {
        nvk nvkVar;
        if (continuation instanceof nvk) {
            nvkVar = (nvk) continuation;
            int i = nvkVar.i;
            if ((i & Level.ALL_INT) != 0) {
                nvkVar.i = i - Level.ALL_INT;
            } else {
                nvkVar = new nvk(this, continuation);
            }
        } else {
            nvkVar = new nvk(this, continuation);
        }
        Object obj2 = nvkVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nvkVar.i;
        y2r y2rVar = null;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            f3r f3rVar = (f3r) obj;
            ovk ovkVar = (ovk) this.d;
            nnx nnxVar = ((ivk) this.e).a;
            ovkVar.getClass();
            if (f3rVar instanceof b3r) {
                if (nnxVar.equals(mnx.INSTANCE)) {
                    y2rVar = ((b3r) f3rVar).a;
                } else {
                    if (!nnxVar.equals(lnx.INSTANCE)) {
                        k530.a();
                        return null;
                    }
                    y2rVar = ((b3r) f3rVar).b;
                }
            } else if (!(f3rVar instanceof e3r) && !(f3rVar instanceof d3r) && !Intrinsics.f(f3rVar, c3r.a)) {
                k530.a();
                return null;
            }
            nvkVar.i = 1;
            if (addVar.emit(y2rVar, nvkVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    private final Object j(Object obj, Continuation continuation) {
        odl odlVar;
        Object obj2;
        if (continuation instanceof odl) {
            odlVar = (odl) continuation;
            int i = odlVar.i;
            if ((i & Level.ALL_INT) != 0) {
                odlVar.i = i - Level.ALL_INT;
            } else {
                odlVar = new odl(this, continuation);
            }
        } else {
            odlVar = new odl(this, continuation);
        }
        Object obj3 = odlVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = odlVar.i;
        if (i2 == 0) {
            hzg.W(obj3);
            add addVar = (add) this.c;
            Object objA = (hel) obj;
            boolean z = objA instanceof gel;
            gel gelVar = z ? (gel) objA : null;
            fel felVar = gelVar != null ? gelVar.d : null;
            bel belVar = felVar instanceof bel ? (bel) felVar : null;
            if (z && belVar != null) {
                tfg tfgVar = belVar.a;
                List<udl> list = tfgVar.b;
                if (!list.isEmpty()) {
                    int iA = rjk.a(jz4.q(10, tfgVar));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (udl udlVar : list) {
                        long j = udlVar.a;
                        long j2 = udlVar.b;
                        v30 v30Var = new v30(j);
                        if (((gel) objA).g) {
                            obj2 = rdl.a;
                        } else {
                            ftg ftgVar = (ftg) this.d;
                            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ftgVar.h;
                            am9 am9Var = new am9(j, j2);
                            final pdl pdlVar = new pdl(ftgVar, j, j2, (mr4) this.e);
                            Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(am9Var, new Function() { // from class: qdl
                                @Override // java.util.function.Function
                                public final /* synthetic */ Object apply(Object obj4) {
                                    return pdlVar.invoke(obj4);
                                }
                            });
                            objComputeIfAbsent.getClass();
                            obj2 = (c6x) objComputeIfAbsent;
                        }
                        linkedHashMap.put(v30Var, obj2);
                    }
                    objA = gel.a((gel) objA, null, null, linkedHashMap, false, 95);
                }
            }
            odlVar.i = 1;
            if (addVar.emit(objA, odlVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj3);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x008e A[LOOP:1: B:11:0x004b->B:23:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0091 A[EDGE_INSN: B:32:0x0091->B:24:0x0091 BREAK  A[LOOP:1: B:11:0x004b->B:23:0x008e], SYNTHETIC] */
    private final Object k(Object obj, Continuation continuation) {
        ((Boolean) obj).getClass();
        bd1 bd1Var = new bd1((nuu) ((nqw) ((pp00) this.c).d).getValue());
        sqw sqwVar = (sqw) this.d;
        for (bd1 bd1Var2 : CollectionsKt.M0(sqwVar.d)) {
            if (!Intrinsics.f(bd1Var2, bd1Var)) {
                sqwVar.remove(bd1Var2);
            }
        }
        tgl tglVar = (tgl) this.e;
        long[] jArr = tglVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = tglVar.b[i4];
                            float f = tglVar.c[i4];
                            if (!Intrinsics.f((bd1) obj2, bd1Var)) {
                                tglVar.e(i4);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    private final Object l(Object obj, Continuation continuation) {
        sql sqlVar;
        b40 b40Var = (b40) this.d;
        if (continuation instanceof sql) {
            sqlVar = (sql) continuation;
            int i = sqlVar.i;
            if ((i & Level.ALL_INT) != 0) {
                sqlVar.i = i - Level.ALL_INT;
            } else {
                sqlVar = new sql(this, continuation);
            }
        } else {
            sqlVar = new sql(this, continuation);
        }
        Object obj2 = sqlVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sqlVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            Pair pair = new Pair(b40Var, b40Var.getRemoteId() > 0 ? ((uql) this.e).b.x(b40Var, (Integer) obj) : null);
            sqlVar.i = 1;
            if (addVar.emit(pair, sqlVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0098, code lost:
    
        if (r0.emit(r1, r5) == r6) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object m(java.lang.Object r19, kotlin.coroutines.Continuation r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r20
            java.lang.Object r2 = r0.e
            com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$FromDeepLink$MapLoaded r2 = (com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$FromDeepLink.MapLoaded) r2
            long r2 = r2.b
            java.lang.Object r4 = r0.d
            com.qazaqtour.qazaqtour.ui.navigator.a r4 = (com.qazaqtour.qazaqtour.ui.navigator.a) r4
            boolean r5 = r1 instanceof defpackage.hem
            if (r5 == 0) goto L21
            r5 = r1
            hem r5 = (defpackage.hem) r5
            int r6 = r5.i
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L21
            int r6 = r6 - r7
            r5.i = r6
            goto L26
        L21:
            hem r5 = new hem
            r5.<init>(r0, r1)
        L26:
            java.lang.Object r1 = r5.h
            vo6 r6 = defpackage.vo6.COROUTINE_SUSPENDED
            int r7 = r5.i
            r8 = 2
            r9 = 1
            r10 = 0
            if (r7 == 0) goto L45
            if (r7 == r9) goto L3f
            if (r7 != r8) goto L39
            defpackage.hzg.W(r1)
            goto L9b
        L39:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r10
        L3f:
            add r0 = r5.j
            defpackage.hzg.W(r1)
            goto L5f
        L45:
            defpackage.hzg.W(r1)
            java.lang.Object r0 = r0.c
            add r0 = (defpackage.add) r0
            r1 = r19
            sm2 r1 = (defpackage.sm2) r1
            r7s r1 = r4.o
            sgm r7 = defpackage.sgm.DEEPLINK
            r5.j = r0
            r5.i = r9
            java.lang.Object r1 = r1.q(r2, r7, r5)
            if (r1 != r6) goto L5f
            goto L9a
        L5f:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            ofy r4 = r4.W
            if (r1 == 0) goto L77
            tfj r1 = r4.a()
            java.lang.String r2 = "Successfully loaded map into track recorder from deep link"
            r3 = 12
            java.lang.String r4 = "NavigatorFragmentViewModel"
            defpackage.tfj.i(r1, r4, r2, r10, r3)
            goto L8e
        L77:
            tfj r11 = r4.a()
            java.lang.String r1 = "failed to load map "
            java.lang.String r4 = " into track recorder"
            java.lang.String r13 = defpackage.d6e.j(r2, r1, r4)
            r16 = 0
            r17 = 28
            java.lang.String r12 = "NavigatorFragmentViewModel"
            r14 = 0
            r15 = 0
            defpackage.tfj.h(r11, r12, r13, r14, r15, r16, r17)
        L8e:
            kotlin.Unit r1 = kotlin.Unit.a
            r5.j = r10
            r5.i = r8
            java.lang.Object r0 = r0.emit(r1, r5)
            if (r0 != r6) goto L9b
        L9a:
            return r6
        L9b:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm.m(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009a, code lost:
    
        if (r0.emit(r1, r3) == r4) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object n(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            java.lang.Object r2 = r0.d
            com.qazaqtour.qazaqtour.ui.navigator.a r2 = (com.qazaqtour.qazaqtour.ui.navigator.a) r2
            boolean r3 = r1 instanceof defpackage.lem
            if (r3 == 0) goto L1b
            r3 = r1
            lem r3 = (defpackage.lem) r3
            int r4 = r3.i
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1b
            int r4 = r4 - r5
            r3.i = r4
            goto L20
        L1b:
            lem r3 = new lem
            r3.<init>(r0, r1)
        L20:
            java.lang.Object r1 = r3.h
            vo6 r4 = defpackage.vo6.COROUTINE_SUSPENDED
            int r5 = r3.i
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L3f
            if (r5 == r7) goto L39
            if (r5 != r6) goto L33
            defpackage.hzg.W(r1)
            goto L9d
        L33:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r8
        L39:
            add r0 = r3.j
            defpackage.hzg.W(r1)
            goto L68
        L3f:
            defpackage.hzg.W(r1)
            java.lang.Object r1 = r0.c
            add r1 = (defpackage.add) r1
            r5 = r18
            sm2 r5 = (defpackage.sm2) r5
            r7s r5 = r2.o
            java.lang.Object r0 = r0.e
            com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$FromDeepLink$TrailLoaded r0 = (com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$FromDeepLink.TrailLoaded) r0
            long r9 = r0.b
            sgm r0 = defpackage.sgm.DEEPLINK
            tew r0 = r5.r(r9, r0)
            r3.j = r1
            r3.i = r7
            java.lang.Object r0 = defpackage.p45.n(r0, r3)
            if (r0 != r4) goto L63
            goto L9c
        L63:
            r16 = r1
            r1 = r0
            r0 = r16
        L68:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            ofy r2 = r2.W
            if (r1 == 0) goto L80
            tfj r1 = r2.a()
            java.lang.String r2 = "Successfully loaded trail into track recorder from deep link"
            r5 = 12
            java.lang.String r7 = "NavigatorFragmentViewModel"
            defpackage.tfj.i(r1, r7, r2, r8, r5)
            goto L90
        L80:
            tfj r9 = r2.a()
            r14 = 0
            r15 = 28
            java.lang.String r10 = "NavigatorFragmentViewModel"
            java.lang.String r11 = "failed to load trail into track recorder"
            r12 = 0
            r13 = 0
            defpackage.tfj.h(r9, r10, r11, r12, r13, r14, r15)
        L90:
            kotlin.Unit r1 = kotlin.Unit.a
            r3.j = r8
            r3.i = r6
            java.lang.Object r0 = r0.emit(r1, r3)
            if (r0 != r4) goto L9d
        L9c:
            return r4
        L9d:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm.n(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Object o(Object obj, Continuation continuation) {
        h5n h5nVar = (h5n) obj;
        if (((Boolean) ((c6x) this.c).getValue()).booleanValue()) {
            return Unit.a;
        }
        zks zksVar = (zks) this.d;
        if (zksVar.b) {
            zksVar.b = false;
        }
        Object objC6 = ((zum) this.e).C6(h5nVar, continuation);
        return objC6 == vo6.COROUTINE_SUSPENDED ? objC6 : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    private final Object p(Object obj, Continuation continuation) {
        eko ekoVar;
        ZoneId zoneId = (ZoneId) this.e;
        if (continuation instanceof eko) {
            ekoVar = (eko) continuation;
            int i = ekoVar.i;
            if ((i & Level.ALL_INT) != 0) {
                ekoVar.i = i - Level.ALL_INT;
            } else {
                ekoVar = new eko(this, continuation);
            }
        } else {
            ekoVar = new eko(this, continuation);
        }
        Object obj2 = ekoVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ekoVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            olo oloVar = (olo) obj;
            fko fkoVar = (fko) this.d;
            long j = oloVar.a;
            zoneId.getClass();
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(wu9.f(j)), zoneId);
            zonedDateTimeOfInstant.getClass();
            fkoVar.a.l(zonedDateTimeOfInstant);
            bko bkoVar = new bko(oloVar.a, zoneId);
            ekoVar.i = 1;
            if (addVar.emit(bkoVar, ekoVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object b(SurfaceView surfaceView, Continuation continuation) {
        frh frhVar;
        xtx xtxVar = (xtx) this.c;
        if (continuation instanceof frh) {
            frhVar = (frh) continuation;
            int i = frhVar.k;
            if ((i & Level.ALL_INT) != 0) {
                frhVar.k = i - Level.ALL_INT;
            } else {
                frhVar = new frh(this, continuation);
            }
        } else {
            frhVar = new frh(this, continuation);
        }
        Object obj = frhVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = frhVar.k;
        byte b = 1;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            surfaceView = frhVar.h;
        }
        hzg.W(obj);
        while (((Boolean) ((nqw) xtxVar.a).getValue()).booleanValue()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            try {
                PixelCopy.request(surfaceView, bitmapCreateBitmap, new mw1((Function1) this.e, bitmapCreateBitmap, b), new Handler(Looper.getMainLooper()));
            } catch (Throwable th) {
                y.b("LaunchSurfaceRecorder", "PixelCopy request failed", th);
            }
            frhVar.h = surfaceView;
            frhVar.k = 1;
            if (cn1.I(33L, frhVar) == vo6Var) {
                return vo6Var;
            }
        }
        if (!((Boolean) ((nqw) xtxVar.b).getValue()).booleanValue()) {
            ((Function0) this.d).invoke();
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public Object d(boolean z, Continuation continuation) {
        qgr qgrVar;
        Integer num;
        int i = ((mfr) this.d).d;
        h0p h0pVar = (h0p) this.c;
        if (continuation instanceof qgr) {
            qgrVar = (qgr) continuation;
            int i2 = qgrVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                qgrVar.k = i2 - Level.ALL_INT;
            } else {
                qgrVar = new qgr(this, continuation);
            }
        } else {
            qgrVar = new qgr(this, continuation);
        }
        Object obj = qgrVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = qgrVar.k;
        Integer num2 = null;
        if (i3 == 0) {
            hzg.W(obj);
            if (!z) {
                xzo xzoVar = h0pVar.d;
                xzo xzoVar2 = h0pVar.d;
                if (xzoVar.c() > i) {
                    num2 = new Integer(1);
                } else if (xzoVar2.c() < i) {
                    num2 = new Integer(-1);
                }
                if (xzoVar2.d() != 0.0f) {
                    int iIntValue = num2 != null ? num2.intValue() : 0;
                    qgrVar.h = num2;
                    qgrVar.k = 1;
                    if (h0p.t(h0pVar, i + iIntValue, qgrVar) == vo6Var) {
                        return vo6Var;
                    }
                    num = num2;
                } else if (num2 != null) {
                    ((Function1) this.e).invoke(num2);
                }
            }
            return Unit.a;
        }
        if (i3 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        num = qgrVar.h;
        hzg.W(obj);
        num2 = num;
        if (num2 != null) {
            ((Function1) this.e).invoke(num2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x031d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0333  */
    /* JADX WARN: Code duplicated, block: B:215:0x0447  */
    /* JADX WARN: Code duplicated, block: B:260:0x054b  */
    /* JADX WARN: Code duplicated, block: B:282:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:305:0x0630  */
    /* JADX WARN: Code duplicated, block: B:328:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:350:0x0712  */
    /* JADX WARN: Code duplicated, block: B:352:0x072c  */
    /* JADX WARN: Code duplicated, block: B:353:0x072f  */
    /* JADX WARN: Code duplicated, block: B:355:0x0732  */
    /* JADX WARN: Code duplicated, block: B:356:0x0735  */
    /* JADX WARN: Code duplicated, block: B:359:0x075f  */
    /* JADX WARN: Code duplicated, block: B:360:0x0766  */
    /* JADX WARN: Code duplicated, block: B:362:0x078b  */
    /* JADX WARN: Code duplicated, block: B:436:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b1  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v24 java.lang.Object, still in use, count: 2, list:
          (r9v24 java.lang.Object) from 0x070e: PHI (r9 I:??) = (r9v21 java.lang.Object), (r9v24 java.lang.Object) binds: [B:347:0x070d, B:575:0x070e] A[DONT_GENERATE, DONT_INLINE]
          (r9v24 java.lang.Object) from 0x06f9: CHECK_CAST (yiz) (r9v24 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.add
    public final java.lang.Object emit(java.lang.Object r40, kotlin.coroutines.Continuation r41) {
        /*
            Method dump skipped, instruction units count: 3420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ pm(els elsVar, Object obj, add addVar, byte b) {
        this.b = b;
        this.d = elsVar;
        this.e = obj;
        this.c = addVar;
    }

    public /* synthetic */ pm(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
