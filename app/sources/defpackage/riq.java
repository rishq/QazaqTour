package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.Uri;
import android.speech.tts.TextToSpeech;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import com.mapbox.maps.MapboxMap;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class riq extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public riq(boolean z, b9s b9sVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 12;
        this.i = z;
        this.k = b9sVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new riq(this.j, obj2, continuation, (byte) 0);
            case 1:
                riq riqVar = new riq(obj2, continuation, (byte) 1);
                riqVar.j = obj;
                return riqVar;
            case 2:
                return new riq(this.j, obj2, continuation, (byte) 2);
            case 3:
                return new riq((q3r) obj2, (zhq) this.j, continuation);
            case 4:
                return new riq(this.j, obj2, continuation, (byte) 4);
            case 5:
                riq riqVar2 = new riq(obj2, continuation, (byte) 5);
                riqVar2.j = obj;
                return riqVar2;
            case 6:
                return new riq(this.j, obj2, continuation, (byte) 6);
            case 7:
                return new riq((ycd) this.j, continuation, obj2, (byte) 7);
            case 8:
                return new riq(this.j, obj2, continuation, (byte) 8);
            case 9:
                return new riq(obj2, continuation, (byte) 9);
            case 10:
                return new riq(this.j, obj2, continuation, (byte) 10);
            case 11:
                return new riq(this.j, obj2, continuation, (byte) 11);
            case 12:
                riq riqVar3 = new riq(this.i, (b9s) obj2, continuation);
                riqVar3.j = obj;
                return riqVar3;
            case 13:
                return new riq((RecordingDetailFragment) this.j, (uhl) obj2, continuation, HttpConstants.CR);
            case 14:
                return new riq(this.j, obj2, continuation, (byte) 14);
            case 15:
                riq riqVar4 = new riq(obj2, continuation, (byte) 15);
                riqVar4.j = obj;
                return riqVar4;
            case 16:
                return new riq(this.j, obj2, continuation, (byte) 16);
            case 17:
                return new riq(this.j, obj2, continuation, (byte) 17);
            case 18:
                return new riq(this.j, obj2, continuation, (byte) 18);
            case 19:
                return new riq(this.j, obj2, continuation, (byte) 19);
            case 20:
                return new riq((ycd) this.j, continuation, obj2, (byte) 20);
            case 21:
                riq riqVar5 = new riq(obj2, continuation, (byte) 21);
                riqVar5.j = obj;
                return riqVar5;
            case 22:
                return new riq((ycd) this.j, continuation, obj2, (byte) 22);
            case 23:
                riq riqVar6 = new riq(this.j, obj2, continuation, (byte) 23);
                riqVar6.i = ((Boolean) obj).booleanValue();
                return riqVar6;
            case 24:
                return new riq((ycd) this.j, continuation, obj2, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new riq((ycd) this.j, continuation, obj2, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new riq(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new riq(obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new riq((ycd) this.j, continuation, obj2, (byte) 28);
            default:
                return new riq(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((riq) create((bge) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((riq) create((Map) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((riq) create((m8s) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((riq) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((riq) create((ggs) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((riq) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((riq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v59 */
    /* JADX WARN: Type inference failed for: r9v60 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /* JADX WARN: Type inference failed for: r9v63 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        a aVar7;
        Object objB;
        Object objC;
        pjr pjrVar;
        Object value;
        els elsVar;
        Object objY;
        Object value2;
        cpy cpyVarA;
        Object value3;
        mls mlsVar;
        zks zksVar;
        byte b = 10;
        byte b2 = 0;
        boolean z = false;
        ?? tjrVar = 0;
        j920 j920Var = null;
        tjrVar = 0;
        tjrVar = 0;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    zhq zhqVar = (zhq) this.j;
                    Function2 function2 = (Function2) this.k;
                    this.i = true;
                    if (baj.Z(zhqVar, function2, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 1:
                bge bgeVar = (bge) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                bte bteVar = ((tjq) this.k).a;
                this.j = null;
                this.i = true;
                Comparable comparableA = bteVar.a(bgeVar, this);
                return comparableA == vo6Var2 ? vo6Var2 : comparableA;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    sm3 sm3Var = ((boq) this.j).o;
                    Uri uri = Uri.parse((String) this.k);
                    uri.getClass();
                    tnq tnqVar = new tnq(uri);
                    this.i = true;
                    if (sm3Var.send(tnqVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    q3r q3rVar = (q3r) this.k;
                    zhq zhqVar2 = (zhq) this.j;
                    this.i = true;
                    if (q3rVar.c(zhqVar2, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    k8r k8rVar = (k8r) this.j;
                    b40 b40Var = (b40) this.k;
                    this.i = true;
                    if (k8rVar.a(b40Var, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                m9r m9rVar = (m9r) this.k;
                Map map = (Map) this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    e6x e6xVar = m9rVar.k;
                    o9r o9rVar = m9rVar.e;
                    n9r n9rVarB6 = m9rVar.B6();
                    o9rVar.getClass();
                    n9rVarB6.getClass();
                    map.getClass();
                    s7r s7rVar = (s7r) map.get(PrivacyPreferenceType.CommunityFollowerRequests.INSTANCE);
                    if (s7rVar == null || (aVar = s7rVar.a) == null) {
                        k530.f("Follower Requests privacy level was not provided");
                        return null;
                    }
                    s7r s7rVar2 = (s7r) map.get(PrivacyPreferenceType.YourCommunity.INSTANCE);
                    if (s7rVar2 == null || (aVar2 = s7rVar2.a) == null) {
                        k530.f("Your Community privacy level was not provided");
                        return null;
                    }
                    s7r s7rVar3 = (s7r) map.get(PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE);
                    if (s7rVar3 == null || (aVar3 = s7rVar3.a) == null) {
                        k530.f("Completed Trails privacy level was not provided");
                        return null;
                    }
                    s7r s7rVar4 = (s7r) map.get(PrivacyPreferenceType.RecordingsDefault.INSTANCE);
                    if (s7rVar4 == null || (aVar4 = s7rVar4.a) == null) {
                        k530.f("Activities privacy level was not provided");
                        return null;
                    }
                    s7r s7rVar5 = (s7r) map.get(PrivacyPreferenceType.MapsDefault.INSTANCE);
                    if (s7rVar5 == null || (aVar5 = s7rVar5.a) == null) {
                        k530.f("Maps privacy level was not provided");
                        return null;
                    }
                    s7r s7rVar6 = (s7r) map.get(PrivacyPreferenceType.ListsDefault.INSTANCE);
                    if (s7rVar6 == null || (aVar6 = s7rVar6.a) == null) {
                        k530.f("Lists privacy level was not provided");
                        return null;
                    }
                    s7r s7rVar7 = (s7r) map.get(PrivacyPreferenceType.WaypointsDefault.INSTANCE);
                    if (s7rVar7 == null || (aVar7 = s7rVar7.a) == null) {
                        k530.f("Waypoints privacy level was not provided");
                        return null;
                    }
                    n9r n9rVarA = n9r.a(n9rVarB6, false, aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, 1);
                    e6xVar.getClass();
                    e6xVar.m(null, n9rVarA);
                    this.j = null;
                    this.i = true;
                    Object objK0 = ln1.K0(pi9.b, new a10(z ? 1 : 0, m9rVar, (Continuation) tjrVar, HttpConstants.CR), this);
                    Object obj2 = objK0;
                    if (objK0 != vo6Var6) {
                        obj2 = Unit.a;
                    }
                    if (obj2 == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                m9r m9rVar2 = (m9r) this.j;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    w17 w17Var = m9rVar2.h;
                    this.i = true;
                    objB = w17Var.a.b(ggc.WaypointPrivacyApplyToExisting, this);
                    if (objB == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                if (((Boolean) objB).booleanValue()) {
                    m9rVar2.m.l(((r6r) this.k).c);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    cbq cbqVar = new cbq((Continuation) tjrVar, this.k, (byte) 7);
                    this.i = true;
                    if (uq50.r(ycdVar, cbqVar, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                tuc tucVar = (tuc) this.k;
                ojr ojrVar = (ojr) this.j;
                String str = ojrVar.a;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    if (Intrinsics.f(str, y50.AllTrails.getLayerUid())) {
                        List list = ojrVar.d;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : list) {
                            nn9 nn9Var = ((l22) obj3).b;
                            if ((nn9Var instanceof in9) || (nn9Var instanceof kn9) || (nn9Var instanceof fn9)) {
                                arrayList.add(obj3);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            tfj tfjVarA = ((ofy) tucVar.d).a();
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((l22) it.next()).a.b);
                            }
                            tfj.i(tfjVarA, "PromptForRemoveMapLayerDownloadUseCase", "getAreaDownloadPromptResult: " + arrayList2, null, 12);
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(Long.valueOf(((l22) it2.next()).a.a));
                            }
                            ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList));
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                arrayList4.add(((l22) it3.next()).a.b);
                            }
                            pjrVar = new pjr(arrayList3, arrayList4);
                        } else {
                            pjrVar = null;
                        }
                        if (pjrVar != null) {
                            return pjrVar;
                        }
                        k9p k9pVar = ojrVar.c;
                        if (k9pVar instanceof i9p) {
                            i9p i9pVar = (i9p) k9pVar;
                            long j = i9pVar.a;
                            nn9 nn9Var2 = i9pVar.b;
                            if (nn9Var2 != null) {
                                if (nn9Var2 instanceof fn9) {
                                    tjrVar = new ujr(j, i9pVar.c);
                                } else if ((nn9Var2 instanceof kn9) || (nn9Var2 instanceof in9)) {
                                    tjrVar = new tjr(j);
                                }
                            }
                        } else if (!k9pVar.equals(j9p.a)) {
                            k530.a();
                            return null;
                        }
                        if (tjrVar != 0) {
                            return tjrVar;
                        }
                    }
                    Pair pair = (Pair) ojrVar.b.get(str);
                    this.i = true;
                    objC = tucVar.C(pair, this);
                    if (objC == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC = obj;
                }
                vjr vjrVar = (vjr) objC;
                return vjrVar == null ? sjr.a : vjrVar;
            case 9:
                krr krrVar = (krr) this.k;
                e6x e6xVar2 = krrVar.f;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    do {
                        value = e6xVar2.getValue();
                    } while (!e6xVar2.k(value, lrr.a((lrr) value, null, true, null, false, false, null, null, null, 253)));
                    elsVar = new els();
                    ov9 ov9Var = krrVar.d;
                    this.j = elsVar;
                    this.i = true;
                    objY = ov9.y(ov9Var, 0L, this, 3);
                    if (objY == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    els elsVar2 = (els) this.j;
                    hzg.W(obj);
                    objY = ((gct) obj).b;
                    elsVar = elsVar2;
                }
                Throwable thB = gct.b(objY);
                if (thB == null) {
                    j920Var = (j920) objY;
                } else {
                    String message = thB.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    elsVar.b = "Failed to fetch current user subscription: ".concat(message);
                }
                j920 j920Var2 = j920Var;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, lrr.a((lrr) value2, j920Var2, false, null, false, false, (String) elsVar.b, null, null, 220)));
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    zwr zwrVar = (zwr) this.j;
                    m4w m4wVar = zwrVar.e;
                    zjp zjpVar = new zjp(zwrVar, (MapboxMap) this.k, (byte) 4);
                    this.i = true;
                    m4wVar.getClass();
                    if (m4w.m(m4wVar, zjpVar, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (z13) {
                    if (z13) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                u1s u1sVar = (u1s) this.j;
                rcg rcgVar = (rcg) this.k;
                this.i = true;
                Object objC2 = u1sVar.c(rcgVar, 1, this);
                return objC2 == vo6Var12 ? vo6Var12 : objC2;
            case 12:
                m8s m8sVar = (m8s) this.j;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ris risVarB = m8sVar.b();
                if (risVarB != null) {
                    ((b9s) this.k).b(risVarB);
                }
                if (this.i && (cpyVarA = m8sVar.a()) != null) {
                    b9s b9sVar = (b9s) this.k;
                    String string = cpyVarA.a(b9sVar.b, null).toString();
                    tfj.i(b9sVar.k, "RecordingAlertsController", rr4.l("speak: text=", string), null, 12);
                    p4m p4mVar = (p4m) b9sVar.m.getValue();
                    p4mVar.getClass();
                    string.getClass();
                    if (string.length() != 0) {
                        TextToSpeech textToSpeech = p4mVar.e;
                        if (textToSpeech == null) {
                            tfj.h(p4mVar.b, "NavigatorAudioAlertPlayer", "speak: called before or without successful initialization", null, null, null, 28);
                        } else {
                            AudioManager audioManager = (AudioManager) p4mVar.f.getValue();
                            if (audioManager != null) {
                                Object value4 = p4mVar.h.getValue();
                                value4.getClass();
                                audioManager.requestAudioFocus((AudioFocusRequest) value4);
                            }
                            String strValueOf = String.valueOf(p4mVar.c.incrementAndGet());
                            p4mVar.d = strValueOf;
                            if (textToSpeech.speak(string, 0, null, strValueOf) == -1) {
                                tfj.h(p4mVar.b, "NavigatorAudioAlertPlayer", "speak: error playing TTS: ".concat(string), null, null, null, 28);
                                p4mVar.d = null;
                                AudioManager audioManager2 = (AudioManager) p4mVar.f.getValue();
                                if (audioManager2 != null) {
                                    Object value5 = p4mVar.h.getValue();
                                    value5.getClass();
                                    audioManager2.abandonAudioFocusRequest((AudioFocusRequest) value5);
                                }
                            }
                        }
                    }
                }
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) this.j;
                    cv5 cv5Var = RecordingDetailFragment.P;
                    e1s e1sVar = recordingDetailFragment.c0().n;
                    gm gmVar = new gm((uhl) this.k, (byte) 8);
                    this.i = true;
                    if (e1sVar.b.collect(gmVar, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    pow powVar = (pow) this.j;
                    String str2 = (String) this.k;
                    iow iowVar = iow.Long;
                    this.i = true;
                    if (pow.b(powVar, str2, iowVar, this, 2) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                Pair pair2 = (Pair) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    long j2 = ((e92) pair2.b).a;
                    Set set = (Set) pair2.c;
                    Set set2 = !set.isEmpty() ? set : null;
                    if (set2 != null) {
                        y1c y1cVar = new y1c((o84) this.k, j2, set2, null);
                        this.j = null;
                        this.i = true;
                        if (dek.a(y1cVar, this) == vo6Var16) {
                            return vo6Var16;
                        }
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    de5 de5VarI0 = ((dfs) this.j).k.i0(((b40) this.k).getLocalId());
                    this.i = true;
                    if (p45.m(de5VarI0, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    m4w m4wVar2 = ((dfs) this.j).z;
                    cds cdsVar = new cds((jyk) this.k);
                    this.i = true;
                    if (m4wVar2.emit(cdsVar, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                String str3 = (String) this.j;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    y.g("RecordingDetailViewModel", "handleSkipReviewFlowEvent: emit event " + str3);
                    m4w m4wVar3 = ((dfs) this.k).z;
                    fds fdsVar = new fds(str3);
                    this.i = true;
                    if (m4wVar3.emit(fdsVar, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    o84 o84Var = ((dfs) this.j).u;
                    Set set3 = (Set) this.k;
                    this.i = true;
                    if (o84Var.v(set3, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    ycd ycdVar2 = (ycd) this.j;
                    cbq cbqVar2 = new cbq((Continuation) tjrVar, this.k, (byte) 14);
                    this.i = true;
                    if (uq50.r(ycdVar2, cbqVar2, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                ggs ggsVar = (ggs) this.j;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    mgs mgsVar = (mgs) this.k;
                    long j3 = ggsVar.a;
                    boolean z23 = ggsVar.c;
                    sfk sfkVar = mgsVar.d;
                    lng lngVar = mgsVar.g;
                    xd5 xd5VarQ = z23 ? lngVar.q(j3) : !((ngs) mgsVar.l.getValue()).g ? new zd5(lngVar.q(j3), sfkVar.i0(j3), b2) : sfkVar.i0(j3);
                    this.j = null;
                    this.i = true;
                    if (p45.m(xd5VarQ, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    ycd ycdVar3 = (ycd) this.j;
                    cbq cbqVar3 = new cbq((Continuation) tjrVar, this.k, (byte) 17);
                    this.i = true;
                    if (uq50.r(ycdVar3, cbqVar3, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                boolean z25 = this.i;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b6x b6xVar = ((lls) this.j).c;
                b6xVar.getClass();
                e6x e6xVar3 = b6xVar.c;
                do {
                    value3 = e6xVar3.getValue();
                    mlsVar = (mls) b6xVar.U4();
                    mlsVar.getClass();
                } while (!e6xVar3.k(value3, new mls(z25, mlsVar.c, mlsVar.d)));
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    ycd ycdVar4 = (ycd) this.j;
                    cbq cbqVar4 = new cbq((Continuation) tjrVar, this.k, (byte) 18);
                    this.i = true;
                    if (uq50.r(ycdVar4, cbqVar4, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    ycd ycdVar5 = (ycd) this.j;
                    cbq cbqVar5 = new cbq((Continuation) tjrVar, this.k, (byte) 19);
                    this.i = true;
                    if (uq50.r(ycdVar5, cbqVar5, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    sm3 sm3Var2 = ((drs) this.j).f;
                    crs crsVar = (crs) this.k;
                    this.i = true;
                    if (sm3Var2.send(crsVar, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                szs szsVar = (szs) this.k;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    zks zksVar2 = new zks();
                    j3h j3hVar = szsVar.d;
                    ww5 ww5Var = new ww5(szsVar, zksVar2, tjrVar, (byte) 5);
                    this.j = zksVar2;
                    this.i = true;
                    if (j3hVar.z(2, ww5Var, this) == vo6Var28) {
                        return vo6Var28;
                    }
                    zksVar = zksVar2;
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zksVar = (zks) this.j;
                    hzg.W(obj);
                }
                if (zksVar.b) {
                    ln1.f0(szsVar.a, null, null, new bio((Object) szsVar, (Continuation) tjrVar, (byte) 28), 3);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    ycd ycdVar6 = (ycd) this.j;
                    cbq cbqVar6 = new cbq((Continuation) tjrVar, this.k, (byte) 24);
                    this.i = true;
                    if (uq50.r(ycdVar6, cbqVar6, this) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                ReportConditionsActivity reportConditionsActivity = (ReportConditionsActivity) this.j;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    int i = ReportConditionsActivity.f;
                    eh4 eh4Var = reportConditionsActivity.s().g;
                    zjp zjpVar2 = new zjp(reportConditionsActivity, (dol) this.k, b);
                    this.i = true;
                    if (eh4Var.collect(zjpVar2, this) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public riq(q3r q3rVar, zhq zhqVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.k = q3rVar;
        this.j = zhqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ riq(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ riq(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ riq(ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = obj;
    }
}
