package defpackage;

import android.animation.ValueAnimator;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.contentlist.listmapview.ListMapViewComposeFragment;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.PutDataRequest;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import io.reactivex.exceptions.CompositeException;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.c;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zxm implements iyo, pao, f910, jw3, hfw, t5e {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zxm(byte b) {
        this(false);
        this.b = b;
        switch (b) {
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                break;
            default:
                this.c = new ArrayList();
                this.d = new ir4(this);
                break;
        }
    }

    public static zxm P(String str) {
        ln1.v("The separator may not be the empty string.", str.length() != 0);
        return str.length() == 1 ? new zxm(new ykg((Object) new ii4(str.charAt(0)), (byte) 26)) : new zxm(new d860(str, (byte) 3));
    }

    public static zxm n(String str) {
        if (str != null) {
            return new zxm(PutDataRequest.Z(str));
        }
        k530.l("path must not be null");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object A(vie vieVar, vie vieVar2, pau pauVar, Continuation continuation) {
        lnw lnwVar;
        if (continuation instanceof lnw) {
            lnwVar = (lnw) continuation;
            int i = lnwVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lnwVar.j = i - Level.ALL_INT;
            } else {
                lnwVar = new lnw(this, (yk6) continuation);
            }
        } else {
            lnwVar = new lnw(this, (yk6) continuation);
        }
        Object objE = lnwVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lnwVar.j;
        if (i2 == 0) {
            hzg.W(objE);
            wu7 wu7Var = (wu7) this.c;
            List listJ = iz4.j(vieVar, vieVar2);
            kbu kbuVar = (kbu) ((pbu) this.d).C2().getValue();
            lnwVar.j = 1;
            objE = ((jv7) wu7Var).e(listJ, pauVar, kbuVar, lnwVar);
            if (objE == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objE);
        }
        uue uueVar = (uue) objE;
        if (uueVar != null) {
            if (uueVar instanceof tue) {
                Object obj = ((tue) uueVar).a;
                ArrayList arrayList = ((tyt) obj).a;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    oz4.w(arrayList2, x2j.k0(((cci) it.next()).a.a));
                }
                return new fnw(new hnw(arrayList2, ((tyt) obj).c));
            }
            if (uueVar instanceof sue) {
                return new enw(((sue) uueVar).a);
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object B(y3v y3vVar, yk6 yk6Var) {
        t4v t4vVar;
        Object objB;
        if (yk6Var instanceof t4v) {
            t4vVar = (t4v) yk6Var;
            int i = t4vVar.j;
            if ((i & Level.ALL_INT) != 0) {
                t4vVar.j = i - Level.ALL_INT;
            } else {
                t4vVar = new t4v(this, yk6Var);
            }
        } else {
            t4vVar = new t4v(this, yk6Var);
        }
        Object obj = t4vVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t4vVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            atc atcVar = (atc) this.d;
            t4vVar.j = 1;
            objB = atcVar.b(y3vVar, t4vVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        u5v u5vVar = (u5v) (objB instanceof fct ? null : objB);
        if (u5vVar != null) {
            return new o4v(u5vVar);
        }
        Throwable thB = gct.b(objB);
        if (thB == null) {
            thB = new Error("Something went wrong.");
        }
        return new n4v(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object D(i4v i4vVar, List list, yk6 yk6Var) {
        u4v u4vVar;
        Object objA;
        if (yk6Var instanceof u4v) {
            u4vVar = (u4v) yk6Var;
            int i = u4vVar.j;
            if ((i & Level.ALL_INT) != 0) {
                u4vVar.j = i - Level.ALL_INT;
            } else {
                u4vVar = new u4v(this, yk6Var);
            }
        } else {
            u4vVar = new u4v(this, yk6Var);
        }
        Object obj = u4vVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = u4vVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            if (i4vVar == null) {
                k530.a();
                return null;
            }
            String str = i4vVar.a;
            ctc ctcVar = (ctc) this.c;
            u4vVar.j = 1;
            objA = ctcVar.a(u4vVar, str, list);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        List list2 = (List) (objA instanceof fct ? null : objA);
        if (list2 != null) {
            return new r4v(new h6v(list2));
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            thB = new Error("Something went wrong");
        }
        return new q4v(thB);
    }

    public List E() {
        CopyOnWriteArraySet copyOnWriteArraySetG = ((uy2) this.d).g();
        copyOnWriteArraySetG.getClass();
        List listB0 = CollectionsKt.B0(new ArrayList(copyOnWriteArraySetG), uwm.i);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB0) {
            ebx ebxVar = (ebx) obj;
            if (!ebxVar.e && !Intrinsics.f(ebxVar.c, ((yv8) this.c).invoke())) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.M0(arrayList);
    }

    public void F() {
        y1x y1xVar;
        tjy tjyVar = (tjy) this.c;
        if (tjyVar == null || (y1xVar = tjyVar.v) == null) {
            return;
        }
        y1xVar.a(null);
        tjyVar.v = null;
    }

    public ycd G() {
        z8w z8wVar = (z8w) this.c;
        z8wVar.getClass();
        byte b = 1;
        return j740.v(ued.c(j740.v(new dm(new w8w(z8wVar.a.a(), z8wVar, b), (byte) 21)), new jnz((Continuation) null, this, b)));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        if (defpackage.p9q.L(r7, r8, r2, new defpackage.xb8((byte) 17), r0) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object H(defpackage.yk6 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.hj10
            if (r0 == 0) goto L13
            r0 = r8
            hj10 r0 = (defpackage.hj10) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            hj10 r0 = new hj10
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L43
            if (r2 == r6) goto L3f
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            defpackage.hzg.W(r8)
            goto L77
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L37:
            defpackage.hzg.W(r8)     // Catch: java.lang.Exception -> L61
            goto L61
        L3b:
            defpackage.hzg.W(r8)     // Catch: java.lang.Exception -> L61
            goto L58
        L3f:
            defpackage.hzg.W(r8)     // Catch: java.lang.Exception -> L61
            goto L4f
        L43:
            defpackage.hzg.W(r8)
            r0.j = r6     // Catch: java.lang.Exception -> L61
            java.lang.Object r8 = r7.N(r0)     // Catch: java.lang.Exception -> L61
            if (r8 != r1) goto L4f
            goto L76
        L4f:
            r0.j = r5     // Catch: java.lang.Exception -> L61
            java.lang.Object r8 = r7.M(r0)     // Catch: java.lang.Exception -> L61
            if (r8 != r1) goto L58
            goto L76
        L58:
            r0.j = r4     // Catch: java.lang.Exception -> L61
            java.lang.Object r8 = r7.O(r0)     // Catch: java.lang.Exception -> L61
            if (r8 != r1) goto L61
            goto L76
        L61:
            java.lang.Object r7 = r7.c
            k98 r7 = (defpackage.k98) r7
            d0r r8 = new d0r
            java.lang.String r2 = "upsell_cooloff_legacy_migrations_key"
            r8.<init>(r2)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.j = r3
            java.lang.Object r7 = defpackage.p9q.M(r7, r8, r2, r0)
            if (r7 != r1) goto L77
        L76:
            return r1
        L77:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxm.H(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object I(Bitmap bitmap, File file, yhu yhuVar, yk6 yk6Var) {
        zhu zhuVar;
        if (yk6Var instanceof zhu) {
            zhuVar = (zhu) yk6Var;
            int i = zhuVar.j;
            if ((i & Level.ALL_INT) != 0) {
                zhuVar.j = i - Level.ALL_INT;
            } else {
                zhuVar = new zhu(this, yk6Var);
            }
        } else {
            zhuVar = new zhu(this, yk6Var);
        }
        Object objK0 = zhuVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zhuVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.d;
            zx5 zx5Var = new zx5(file, this, bitmap, yhuVar, null, (byte) 23);
            zhuVar.j = 1;
            objK0 = ln1.K0(io6Var, zx5Var, zhuVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        objK0.getClass();
        return objK0;
    }

    public void J(dki dkiVar) {
        String strI;
        y yVar = (y) this.c;
        if (dkiVar instanceof zji) {
            strI = "ListMapViewComposeFragment-offline-maps";
        } else if (dkiVar instanceof aki) {
            strI = d6e.i(((aki) dkiVar).b, "ListMapViewComposeFragment-park-details-");
        } else if (dkiVar instanceof cki) {
            strI = d6e.i(((cki) dkiVar).b, "ListMapViewComposeFragment-user-list-");
        } else if (dkiVar instanceof yji) {
            strI = d6e.i(((yji) dkiVar).b, "ListMapViewComposeFragment-area-");
        } else {
            if (!(dkiVar instanceof bki)) {
                k530.a();
                return;
            }
            strI = d6e.i(((bki) dkiVar).b, "ListMapViewComposeFragment-user-activities-");
        }
        Fragment fragmentF = yVar.F(strI);
        if (fragmentF != null) {
            a aVar = new a(yVar);
            aVar.o(R.anim.fragment_fade_in, R.anim.fragment_fade_out, R.anim.fragment_fade_in, R.anim.fragment_fade_out);
            aVar.r(fragmentF);
            aVar.g();
            return;
        }
        a aVar2 = new a(yVar);
        aVar2.o(R.anim.fragment_fade_in, R.anim.fragment_fade_out, R.anim.fragment_fade_in, R.anim.fragment_fade_out);
        aVar2.d(strI);
        int id = ((View) this.d).getId();
        ListMapViewComposeFragment listMapViewComposeFragment = new ListMapViewComposeFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("ListMapViewComposeFragment.LoadConfig", dkiVar);
        int i = uad.t;
        bundle.putParcelable("FlexMap.padding", null);
        listMapViewComposeFragment.setArguments(bundle);
        aVar2.j(id, listMapViewComposeFragment, strI, 1);
        aVar2.g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r1 == r3) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object K(java.util.List r22, defpackage.yk6 r23) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxm.K(java.util.List, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object L(icy icyVar, yk6 yk6Var) {
        wby wbyVar;
        hcy hcyVar;
        if (yk6Var instanceof wby) {
            wbyVar = (wby) yk6Var;
            int i = wbyVar.k;
            if ((i & Level.ALL_INT) != 0) {
                wbyVar.k = i - Level.ALL_INT;
            } else {
                wbyVar = new wby(this, yk6Var);
            }
        } else {
            wbyVar = new wby(this, yk6Var);
        }
        Object objT = wbyVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = wbyVar.k;
        if (i2 == 0) {
            hzg.W(objT);
            hcy hcyVar2 = icyVar instanceof hcy ? (hcy) icyVar : null;
            if (hcyVar2 == null) {
                return null;
            }
            wbyVar.h = hcyVar2;
            wbyVar.k = 1;
            objT = T(hcyVar2, wbyVar);
            if (objT == obj) {
                return obj;
            }
            hcyVar = hcyVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hcyVar = wbyVar.h;
            hzg.W(objT);
        }
        return new x8o((tby) objT, hcyVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
    
        if (defpackage.p9q.L(r10, r3, r11, new defpackage.xb8((byte) 17), r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object M(defpackage.yk6 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.ij10
            if (r0 == 0) goto L13
            r0 = r11
            ij10 r0 = (defpackage.ij10) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            ij10 r0 = new ij10
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L37
            if (r2 == r6) goto L33
            if (r2 != r5) goto L2c
            defpackage.hzg.W(r11)
            goto L8c
        L2c:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L33:
            defpackage.hzg.W(r11)
            goto L53
        L37:
            defpackage.hzg.W(r11)
            java.lang.Object r11 = r10.d
            k98 r11 = (defpackage.k98) r11
            d0r r2 = new d0r
            java.lang.String r7 = "trail_preview_cooldown_timestamp_key"
            r2.<init>(r7)
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r3)
            r0.j = r6
            java.lang.Object r11 = defpackage.p9q.K(r11, r2, r7, r0)
            if (r11 != r1) goto L53
            goto L8b
        L53:
            java.lang.Number r11 = (java.lang.Number) r11
            long r6 = r11.longValue()
            int r11 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r11 == 0) goto L8f
            fj10 r11 = defpackage.fj10.MultipleDistinctTrailsViewed
            java.lang.Object r10 = r10.c
            k98 r10 = (defpackage.k98) r10
            r11.getClass()
            java.lang.String r2 = r11.name()
            java.lang.String r3 = "_upsell_cooloff_timestamp_key"
            java.lang.String r2 = defpackage.d6e.m(r2, r3)
            d0r r3 = new d0r
            r3.<init>(r2)
            long r8 = r11.m415getSelfCooloffUwyO8pc()
            long r8 = defpackage.wu9.f(r8)
            long r8 = r8 + r6
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r8)
            r0.j = r5
            java.lang.Object r10 = defpackage.p9q.M(r10, r3, r11, r0)
            if (r10 != r1) goto L8c
        L8b:
            return r1
        L8c:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L8f:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxm.M(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c A[PHI: r6 r13
  0x004c: PHI (r6v4 long) = (r6v2 long), (r6v6 long) binds: [B:28:0x00bf, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r13v14 java.lang.Object) = (r13v13 java.lang.Object), (r13v1 java.lang.Object) binds: [B:28:0x00bf, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ab A[PHI: r6
  0x00ab: PHI (r6v2 long) = (r6v1 long), (r6v1 long), (r6v3 long) binds: [B:23:0x007a, B:25:0x00a7, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fb A[PHI: r6 r8
  0x00fb: PHI (r6v7 long) = (r6v5 long), (r6v5 long), (r6v8 long) binds: [B:31:0x00cb, B:33:0x00f8, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x00fb: PHI (r8v4 long) = (r8v3 long), (r8v3 long), (r8v5 long) binds: [B:31:0x00cb, B:33:0x00f8, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0114 A[PHI: r6 r8 r13
  0x0114: PHI (r6v9 long) = (r6v7 long), (r6v10 long) binds: [B:36:0x0111, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x0114: PHI (r8v6 long) = (r8v4 long), (r8v7 long) binds: [B:36:0x0111, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x0114: PHI (r13v23 java.lang.Object) = (r13v22 java.lang.Object), (r13v1 java.lang.Object) binds: [B:36:0x0111, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x011e  */
    /* JADX WARN: Code duplicated, block: B:45:0x014f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0149, code lost:
    
        if (defpackage.p9q.L(r0, r3, r13, new defpackage.xb8((byte) 17), r1) == r14) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object N(defpackage.yk6 r14) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxm.N(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:24:0x007a->B:34:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
    
        if (r12 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object O(defpackage.yk6 r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof defpackage.kj10
            if (r0 == 0) goto L13
            r0 = r12
            kj10 r0 = (defpackage.kj10) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            kj10 r0 = new kj10
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3b
            if (r2 == r6) goto L37
            if (r2 != r5) goto L30
            long r2 = r0.h
            java.util.Iterator r4 = r0.i
            defpackage.hzg.W(r12)
            goto L7a
        L30:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            r11 = 0
            return r11
        L37:
            defpackage.hzg.W(r12)
            goto L57
        L3b:
            defpackage.hzg.W(r12)
            java.lang.Object r12 = r11.d
            k98 r12 = (defpackage.k98) r12
            d0r r2 = new d0r
            java.lang.String r7 = "download_upsell_cooldown_timestamp_key"
            r2.<init>(r7)
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r3)
            r0.l = r6
            java.lang.Object r12 = defpackage.p9q.K(r12, r2, r7, r0)
            if (r12 != r1) goto L57
            goto Lb6
        L57:
            java.lang.Number r12 = (java.lang.Number) r12
            long r6 = r12.longValue()
            int r12 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r12 != 0) goto L64
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        L64:
            fj10 r12 = defpackage.fj10.SingleTrailViewedMultipleTimes
            fj10 r2 = defpackage.fj10.TrailAddedToSaved
            fj10 r3 = defpackage.fj10.TrailDirectionsTapped
            fj10[] r12 = new defpackage.fj10[]{r12, r2, r3}
            java.util.List r12 = defpackage.iz4.j(r12)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            r4 = r12
            r2 = r6
        L7a:
            boolean r12 = r4.hasNext()
            if (r12 == 0) goto Lb7
            java.lang.Object r12 = r4.next()
            fj10 r12 = (defpackage.fj10) r12
            java.lang.Object r6 = r11.c
            k98 r6 = (defpackage.k98) r6
            r12.getClass()
            java.lang.String r7 = r12.name()
            java.lang.String r8 = "_snooze_timestamp_key"
            java.lang.String r7 = defpackage.d6e.m(r7, r8)
            d0r r8 = new d0r
            r8.<init>(r7)
            long r9 = r12.m416getSnoozeDurationUwyO8pc()
            long r9 = defpackage.wu9.f(r9)
            long r9 = r9 + r2
            java.lang.Long r12 = new java.lang.Long
            r12.<init>(r9)
            r0.i = r4
            r0.h = r2
            r0.l = r5
            java.lang.Object r12 = defpackage.p9q.M(r6, r8, r12, r0)
            if (r12 != r1) goto L7a
        Lb6:
            return r1
        Lb7:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxm.O(yk6):java.lang.Object");
    }

    public void Q(db3 db3Var, x860 x860Var) {
        d74 d74Var = (d74) this.d;
        db3Var.getClass();
        tfj.b(((mgq) this.c).e.a(), "PlayBillingClientManager", "getBillingCountryCode result: " + db3Var + ", countryCode: " + (x860Var != null ? x860Var.c : null), null, 12);
        if (d74Var.p() instanceof q6n) {
            ect ectVar = gct.c;
            d74Var.resumeWith(x860Var != null ? x860Var.c : null);
        }
    }

    public void R() {
        njy njyVar;
        if (((b1z) this.d) == b1z.Uninitialized) {
            jmg.c("ToolbarRequester is not initialized.");
        }
        tjy tjyVar = (tjy) this.c;
        if (tjyVar == null || !tjyVar.o) {
            return;
        }
        y1x y1xVar = tjyVar.v;
        if ((y1xVar == null || !y1xVar.isActive()) && (njyVar = (njy) yg8.u(tjyVar, ojy.b)) != null) {
            tjyVar.v = ln1.f0(tjyVar.Q0(), null, yo6.UNDISPATCHED, new dpu((Object) tjyVar, false, (Object) njyVar, (Continuation) null, (byte) 8), 1);
        }
    }

    public List S(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itA = ((kyw) this.d).a(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            jyw jywVar = (jyw) itA;
            if (!jywVar.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) jywVar.next());
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object T(hcy hcyVar, yk6 yk6Var) {
        xby xbyVar;
        String str;
        String str2;
        uoy uoyVarX;
        uoy uoyVarX2;
        pby mbyVar;
        pby pbyVar;
        cpy cpyVar;
        apy apyVar;
        apy apyVar2;
        if (yk6Var instanceof xby) {
            xbyVar = (xby) yk6Var;
            int i = xbyVar.n;
            if ((i & Level.ALL_INT) != 0) {
                xbyVar.n = i - Level.ALL_INT;
            } else {
                xbyVar = new xby(this, yk6Var);
            }
        } else {
            xbyVar = new xby(this, yk6Var);
        }
        Object obj = xbyVar.l;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = xbyVar.n;
        if (i2 == 0) {
            hzg.W(obj);
            tev tevVar = hcyVar.a;
            if (tevVar != null) {
                if (tevVar instanceof oev) {
                    str = null;
                } else if (tevVar instanceof qev) {
                    str = ((qev) tevVar).c;
                } else if (tevVar instanceof sev) {
                    str = ((sev) tevVar).c;
                } else if (tevVar instanceof rev) {
                    str = ((rev) tevVar).c;
                }
                if (str == null || StringsKt.T(str)) {
                    str = null;
                }
                cpy apyVar3 = str != null ? new apy(str) : new bpy(R.string.navigator_tap_anywhere_menu_title);
                pev pevVarC = tevVar.c();
                apy apyVar4 = new apy(String.format(Locale.US, "%.4f, %.4f", Arrays.copyOf(new Object[]{Double.valueOf(pevVarC.a.b), Double.valueOf(pevVarC.a.c)}, 2)));
                if (tevVar instanceof oev) {
                    str2 = null;
                } else if (tevVar instanceof qev) {
                    str2 = ((qev) tevVar).d;
                } else if (tevVar instanceof sev) {
                    str2 = null;
                } else {
                    if (!(tevVar instanceof rev)) {
                        k530.a();
                        return null;
                    }
                    str2 = ((rev) tevVar).d;
                }
                if (str2 == null || StringsKt.T(str2)) {
                    str2 = null;
                }
                apy apyVar5 = str2 != null ? new apy(str2) : null;
                efv efvVar = hcyVar.c;
                n030 n030Var = (n030) this.c;
                if (Intrinsics.f(efvVar, cfv.a)) {
                    mbyVar = nby.a;
                } else if (Intrinsics.f(efvVar, dfv.a)) {
                    mbyVar = oby.a;
                } else {
                    if (!(efvVar instanceof bfv)) {
                        k530.a();
                        return null;
                    }
                    bfv bfvVar = (bfv) efvVar;
                    double d = bfvVar.a;
                    vok vokVarK = n030Var.k();
                    int[] iArr = uby.a;
                    int i3 = iArr[vokVarK.ordinal()];
                    if (i3 == 1) {
                        uoyVarX = chj.X(new xih(n3l.i(d)), R.string.distance_kilometers_label, 1);
                    } else {
                        if (i3 != 2) {
                            k530.a();
                            return null;
                        }
                        uoyVarX = chj.X(new w3l(n3l.j(d)), R.string.distance_miles_label, 1);
                    }
                    double d2 = bfvVar.b;
                    int i4 = iArr[n030Var.k().ordinal()];
                    if (i4 == 1) {
                        uoyVarX2 = chj.X(new n3l(d2), R.string.distance_meters_label, 0);
                    } else {
                        if (i4 != 2) {
                            k530.a();
                            return null;
                        }
                        uoyVarX2 = chj.X(new lqc(n3l.h(d2)), R.string.distance_feet_label, 0);
                    }
                    mbyVar = new mby(uoyVarX, dpy.e(R.string.navigator_tap_anywhere_menu_stat_from_you, uoyVarX2));
                }
                xbyVar.h = apyVar3;
                xbyVar.i = apyVar4;
                xbyVar.j = apyVar5;
                xbyVar.k = mbyVar;
                xbyVar.n = 1;
                Object objJ = j(hcyVar, xbyVar);
                if (objJ == obj2) {
                    return obj2;
                }
                pbyVar = mbyVar;
                cpyVar = apyVar3;
                apyVar = apyVar5;
                apyVar2 = apyVar4;
                obj = objJ;
            }
            k530.a();
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        pby pbyVar2 = xbyVar.k;
        apy apyVar6 = xbyVar.j;
        apy apyVar7 = xbyVar.i;
        cpy cpyVar2 = xbyVar.h;
        hzg.W(obj);
        pbyVar = pbyVar2;
        apyVar = apyVar6;
        cpyVar = cpyVar2;
        apyVar2 = apyVar7;
        return new tby(cpyVar, apyVar2, apyVar, pbyVar, (tfg) obj);
    }

    public void a(ValueAnimator valueAnimator) {
        usu usuVar = new usu((byte) 2);
        valueAnimator.addListener((ir4) this.d);
        ((ArrayList) this.c).add(usuVar);
    }

    @Override // defpackage.f910
    public void b() {
        eto.b((eto) this.d);
    }

    @Override // defpackage.hfw
    public void c(cj9 cj9Var) {
        ((hfw) this.c).c(cj9Var);
    }

    @Override // defpackage.pao
    public List d(Integer num) {
        List listD = ((pao) this.c).d(null);
        ekw ekwVar = (ekw) this.d;
        int i = ekwVar.v;
        return i < 0 ? listD : CollectionsKt.s0(oy2.z(ekwVar, num, i, Integer.valueOf(ekwVar.L(i, ekwVar.b))), listD);
    }

    @Override // defpackage.f910
    public void e() {
        ((tb60) this.c).L(Unit.a);
    }

    public PutDataRequest f() {
        PutDataRequest putDataRequest = (PutDataRequest) this.c;
        w78 w78Var = (w78) this.d;
        ArrayList arrayList = new ArrayList();
        nv60 nv60VarL = l570.l();
        HashMap map = w78Var.a;
        TreeSet<String> treeSet = new TreeSet(map.keySet());
        ArrayList arrayList2 = new ArrayList();
        for (String str : treeSet) {
            Object obj = map.get(str);
            nx60 nx60VarL = t470.l();
            nx60VarL.c();
            t470.m((t470) nx60VarL.c, str);
            v370 v370VarB = g060.b(obj, arrayList);
            nx60VarL.c();
            t470.n((t470) nx60VarL.c, v370VarB);
            arrayList2.add((t470) nx60VarL.a());
        }
        nv60VarL.c();
        l570.m((l570) nv60VarL.c, arrayList2);
        l570 l570Var = (l570) nv60VarL.a();
        try {
            int iD = l570Var.d();
            byte[] bArr = new byte[iD];
            qh40 qh40Var = new qh40(bArr, iD);
            le50 le50VarA = yc50.c.a(l570.class);
            w030 w030Var = qh40Var.a;
            if (w030Var == null) {
                w030Var = new w030(qh40Var);
            }
            le50VarA.f(l570Var, w030Var);
            if (iD - qh40Var.d != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            putDataRequest.d = bArr;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                String string = Integer.toString(i);
                Asset asset = (Asset) arrayList.get(i);
                if (string == null) {
                    k530.f("asset key cannot be null: ".concat(String.valueOf(asset)));
                    return null;
                }
                if (asset == null) {
                    k530.f("asset cannot be null: key=".concat(string));
                    return null;
                }
                if (Log.isLoggable("DataMap", 3)) {
                    Log.d("DataMap", "asPutDataRequest: adding asset: " + string + ServerSentEventKt.SPACE + asset.toString());
                }
                putDataRequest.c.putParcelable(string, asset);
            }
            return putDataRequest;
        } catch (IOException e) {
            rbc.i(d6e.B("Serializing ", l570.class.getName(), " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Serializable g(add addVar, xxt xxtVar, ArrayList arrayList, yk6 yk6Var) {
        fyt fytVar;
        ArrayList arrayList2;
        List list;
        ArrayList arrayList3;
        int i;
        int i2;
        z5u z5uVar;
        String str;
        boolean z;
        List list2;
        if (yk6Var instanceof fyt) {
            fytVar = (fyt) yk6Var;
            int i3 = fytVar.k;
            if ((i3 & Level.ALL_INT) != 0) {
                fytVar.k = i3 - Level.ALL_INT;
            } else {
                fytVar = new fyt(this, yk6Var);
            }
        } else {
            fytVar = new fyt(this, yk6Var);
        }
        Object obj = fytVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = fytVar.k;
        if (i4 == 0) {
            hzg.W(obj);
            if (arrayList.isEmpty()) {
                return y9a.b;
            }
            ArrayList arrayListK = ((egc) this.d).K(arrayList);
            if (xxtVar.e) {
                fytVar.h = arrayListK;
                fytVar.k = 1;
                Object objU = u(addVar, xxtVar, arrayList, fytVar);
                if (objU == vo6Var) {
                    return vo6Var;
                }
                obj = objU;
                arrayList2 = arrayListK;
            } else {
                int size = arrayListK.size();
                ArrayList arrayList4 = new ArrayList(size);
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList4.add(null);
                }
                arrayList2 = arrayListK;
                list = arrayList4;
            }
            arrayList3 = new ArrayList(jz4.q(10, arrayList2));
            i = 0;
            for (Object obj2 : arrayList2) {
                i2 = i + 1;
                if (i >= 0) {
                    iz4.p();
                    throw null;
                }
                r0u r0uVar = (r0u) obj2;
                z5uVar = (z5u) CollectionsKt.W(i, list);
                if (z5uVar != null) {
                    str = z5uVar.a;
                } else {
                    str = null;
                }
                if (str != null || StringsKt.T(str)) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                if (z5uVar != null) {
                    list2 = z5uVar.h;
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = y9a.b;
                }
                arrayList3.add(r0u.a(r0uVar, null, str, null, null, false, z2, list2, 123));
                i = i2;
            }
            return arrayList3;
        }
        if (i4 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        arrayList2 = fytVar.h;
        hzg.W(obj);
        list = (List) obj;
        arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        i = 0;
        while (r0.hasNext()) {
            i2 = i + 1;
            if (i >= 0) {
                iz4.p();
                throw null;
            }
            r0u r0uVar2 = (r0u) obj2;
            z5uVar = (z5u) CollectionsKt.W(i, list);
            if (z5uVar != null) {
                str = z5uVar.a;
            } else {
                str = null;
            }
            if (str != null) {
                z = true;
            } else {
                z = true;
            }
            boolean z3 = !z;
            if (z5uVar != null) {
                list2 = z5uVar.h;
            } else {
                list2 = null;
            }
            if (list2 == null) {
                list2 = y9a.b;
            }
            arrayList3.add(r0u.a(r0uVar2, null, str, null, null, false, z3, list2, 123));
            i = i2;
        }
        return arrayList3;
    }

    @Override // defpackage.pao
    public boolean i() {
        return ((pao) this.c).i();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0156  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object j(hcy hcyVar, yk6 yk6Var) {
        vby vbyVar;
        sby sbyVar;
        List list;
        x8g x8gVar;
        h1r h1rVar;
        hcy hcyVar2;
        bpy bpyVar;
        gby gbyVar;
        List list2;
        List list3;
        List list4;
        x8g x8gVar2;
        bpy bpyVar2;
        h1r h1rVar2;
        gby gbyVar2;
        List list5;
        List list6;
        hcy hcyVar3;
        List list7;
        List list8;
        kpe kpeVar = (kpe) this.d;
        if (yk6Var instanceof vby) {
            vbyVar = (vby) yk6Var;
            int i = vbyVar.r;
            if ((i & Level.ALL_INT) != 0) {
                vbyVar.r = i - Level.ALL_INT;
            } else {
                vbyVar = new vby(this, yk6Var);
            }
        } else {
            vbyVar = new vby(this, yk6Var);
        }
        Object obj = vbyVar.p;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vbyVar.r;
        if (i2 != 0) {
            if (i2 == 1) {
                List list9 = vbyVar.o;
                gbyVar = vbyVar.n;
                bpyVar = vbyVar.m;
                x8gVar = vbyVar.l;
                h1rVar = vbyVar.k;
                List list10 = vbyVar.j;
                List list11 = vbyVar.i;
                hcyVar2 = vbyVar.h;
                hzg.W(obj);
                list4 = list10;
                list2 = list11;
                list3 = list9;
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                List list12 = vbyVar.o;
                gbyVar2 = vbyVar.n;
                bpyVar2 = vbyVar.m;
                x8gVar2 = vbyVar.l;
                h1rVar2 = vbyVar.k;
                List list13 = vbyVar.j;
                List list14 = vbyVar.i;
                hcyVar3 = vbyVar.h;
                hzg.W(obj);
                list5 = list13;
                list6 = list14;
                list8 = list12;
            }
            h1rVar2.getClass();
            list8.add(new sby(gbyVar2, bpyVar2, x8gVar2, h1r.a((i1r) obj)));
            hcyVar = hcyVar3;
            list7 = list5;
            list = list6;
            if (hcyVar.h) {
                bpy bpyVar3 = new bpy(R.string.navigator_tap_anywhere_menu_report_condition);
                mx8 mx8Var = mx8.a;
                list7.add(new sby(eby.a, bpyVar3, bx8.r, null));
            }
            if (hcyVar.g) {
                bpy bpyVar4 = new bpy(R.string.navigator_tap_anywhere_menu_add_waypoint);
                mx8 mx8Var2 = mx8.a;
                list7.add(new sby(aby.a, bpyVar4, gx8.g, null));
            }
            return isg.c0(kotlin.collections.a.a(list));
        }
        hzg.W(obj);
        vei veiVarB = kotlin.collections.a.b();
        tev tevVar = hcyVar.a;
        if (tevVar != null) {
            if ((tevVar instanceof qev) || (tevVar instanceof sev) || (tevVar instanceof rev)) {
                bpy bpyVar5 = new bpy(R.string.navigator_tap_anywhere_menu_explore_this_spot);
                mx8 mx8Var3 = mx8.a;
                sbyVar = new sby(dby.a, bpyVar5, ex8.i, null);
            } else if (tevVar instanceof oev) {
                sbyVar = null;
            }
            if (sbyVar != null) {
                veiVarB.add(sbyVar);
            }
            if (hcyVar.d && hcyVar.e) {
                bpy bpyVar6 = new bpy(R.string.navigator_tap_anywhere_menu_take_me_there);
                mx8 mx8Var4 = mx8.a;
                x8gVar = dx8.o;
                h1rVar = i1r.Companion;
                tfe tfeVar = tfe.b;
                vbyVar.h = hcyVar;
                vbyVar.i = veiVarB;
                vbyVar.j = veiVarB;
                vbyVar.k = h1rVar;
                vbyVar.l = x8gVar;
                vbyVar.m = bpyVar6;
                fby fbyVar = fby.a;
                vbyVar.n = fbyVar;
                vbyVar.o = veiVarB;
                vbyVar.r = 1;
                Enum enumA = kpeVar.a(tfeVar, vbyVar);
                if (enumA != vo6Var) {
                    vei veiVar = veiVarB;
                    hcyVar2 = hcyVar;
                    vei veiVar2 = veiVar;
                    obj = enumA;
                    bpyVar = bpyVar6;
                    gbyVar = fbyVar;
                    list2 = veiVar2;
                    list4 = veiVar;
                    list3 = veiVar2;
                }
                return vo6Var;
            }
            list = veiVarB;
            list7 = veiVarB;
            if (hcyVar.h) {
                bpy bpyVar7 = new bpy(R.string.navigator_tap_anywhere_menu_report_condition);
                mx8 mx8Var5 = mx8.a;
                list7.add(new sby(eby.a, bpyVar7, bx8.r, null));
            }
            if (hcyVar.g) {
                bpy bpyVar8 = new bpy(R.string.navigator_tap_anywhere_menu_add_waypoint);
                mx8 mx8Var6 = mx8.a;
                list7.add(new sby(aby.a, bpyVar8, gx8.g, null));
            }
            return isg.c0(kotlin.collections.a.a(list));
        }
        k530.a();
        return null;
        h1rVar.getClass();
        list3.add(new sby(gbyVar, bpyVar, x8gVar, h1r.a((i1r) obj)));
        bpy bpyVar9 = new bpy(R.string.navigator_tap_anywhere_menu_build_custom_route);
        mx8 mx8Var7 = mx8.a;
        x8gVar2 = dx8.s;
        h1r h1rVar3 = i1r.Companion;
        tee teeVar = tee.b;
        vbyVar.h = hcyVar2;
        vbyVar.i = list2;
        List list15 = list4;
        vbyVar.j = list15;
        vbyVar.k = h1rVar3;
        vbyVar.l = x8gVar2;
        vbyVar.m = bpyVar9;
        bby bbyVar = bby.a;
        vbyVar.n = bbyVar;
        vbyVar.o = list15;
        vbyVar.r = 2;
        Enum enumA2 = kpeVar.a(teeVar, vbyVar);
        if (enumA2 != vo6Var) {
            bpyVar2 = bpyVar9;
            obj = enumA2;
            h1rVar2 = h1rVar3;
            gbyVar2 = bbyVar;
            List list16 = list4;
            list5 = list16;
            list6 = list2;
            hcyVar3 = hcyVar2;
            list8 = list16;
            h1rVar2.getClass();
            list8.add(new sby(gbyVar2, bpyVar2, x8gVar2, h1r.a((i1r) obj)));
            hcyVar = hcyVar3;
            list7 = list5;
            list = list6;
            if (hcyVar.h) {
                bpy bpyVar10 = new bpy(R.string.navigator_tap_anywhere_menu_report_condition);
                mx8 mx8Var8 = mx8.a;
                list7.add(new sby(eby.a, bpyVar10, bx8.r, null));
            }
            if (hcyVar.g) {
                bpy bpyVar11 = new bpy(R.string.navigator_tap_anywhere_menu_add_waypoint);
                mx8 mx8Var9 = mx8.a;
                list7.add(new sby(aby.a, bpyVar11, gx8.g, null));
            }
            return isg.c0(kotlin.collections.a.a(list));
        }
        return vo6Var;
    }

    public jcx k(int i, i34 i34Var, ArrayList arrayList, ArrayList arrayList2, h24 h24Var, Range range, boolean z) {
        int i2;
        Rect rectE;
        boolean z2;
        i34Var.getClass();
        h24Var.getClass();
        range.getClass();
        ArrayList arrayList3 = new ArrayList();
        String strC = i34Var.c();
        strC.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            iq10 iq10Var = (iq10) it.next();
            ev2 ev2Var = iq10Var.i;
            if (ev2Var == null) {
                k530.l("Attached stream spec cannot be null for already attached use cases.");
                return null;
            }
            b04 b04Var = (b04) this.d;
            if (b04Var == null) {
                k530.f("Required value was null.");
                return null;
            }
            int iM = iq10Var.h.m();
            ev2 ev2Var2 = iq10Var.i;
            Size size = ev2Var2 != null ? ev2Var2.a : null;
            if (size == null) {
                k530.l("Attached surface resolution cannot be null for already attached use cases.");
                return null;
            }
            kcx kcxVarQ = iq10Var.h.Q();
            zsx zsxVar = (zsx) b04Var.b.get(strC);
            oo3.w("No such camera id in supported combination list: ".concat(strC), zsxVar != null);
            lv2 lv2VarL = zsxVar.l(iM);
            ftx ftxVar = ftx.CAPTURE_SESSION_TABLES;
            kcx kcxVar = itx.e;
            itx itxVarQ0 = x2j.q0(iM, size, lv2VarL, i, ftxVar, kcxVarQ);
            int iM2 = iq10Var.h.m();
            ev2 ev2Var3 = iq10Var.i;
            Size size2 = ev2Var3 != null ? ev2Var3.a : null;
            size2.getClass();
            cx9 cx9Var = ev2Var.c;
            ArrayList arrayListG = hcx.G(iq10Var);
            lq5 lq5Var = ev2Var.f;
            int iIntValue = ((Integer) iq10Var.h.b(mq10.b1, 0)).intValue();
            Range range2 = (Range) iq10Var.h.b(mq10.c1, ev2.h);
            if (range2 == null) {
                k530.l("Required value was null.");
                return null;
            }
            Boolean bool = (Boolean) iq10Var.h.b(mq10.d1, Boolean.FALSE);
            Objects.requireNonNull(bool);
            uq2 uq2Var = new uq2(itxVarQ0, iM2, size2, cx9Var, arrayListG, lq5Var, iIntValue, range2, bool.booleanValue());
            arrayList3.add(uq2Var);
            linkedHashMap2.put(uq2Var, iq10Var);
            linkedHashMap.put(iq10Var, ev2Var);
        }
        Pair pair = new Pair(linkedHashMap, linkedHashMap2);
        Object obj = pair.second;
        obj.getClass();
        Map map = (Map) obj;
        HashMap mapU = i54.u(arrayList, (pq10) h24Var.b(h24.d0, pq10.a), (h04) this.c, range);
        String strC2 = i34Var.c();
        strC2.getClass();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (arrayList.isEmpty()) {
            i2 = Integer.MAX_VALUE;
        } else {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            try {
                rectE = i34Var.e();
            } catch (NullPointerException unused) {
                rectE = null;
            }
            mxt mxtVar = new mxt(i34Var, rectE != null ? io00.f(rectE) : null);
            Iterator it2 = arrayList.iterator();
            boolean z3 = false;
            while (it2.hasNext()) {
                iq10 iq10Var2 = (iq10) it2.next();
                Object obj2 = mapU.get(iq10Var2);
                if (obj2 == null) {
                    k530.l("Required value was null.");
                    return null;
                }
                h54 h54Var = (h54) obj2;
                mapU = mapU;
                mq10 mq10VarN = iq10Var2.n(i34Var, h54Var.a, h54Var.b);
                mq10VarN.getClass();
                linkedHashMap4.put(mq10VarN, iq10Var2);
                linkedHashMap5.put(mq10VarN, mxtVar.q(mq10VarN));
                if (mq10VarN.C() == 2) {
                    z3 = true;
                }
            }
            b04 b04Var2 = (b04) this.d;
            if (b04Var2 == null) {
                k530.f("Required value was null.");
                return null;
            }
            ArrayList arrayList4 = new ArrayList(map.keySet());
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                if (i54.y((iq10) it3.next())) {
                    z2 = true;
                    break;
                }
            }
            oo3.w("No new use cases to be bound.", !linkedHashMap5.isEmpty());
            zsx zsxVar2 = (zsx) b04Var2.b.get(strC2);
            oo3.w("No such camera id in supported combination list: ".concat(strC2), zsxVar2 != null);
            dux duxVarJ = zsxVar2.j(i, arrayList4, linkedHashMap5, z3, z2, z);
            HashMap map2 = duxVarJ.a;
            HashMap map3 = duxVarJ.b;
            i2 = duxVarJ.c;
            for (Map.Entry entry : linkedHashMap4.entrySet()) {
                Object value = entry.getValue();
                Object obj3 = map2.get(entry.getKey());
                if (obj3 == null) {
                    k530.l("Required value was null.");
                    return null;
                }
                linkedHashMap3.put(value, obj3);
            }
            for (Map.Entry entry2 : map3.entrySet()) {
                if (map.containsKey(entry2.getKey())) {
                    Object obj4 = map.get(entry2.getKey());
                    if (obj4 == null) {
                        k530.l("Required value was null.");
                        return null;
                    }
                    linkedHashMap3.put(obj4, entry2.getValue());
                }
            }
        }
        Object obj5 = pair.first;
        obj5.getClass();
        return new jcx(i2, sjk.h((Map) obj5, linkedHashMap3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(long j, yk6 yk6Var) {
        vxm vxmVar;
        if (yk6Var instanceof vxm) {
            vxmVar = (vxm) yk6Var;
            int i = vxmVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vxmVar.j = i - Level.ALL_INT;
            } else {
                vxmVar = new vxm(this, yk6Var);
            }
        } else {
            vxmVar = new vxm(this, yk6Var);
        }
        Object obj = vxmVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vxmVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.d;
        wxm wxmVar = new wxm(this, j, null, (byte) 0);
        vxmVar.j = 1;
        Object objC = yzaVar.c(wxmVar, vxmVar);
        return objC == vo6Var ? vo6Var : objC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object m(add addVar, byt bytVar, ycd ycdVar, yk6 yk6Var) {
        gyt gytVar;
        els elsVar;
        if (yk6Var instanceof gyt) {
            gytVar = (gyt) yk6Var;
            int i = gytVar.l;
            if ((i & Level.ALL_INT) != 0) {
                gytVar.l = i - Level.ALL_INT;
            } else {
                gytVar = new gyt(this, yk6Var);
            }
        } else {
            gytVar = new gyt(this, yk6Var);
        }
        Object obj = gytVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = gytVar.l;
        if (i2 == 0) {
            els elsVarC = d6e.c(obj);
            add ywrVar = new ywr(addVar, bytVar, elsVarC, (byte) 3);
            gytVar.h = bytVar;
            gytVar.i = elsVarC;
            gytVar.l = 1;
            if (ycdVar.collect(ywrVar, gytVar) == obj2) {
                return obj2;
            }
            elsVar = elsVarC;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar = gytVar.i;
            bytVar = gytVar.h;
            hzg.W(obj);
        }
        Object obj3 = elsVar.b;
        if (obj3 != null) {
            return obj3;
        }
        bwm.t("Nigel ", bytVar, " task finished without a terminal update");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object o(String str, String str2, String str3, ArrayList arrayList, yk6 yk6Var) {
        j5t j5tVar;
        Object objA;
        String str4;
        String str5;
        String str6;
        List list;
        Object n5tVar;
        if (yk6Var instanceof j5t) {
            j5tVar = (j5t) yk6Var;
            int i = j5tVar.n;
            if ((i & Level.ALL_INT) != 0) {
                j5tVar.n = i - Level.ALL_INT;
            } else {
                j5tVar = new j5t(this, yk6Var);
            }
        } else {
            j5tVar = new j5t(this, yk6Var);
        }
        j5t j5tVar2 = j5tVar;
        Object obj = j5tVar2.l;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = j5tVar2.n;
        int i3 = 2;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            x11 x11Var = new x11(this, str, str2, continuation, (byte) 12);
            lpn lpnVar = new lpn(i3, continuation, (byte) 8);
            j5tVar2.h = str;
            j5tVar2.i = str2;
            j5tVar2.j = str3;
            j5tVar2.k = arrayList;
            j5tVar2.n = 1;
            objA = yzaVar.a(x11Var, lpnVar, j5tVar2);
            if (objA != obj2) {
                str4 = str;
                str5 = str2;
                str6 = str3;
                list = arrayList;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        List list2 = j5tVar2.k;
        String str7 = j5tVar2.j;
        str5 = j5tVar2.i;
        String str8 = j5tVar2.h;
        hzg.W(obj);
        objA = ((gct) obj).b;
        str6 = str7;
        str4 = str8;
        list = list2;
        Throwable thB = gct.b(objA);
        if (thB == null) {
            n5tVar = new n5t(((uy9) objA).getRemoteId());
        } else {
            n5tVar = ((thB instanceof TimeoutCancellationException) || (thB instanceof NetworkDisconnectedException)) ? m5t.b : m5t.a;
        }
        if (!(n5tVar instanceof n5t)) {
            return n5tVar;
        }
        long j = ((n5t) n5tVar).a;
        j5tVar2.h = null;
        j5tVar2.i = null;
        j5tVar2.j = null;
        j5tVar2.k = null;
        j5tVar2.n = 2;
        Object objP = p(j, str4, str6, str5, list, j5tVar2);
        return objP == obj2 ? obj2 : objP;
    }

    @Override // defpackage.hfw
    public void onError(Throwable th) {
        try {
            ((chs) ((zmk) this.d).d).run();
        } catch (Throwable th2) {
            hvo.K(th2);
            th = new CompositeException(th, th2);
        }
        ((hfw) this.c).onError(th);
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        oo3.D("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof aux);
        ((s96) this.c).accept(new jv2(1, (Surface) this.d));
    }

    @Override // defpackage.jw3
    public void onResponse(xv3 xv3Var, kbt kbtVar) {
        oza ozaVar = kbtVar.n;
        try {
            ((l2s) this.c).a(kbtVar, ozaVar);
            p1s p1sVarC = ozaVar.c();
            vkf vkfVar = kbtVar.g;
            int size = vkfVar.size();
            int i = 0;
            int i2 = 0;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            Integer intOrNull = null;
            Integer intOrNull2 = null;
            while (i2 < size) {
                if (c.n(vkfVar.k(i2), "Sec-WebSocket-Extensions", true)) {
                    String strP = vkfVar.p(i2);
                    int i3 = i;
                    while (i3 < strP.length()) {
                        vkf vkfVar2 = vkfVar;
                        int iH = ua20.h(strP, ',', i3, i, 4);
                        int iF = ua20.f(strP, i3, iH, ';');
                        String strZ = ua20.z(i3, iF, strP);
                        int i4 = iF + 1;
                        if (strZ.equalsIgnoreCase("permessage-deflate")) {
                            if (z) {
                                z4 = true;
                            }
                            i3 = i4;
                            while (i3 < iH) {
                                int iF2 = ua20.f(strP, i3, iH, ';');
                                int iF3 = ua20.f(strP, i3, iF2, '=');
                                String strZ2 = ua20.z(i3, iF3, strP);
                                String strA0 = iF3 < iF2 ? StringsKt.a0(ua20.z(iF3 + 1, iF2, strP)) : null;
                                i3 = iF2 + 1;
                                if (strZ2.equalsIgnoreCase("client_max_window_bits")) {
                                    if (intOrNull != null) {
                                        z4 = true;
                                    }
                                    intOrNull = strA0 != null ? StringsKt.toIntOrNull(strA0) : null;
                                    if (intOrNull == null) {
                                        z4 = true;
                                    }
                                } else if (strZ2.equalsIgnoreCase("client_no_context_takeover")) {
                                    if (z2) {
                                        z4 = true;
                                    }
                                    if (strA0 != null) {
                                        z4 = true;
                                    }
                                    z2 = true;
                                } else {
                                    if (strZ2.equalsIgnoreCase("server_max_window_bits")) {
                                        if (intOrNull2 != null) {
                                            z4 = true;
                                        }
                                        intOrNull2 = strA0 != null ? StringsKt.toIntOrNull(strA0) : null;
                                        if (intOrNull2 == null) {
                                        }
                                    } else if (strZ2.equalsIgnoreCase("server_no_context_takeover")) {
                                        if (z3) {
                                            z4 = true;
                                        }
                                        if (strA0 != null) {
                                            z4 = true;
                                        }
                                        z3 = true;
                                    }
                                    z4 = true;
                                }
                            }
                            z = true;
                        } else {
                            i3 = i4;
                            z4 = true;
                        }
                        vkfVar = vkfVar2;
                        i = 0;
                    }
                }
                i2++;
                vkfVar = vkfVar;
                i = 0;
            }
            ((l2s) this.c).e = new b130(z, intOrNull, z2, intOrNull2, z3, z4);
            if (z4 || intOrNull != null || (intOrNull2 != null && !new IntRange(8, 15, 1).n(intOrNull2.intValue()))) {
                l2s l2sVar = (l2s) this.c;
                synchronized (l2sVar) {
                    l2sVar.p.clear();
                    l2sVar.b(1010, "unexpected Sec-WebSocket-Extensions in response header");
                }
            }
            try {
                ((l2s) this.c).e(ua20.h + " WebSocket " + ((n6t) this.d).a.h(), p1sVarC);
                l2s l2sVar2 = (l2s) this.c;
                l2sVar2.b.onOpen(l2sVar2, kbtVar);
                ((l2s) this.c).f();
            } catch (Exception e) {
                ((l2s) this.c).d(e, null);
            }
        } catch (IOException e2) {
            ((l2s) this.c).d(e2, kbtVar);
            ua20.d(kbtVar);
            if (ozaVar != null) {
                ozaVar.a(-1L, true, true, null);
            }
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        switch (this.b) {
            case 19:
                hfw hfwVar = (hfw) this.c;
                try {
                    ((chs) ((zmk) this.d).d).run();
                    hfwVar.onSuccess(obj);
                } catch (Throwable th) {
                    hvo.K(th);
                    hfwVar.onError(th);
                    return;
                }
                break;
            default:
                ((s96) this.c).accept(new jv2(0, (Surface) this.d));
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object p(long j, String str, String str2, String str3, List list, yk6 yk6Var) {
        k5t k5tVar;
        Object objA;
        if (yk6Var instanceof k5t) {
            k5tVar = (k5t) yk6Var;
            int i = k5tVar.j;
            if ((i & Level.ALL_INT) != 0) {
                k5tVar.j = i - Level.ALL_INT;
            } else {
                k5tVar = new k5t(this, yk6Var);
            }
        } else {
            k5tVar = new k5t(this, yk6Var);
        }
        k5t k5tVar2 = k5tVar;
        Object obj = k5tVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k5tVar2.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            aop aopVar = new aop(this, j, str2, list, str, str3, null, (byte) 2);
            lpn lpnVar = new lpn(2, continuation, (byte) 9);
            k5tVar2.j = 1;
            objA = yzaVar.a(aopVar, lpnVar, k5tVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new n5t(((yy9) objA).getRemoteId());
        }
        return ((thB instanceof TimeoutCancellationException) || (thB instanceof NetworkDisconnectedException)) ? m5t.b : m5t.a;
    }

    @Override // defpackage.iyo
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public b8v C(qig qigVar) {
        vb3 manVar;
        tcn tcnVar = (tcn) this.c;
        qigVar.getClass();
        t7n t7nVar = qigVar.b;
        int i = qigVar.a;
        if (t7nVar instanceof o7n) {
            manVar = new fdq(qigVar, tcnVar);
        } else if (t7nVar instanceof s7n) {
            manVar = new d9n(i, (s7n) t7nVar, tcnVar);
        } else if (t7nVar instanceof e7n) {
            manVar = new y8n(i, tcnVar);
        } else if (t7nVar instanceof d7n) {
            manVar = new t8n(i, (d7n) t7nVar, tcnVar);
        } else {
            if (!(t7nVar instanceof l7n) && !(t7nVar instanceof n7n) && !(t7nVar instanceof k7n) && !(t7nVar instanceof g7n) && !(t7nVar instanceof h7n)) {
                k530.a();
                return null;
            }
            manVar = new man(qigVar, tcnVar.a(), (y7n) this.d);
        }
        b8v b8vVar = new b8v();
        b8vVar.x(iz4.l(manVar), false);
        return b8vVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(j0q j0qVar, yk6 yk6Var) {
        xxm xxmVar;
        if (yk6Var instanceof xxm) {
            xxmVar = (xxm) yk6Var;
            int i = xxmVar.j;
            if ((i & Level.ALL_INT) != 0) {
                xxmVar.j = i - Level.ALL_INT;
            } else {
                xxmVar = new xxm(this, yk6Var);
            }
        } else {
            xxmVar = new xxm(this, yk6Var);
        }
        Object obj = xxmVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xxmVar.j;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.d;
        f4k f4kVar = new f4k((Object) this, (Object) j0qVar, continuation, (byte) 4);
        xxmVar.j = 1;
        Object objC = yzaVar.c(f4kVar, xxmVar);
        return objC == vo6Var ? vo6Var : objC;
    }

    @Override // defpackage.iyo
    public Object s(u7f u7fVar, Object obj) {
        qig qigVar = (qig) obj;
        qigVar.getClass();
        b8v b8vVar = u7fVar instanceof b8v ? (b8v) u7fVar : null;
        if (b8vVar != null) {
            b8vVar.x(kotlin.collections.a.c(C(qigVar)), true);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object t(long j, yk6 yk6Var) {
        yxm yxmVar;
        if (yk6Var instanceof yxm) {
            yxmVar = (yxm) yk6Var;
            int i = yxmVar.j;
            if ((i & Level.ALL_INT) != 0) {
                yxmVar.j = i - Level.ALL_INT;
            } else {
                yxmVar = new yxm(this, yk6Var);
            }
        } else {
            yxmVar = new yxm(this, yk6Var);
        }
        Object obj = yxmVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yxmVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.d;
        Continuation continuation = null;
        wxm wxmVar = new wxm(this, j, continuation, (byte) 1);
        nm9 nm9Var = new nm9(2, continuation, (byte) 25);
        yxmVar.j = 1;
        Object objA = yzaVar.a(wxmVar, nm9Var, yxmVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    public String toString() {
        switch (this.b) {
            case 12:
                return "ValueWithPath(value=" + ((i2) this.c) + ", pathFromRoot=" + ((dgn) this.d) + ")";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(add addVar, xxt xxtVar, List list, yk6 yk6Var) {
        hyt hytVar;
        if (yk6Var instanceof hyt) {
            hytVar = (hyt) yk6Var;
            int i = hytVar.k;
            if ((i & Level.ALL_INT) != 0) {
                hytVar.k = i - Level.ALL_INT;
            } else {
                hytVar = new hyt(this, yk6Var);
            }
        } else {
            hytVar = new hyt(this, yk6Var);
        }
        Object objM = hytVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = hytVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objM);
            byt bytVar = byt.RouteSummary;
            r2n r2nVar = (r2n) this.c;
            b6u b6uVar = new b6u(list, xxtVar.c, xxtVar.d, Boolean.TRUE);
            r2nVar.getClass();
            ycd ycdVarG = p45.G(new cgu(new tqg(r2nVar, b6uVar, continuation, (byte) 11)), r2nVar.b);
            hytVar.h = list;
            hytVar.k = 1;
            objM = m(addVar, bytVar, ycdVarG, hytVar);
            if (objM == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = hytVar.h;
            hzg.W(objM);
        }
        h6u h6uVar = (h6u) objM;
        if (h6uVar != null) {
            int i3 = 0;
            if (h6uVar instanceof g6u) {
                ArrayList arrayList = ((g6u) h6uVar).a.a;
                int size = list.size();
                if (arrayList.size() != size) {
                    ArrayList arrayList2 = new ArrayList(size);
                    while (i3 < size) {
                        arrayList2.add(null);
                        i3++;
                    }
                    return arrayList2;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Integer num = ((z5u) it.next()).e;
                    if (num != null) {
                        arrayList3.add(num);
                    }
                }
                if (Intrinsics.f(CollectionsKt.Q0(arrayList3), CollectionsKt.Q0(ixr.l(0, size)))) {
                    int iA = rjk.a(jz4.q(10, arrayList));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (Object obj2 : arrayList) {
                        linkedHashMap.put(((z5u) obj2).e, obj2);
                    }
                    arrayList = new ArrayList(size);
                    while (i3 < size) {
                        arrayList.add((z5u) linkedHashMap.get(Integer.valueOf(i3)));
                        i3++;
                    }
                }
                return arrayList;
            }
            if (h6uVar instanceof f6u) {
                int size2 = list.size();
                ArrayList arrayList4 = new ArrayList(size2);
                while (i3 < size2) {
                    arrayList4.add(null);
                    i3++;
                }
                return arrayList4;
            }
        }
        k530.a();
        return null;
    }

    public String v(String str) {
        str.getClass();
        if (StringsKt.L(str, "/profile_photos/", false)) {
            mhv mhvVar = (mhv) this.d;
            String str2 = (String) mhvVar.a.getValue(mhvVar, mhv.b[0]);
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 != null && aij.G(((hm2) this.c).k.p(), str)) {
                return str2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object w(yk6 yk6Var) {
        wsu wsuVar;
        boolean zBooleanValue;
        vei veiVarB;
        Object objB;
        boolean z;
        vei veiVar;
        hgc hgcVar = ((x66) this.c).a;
        if (yk6Var instanceof wsu) {
            wsuVar = (wsu) yk6Var;
            int i = wsuVar.m;
            if ((i & Level.ALL_INT) != 0) {
                wsuVar.m = i - Level.ALL_INT;
            } else {
                wsuVar = new wsu(this, yk6Var);
            }
        } else {
            wsuVar = new wsu(this, yk6Var);
        }
        Object objB2 = wsuVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wsuVar.m;
        if (i2 == 0) {
            hzg.W(objB2);
            wsuVar.m = 1;
            objB2 = hgcVar.b(ggc.ConsolidatedDownloadsTab, wsuVar);
            if (objB2 != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(objB2);
        } else {
            if (i2 == 2) {
                boolean z2 = wsuVar.h;
                hzg.W(objB2);
                zBooleanValue = z2;
                veiVarB = kotlin.collections.a.b();
                veiVarB.add(nqu.Lists);
                if (zBooleanValue) {
                    veiVarB.add(nqu.SavedTabDownloads);
                } else {
                    veiVarB.add(nqu.Areas);
                    veiVarB.add(nqu.Parks);
                    veiVarB.add(nqu.DownloadedMaps);
                }
                grf grfVar = (grf) this.d;
                wsuVar.i = veiVarB;
                wsuVar.j = veiVarB;
                wsuVar.h = zBooleanValue;
                wsuVar.m = 3;
                objB = grfVar.b.b(ggc.HikeTogether, wsuVar);
                if (objB != vo6Var) {
                    boolean z3 = zBooleanValue;
                    objB2 = objB;
                    z = z3;
                    veiVar = veiVarB;
                }
                return vo6Var;
            }
            if (i2 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = wsuVar.h;
            veiVarB = wsuVar.j;
            veiVar = wsuVar.i;
            hzg.W(objB2);
        }
        if (((Boolean) objB2).booleanValue()) {
            veiVarB.add(nqu.Invites);
        }
        return new vsu(isg.c0(kotlin.collections.a.a(veiVar)), z);
        zBooleanValue = ((Boolean) objB2).booleanValue();
        wsuVar.h = zBooleanValue;
        wsuVar.m = 2;
        Object objC = hgcVar.c(ggc.ConsolidatedDownloadsTab, wsuVar);
        if (objC != vo6Var) {
            objC = Unit.a;
        }
        if (objC != vo6Var) {
            veiVarB = kotlin.collections.a.b();
            veiVarB.add(nqu.Lists);
            if (zBooleanValue) {
                veiVarB.add(nqu.SavedTabDownloads);
            } else {
                veiVarB.add(nqu.Areas);
                veiVarB.add(nqu.Parks);
                veiVarB.add(nqu.DownloadedMaps);
            }
            grf grfVar2 = (grf) this.d;
            wsuVar.i = veiVarB;
            wsuVar.j = veiVarB;
            wsuVar.h = zBooleanValue;
            wsuVar.m = 3;
            objB = grfVar2.b.b(ggc.HikeTogether, wsuVar);
            if (objB != vo6Var) {
                boolean z4 = zBooleanValue;
                objB2 = objB;
                z = z4;
                veiVar = veiVarB;
                if (((Boolean) objB2).booleanValue()) {
                    veiVarB.add(nqu.Invites);
                }
                return new vsu(isg.c0(kotlin.collections.a.a(veiVar)), z);
            }
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object x(vie vieVar, pau pauVar, yk6 yk6Var) {
        inw inwVar;
        if (yk6Var instanceof inw) {
            inwVar = (inw) yk6Var;
            int i = inwVar.j;
            if ((i & Level.ALL_INT) != 0) {
                inwVar.j = i - Level.ALL_INT;
            } else {
                inwVar = new inw(this, yk6Var);
            }
        } else {
            inwVar = new inw(this, yk6Var);
        }
        Object objY = inwVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = inwVar.j;
        if (i2 == 0) {
            hzg.W(objY);
            inwVar.j = 1;
            objY = y(vieVar, pauVar, inwVar);
            if (objY == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objY);
        }
        if (objY instanceof fnw) {
            return (fnw) objY;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object y(vie vieVar, pau pauVar, Continuation continuation) {
        jnw jnwVar;
        if (continuation instanceof jnw) {
            jnwVar = (jnw) continuation;
            int i = jnwVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jnwVar.j = i - Level.ALL_INT;
            } else {
                jnwVar = new jnw(this, (yk6) continuation);
            }
        } else {
            jnwVar = new jnw(this, (yk6) continuation);
        }
        Object objI = jnwVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jnwVar.j;
        if (i2 == 0) {
            hzg.W(objI);
            wu7 wu7Var = (wu7) this.c;
            jnwVar.j = 1;
            objI = ((jv7) wu7Var).i(vieVar, pauVar, jnwVar);
            if (objI == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objI);
        }
        mwe mweVar = (mwe) objI;
        if (mweVar != null) {
            if (mweVar instanceof lwe) {
                lwe lweVar = (lwe) mweVar;
                vie vieVar2 = lweVar.a;
                if (vieVar2 != null) {
                    return new fnw(new hnw(kotlin.collections.a.c(vieVar2), lweVar.b));
                }
                oue.a.getClass();
                return new enw(kue.b);
            }
            if (mweVar instanceof kwe) {
                return new enw(((kwe) mweVar).a);
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object z(vie vieVar, vie vieVar2, pau pauVar, yk6 yk6Var) {
        knw knwVar;
        if (yk6Var instanceof knw) {
            knwVar = (knw) yk6Var;
            int i = knwVar.j;
            if ((i & Level.ALL_INT) != 0) {
                knwVar.j = i - Level.ALL_INT;
            } else {
                knwVar = new knw(this, yk6Var);
            }
        } else {
            knwVar = new knw(this, yk6Var);
        }
        Object objA = knwVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = knwVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            knwVar.j = 1;
            objA = A(vieVar, vieVar2, pauVar, knwVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        if (objA instanceof fnw) {
            return (fnw) objA;
        }
        return null;
    }

    public zxm(PutDataRequest putDataRequest) {
        this.b = (byte) 8;
        this.c = putDataRequest;
        this.d = new w78();
    }

    public zxm(y yVar, View view) {
        this.b = (byte) 18;
        yVar.getClass();
        view.getClass();
        this.c = yVar;
        this.d = view;
    }

    public zxm(hm2 hm2Var, mhv mhvVar) {
        this.b = (byte) 17;
        hm2Var.getClass();
        this.c = hm2Var;
        this.d = mhvVar;
    }

    public zxm(rha rhaVar, yza yzaVar) {
        this.b = (byte) 0;
        rhaVar.getClass();
        yzaVar.getClass();
        this.c = rhaVar;
        this.d = yzaVar;
    }

    @Override // defpackage.jw3
    public void onFailure(xv3 xv3Var, IOException iOException) {
        ((l2s) this.c).d(iOException, null);
    }

    public zxm(ctc ctcVar, atc atcVar) {
        this.b = (byte) 16;
        ctcVar.getClass();
        atcVar.getClass();
        this.c = ctcVar;
        this.d = atcVar;
    }

    public zxm(wvh wvhVar, hqn hqnVar) {
        this.b = (byte) 2;
        wvhVar.getClass();
        this.c = wvhVar;
        this.d = hqnVar;
    }

    public zxm(w7i w7iVar, l8i l8iVar) {
        this.b = (byte) 10;
        l8iVar.getClass();
        this.c = l8iVar;
        this.d = new LinkedHashMap();
        ln1.f0(w7iVar, null, null, new bio((Object) this, (Continuation) null, (byte) 25), 3);
    }

    public zxm(tcn tcnVar, y7n y7nVar) {
        this.b = (byte) 1;
        y7nVar.getClass();
        this.c = tcnVar;
        this.d = y7nVar;
    }

    public zxm(Application application, io6 io6Var) {
        this.b = (byte) 14;
        io6Var.getClass();
        this.c = application;
        this.d = io6Var;
    }

    public zxm(z8w z8wVar, j6b j6bVar) {
        this.b = (byte) 28;
        z8wVar.getClass();
        j6bVar.getClass();
        this.c = z8wVar;
        this.d = j6bVar;
    }

    public zxm(v2y v2yVar, w5r w5rVar, yv8 yv8Var, xxg xxgVar, cr4 cr4Var) {
        this.b = (byte) 5;
        this.c = yv8Var;
        this.d = new uy2(v2yVar, w5rVar, xxgVar, cr4Var, 500, 32);
    }

    public zxm(r2n r2nVar, egc egcVar) {
        this.b = HttpConstants.CR;
        r2nVar.getClass();
        this.c = r2nVar;
        this.d = egcVar;
    }

    public zxm(n030 n030Var, kpe kpeVar) {
        this.b = (byte) 26;
        kpeVar.getClass();
        this.c = n030Var;
        this.d = kpeVar;
    }

    public /* synthetic */ zxm(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public zxm(zmk zmkVar, hfw hfwVar) {
        this.b = (byte) 19;
        this.d = zmkVar;
        this.c = hfwVar;
    }

    public zxm(boolean z) {
        this.b = (byte) 27;
        this.d = b1z.Uninitialized;
    }

    public zxm(wu7 wu7Var, pbu pbuVar) {
        this.b = (byte) 20;
        wu7Var.getClass();
        pbuVar.getClass();
        this.c = wu7Var;
        this.d = pbuVar;
    }

    public zxm(kyw kywVar) {
        this.b = (byte) 21;
        this.d = kywVar;
        this.c = ji4.c;
    }

    public zxm(h04 h04Var) {
        this.b = (byte) 23;
        this.c = h04Var;
        this.d = null;
    }

    public zxm(k98 k98Var, k98 k98Var2) {
        this.b = (byte) 29;
        k98Var.getClass();
        k98Var2.getClass();
        this.c = k98Var;
        this.d = k98Var2;
    }

    public zxm(eto etoVar, tb60 tb60Var) {
        this.b = (byte) 4;
        tb60Var.getClass();
        this.d = etoVar;
        this.c = tb60Var;
    }
}
