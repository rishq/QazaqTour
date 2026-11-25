package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.FrameLayout;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.explore.a;
import com.qazaqtour.qazaqtour.ui.parks.ParkDetailsActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ybk implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ybk(Object obj, ack ackVar, byte b) {
        this.b = b;
        this.d = obj;
        this.c = ackVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object e(Object obj, Continuation continuation) {
        yvo yvoVar;
        if (continuation instanceof yvo) {
            yvoVar = (yvo) continuation;
            int i = yvoVar.i;
            if ((i & Level.ALL_INT) != 0) {
                yvoVar.i = i - Level.ALL_INT;
            } else {
                yvoVar = new yvo(this, continuation);
            }
        } else {
            yvoVar = new yvo(this, continuation);
        }
        Object obj2 = yvoVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yvoVar.i;
        jvo jvoVar = null;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            if (((Boolean) obj).booleanValue()) {
                luo luoVar = (luo) ((xuo) this.d);
                ArrayList arrayList = luoVar.c;
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    jvoVar = new jvo(luoVar.d, luoVar.a, isg.c0(arrayList), luoVar.e);
                }
            }
            yvoVar.i = 1;
            if (addVar.emit(jvoVar, yvoVar) == vo6Var) {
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

    private final Object f(Object obj, Continuation continuation) {
        sso ssoVar = (sso) obj;
        Continuation continuation2 = null;
        if (Build.ID != null && Log.isLoggable("Paging", 2)) {
            Log.v("Paging", "Collected " + ssoVar, null);
        }
        v72 v72Var = (v72) this.c;
        Object objK0 = ln1.K0(v72Var.a, new tqg(ssoVar, v72Var, (p0p) this.d, continuation2, (byte) 14), continuation);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
    
        if (r10.emit(r11, r7) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object g(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.d
            k6p r0 = (defpackage.k6p) r0
            boolean r1 = r12 instanceof defpackage.h6p
            if (r1 == 0) goto L18
            r1 = r12
            h6p r1 = (defpackage.h6p) r1
            int r2 = r1.i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.i = r2
        L16:
            r7 = r1
            goto L1e
        L18:
            h6p r1 = new h6p
            r1.<init>(r10, r12)
            goto L16
        L1e:
            java.lang.Object r12 = r7.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r7.i
            r8 = 2
            r3 = 1
            r9 = 0
            if (r2 == 0) goto L3d
            if (r2 == r3) goto L37
            if (r2 != r8) goto L31
            defpackage.hzg.W(r12)
            goto L7a
        L31:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r9
        L37:
            add r10 = r7.j
            defpackage.hzg.W(r12)
            goto L6d
        L3d:
            defpackage.hzg.W(r12)
            java.lang.Object r10 = r10.c
            add r10 = (defpackage.add) r10
            java.lang.Number r11 = (java.lang.Number) r11
            long r11 = r11.longValue()
            ofy r2 = r0.j
            tfj r2 = r2.a()
            java.lang.String r4 = "Deleting area download with id "
            java.lang.String r4 = defpackage.d6e.i(r11, r4)
            r5 = 12
            java.lang.String r6 = "ParkAndAreaToolboxViewModel"
            defpackage.tfj.b(r2, r6, r4, r9, r5)
            sb60 r2 = r0.h
            r7.j = r10
            r7.i = r3
            r5 = 1
            r6 = 1
            r3 = r11
            java.lang.Object r11 = r2.m(r3, r5, r6, r7)
            if (r11 != r1) goto L6d
            goto L79
        L6d:
            kotlin.Unit r11 = kotlin.Unit.a
            r7.j = r9
            r7.i = r8
            java.lang.Object r10 = r10.emit(r11, r7)
            if (r10 != r1) goto L7a
        L79:
            return r1
        L7a:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ybk.g(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    private final Object h(Object obj, Continuation continuation) {
        i7p i7pVar;
        ParkDetailsActivity parkDetailsActivity = (ParkDetailsActivity) this.d;
        if (continuation instanceof i7p) {
            i7pVar = (i7p) continuation;
            int i = i7pVar.i;
            if ((i & Level.ALL_INT) != 0) {
                i7pVar.i = i - Level.ALL_INT;
            } else {
                i7pVar = new i7p(this, continuation);
            }
        } else {
            i7pVar = new i7p(this, continuation);
        }
        Object obj2 = i7pVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i7pVar.i;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            v8p v8pVar = (v8p) obj;
            if (v8pVar != null) {
                if (v8pVar instanceof s8p) {
                    int i3 = ParkDetailsActivity.A;
                    ln1.f0(vbh.B(parkDetailsActivity.getLifecycle()), null, null, new j7p(parkDetailsActivity, (s8p) v8pVar, null), 3);
                } else if (v8pVar instanceof o8p) {
                    parkDetailsActivity.finish();
                } else if (v8pVar instanceof t8p) {
                    t8p t8pVar = (t8p) v8pVar;
                    int i4 = ParkDetailsActivity.A;
                    wvh wvhVar = parkDetailsActivity.t;
                    if (wvhVar == null) {
                        Intrinsics.l("saveToListItemClickHandlerProvider");
                        throw null;
                    }
                    Object obj3 = wvhVar.get();
                    obj3.getClass();
                    ((jiu) obj3).b(t8pVar.a, x120.Trail, vbh.B(parkDetailsActivity.getLifecycle()));
                } else if (v8pVar instanceof q8p) {
                    dol dolVar = parkDetailsActivity.u;
                    if (dolVar == null) {
                        Intrinsics.l("navHostController");
                        throw null;
                    }
                    s7p s7pVar = ((q8p) v8pVar).a;
                    if (s7pVar instanceof q7p) {
                        dol.d(dolVar, "park_details", null, 6);
                    } else {
                        if (!(s7pVar instanceof r7p)) {
                            k530.a();
                            return null;
                        }
                        dol.d(dolVar, "park_details_search", null, 6);
                    }
                } else if (v8pVar instanceof p8p) {
                    p8p p8pVar = (p8p) v8pVar;
                    int i5 = ParkDetailsActivity.A;
                    phm phmVar = parkDetailsActivity.v;
                    if (phmVar == null) {
                        Intrinsics.l("parkDetailsNavigation");
                        throw null;
                    }
                    ut3.l0(ln1.B0(ln1.S(((r7s) phmVar.d).r(p8pVar.a.b, sgm.MAP_INSET)), "ParkDetailsNavigationImpl", null, new d32(parkDetailsActivity, b), 2), parkDetailsActivity);
                } else if (v8pVar instanceof u8p) {
                    y60 y60Var = ((u8p) v8pVar).a;
                    int i6 = ParkDetailsActivity.A;
                    phm phmVar2 = parkDetailsActivity.v;
                    if (phmVar2 == null) {
                        Intrinsics.l("parkDetailsNavigation");
                        throw null;
                    }
                    Context context = (Context) phmVar2.c;
                    context.startActivity(a.a(context, y60Var, false, 28));
                } else if (v8pVar instanceof r8p) {
                    long j = ((r8p) v8pVar).a;
                    int i7 = ParkDetailsActivity.A;
                    if (parkDetailsActivity.v == null) {
                        Intrinsics.l("parkDetailsNavigation");
                        throw null;
                    }
                    y supportFragmentManager = parkDetailsActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    k7p k7pVar = parkDetailsActivity.y;
                    if (k7pVar == null) {
                        Intrinsics.l("parkDetailsActivityViewBinding");
                        throw null;
                    }
                    new zxm(supportFragmentManager, (FrameLayout) k7pVar.t.c).J(new aki(j));
                }
                Unit unit = Unit.a;
                i7pVar.i = 1;
                if (addVar.emit(unit, i7pVar) == vo6Var) {
                    return vo6Var;
                }
            }
            k530.a();
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj2);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0098, code lost:
    
        if (r0.a((defpackage.wpl) r15, r9) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(kotlin.Pair r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.c
            uql r0 = (defpackage.uql) r0
            boolean r1 = r15 instanceof defpackage.iql
            if (r1 == 0) goto L18
            r1 = r15
            iql r1 = (defpackage.iql) r1
            int r2 = r1.l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.l = r2
        L16:
            r9 = r1
            goto L1e
        L18:
            iql r1 = new iql
            r1.<init>(r13, r15)
            goto L16
        L1e:
            java.lang.Object r15 = r9.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r9.l
            r10 = 2
            r3 = 1
            r11 = 0
            if (r2 == 0) goto L40
            if (r2 == r3) goto L38
            if (r2 != r10) goto L32
            defpackage.hzg.W(r15)
            goto L9b
        L32:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r11
        L38:
            int r13 = r9.i
            uql r0 = r9.h
            defpackage.hzg.W(r15)
            goto L8c
        L40:
            defpackage.hzg.W(r15)
            java.lang.Object r15 = r14.b
            fql r15 = (defpackage.fql) r15
            java.lang.Object r14 = r14.c
            android.location.Location r14 = (android.location.Location) r14
            e6x r2 = r0.p
            java.lang.Object r2 = r2.getValue()
            gql r2 = (defpackage.gql) r2
            boolean r2 = r2.a
            if (r2 != 0) goto L63
            e6x r2 = r0.r
            java.lang.Object r2 = r2.getValue()
            if (r2 == 0) goto L60
            goto L63
        L60:
            r2 = 0
            r12 = r2
            goto L64
        L63:
            r12 = r3
        L64:
            if (r12 != 0) goto L9e
            eql r2 = r0.g
            r4 = r3
            b40 r3 = r15.b
            r5 = r4
            rj00 r4 = r15.c
            vie r14 = defpackage.c0f.N(r14)
            java.lang.Object r13 = r13.d
            r6 = r13
            java.util.Set r6 = (java.util.Set) r6
            kee r13 = r15.a
            boolean r7 = r13.b
            boolean r8 = r13.c
            r9.h = r0
            r9.i = r12
            r9.l = r5
            r5 = r14
            java.lang.Object r15 = r2.e(r3, r4, r5, r6, r7, r8, r9)
            if (r15 != r1) goto L8b
            goto L9a
        L8b:
            r13 = r12
        L8c:
            wpl r15 = (defpackage.wpl) r15
            r9.h = r11
            r9.i = r13
            r9.l = r10
            java.lang.Object r13 = r0.a(r15, r9)
            if (r13 != r1) goto L9b
        L9a:
            return r1
        L9b:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        L9e:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ybk.b(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0345  */
    /* JADX WARN: Code duplicated, block: B:103:0x0347  */
    /* JADX WARN: Code duplicated, block: B:108:0x0358  */
    /* JADX WARN: Code duplicated, block: B:111:0x0366  */
    /* JADX WARN: Code duplicated, block: B:112:0x036a  */
    /* JADX WARN: Code duplicated, block: B:115:0x038a  */
    /* JADX WARN: Code duplicated, block: B:121:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:124:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:132:0x03f1 A[PHI: r3 r4 r7 r13
  0x03f1: PHI (r3v54 to6) = (r3v49 to6), (r3v55 to6) binds: [B:123:0x03c0, B:131:0x03f0] A[DONT_GENERATE, DONT_INLINE]
  0x03f1: PHI (r4v43 sto) = (r4v35 sto), (r4v44 sto) binds: [B:123:0x03c0, B:131:0x03f0] A[DONT_GENERATE, DONT_INLINE]
  0x03f1: PHI (r7v52 e1j) = (r7v45 e1j), (r7v53 e1j) binds: [B:123:0x03c0, B:131:0x03f0] A[DONT_GENERATE, DONT_INLINE]
  0x03f1: PHI (r13v53 h1j) = (r13v48 h1j), (r13v58 h1j) binds: [B:123:0x03c0, B:131:0x03f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x03ff A[PHI: r0 r8 r12 r13
  0x03ff: PHI (r0v46 sto) = (r0v21 sto), (r0v49 sto) binds: [B:94:0x0309, B:132:0x03f1] A[DONT_GENERATE, DONT_INLINE]
  0x03ff: PHI (r8v31 e1j) = (r8v19 e1j), (r8v32 e1j) binds: [B:94:0x0309, B:132:0x03f1] A[DONT_GENERATE, DONT_INLINE]
  0x03ff: PHI (r12v52 to6) = (r12v26 to6), (r12v55 to6) binds: [B:94:0x0309, B:132:0x03f1] A[DONT_GENERATE, DONT_INLINE]
  0x03ff: PHI (r13v51 h1j) = (r13v25 h1j), (r13v53 h1j) binds: [B:94:0x0309, B:132:0x03f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:141:0x0407 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x0409  */
    /* JADX WARN: Code duplicated, block: B:145:0x0423  */
    /* JADX WARN: Code duplicated, block: B:148:0x043e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0440  */
    /* JADX WARN: Code duplicated, block: B:154:0x044f  */
    /* JADX WARN: Code duplicated, block: B:157:0x045c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0460  */
    /* JADX WARN: Code duplicated, block: B:161:0x047d  */
    /* JADX WARN: Code duplicated, block: B:167:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:170:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:173:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:177:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x022e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0247 A[LOOP:0: B:56:0x0241->B:58:0x0247, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x025f  */
    /* JADX WARN: Code duplicated, block: B:65:0x026b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0270  */
    /* JADX WARN: Code duplicated, block: B:69:0x028e  */
    /* JADX WARN: Code duplicated, block: B:75:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:86:0x02f5 A[PHI: r3 r4 r7 r13
  0x02f5: PHI (r3v29 to6) = (r3v24 to6), (r3v30 to6) binds: [B:77:0x02c5, B:85:0x02f4] A[DONT_GENERATE, DONT_INLINE]
  0x02f5: PHI (r4v16 sto) = (r4v8 sto), (r4v17 sto) binds: [B:77:0x02c5, B:85:0x02f4] A[DONT_GENERATE, DONT_INLINE]
  0x02f5: PHI (r7v28 e1j) = (r7v22 e1j), (r7v29 e1j) binds: [B:77:0x02c5, B:85:0x02f4] A[DONT_GENERATE, DONT_INLINE]
  0x02f5: PHI (r13v27 h1j) = (r13v22 h1j), (r13v32 h1j) binds: [B:77:0x02c5, B:85:0x02f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x0303 A[PHI: r0 r8 r12 r13
  0x0303: PHI (r0v21 sto) = (r0v1 sto), (r0v24 sto) binds: [B:61:0x025d, B:86:0x02f5] A[DONT_GENERATE, DONT_INLINE]
  0x0303: PHI (r8v19 e1j) = (r8v3 e1j), (r8v21 e1j) binds: [B:61:0x025d, B:86:0x02f5] A[DONT_GENERATE, DONT_INLINE]
  0x0303: PHI (r12v26 to6) = (r12v6 to6), (r12v29 to6) binds: [B:61:0x025d, B:86:0x02f5] A[DONT_GENERATE, DONT_INLINE]
  0x0303: PHI (r13v25 h1j) = (r13v8 h1j), (r13v27 h1j) binds: [B:61:0x025d, B:86:0x02f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x030b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x030d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0328  */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x03d8, code lost:
    
        if (r12.a(r1) == r2) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02dc, code lost:
    
        if (r12.a(r1) == r2) goto L172;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [ybk] */
    /* JADX WARN: Type inference failed for: r12v1, types: [mil] */
    /* JADX WARN: Type inference failed for: r12v14, types: [mil] */
    /* JADX WARN: Type inference failed for: r12v2, types: [mil] */
    /* JADX WARN: Type inference failed for: r12v3, types: [mil] */
    /* JADX WARN: Type inference failed for: r12v38, types: [mil] */
    /* JADX WARN: Type inference failed for: r12v64, types: [mil] */
    /* JADX WARN: Type inference failed for: r12v85 */
    /* JADX WARN: Type inference failed for: r12v86 */
    /* JADX WARN: Type inference failed for: r12v88 */
    /* JADX WARN: Type inference failed for: r12v89 */
    /* JADX WARN: Type inference failed for: r12v91 */
    /* JADX WARN: Type inference failed for: r12v92 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 1306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ybk.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0297  */
    /* JADX WARN: Code duplicated, block: B:142:0x0356  */
    /* JADX WARN: Code duplicated, block: B:143:0x0359  */
    /* JADX WARN: Code duplicated, block: B:154:0x0388  */
    /* JADX WARN: Code duplicated, block: B:174:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:190:0x042a  */
    /* JADX WARN: Code duplicated, block: B:206:0x046e  */
    /* JADX WARN: Code duplicated, block: B:228:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:246:0x0518  */
    /* JADX WARN: Code duplicated, block: B:266:0x0562  */
    /* JADX WARN: Code duplicated, block: B:299:0x0610  */
    /* JADX WARN: Code duplicated, block: B:327:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:369:0x0782  */
    /* JADX WARN: Code duplicated, block: B:371:0x078a  */
    /* JADX WARN: Code duplicated, block: B:391:0x084a  */
    /* JADX WARN: Code duplicated, block: B:400:0x0866  */
    /* JADX WARN: Code duplicated, block: B:416:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:431:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:466:0x09af  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:91:0x021a  */
    /* JADX WARN: Code duplicated, block: B:93:0x022a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0256  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x0256 -> B:97:0x0257). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x0263 -> B:99:0x0269). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.add
    public final java.lang.Object emit(java.lang.Object r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instruction units count: 3048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ybk.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ ybk(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
