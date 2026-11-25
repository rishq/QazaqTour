package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.community.service.privacy.a;
import com.alltrails.alltrails.ui.sharing.MapShareFragment;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jsoup.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p9b implements h46, lit, hu5, d5n {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public p9b(byte b) {
        this.b = b;
        switch (b) {
            case 17:
                o210 o210Var = szr.e;
                Float fValueOf = Float.valueOf(0.0f);
                this.d = new ue1(o210Var, fValueOf, (af1) o210Var.a.invoke(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
            default:
                this.c = new g8f(null);
                this.d = new HashMap();
                break;
        }
    }

    public static d0r q(long j, zgi zgiVar) {
        String str;
        if (zgiVar != null) {
            if (!(zgiVar instanceof xgi)) {
                str = zgiVar instanceof ygi ? "park-pass" : "spotty-service";
            }
            return new d0r(cy3.i(j, "list_highlight_dismissed_", "_", str));
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A(float f, j39 j39Var, to6 to6Var) {
        if (f <= j39Var.x0(1.0f)) {
            return;
        }
        wpw wpwVarV = eo1.v();
        Continuation continuation = null;
        Object[] objArr = 0;
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            float fFloatValue = ((Number) ((nqw) ((ue1) this.d).c).getValue()).floatValue();
            y1x y1xVar = (y1x) this.c;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            ue1 ue1Var = (ue1) this.d;
            if (ue1Var.g) {
                this.d = p45.y(ue1Var, fFloatValue - f, 0.0f, 30);
            } else {
                this.d = new ue1(szr.e, Float.valueOf(-f), objArr == true ? 1 : 0, 60);
            }
            this.c = ln1.f0(to6Var, null, null, new h2f(this, continuation, (byte) 19), 3);
            Unit unit = Unit.a;
        } finally {
            eo1.H(wpwVarV, wpwVarC, function1E);
        }
    }

    @Override // defpackage.hu5
    public void Q() {
        MapShareFragment mapShareFragment = (MapShareFragment) this.c;
        mapShareFragment.T();
        b40 b40Var = mapShareFragment.B;
        if (b40Var != null) {
            a aVar = (a) this.d;
            sfk sfkVar = mapShareFragment.s;
            if (sfkVar != null) {
                sfkVar.n0(b40Var).E(tvu.a).w(tvu.e).b(new vnh(new moi(new v5k((Object) mapShareFragment, (Object) aVar, (byte) 7), (byte) 16), cn1.g, cn1.e));
            } else {
                Intrinsics.l("mapWorker");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8 */
    public Object a(yk6 yk6Var) {
        dhi dhiVar;
        if (yk6Var instanceof dhi) {
            dhiVar = (dhi) yk6Var;
            int i = dhiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                dhiVar.j = i - Level.ALL_INT;
            } else {
                dhiVar = new dhi(this, yk6Var);
            }
        } else {
            dhiVar = new dhi(this, yk6Var);
        }
        Object obj = dhiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dhiVar.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = (k98) this.c;
                nm9 nm9Var = new nm9(2, continuation, (byte) 18);
                dhiVar.j = 1;
                Object objX = jq6.x(k98Var, nm9Var, dhiVar);
                this = objX;
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (Exception e) {
            tfj.k(((ofy) this.d).a(), "ListHighlightDismissalDataStoreRepository", "Failed to clear list highlight dismissals from DataStore", e, null, null, 24);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(long j, zgi zgiVar, yk6 yk6Var) {
        ehi ehiVar;
        p9b p9bVar;
        Exception exc;
        if (yk6Var instanceof ehi) {
            ehiVar = (ehi) yk6Var;
            int i = ehiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ehiVar.j = i - Level.ALL_INT;
            } else {
                ehiVar = new ehi(this, yk6Var);
            }
        } else {
            ehiVar = new ehi(this, yk6Var);
        }
        Object obj = ehiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ehiVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                k98 k98Var = (k98) this.c;
                try {
                    p9bVar = this;
                    try {
                        fn fnVar = new fn((Object) p9bVar, j, (Object) zgiVar, (Continuation) null, (byte) 3);
                        ehiVar.j = 1;
                        if (jq6.x(k98Var, fnVar, ehiVar) == vo6Var) {
                            return vo6Var;
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        tfj.k(((ofy) p9bVar.d).a(), "ListHighlightDismissalDataStoreRepository", "Failed to save list highlight dismissal to DataStore", exc, null, null, 24);
                    }
                } catch (Exception e2) {
                    e = e2;
                    p9bVar = this;
                }
            } catch (Exception e3) {
                p9bVar = this;
                exc = e3;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                hzg.W(obj);
            } catch (Exception e4) {
                exc = e4;
                p9bVar = this;
                tfj.k(((ofy) p9bVar.d).a(), "ListHighlightDismissalDataStoreRepository", "Failed to save list highlight dismissal to DataStore", exc, null, null, 24);
            }
        }
        return Unit.a;
    }

    public Object c(gvq gvqVar) {
        HashMap map = (HashMap) this.d;
        g8f g8fVar = (g8f) map.get(gvqVar);
        if (g8fVar == null) {
            g8fVar = new g8f(gvqVar);
            map.put(gvqVar, g8fVar);
        } else {
            gvqVar.a();
        }
        g8f g8fVar2 = g8fVar.d;
        g8fVar2.c = g8fVar.c;
        g8fVar.c.d = g8fVar2;
        g8f g8fVar3 = (g8f) this.c;
        g8fVar.d = g8fVar3;
        g8f g8fVar4 = g8fVar3.c;
        g8fVar.c = g8fVar4;
        g8fVar4.d = g8fVar;
        g8fVar.d.c = g8fVar;
        ArrayList arrayList = g8fVar.b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return g8fVar.b.remove(size - 1);
        }
        return null;
    }

    public float d() {
        return ((Number) ((nqw) ((ue1) this.d).c).getValue()).floatValue();
    }

    public ycd e(long j) {
        return p45.G(new cgu(new wc1(this, j, null, (byte) 7)), (io6) this.d);
    }

    @Override // defpackage.hu5
    public void e0() {
        q activity = ((MapShareFragment) this.c).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object f(long j, yk6 yk6Var) {
        trc trcVar;
        fb20 fb20Var;
        if (yk6Var instanceof trc) {
            trcVar = (trc) yk6Var;
            int i = trcVar.k;
            if ((i & Level.ALL_INT) != 0) {
                trcVar.k = i - Level.ALL_INT;
            } else {
                trcVar = new trc(this, yk6Var);
            }
        } else {
            trcVar = new trc(this, yk6Var);
        }
        Object obj = trcVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = trcVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            fb20 fb20Var2 = fb20.m;
            mq50 mq50Var = (mq50) this.c;
            bhp bhpVar = bhp.Gallery;
            trcVar.h = fb20Var2;
            trcVar.k = 1;
            Object objQ = mq50Var.q(j, bhpVar, trcVar);
            if (objQ == vo6Var) {
                return vo6Var;
            }
            obj = objQ;
            fb20Var = fb20Var2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fb20Var = trcVar.h;
            hzg.W(obj);
        }
        sr1 sr1Var = (sr1) this.d;
        fb20Var.getClass();
        return fb20.C((fjp) obj, sr1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object g(yk6 yk6Var, pau pauVar, List list) {
        xve xveVar;
        ofy ofyVar = (ofy) this.d;
        if (yk6Var instanceof xve) {
            xveVar = (xve) yk6Var;
            int i = xveVar.k;
            if ((i & Level.ALL_INT) != 0) {
                xveVar.k = i - Level.ALL_INT;
            } else {
                xveVar = new xve(this, yk6Var);
            }
        } else {
            xveVar = new xve(this, yk6Var);
        }
        Object objB = xveVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xveVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            tab tabVar = (tab) this.c;
            xveVar.h = list;
            xveVar.k = 1;
            objB = tabVar.B(list, pauVar, true, xveVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = xveVar.h;
            hzg.W(objB);
        }
        y7u y7uVar = (y7u) objB;
        if (y7uVar == null) {
            tfj.k(ofyVar.a(), "GetRouteUpdatesForRoutingModeChangedUseCase.Impl", "route update aborted: routing failed for the new routing mode", null, null, null, 28);
            return n7u.c;
        }
        List list2 = y7uVar.b;
        ArrayList arrayListM = si3.M(list, list2);
        if (arrayListM != null) {
            return new n7u(kotlin.collections.a.c(new l7u(arrayListM)), y7uVar.c);
        }
        tfj tfjVarA = ofyVar.a();
        Iterator it = y7uVar.a.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((vmw) it.next()).b.size();
        }
        tfj.k(tfjVarA, "GetRouteUpdatesForRoutingModeChangedUseCase.Impl", fbu.e(size, list2.size(), "route update aborted: routed polylines can't be matched to the smart tap paths (routed paths = ", ", received = ", ")"), null, null, null, 28);
        return n7u.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object h(j2t j2tVar, yk6 yk6Var) {
        pte pteVar;
        Object objA;
        if (yk6Var instanceof pte) {
            pteVar = (pte) yk6Var;
            int i = pteVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pteVar.j = i - Level.ALL_INT;
            } else {
                pteVar = new pte(this, yk6Var);
            }
        } else {
            pteVar = new pte(this, yk6Var);
        }
        Object obj = pteVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pteVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            g60 g60Var = new g60(this, j2tVar, continuation, (byte) 24);
            nm9 nm9Var = new nm9(2, continuation, (byte) 5);
            pteVar.j = 1;
            objA = yzaVar.a(g60Var, nm9Var, pteVar);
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
        if (gct.b(objA) != null) {
            return Boolean.FALSE;
        }
        Boolean bool = (Boolean) objA;
        bool.getClass();
        return bool;
    }

    @Override // defpackage.d5n
    public void i(m4n m4nVar, int i) {
        try {
            m4nVar.q((Appendable) this.c, i, (qk9) this.d);
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object j(String str, yk6 yk6Var) {
        ane aneVar;
        if (yk6Var instanceof ane) {
            aneVar = (ane) yk6Var;
            int i = aneVar.k;
            if ((i & Level.ALL_INT) != 0) {
                aneVar.k = i - Level.ALL_INT;
            } else {
                aneVar = new ane(this, yk6Var);
            }
        } else {
            aneVar = new ane(this, yk6Var);
        }
        Object objQ = aneVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aneVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objQ);
                xmk xmkVarG0 = ((sfk) ((yme) this.c)).g0(str);
                aneVar.h = str;
                aneVar.k = 1;
                objQ = p45.q(xmkVarG0, aneVar);
                if (objQ == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = aneVar.h;
                hzg.W(objQ);
            }
            return (b40) objQ;
        } catch (Exception e) {
            tfj.k(((ofy) this.d).a(), "GetCropRecordingMapFromIdImpl", rr4.l("Failed to fetch map with slug: ", str), e, null, null, 24);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008d A[Catch: all -> 0x00dd, TRY_LEAVE, TryCatch #1 {all -> 0x00dd, blocks: (B:32:0x0087, B:34:0x008d, B:46:0x00e2), top: B:55:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5 A[Catch: all -> 0x003d, TryCatch #2 {all -> 0x003d, blocks: (B:13:0x0038, B:38:0x00c1, B:40:0x00c5, B:42:0x00cb), top: B:57:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00bd -> B:38:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object k(java.util.List r12, defpackage.yk6 r13) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p9b.k(java.util.List, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(long j, yk6 yk6Var) {
        zme zmeVar;
        if (yk6Var instanceof zme) {
            zmeVar = (zme) yk6Var;
            int i = zmeVar.k;
            if ((i & Level.ALL_INT) != 0) {
                zmeVar.k = i - Level.ALL_INT;
            } else {
                zmeVar = new zme(this, yk6Var);
            }
        } else {
            zmeVar = new zme(this, yk6Var);
        }
        Object objO = zmeVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zmeVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objO);
                vf3 vf3VarF0 = ((sfk) ((yme) this.c)).f0(j);
                zmeVar.h = j;
                zmeVar.k = 1;
                objO = p45.o(vf3VarF0, k6l.FIRST_OR_DEFAULT, zmeVar);
                if (objO == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = zmeVar.h;
                hzg.W(objO);
            }
            return (b40) objO;
        } catch (Exception e) {
            tfj.k(((ofy) this.d).a(), "GetCropRecordingMapFromIdImpl", d6e.i(j, "Failed to fetch map with remote id: "), e, null, null, 24);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object m(long j, yk6 yk6Var) {
        v1h v1hVar;
        Object objB;
        if (yk6Var instanceof v1h) {
            v1hVar = (v1h) yk6Var;
            int i = v1hVar.j;
            if ((i & Level.ALL_INT) != 0) {
                v1hVar.j = i - Level.ALL_INT;
            } else {
                v1hVar = new v1h(this, yk6Var);
            }
        } else {
            v1hVar = new v1h(this, yk6Var);
        }
        Object obj = v1hVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = v1hVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            ii1 ii1Var = new ii1(this, j, null, (byte) 16);
            v1hVar.j = 1;
            objB = yzaVar.b(ii1Var, v1hVar);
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
        return Boolean.valueOf(!(objB instanceof fct));
    }

    public boolean n() {
        return !(((Number) ((nqw) ((ue1) this.d).c).getValue()).floatValue() == 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object o(long j, zgi zgiVar, yk6 yk6Var) {
        fhi fhiVar;
        if (yk6Var instanceof fhi) {
            fhiVar = (fhi) yk6Var;
            int i = fhiVar.l;
            if ((i & Level.ALL_INT) != 0) {
                fhiVar.l = i - Level.ALL_INT;
            } else {
                fhiVar = new fhi(this, yk6Var);
            }
        } else {
            fhiVar = new fhi(this, yk6Var);
        }
        Object objM = fhiVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fhiVar.l;
        boolean zBooleanValue = false;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ycd data = ((k98) this.c).getData();
                fhiVar.i = zgiVar;
                fhiVar.h = j;
                fhiVar.l = 1;
                objM = cn3.M(data, fhiVar);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = fhiVar.h;
                zgiVar = fhiVar.i;
                hzg.W(objM);
            }
            Boolean bool = (Boolean) ((ghl) objM).c(q(j, zgiVar));
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } catch (Exception e) {
            tfj.k(((ofy) this.d).a(), "ListHighlightDismissalDataStoreRepository", "Failed to read list highlight dismissal from DataStore", e, null, null, 24);
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object p(yk6 yk6Var) {
        jwk jwkVar;
        if (yk6Var instanceof jwk) {
            jwkVar = (jwk) yk6Var;
            int i = jwkVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jwkVar.j = i - Level.ALL_INT;
            } else {
                jwkVar = new jwk(this, yk6Var);
            }
        } else {
            jwkVar = new jwk(this, yk6Var);
        }
        Object objF = jwkVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jwkVar.j;
        if (i2 == 0) {
            hzg.W(objF);
            j6b j6bVar = (j6b) this.d;
            ewk ewkVar = ewk.h;
            jwkVar.j = 1;
            objF = j6bVar.f(ewkVar, jwkVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        return Boolean.valueOf(objF == kwk.TREATMENT);
    }

    @Override // defpackage.hu5
    public void p0() {
        q activity = ((MapShareFragment) this.c).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public void r(gcl gclVar, MotionEvent motionEvent) {
        gclVar.getClass();
        Unit unit = Unit.a;
        lke lkeVar = (lke) this.d;
        Pair pair = (Pair) this.c;
        if (pair != null) {
            MotionEvent motionEvent2 = (MotionEvent) pair.b;
            l4n l4nVar = (l4n) pair.c;
            if (l4nVar != null) {
                l4nVar.o(gclVar, motionEvent2);
            }
            jke jkeVar = lkeVar.a;
            if (jkeVar != null) {
                motionEvent2.getClass();
                ((xuu) jkeVar).m.invoke(gclVar, motionEvent2, l4nVar);
            }
        }
        this.c = null;
    }

    public void s(gvq gvqVar, Object obj) {
        HashMap map = (HashMap) this.d;
        g8f g8fVar = (g8f) map.get(gvqVar);
        if (g8fVar == null) {
            g8fVar = new g8f(gvqVar);
            g8fVar.d = g8fVar;
            g8f g8fVar2 = (g8f) this.c;
            g8fVar.d = g8fVar2.d;
            g8fVar.c = g8fVar2;
            g8fVar2.d = g8fVar;
            g8fVar.d.c = g8fVar;
            map.put(gvqVar, g8fVar);
        } else {
            gvqVar.a();
        }
        ArrayList arrayList = g8fVar.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            g8fVar.b = arrayList;
        }
        arrayList.add(obj);
    }

    public Object t() {
        g8f g8fVar = (g8f) this.c;
        g8f g8fVar2 = g8fVar.d;
        while (true) {
            boolean zEquals = g8fVar2.equals(g8fVar);
            Object obj = g8fVar2.a;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = g8fVar2.b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? g8fVar2.b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            g8f g8fVar3 = g8fVar2.d;
            g8fVar3.c = g8fVar2.c;
            g8fVar2.c.d = g8fVar3;
            ((HashMap) this.d).remove(obj);
            ((gvq) obj).a();
            g8fVar2 = g8fVar2.d;
        }
    }

    public String toString() {
        switch (this.b) {
            case 13:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                g8f g8fVar = (g8f) this.c;
                g8f g8fVar2 = g8fVar.c;
                boolean z = false;
                while (!g8fVar2.equals(g8fVar)) {
                    sb.append(CoreConstants.CURLY_LEFT);
                    sb.append(g8fVar2.a);
                    sb.append(CoreConstants.COLON_CHAR);
                    ArrayList arrayList = g8fVar2.b;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    g8fVar2 = g8fVar2.c;
                    z = true;
                }
                if (z) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.d5n
    public void u(m4n m4nVar, int i) {
        if (m4nVar.o().equals("#text")) {
            return;
        }
        try {
            m4nVar.r((Appendable) this.c, i, (qk9) this.d);
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }

    public void v() {
        y1x y1xVar = (y1x) this.c;
        af1 af1Var = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.d = new ue1(szr.e, Float.valueOf(0.0f), af1Var, 60);
    }

    public void w(boolean z) {
        Object value;
        e6x e6xVar = (e6x) this.d;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, kit.a((kit) value, z, false, null, 6)));
    }

    @Override // defpackage.h46
    public ddw x(String str) {
        byte b = this.b;
        str.getClass();
        switch (b) {
            case 4:
                cdo cdoVar = (cdo) this.d;
                cdoVar.getClass();
                ddw<e56> connectionByCursor = cdoVar.a.getConnectionByCursor(str);
                connectionByCursor.getClass();
                return connectionByCursor.l(tvu.a);
            default:
                cdo cdoVar2 = (cdo) this.d;
                cdoVar2.getClass();
                ddw<e56> connectionByCursor2 = cdoVar2.a.getConnectionByCursor(str);
                connectionByCursor2.getClass();
                return connectionByCursor2.l(tvu.a);
        }
    }

    public void y(boolean z) {
        Object value;
        e6x e6xVar = (e6x) this.d;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, kit.a((kit) value, false, z, null, 5)));
    }

    @Override // defpackage.h46
    public ddw z(boolean z) {
        switch (this.b) {
            case 4:
                cdo cdoVar = (cdo) this.d;
                long j = ((a46) this.c).b;
                u26 u26Var = u26.FollowedBy;
                ddw connectionStatusesForUser$default = p56.getConnectionStatusesForUser$default(cdoVar.a, j, u26Var != null ? u26Var.getApiValue() : null, 0, 4, null);
                connectionStatusesForUser$default.getClass();
                return connectionStatusesForUser$default.l(tvu.a);
            default:
                cdo cdoVar2 = (cdo) this.d;
                return cdoVar2.a.getConnectionContactSuggestionsManualPath(((c46) this.c).b).l(cdoVar2.f);
        }
    }

    public p9b(ozq ozqVar) {
        this.b = (byte) 27;
        ozqVar.getClass();
        this.c = ozqVar;
        this.d = new ubk(ozqVar.b(ikm.b, Boolean.FALSE), (byte) 25);
    }

    public p9b(wla wlaVar, yza yzaVar) {
        this.b = (byte) 10;
        wlaVar.getClass();
        yzaVar.getClass();
        this.c = wlaVar;
        this.d = yzaVar;
    }

    public p9b(Context context, Set set) {
        this.b = (byte) 25;
        set.getClass();
        this.c = set;
        this.d = context;
    }

    public p9b(yme ymeVar, ofy ofyVar) {
        this.b = (byte) 7;
        ymeVar.getClass();
        ofyVar.getClass();
        this.c = ymeVar;
        this.d = ofyVar;
    }

    public p9b(ya30 ya30Var, io6 io6Var) {
        this.b = (byte) 8;
        ya30Var.getClass();
        io6Var.getClass();
        this.c = ya30Var;
        this.d = io6Var;
    }

    public p9b(iu iuVar, a4y a4yVar) {
        this.b = (byte) 1;
        this.c = iuVar;
        this.d = vc5.a;
        new sce(16).a(cn1.l0(a4yVar.h, null, new oq9((Object) this, (byte) 19), 3));
        a4yVar.c();
    }

    public p9b(io6 io6Var, IAllTrailsService iAllTrailsService) {
        this.b = (byte) 12;
        io6Var.getClass();
        this.c = io6Var;
        this.d = iAllTrailsService;
    }

    public p9b(k98 k98Var, ofy ofyVar) {
        this.b = (byte) 18;
        k98Var.getClass();
        ofyVar.getClass();
        this.c = k98Var;
        this.d = ofyVar;
    }

    public p9b(Context context, r110 r110Var) {
        this.b = (byte) 19;
        r110Var.getClass();
        this.c = context;
        this.d = r110Var;
    }

    public p9b(hz0 hz0Var, a7s a7sVar) {
        this.b = (byte) 21;
        hz0Var.getClass();
        a7sVar.getClass();
        this.c = hz0Var;
        this.d = a7sVar;
    }

    public p9b(dte dteVar, j6b j6bVar) {
        this.b = (byte) 23;
        dteVar.getClass();
        j6bVar.getClass();
        this.c = dteVar;
        this.d = j6bVar;
    }

    public /* synthetic */ p9b(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public p9b(ko40 ko40Var) {
        this.b = (byte) 24;
        pl40 pl40Var = new pl40(ko40Var);
        this.d = new kvf((byte) 9);
        this.c = pl40Var;
    }

    public p9b(tab tabVar, ofy ofyVar) {
        this.b = (byte) 11;
        ofyVar.getClass();
        this.c = tabVar;
        this.d = ofyVar;
    }

    public p9b(d64 d64Var) {
        this.b = (byte) 26;
        this.c = d64Var;
    }

    public p9b(s9 s9Var, Context context) {
        Object value;
        this.b = (byte) 14;
        s9Var.getClass();
        this.c = context;
        e6x e6xVarO = al6.O(new kit(false, false, null));
        this.d = e6xVarO;
        uw2 uw2Var = (uw2) new ojd(this, (byte) 20).invoke(s9Var.a.k);
        do {
            value = e6xVarO.getValue();
        } while (!e6xVarO.k(value, kit.a((kit) value, false, false, uw2Var, 3)));
    }

    public p9b(a46 a46Var, cdo cdoVar) {
        this.b = (byte) 4;
        cdoVar.getClass();
        this.c = a46Var;
        this.d = cdoVar;
    }

    public p9b(lke lkeVar) {
        this.b = (byte) 6;
        this.d = lkeVar;
    }

    public p9b(c46 c46Var, cdo cdoVar) {
        this.b = (byte) 5;
        cdoVar.getClass();
        this.c = c46Var;
        this.d = cdoVar;
    }

    public p9b(Appendable appendable, qk9 qk9Var) {
        this.b = (byte) 29;
        this.c = appendable;
        this.d = qk9Var;
        qk9Var.b();
    }
}
