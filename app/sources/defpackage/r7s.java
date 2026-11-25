package defpackage;

import android.content.SharedPreferences;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.track.util.MapVerifier;
import com.qazaqtour.qazaqtour.track.util.SimpleRecorderContentManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r7s implements SimpleRecorderContentManager, s7s, a7s {
    public final g0r a;
    public final hm2 b;
    public final sfk c;
    public final gvi d;
    public final ti00 e;
    public final MapVerifier f;
    public final io6 g;
    public final to6 h;
    public final ez6 i;
    public final afz j;
    public final vge k;
    public final ofy l;
    public final und m;
    public final v93 n;
    public volatile b40 o;
    public volatile boolean p;
    public final ycd q;
    public final AtomicReference r;
    public final AtomicReference s;
    public final oil t;
    public y1x u;

    public r7s(g0r g0rVar, hm2 hm2Var, c7s c7sVar, sfk sfkVar, gvi gviVar, ti00 ti00Var, MapVerifier mapVerifier, k8r k8rVar, io6 io6Var, to6 to6Var, ez6 ez6Var, afz afzVar, vge vgeVar, ofy ofyVar, und undVar) {
        Object next;
        g0rVar.getClass();
        hm2Var.getClass();
        c7sVar.getClass();
        sfkVar.getClass();
        gviVar.getClass();
        ti00Var.getClass();
        k8rVar.getClass();
        io6Var.getClass();
        to6Var.getClass();
        ofyVar.getClass();
        undVar.getClass();
        this.a = g0rVar;
        this.b = hm2Var;
        this.c = sfkVar;
        this.d = gviVar;
        this.e = ti00Var;
        this.f = mapVerifier;
        this.g = io6Var;
        this.h = to6Var;
        this.i = ez6Var;
        this.j = afzVar;
        this.k = vgeVar;
        this.l = ofyVar;
        this.m = undVar;
        d7s d7sVar = d7s.h;
        this.n = v93.r(syi.H());
        Continuation continuation = null;
        this.q = j740.v(ued.c(c0s.a(new zhd(j(), (byte) 0)), new k1g(continuation, (Object) this, (byte) 21)));
        this.r = new AtomicReference(null);
        this.s = new AtomicReference(null);
        SharedPreferences sharedPreferences = g0rVar.a;
        long j = sharedPreferences.getLong("MAP_LOCAL_ID_TO_FOLLOW", 0L);
        long j2 = sharedPreferences.getLong("TRAIL_REMOTE_ID", 0L);
        String string = sharedPreferences.getString("TRACKER_TRAIL_NAME", "");
        float f = sharedPreferences.getFloat("TRACKER_TRAIL_GEOSTATS_LENGTH", 0.0f);
        float f2 = sharedPreferences.getFloat("TRACKER_TRAIL_GEOSTATS_ELEVATION_GAIN", 0.0f);
        Iterator<E> it = sgm.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((sgm) next).name(), sharedPreferences.getString("TRACKER_MAP_LOAD_SOURCE", "")));
        sgm sgmVar = (sgm) next;
        e7s e7sVar = new e7s(j, j2, false, sgmVar == null ? sgm.PREFERENCES_MANAGER_UNKNOWN : sgmVar, (!mbj.h0(string) || f == 0.0f || f2 == 0.0f) ? null : new f7s(string, f, f2));
        boolean zT = this.b.k.t();
        ofy ofyVar2 = this.l;
        if (zT) {
            tfj.b(ofyVar2.a(), "RecorderContentManager", "init - " + e7sVar, null, 12);
            ln1.f0(this.h, this.g, null, new oa0((Object) this, (Object) e7sVar, continuation, (byte) 26), 2);
        } else {
            tfj.b(ofyVar2.a(), "RecorderContentManager", "No authenticated user - clearing followed maps", null, 12);
            r01.d(s39.z("Recorder_Content_Cleared"), null);
            c().l(tvu.a).i();
        }
        this.t = uq50.f();
    }

    public static d7s u(r7s r7sVar, e7s e7sVar, Long l, t60 t60Var, int i) {
        if ((i & 1) != 0) {
            l = null;
        }
        t60 t60Var2 = (i & 2) != 0 ? null : t60Var;
        r7sVar.getClass();
        return new d7s(l != null ? l.longValue() : e7sVar.a, e7sVar.b, e7sVar.c, e7sVar.d, t60Var2, 64);
    }

    public final tew c() {
        e7s e7sVarO = o();
        ofy ofyVar = this.l;
        tfj tfjVarA = ofyVar.a();
        d7s d7sVar = (d7s) this.r.get();
        Continuation continuation = null;
        tfj.i(tfjVarA, "RecorderContentManager", "clearMapToFollow - restoreResult=" + e7sVarO + ", finalizedContent=" + (d7sVar != null ? Long.valueOf(d7sVar.a) : null), null, 12);
        Pair pair = e7sVarO != null ? new Pair(e7sVarO, un2.KEEP) : new Pair(new e7s(0L, 0L, false, sgm.CLEAR_ROUTE, null), un2.DELETE);
        e7s e7sVar = (e7s) pair.b;
        un2 un2Var = (un2) pair.c;
        tfj.i(ofyVar.a(), "RecorderContentManager", "clearMapToFollow - newRequest=" + e7sVar + ", action=" + un2Var, null, 12);
        rew rewVarS = oo3.S(h.b, new gmq((Object) this, (Object) e7sVar, (Object) un2Var, continuation, (byte) 12));
        byte b = 2;
        return new tew(rewVarS, new qo4(new vz(this, (byte) 23), b), b);
    }

    public final Object d(yk6 yk6Var) {
        e7s e7sVarO = o();
        ofy ofyVar = this.l;
        tfj tfjVarA = ofyVar.a();
        d7s d7sVar = (d7s) this.r.get();
        tfj.i(tfjVarA, "RecorderContentManager", "clearMapToFollowSuspend - restoreResult=" + e7sVarO + ", finalizedContent=" + (d7sVar != null ? new Long(d7sVar.a) : null), null, 12);
        Pair pair = e7sVarO != null ? new Pair(e7sVarO, un2.KEEP) : new Pair(new e7s(0L, 0L, false, sgm.CLEAR_ROUTE, null), un2.DELETE);
        e7s e7sVar = (e7s) pair.b;
        un2 un2Var = (un2) pair.c;
        tfj.i(ofyVar.a(), "RecorderContentManager", "clearMapToFollowSuspend - request: " + e7sVar + " autoClearRouteAction: " + un2Var, null, 12);
        return m(e7sVar, un2Var, yk6Var);
    }

    public final void e() {
        tfj tfjVarA = this.l.a();
        AtomicReference atomicReference = this.s;
        tfj.i(tfjVarA, "RecorderContentManager", rr4.j(atomicReference.get(), "clearPersistedRouteRestoreCache - "), null, 12);
        atomicReference.set(null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0277  */
    /* JADX WARN: Code duplicated, block: B:103:0x027b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0280  */
    /* JADX WARN: Code duplicated, block: B:106:0x0285  */
    /* JADX WARN: Code duplicated, block: B:109:0x028c  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:115:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:75:0x0209  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0218  */
    /* JADX WARN: Code duplicated, block: B:82:0x021b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0227  */
    /* JADX WARN: Code duplicated, block: B:87:0x022a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x024f  */
    /* JADX WARN: Code duplicated, block: B:94:0x025f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0274  */
    public final Object f(d7s d7sVar, b40 b40Var, t60 t60Var, un2 un2Var, yk6 yk6Var) {
        h7s h7sVar;
        String str;
        hvp hvpVar;
        d7s d7sVar2;
        d7s d7sVar3;
        b40 b40Var2;
        un2 un2Var2;
        t60 t60Var2;
        int i;
        un2 un2Var3;
        boolean z;
        d7s d7sVar4;
        b40 b40Var3;
        Long lA0;
        boolean z2;
        int i2;
        hvp hvpVar2;
        d7s d7sVar5;
        List<xwt> routes;
        int i3;
        sfk sfkVar;
        long j;
        int i4;
        hvp hvpVar3;
        boolean z3;
        b40 b40Var4;
        d7s d7sVar6;
        int i5;
        bf20 bf20Var;
        b40 map;
        ofy ofyVar;
        b40 b40Var5;
        t60 t60Var3;
        d7s d7sVar7;
        AtomicReference atomicReference;
        int i6;
        y60 y60VarD;
        t60 t60Var4 = t60Var;
        if (yk6Var instanceof h7s) {
            h7sVar = (h7s) yk6Var;
            int i7 = h7sVar.s;
            if ((i7 & Level.ALL_INT) != 0) {
                h7sVar.s = i7 - Level.ALL_INT;
            } else {
                h7sVar = new h7s(this, yk6Var);
            }
        } else {
            h7sVar = new h7s(this, yk6Var);
        }
        Object obj = h7sVar.q;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i8 = h7sVar.s;
        if (i8 == 0) {
            hzg.W(obj);
            hvp hvpVar4 = new hvp("RecorderContentManager", "finalizeRequest");
            this.a.j(d7sVar.a, "MAP_LOCAL_ID_TO_FOLLOW");
            this.a.j(d7sVar.b, "TRAIL_REMOTE_ID");
            this.a.k("TRACKER_TRAIL_NAME", t60Var4 != null ? t60Var4.c().b() : null);
            g0r g0rVar = this.a;
            float fD = t60Var4 != null ? (float) t60Var4.h().c().d() : 0.0f;
            SharedPreferences.Editor editorEdit = g0rVar.a.edit();
            editorEdit.putFloat("TRACKER_TRAIL_GEOSTATS_LENGTH", fD);
            editorEdit.apply();
            g0r g0rVar2 = this.a;
            float fB = t60Var4 != null ? (float) t60Var4.h().c().c().b() : 0.0f;
            SharedPreferences.Editor editorEdit2 = g0rVar2.a.edit();
            editorEdit2.putFloat("TRACKER_TRAIL_GEOSTATS_ELEVATION_GAIN", fB);
            editorEdit2.apply();
            g0r g0rVar3 = this.a;
            sgm sgmVar = d7sVar.d;
            g0rVar3.getClass();
            sgmVar.getClass();
            g0rVar3.k("TRACKER_MAP_LOAD_SOURCE", sgmVar.name());
            d7s d7sVar8 = (d7s) this.r.get();
            tfj tfjVarA = this.l.a();
            long j2 = d7sVar.a;
            str = "RecorderContentManager";
            Long l = d7sVar8 != null ? new Long(d7sVar8.a) : null;
            boolean z4 = d7sVar8 != null && d7sVar.a == d7sVar8.a;
            StringBuilder sbU = d6e.u("finalizeRequest - newMapLocalId=", j2, ", currentMapLocalId=", l);
            sbU.append(", equal=");
            sbU.append(z4);
            tfj.i(tfjVarA, str, sbU.toString(), null, 12);
            ez6 ez6Var = this.i;
            h7sVar.h = d7sVar;
            h7sVar.i = b40Var;
            h7sVar.j = t60Var4;
            h7sVar.k = un2Var;
            h7sVar.l = hvpVar4;
            h7sVar.m = d7sVar8;
            h7sVar.s = 1;
            Object objB = ez6Var.b(h7sVar);
            if (objB != obj2) {
                hvpVar = hvpVar4;
                obj = objB;
                d7sVar2 = d7sVar;
                d7sVar3 = d7sVar8;
                b40Var2 = b40Var;
                un2Var2 = un2Var;
            }
            return obj2;
        }
        if (i8 == 1) {
            d7sVar3 = h7sVar.m;
            hvp hvpVar5 = h7sVar.l;
            un2Var2 = h7sVar.k;
            t60 t60Var5 = h7sVar.j;
            b40Var2 = h7sVar.i;
            d7sVar2 = h7sVar.h;
            hzg.W(obj);
            hvpVar = hvpVar5;
            str = "RecorderContentManager";
            t60Var4 = t60Var5;
        } else {
            if (i8 == 2) {
                i2 = h7sVar.o;
                z2 = h7sVar.n;
                hvpVar2 = h7sVar.l;
                un2Var3 = h7sVar.k;
                t60Var2 = h7sVar.j;
                b40Var3 = h7sVar.i;
                d7s d7sVar9 = h7sVar.h;
                hzg.W(obj);
                str = "RecorderContentManager";
                d7sVar4 = d7sVar9;
                hvpVar = hvpVar2;
                z = z2;
                i = i2;
                d7sVar5 = (d7s) this.n.s();
                if (d7sVar5 != null || (bf20Var = d7sVar5.f) == null || (map = bf20Var.getMap()) == null) {
                    routes = null;
                } else {
                    routes = map.getRoutes();
                }
                if (b40Var3 != null || Intrinsics.f(b40Var3.getRoutes(), routes)) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                if (i == 0 || i3 != 0) {
                    sfkVar = this.c;
                    j = d7sVar4.a;
                    h7sVar.h = d7sVar4;
                    h7sVar.i = b40Var3;
                    h7sVar.j = t60Var2;
                    h7sVar.k = un2Var3;
                    h7sVar.l = hvpVar;
                    h7sVar.m = null;
                    h7sVar.n = z;
                    h7sVar.o = i;
                    h7sVar.p = i3;
                    h7sVar.s = 3;
                    if (sfkVar.q0(j, true, h7sVar) != obj2) {
                        int i9 = i;
                        i4 = i3;
                        hvpVar3 = hvpVar;
                        z3 = z;
                        b40Var4 = b40Var3;
                        d7sVar6 = d7sVar4;
                        i5 = i9;
                        this.r.set(d7sVar6);
                        if (i5 != 0) {
                            atomicReference = this.s;
                            i6 = g7s.a[un2Var3.ordinal()];
                            if (i6 != 1) {
                                atomicReference.set(d7sVar6);
                            } else if (i6 != 2) {
                                atomicReference.set(null);
                            } else if (i6 != 3) {
                                k530.a();
                                return null;
                            }
                        }
                        ofyVar = this.l;
                        if (b40Var4 != null) {
                            tfj.i(ofyVar.a(), str, rr4.l("finalizeRequest - loadedMap ", i50.logIdString(b40Var4)), null, 12);
                            hvpVar3.getClass();
                            hvpVar3.e("Enabling verifier monitoring");
                            h7sVar.h = d7sVar6;
                            h7sVar.i = b40Var4;
                            h7sVar.j = t60Var2;
                            h7sVar.k = null;
                            h7sVar.l = hvpVar3;
                            h7sVar.m = null;
                            h7sVar.n = z3;
                            h7sVar.o = i5;
                            h7sVar.p = i4;
                            h7sVar.s = 4;
                            if (t(h7sVar) != obj2) {
                                b40Var5 = b40Var4;
                                t60Var3 = t60Var2;
                                d7sVar7 = d7sVar6;
                            }
                        } else {
                            tfj.i(ofyVar.a(), str, "finalizeRequest - loadedMap null", null, 12);
                            this.o = null;
                            this.p = false;
                            this.f.loadMap(null, false, false, null);
                            this.n.g(d7sVar6);
                            hvpVar3.getClass();
                            hvpVar3.e("Updated value emitted");
                        }
                        hvpVar3.b(String.valueOf(d7sVar6));
                    }
                    return obj2;
                }
                return Unit.a;
            }
            if (i8 == 3) {
                int i10 = h7sVar.p;
                int i11 = h7sVar.o;
                boolean z5 = h7sVar.n;
                hvp hvpVar6 = h7sVar.l;
                un2Var3 = h7sVar.k;
                t60 t60Var6 = h7sVar.j;
                b40 b40Var6 = h7sVar.i;
                d7sVar6 = h7sVar.h;
                hzg.W(obj);
                i5 = i11;
                z3 = z5;
                b40Var4 = b40Var6;
                t60Var2 = t60Var6;
                i4 = i10;
                hvpVar3 = hvpVar6;
                str = "RecorderContentManager";
                this.r.set(d7sVar6);
                if (i5 != 0 && !d7sVar6.d.isFromNavigator()) {
                    atomicReference = this.s;
                    i6 = g7s.a[un2Var3.ordinal()];
                    if (i6 != 1) {
                        atomicReference.set(d7sVar6);
                    } else if (i6 != 2) {
                        atomicReference.set(null);
                    } else if (i6 != 3) {
                        k530.a();
                        return null;
                    }
                }
                ofyVar = this.l;
                if (b40Var4 != null) {
                    tfj.i(ofyVar.a(), str, rr4.l("finalizeRequest - loadedMap ", i50.logIdString(b40Var4)), null, 12);
                    hvpVar3.getClass();
                    hvpVar3.e("Enabling verifier monitoring");
                    h7sVar.h = d7sVar6;
                    h7sVar.i = b40Var4;
                    h7sVar.j = t60Var2;
                    h7sVar.k = null;
                    h7sVar.l = hvpVar3;
                    h7sVar.m = null;
                    h7sVar.n = z3;
                    h7sVar.o = i5;
                    h7sVar.p = i4;
                    h7sVar.s = 4;
                    if (t(h7sVar) != obj2) {
                        b40Var5 = b40Var4;
                        t60Var3 = t60Var2;
                        d7sVar7 = d7sVar6;
                    }
                    return obj2;
                }
                tfj.i(ofyVar.a(), str, "finalizeRequest - loadedMap null", null, 12);
                this.o = null;
                this.p = false;
                this.f.loadMap(null, false, false, null);
                this.n.g(d7sVar6);
                hvpVar3.getClass();
                hvpVar3.e("Updated value emitted");
                hvpVar3.b(String.valueOf(d7sVar6));
                return Unit.a;
            }
            if (i8 != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hvpVar3 = h7sVar.l;
            t60Var3 = h7sVar.j;
            b40Var5 = h7sVar.i;
            d7sVar7 = h7sVar.h;
            hzg.W(obj);
        }
        vge vgeVar = this.k;
        d40 d40VarE = a5i.e(b40Var5);
        if (t60Var3 != null) {
            y60VarD = t60Var3.d();
        } else {
            y60VarD = null;
        }
        boolean zH = vgeVar.h(d40VarE, y60VarD);
        this.o = b40Var5;
        this.p = zH;
        this.f.loadMap(b40Var5, zH, true, this.m.a(b40Var5.getLocalId()));
        d7sVar6 = d7sVar7;
        hvpVar3.b(String.valueOf(d7sVar6));
        return Unit.a;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        afz afzVar = this.j;
        if (zBooleanValue) {
            int i12 = g7s.a[un2Var2.ordinal()];
            if (i12 == 1) {
                afzVar.a(System.currentTimeMillis());
            } else if (i12 == 2) {
                afzVar.a(0L);
            } else if (i12 != 3) {
                k530.a();
                return null;
            }
        }
        int i13 = (d7sVar3 == null || d7sVar2.a != d7sVar3.a) ? 0 : 1;
        int i14 = i13 ^ 1;
        if (i13 != 0 || d7sVar3 == null || (lA0 = hzg.a0(d7sVar3.a)) == null) {
            b40 b40Var7 = b40Var2;
            t60Var2 = t60Var4;
            i = i14;
            un2Var3 = un2Var2;
            z = zBooleanValue;
            d7sVar4 = d7sVar2;
            b40Var3 = b40Var7;
            d7sVar5 = (d7s) this.n.s();
            if (d7sVar5 != null) {
                routes = null;
            } else {
                routes = null;
            }
            if (b40Var3 != null) {
                i3 = 0;
            } else {
                i3 = 0;
            }
            if (i == 0) {
            }
            sfkVar = this.c;
            j = d7sVar4.a;
            h7sVar.h = d7sVar4;
            h7sVar.i = b40Var3;
            h7sVar.j = t60Var2;
            h7sVar.k = un2Var3;
            h7sVar.l = hvpVar;
            h7sVar.m = null;
            h7sVar.n = z;
            h7sVar.o = i;
            h7sVar.p = i3;
            h7sVar.s = 3;
            if (sfkVar.q0(j, true, h7sVar) != obj2) {
                int i15 = i;
                i4 = i3;
                hvpVar3 = hvpVar;
                z3 = z;
                b40Var4 = b40Var3;
                d7sVar6 = d7sVar4;
                i5 = i15;
                this.r.set(d7sVar6);
                if (i5 != 0) {
                    atomicReference = this.s;
                    i6 = g7s.a[un2Var3.ordinal()];
                    if (i6 != 1) {
                        atomicReference.set(d7sVar6);
                    } else if (i6 != 2) {
                        atomicReference.set(null);
                    } else if (i6 != 3) {
                        k530.a();
                        return null;
                    }
                }
                ofyVar = this.l;
                if (b40Var4 != null) {
                    tfj.i(ofyVar.a(), str, rr4.l("finalizeRequest - loadedMap ", i50.logIdString(b40Var4)), null, 12);
                    hvpVar3.getClass();
                    hvpVar3.e("Enabling verifier monitoring");
                    h7sVar.h = d7sVar6;
                    h7sVar.i = b40Var4;
                    h7sVar.j = t60Var2;
                    h7sVar.k = null;
                    h7sVar.l = hvpVar3;
                    h7sVar.m = null;
                    h7sVar.n = z3;
                    h7sVar.o = i5;
                    h7sVar.p = i4;
                    h7sVar.s = 4;
                    if (t(h7sVar) != obj2) {
                        b40Var5 = b40Var4;
                        t60Var3 = t60Var2;
                        d7sVar7 = d7sVar6;
                        vge vgeVar2 = this.k;
                        d40 d40VarE2 = a5i.e(b40Var5);
                        if (t60Var3 != null) {
                            y60VarD = t60Var3.d();
                        } else {
                            y60VarD = null;
                        }
                        boolean zH2 = vgeVar2.h(d40VarE2, y60VarD);
                        this.o = b40Var5;
                        this.p = zH2;
                        this.f.loadMap(b40Var5, zH2, true, this.m.a(b40Var5.getLocalId()));
                        d7sVar6 = d7sVar7;
                    }
                } else {
                    tfj.i(ofyVar.a(), str, "finalizeRequest - loadedMap null", null, 12);
                    this.o = null;
                    this.p = false;
                    this.f.loadMap(null, false, false, null);
                    this.n.g(d7sVar6);
                    hvpVar3.getClass();
                    hvpVar3.e("Updated value emitted");
                }
                hvpVar3.b(String.valueOf(d7sVar6));
                return Unit.a;
            }
        } else {
            long jLongValue = lA0.longValue();
            sfk sfkVar2 = this.c;
            h7sVar.h = d7sVar2;
            h7sVar.i = b40Var2;
            h7sVar.j = t60Var4;
            h7sVar.k = un2Var2;
            h7sVar.l = hvpVar;
            h7sVar.m = null;
            h7sVar.n = zBooleanValue;
            h7sVar.o = i14;
            h7sVar.s = 2;
            if (sfkVar2.q0(jLongValue, false, h7sVar) != obj2) {
                b40 b40Var8 = b40Var2;
                t60Var2 = t60Var4;
                z2 = zBooleanValue;
                d7sVar4 = d7sVar2;
                b40Var3 = b40Var8;
                i2 = i14;
                un2Var3 = un2Var2;
                hvpVar2 = hvpVar;
                hvpVar = hvpVar2;
                z = z2;
                i = i2;
                d7sVar5 = (d7s) this.n.s();
                if (d7sVar5 != null) {
                    routes = null;
                } else {
                    routes = null;
                }
                if (b40Var3 != null) {
                    i3 = 0;
                } else {
                    i3 = 0;
                }
                if (i == 0) {
                }
                sfkVar = this.c;
                j = d7sVar4.a;
                h7sVar.h = d7sVar4;
                h7sVar.i = b40Var3;
                h7sVar.j = t60Var2;
                h7sVar.k = un2Var3;
                h7sVar.l = hvpVar;
                h7sVar.m = null;
                h7sVar.n = z;
                h7sVar.o = i;
                h7sVar.p = i3;
                h7sVar.s = 3;
                if (sfkVar.q0(j, true, h7sVar) != obj2) {
                    int i16 = i;
                    i4 = i3;
                    hvpVar3 = hvpVar;
                    z3 = z;
                    b40Var4 = b40Var3;
                    d7sVar6 = d7sVar4;
                    i5 = i16;
                    this.r.set(d7sVar6);
                    if (i5 != 0) {
                        atomicReference = this.s;
                        i6 = g7s.a[un2Var3.ordinal()];
                        if (i6 != 1) {
                            atomicReference.set(d7sVar6);
                        } else if (i6 != 2) {
                            atomicReference.set(null);
                        } else if (i6 != 3) {
                            k530.a();
                            return null;
                        }
                    }
                    ofyVar = this.l;
                    if (b40Var4 != null) {
                        tfj.i(ofyVar.a(), str, rr4.l("finalizeRequest - loadedMap ", i50.logIdString(b40Var4)), null, 12);
                        hvpVar3.getClass();
                        hvpVar3.e("Enabling verifier monitoring");
                        h7sVar.h = d7sVar6;
                        h7sVar.i = b40Var4;
                        h7sVar.j = t60Var2;
                        h7sVar.k = null;
                        h7sVar.l = hvpVar3;
                        h7sVar.m = null;
                        h7sVar.n = z3;
                        h7sVar.o = i5;
                        h7sVar.p = i4;
                        h7sVar.s = 4;
                        if (t(h7sVar) != obj2) {
                            b40Var5 = b40Var4;
                            t60Var3 = t60Var2;
                            d7sVar7 = d7sVar6;
                            vge vgeVar3 = this.k;
                            d40 d40VarE3 = a5i.e(b40Var5);
                            if (t60Var3 != null) {
                                y60VarD = t60Var3.d();
                            } else {
                                y60VarD = null;
                            }
                            boolean zH3 = vgeVar3.h(d40VarE3, y60VarD);
                            this.o = b40Var5;
                            this.p = zH3;
                            this.f.loadMap(b40Var5, zH3, true, this.m.a(b40Var5.getLocalId()));
                            d7sVar6 = d7sVar7;
                        }
                    } else {
                        tfj.i(ofyVar.a(), str, "finalizeRequest - loadedMap null", null, 12);
                        this.o = null;
                        this.p = false;
                        this.f.loadMap(null, false, false, null);
                        this.n.g(d7sVar6);
                        hvpVar3.getClass();
                        hvpVar3.e("Updated value emitted");
                    }
                    hvpVar3.b(String.valueOf(d7sVar6));
                    return Unit.a;
                }
            }
        }
        return obj2;
    }

    public final d7s g() {
        return (d7s) this.r.get();
    }

    @Override // com.qazaqtour.qazaqtour.track.util.SimpleRecorderContentManager
    public final ycd getSimpleRecorderContentFlow() {
        return this.q;
    }

    public final b40.c h() {
        bf20 bf20Var;
        b40 map;
        d7s d7sVarG = g();
        if (d7sVarG != null && (bf20Var = d7sVarG.f) != null) {
            if (bf20Var.equals(bf20.Companion.getNONE())) {
                bf20Var = null;
            }
            if (bf20Var != null && (map = bf20Var.getMap()) != null) {
                return b40.c.m29boximpl(b40.c.m30constructorimpl(map.getLocalId()));
            }
        }
        return null;
    }

    public final nw3 i(y60 y60Var) {
        tfj.b(this.l.a(), "RecorderContentManager", "handleTrail - " + y60Var, null, 12);
        if (y60Var.d() != 0) {
            return cn1.i(this.c.f0(y60Var.d()));
        }
        k530.l("Tried to lookup map from Trail with no default map local or remote id");
        return null;
    }

    public final zhd j() {
        v93 v93Var = this.n;
        v93Var.getClass();
        return new zhd(v93Var, (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object k(long j, oxe oxeVar, f7s f7sVar, yk6 yk6Var) {
        i7s i7sVar;
        f7s f7sVar2;
        Object objB;
        long j2;
        oxe oxeVar2;
        xkz xkzVar;
        f7s f7sVar3;
        long j3;
        t60 t60VarO;
        if (yk6Var instanceof i7s) {
            i7sVar = (i7s) yk6Var;
            int i = i7sVar.m;
            if ((i & Level.ALL_INT) != 0) {
                i7sVar.m = i - Level.ALL_INT;
            } else {
                i7sVar = new i7s(this, yk6Var);
            }
        } else {
            i7sVar = new i7s(this, yk6Var);
        }
        Object obj = i7sVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i7sVar.m;
        ti00 ti00Var = this.e;
        if (i2 == 0) {
            hzg.W(obj);
            yh00 yh00Var = new yh00(j, oxeVar, null, di00.c, 12);
            i7sVar.i = oxeVar;
            f7sVar2 = f7sVar;
            i7sVar.j = f7sVar2;
            i7sVar.h = j;
            i7sVar.m = 1;
            objB = ti00Var.b(yh00Var, i7sVar);
            if (objB != vo6Var) {
                j2 = j;
                oxeVar2 = oxeVar;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            long j4 = i7sVar.h;
            f7s f7sVar4 = i7sVar.j;
            oxe oxeVar3 = i7sVar.i;
            hzg.W(obj);
            objB = obj;
            f7sVar2 = f7sVar4;
            oxeVar2 = oxeVar3;
            j2 = j4;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = i7sVar.h;
            f7sVar3 = i7sVar.j;
            hzg.W(obj);
        }
        j2 = j3;
        xkzVar = (xkz) obj;
        f7sVar2 = f7sVar3;
        if (xkzVar instanceof rkz) {
            tfj.k(this.l.a(), "RecorderContentManager", cy3.i(j2, "Unable to retrieve Trail for id: ", " - ", ((rkz) xkzVar).a()), null, null, null, 28);
        }
        t60VarO = aij.O(xkzVar);
        if (t60VarO != null) {
            return null;
        }
        if (f7sVar2 != null) {
            return t60VarO;
        }
        s60 s60VarC = t60VarO.c();
        String str = f7sVar2.a;
        sm30.q(str);
        return t60.a(t60VarO, s60.a(s60VarC, str), m80.a(t60VarO.h(), l80.a(t60VarO.h().c(), f7sVar2.b, k80.a(t60VarO.h().c().c(), f7sVar2.c))), null, 6139);
        xkz xkzVar2 = (xkz) objB;
        xkzVar = xkzVar2 instanceof wkz ? (wkz) xkzVar2 : null;
        if (xkzVar == null) {
            yh00 yh00Var2 = new yh00(j2, oxeVar2, null, null, 20);
            i7sVar.i = null;
            i7sVar.j = f7sVar2;
            i7sVar.h = j2;
            i7sVar.m = 2;
            Object objB2 = ti00Var.b(yh00Var2, i7sVar);
            if (objB2 != vo6Var) {
                f7sVar3 = f7sVar2;
                obj = objB2;
                j3 = j2;
                j2 = j3;
                xkzVar = (xkz) obj;
                f7sVar2 = f7sVar3;
            }
            return vo6Var;
        }
        if (xkzVar instanceof rkz) {
            tfj.k(this.l.a(), "RecorderContentManager", cy3.i(j2, "Unable to retrieve Trail for id: ", " - ", ((rkz) xkzVar).a()), null, null, null, 28);
        }
        t60VarO = aij.O(xkzVar);
        if (t60VarO != null) {
            return null;
        }
        if (f7sVar2 != null) {
            return t60VarO;
        }
        s60 s60VarC2 = t60VarO.c();
        String str2 = f7sVar2.a;
        sm30.q(str2);
        return t60.a(t60VarO, s60.a(s60VarC2, str2), m80.a(t60VarO.h(), l80.a(t60VarO.h().c(), f7sVar2.b, k80.a(t60VarO.h().c().c(), f7sVar2.c))), null, 6139);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c9, code lost:
    
        if (v(r4, r1, r2) == r3) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.b40 r18, defpackage.yk6 r19) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7s.l(b40, yk6):java.lang.Object");
    }

    public final Object m(e7s e7sVar, un2 un2Var, yk6 yk6Var) {
        return ln1.K0(this.g, new lu6((Object) e7sVar, (Object) this, (Object) un2Var, (Continuation) null, (byte) 2), yk6Var);
    }

    public final z6s n() {
        bf20 bf20Var;
        b40 map;
        d7s d7sVarG = g();
        Long lA0 = null;
        String strValueOf = String.valueOf(d7sVarG != null ? Long.valueOf(d7sVarG.b) : null);
        d7s d7sVarG2 = g();
        boolean z = (d7sVarG2 != null ? hzg.a0(d7sVarG2.b) : null) != null;
        d7s d7sVarG3 = g();
        if (d7sVarG3 != null && (bf20Var = d7sVarG3.f) != null && (map = bf20Var.getMap()) != null) {
            lA0 = hzg.a0(map.getRemoteId());
        }
        return new z6s(lA0, strValueOf, z);
    }

    public final e7s o() {
        tfj tfjVarA = this.l.a();
        AtomicReference atomicReference = this.s;
        tfj.i(tfjVarA, "RecorderContentManager", rr4.j(atomicReference.get(), "restorePreviousMapToFollow - "), null, 12);
        d7s d7sVar = (d7s) atomicReference.get();
        if (d7sVar == null) {
            return null;
        }
        d7s d7sVar2 = (d7s) this.r.get();
        if (d7sVar2 != null && d7sVar.a == d7sVar2.a) {
            e();
            return null;
        }
        return new e7s(d7sVar.a, d7sVar.b, d7sVar.c, d7sVar.d, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object p(long j, sgm sgmVar, long j2, boolean z, yk6 yk6Var) {
        k7s k7sVar;
        long j3;
        if (yk6Var instanceof k7s) {
            k7sVar = (k7s) yk6Var;
            int i = k7sVar.k;
            if ((i & Level.ALL_INT) != 0) {
                k7sVar.k = i - Level.ALL_INT;
            } else {
                k7sVar = new k7s(this, yk6Var);
            }
        } else {
            k7sVar = new k7s(this, yk6Var);
        }
        Object objM = k7sVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = k7sVar.k;
        if (i2 == 0) {
            hzg.W(objM);
            e7s e7sVar = new e7s(j, j2, z, sgmVar, null);
            un2 un2Var = un2.SAVE;
            k7sVar.h = j;
            k7sVar.k = 1;
            objM = m(e7sVar, un2Var, k7sVar);
            if (objM == obj) {
                return obj;
            }
            j3 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = k7sVar.h;
            hzg.W(objM);
        }
        if (((Boolean) objM).booleanValue()) {
            tfj.b(this.l.a(), "RecorderContentManager", d6e.i(j3, "setMapLocalIdToFollow - "), null, 12);
        }
        return objM;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008a, code lost:
    
        if (r0 == r7) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(long r22, defpackage.sgm r24, defpackage.yk6 r25) {
        /*
            r21 = this;
            r1 = r21
            r0 = r25
            boolean r2 = r0 instanceof defpackage.l7s
            if (r2 == 0) goto L18
            r2 = r0
            l7s r2 = (defpackage.l7s) r2
            int r3 = r2.m
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.m = r3
        L16:
            r6 = r2
            goto L1e
        L18:
            l7s r2 = new l7s
            r2.<init>(r1, r0)
            goto L16
        L1e:
            java.lang.Object r0 = r6.k
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r6.m
            r8 = 2
            r9 = 1
            r4 = 0
            if (r2 == 0) goto L46
            if (r2 == r9) goto L38
            if (r2 != r8) goto L31
            defpackage.hzg.W(r0)     // Catch: java.lang.Throwable -> L95
            goto L8d
        L31:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            r0 = 0
            return r0
        L38:
            long r1 = r6.h
            r7s r3 = r6.j
            sgm r5 = r6.i
            defpackage.hzg.W(r0)     // Catch: java.lang.Throwable -> L95
            r11 = r1
            r1 = r3
            r19 = r5
            goto L6b
        L46:
            defpackage.hzg.W(r0)
            ect r0 = defpackage.gct.c     // Catch: java.lang.Throwable -> L95
            io6 r10 = r1.g     // Catch: java.lang.Throwable -> L95
            pa1 r0 = new pa1     // Catch: java.lang.Throwable -> L95
            r5 = 28
            r2 = r22
            r0.<init>(r1, r2, r4, r5)     // Catch: java.lang.Throwable -> L95
            r2 = r24
            r6.i = r2     // Catch: java.lang.Throwable -> L95
            r6.j = r1     // Catch: java.lang.Throwable -> L95
            r11 = r22
            r6.h = r11     // Catch: java.lang.Throwable -> L95
            r6.m = r9     // Catch: java.lang.Throwable -> L95
            java.lang.Object r0 = defpackage.ln1.K0(r10, r0, r6)     // Catch: java.lang.Throwable -> L95
            if (r0 != r7) goto L69
            goto L8c
        L69:
            r19 = r2
        L6b:
            b40 r0 = (defpackage.b40) r0     // Catch: java.lang.Throwable -> L95
            long r14 = r0.getLocalId()     // Catch: java.lang.Throwable -> L95
            e7s r13 = new e7s     // Catch: java.lang.Throwable -> L95
            r16 = 0
            r20 = 0
            r18 = 0
            r13.<init>(r14, r16, r18, r19, r20)     // Catch: java.lang.Throwable -> L95
            un2 r0 = defpackage.un2.SAVE     // Catch: java.lang.Throwable -> L95
            r6.i = r4     // Catch: java.lang.Throwable -> L95
            r6.j = r4     // Catch: java.lang.Throwable -> L95
            r6.h = r11     // Catch: java.lang.Throwable -> L95
            r6.m = r8     // Catch: java.lang.Throwable -> L95
            java.lang.Object r0 = r1.m(r13, r0, r6)     // Catch: java.lang.Throwable -> L95
            if (r0 != r7) goto L8d
        L8c:
            return r7
        L8d:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L95
            r0.getClass()     // Catch: java.lang.Throwable -> L95
            ect r1 = defpackage.gct.c     // Catch: java.lang.Throwable -> L95
            goto L9e
        L95:
            r0 = move-exception
            ect r1 = defpackage.gct.c
            fct r1 = new fct
            r1.<init>(r0)
            r0 = r1
        L9e:
            java.lang.Throwable r1 = defpackage.gct.b(r0)
            if (r1 != 0) goto La7
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto La9
        La7:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        La9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7s.q(long, sgm, yk6):java.lang.Object");
    }

    public final tew r(long j, sgm sgmVar) {
        sgmVar.getClass();
        return new tew(oo3.S(h.b, new gmq((Object) this, (Object) new e7s(0L, j, false, sgmVar, null), (Object) un2.SAVE, (Continuation) null, (byte) 12)), new b7s(new bz0((Object) this, j, (byte) 17), (byte) 0), (byte) 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object s(long j, sgm sgmVar, yk6 yk6Var) {
        m7s m7sVar;
        long j2;
        if (yk6Var instanceof m7s) {
            m7sVar = (m7s) yk6Var;
            int i = m7sVar.k;
            if ((i & Level.ALL_INT) != 0) {
                m7sVar.k = i - Level.ALL_INT;
            } else {
                m7sVar = new m7s(this, yk6Var);
            }
        } else {
            m7sVar = new m7s(this, yk6Var);
        }
        Object objM = m7sVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = m7sVar.k;
        if (i2 == 0) {
            hzg.W(objM);
            e7s e7sVar = new e7s(0L, j, false, sgmVar, null);
            un2 un2Var = un2.SAVE;
            m7sVar.h = j;
            m7sVar.k = 1;
            objM = m(e7sVar, un2Var, m7sVar);
            if (objM == obj) {
                return obj;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = m7sVar.h;
            hzg.W(objM);
        }
        if (((Boolean) objM).booleanValue()) {
            tfj.b(this.l.a(), "RecorderContentManager", "setTrailRemoteIdToFollowSuspend - ".concat(v30.d(j2)), null, 12);
        }
        return objM;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(yk6 yk6Var) {
        p7s p7sVar;
        oil oilVar;
        if (yk6Var instanceof p7s) {
            p7sVar = (p7s) yk6Var;
            int i = p7sVar.k;
            if ((i & Level.ALL_INT) != 0) {
                p7sVar.k = i - Level.ALL_INT;
            } else {
                p7sVar = new p7s(this, yk6Var);
            }
        } else {
            p7sVar = new p7s(this, yk6Var);
        }
        Object obj = p7sVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = p7sVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = this.t;
            p7sVar.h = oilVar2;
            p7sVar.k = 1;
            if (oilVar2.a(p7sVar) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = p7sVar.h;
            hzg.W(obj);
        }
        try {
            y1x y1xVar = this.u;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            this.u = ln1.f0(this.h, null, null, new bio((Object) this, continuation, (byte) 21), 3);
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object v(jri jriVar, Long l, yk6 yk6Var) {
        q7s q7sVar;
        Object objK;
        if (yk6Var instanceof q7s) {
            q7sVar = (q7s) yk6Var;
            int i = q7sVar.j;
            if ((i & Level.ALL_INT) != 0) {
                q7sVar.j = i - Level.ALL_INT;
            } else {
                q7sVar = new q7s(this, yk6Var);
            }
        } else {
            q7sVar = new q7s(this, yk6Var);
        }
        Object obj = q7sVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = q7sVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            jri jriVarA = jri.a(jriVar, 0L, l, null, null, null, 503);
            q7sVar.j = 1;
            objK = this.d.k(jriVarA, q7sVar);
            if (objK == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objK = ((gct) obj).b;
        }
        Throwable thB = gct.b(objK);
        ofy ofyVar = this.l;
        if (thB == null) {
            tfj.b(ofyVar.a(), "RecorderContentManager", "Live share updated - " + ((jri) objK), null, 12);
        } else {
            tfj.k(ofyVar.a(), "RecorderContentManager", "Error updating live share", thB, null, null, 24);
        }
        return Unit.a;
    }
}
