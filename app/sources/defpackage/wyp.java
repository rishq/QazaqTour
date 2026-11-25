package defpackage;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.q;
import androidx.media3.exoplayer.ExoPlayer;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wyp extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wyp(hlq hlqVar) {
        super(1, hlqVar, hlq.class, "dispatch", "dispatch(Lcom/alltrails/infra/mvi/redux/BaseAction;)V", 0);
        this.b = (byte) 10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        Object value;
        float fC;
        Object value2;
        Function0 ngrVar;
        Object value3;
        byte b = 0;
        byte b2 = 1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        switch (this.b) {
            case 0:
                LocalDate localDate = (LocalDate) obj;
                localDate.getClass();
                ((dzp) this.receiver).G6(localDate);
                return Unit.a;
            case 1:
                LocalDate localDate2 = (LocalDate) obj;
                localDate2.getClass();
                ((dzp) this.receiver).F6(localDate2);
                return Unit.a;
            case 2:
                LocalDate localDate3 = (LocalDate) obj;
                localDate3.getClass();
                ((dzp) this.receiver).G6(localDate3);
                return Unit.a;
            case 3:
                int iIntValue = ((Number) obj).intValue();
                u6q u6qVar = (u6q) this.receiver;
                ln1.f0(szr.x(u6qVar.g.a()), null, null, new neb(b2, z ? 1 : 0, new t6q(u6qVar, iIntValue, null)), 3);
                return Unit.a;
            case 4:
                int iIntValue2 = ((Number) obj).intValue();
                u6q u6qVar2 = (u6q) this.receiver;
                ln1.f0(szr.x(u6qVar2.g.a()), null, null, new neb(b2, z2 ? 1 : 0, new t6q(u6qVar2, iIntValue2, null)), 3);
                return Unit.a;
            case 5:
                Throwable th = (Throwable) obj;
                th.getClass();
                c8q c8qVar = (c8q) this.receiver;
                z85 z85Var = c8qVar.e;
                eor eorVar = c8qVar.c;
                boolean z4 = c8qVar.a;
                if (th instanceof j9q) {
                    Object obj2 = eorVar.get();
                    obj2.getClass();
                    return new ybq(z4, (w9q) obj2, z85Var, (byte) 1);
                }
                if (th instanceof k9q) {
                    Object obj3 = eorVar.get();
                    obj3.getClass();
                    return new ybq(z4, (w9q) obj3, z85Var, (byte) 2);
                }
                Object obj4 = eorVar.get();
                obj4.getClass();
                return new ybq(z4, (w9q) obj4, z85Var, (byte) 0);
            case 6:
                jaq jaqVar = (jaq) obj;
                jaqVar.getClass();
                jbq jbqVar = (jbq) this.receiver;
                jbqVar.getClass();
                LinkedHashMap linkedHashMap = jbqVar.i;
                sxo sxoVar = jaqVar.e;
                long j = jaqVar.a;
                Long lValueOf = Long.valueOf(sxoVar.a);
                Object obj5 = linkedHashMap.get(lValueOf);
                Object obj6 = obj5;
                if (obj5 == null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    linkedHashMap.put(lValueOf, linkedHashSet);
                    obj6 = linkedHashSet;
                }
                ((Collection) obj6).add(Long.valueOf(j));
                hz0 hz0Var = jbqVar.e;
                long j2 = sxoVar.a;
                hz0Var.getClass();
                hz0Var.b(new wyz(jbqVar.h, String.valueOf(j), eaq.a, j2, 4));
                return Unit.a;
            case 7:
                jaq jaqVar2 = (jaq) obj;
                jaqVar2.getClass();
                jbq jbqVar2 = (jbq) this.receiver;
                jbqVar2.getClass();
                y5q y5qVar = jaqVar2.d;
                if (y5qVar != null) {
                    jbqVar2.f.a(String.valueOf(jaqVar2.a), String.valueOf(y5qVar.a), r6q.PhotoStory);
                }
                return Unit.a;
            case 8:
                wjq wjqVar = (wjq) obj;
                wjqVar.getClass();
                skq skqVar = (skq) this.receiver;
                LinkedHashMap linkedHashMap2 = skqVar.j;
                String str = (String) skqVar.i.get(wjqVar);
                if (str == null) {
                    str = "";
                }
                try {
                    ei20 ei20Var = (ei20) linkedHashMap2.get(str);
                    if (ei20Var != null) {
                        return ei20Var;
                    }
                    g8o g8oVar = skqVar.c;
                    mr4 mr4VarG = a930.G(skqVar);
                    g8oVar.getClass();
                    Object objU = gn1.U(h.b, new a01(g8oVar, str, (Continuation) null));
                    objU.getClass();
                    q3j q3jVar = new q3j((ExoPlayer) objU, mr4VarG);
                    linkedHashMap2.put(str, q3jVar);
                    y.a("PlusEducationViewModel", "ExoPlayer Instances: " + linkedHashMap2);
                    return q3jVar;
                } catch (IllegalStateException unused) {
                    y.c("PlusEducationViewModel", "Cache is locked, falling back to empty player", true);
                    return skqVar.d;
                }
            case 9:
                qkq qkqVar = (qkq) obj;
                qkqVar.getClass();
                skq skqVar2 = (skq) this.receiver;
                skqVar2.getClass();
                y1x y1xVar = skqVar2.k;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                skqVar2.k = null;
                ln1.f0(a930.G(skqVar2), null, null, new ibd(skqVar2, qkqVar, z3 ? 1 : 0, (byte) 27), 3);
                skqVar2.g.b(new z9r(wgj.K(qkqVar.a), Long.valueOf(qkqVar.c)));
                return Unit.a;
            case 10:
                v13 v13Var = (v13) obj;
                v13Var.getClass();
                ((hlq) this.receiver).B6(v13Var);
                return Unit.a;
            case 11:
                ((dxq) this.receiver).k(((Boolean) obj).booleanValue());
                return Unit.a;
            case 12:
                String str2 = (String) obj;
                str2.getClass();
                ((v0r) this.receiver).getClass();
                Intent intent = new Intent("android.intent.action.SENDTO");
                intent.putExtra("sms_body", str2);
                intent.setData(Uri.parse("smsto:"));
                return intent;
            case 13:
                a aVar = (a) obj;
                aVar.getClass();
                z6r z6rVar = (z6r) this.receiver;
                z6rVar.getClass();
                e6x e6xVar = z6rVar.h;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, x7r.a((x7r) value, null, aVar, false, 5)));
                return Unit.a;
            case 14:
                t9r t9rVar = (t9r) obj;
                t9rVar.getClass();
                ((s9r) this.receiver).getClass();
                return s9r.a(t9rVar);
            case 15:
                float fFloatValue = ((Number) obj).floatValue();
                ypr yprVar = (ypr) this.receiver;
                boolean zB = yprVar.b();
                fqw fqwVar = yprVar.f;
                float f = 0.0f;
                if (!zB) {
                    float fG = fqwVar.g() + fFloatValue;
                    if (fG < 0.0f) {
                        fG = 0.0f;
                    }
                    float fG2 = fG - fqwVar.g();
                    fqwVar.h(fG);
                    if (yprVar.a() <= yprVar.c()) {
                        fC = yprVar.a();
                    } else {
                        float fAbs = Math.abs(yprVar.a() / yprVar.c()) - 1.0f;
                        f = fAbs >= 0.0f ? fAbs : 0.0f;
                        if (f > 2.0f) {
                            f = 2.0f;
                        }
                        fC = (yprVar.c() * (f - (((float) Math.pow(f, 2.0d)) / 4.0f))) + yprVar.c();
                    }
                    yprVar.e.h(fC);
                    f = fG2;
                }
                return Float.valueOf(f);
            case 16:
                hrr hrrVar = (hrr) obj;
                hrrVar.getClass();
                krr krrVar = (krr) this.receiver;
                e6x e6xVar2 = krrVar.f;
                Continuation continuation = null;
                if (hrrVar instanceof frr) {
                    ln1.f0(a930.G(krrVar), null, null, new riq((Object) krrVar, continuation, (byte) 9), 3);
                } else if (hrrVar instanceof drr) {
                    drr drrVar = (drr) hrrVar;
                    String str3 = drrVar.a;
                    String str4 = drrVar.b;
                    str3.getClass();
                    str4.getClass();
                    ln1.f0(a930.G(krrVar), null, null, new gmq((Object) krrVar, (Object) str4, (Object) str3, continuation, (byte) 7), 3);
                } else if (hrrVar instanceof err) {
                    zrr zrrVar = krrVar.e;
                    lrr lrrVar = (lrr) e6xVar2.getValue();
                    y20 y20Var = lrrVar.c;
                    irr irrVar = lrrVar.h;
                    if (y20Var != null) {
                        dgn dgnVar = new dgn(y20Var, (mx0) null, irrVar.getPurchaseFlowContext());
                        djx subscriptionChange = irrVar.getSubscriptionChange();
                        if (subscriptionChange != null) {
                            zrrVar.getClass();
                            ngrVar = new wrr(zrrVar, dgnVar, subscriptionChange, b);
                        } else {
                            zrrVar.getClass();
                            ngrVar = new ngr(zrrVar, dgnVar, b2);
                        }
                        ykg ykgVar = krrVar.h;
                        zrrVar.getClass();
                        ykgVar.getClass();
                        zrrVar.h = ykgVar;
                        ngrVar.invoke();
                    }
                } else {
                    if (!(hrrVar instanceof grr)) {
                        k530.a();
                        return null;
                    }
                    irr irrVar2 = ((grr) hrrVar).a;
                    do {
                        value2 = e6xVar2.getValue();
                    } while (!e6xVar2.k(value2, lrr.a((lrr) value2, null, false, null, false, false, null, null, irrVar2, ModuleDescriptor.MODULE_VERSION)));
                }
                return Unit.a;
            case 17:
                List list = (List) obj;
                list.getClass();
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) this.receiver;
                cv5 cv5Var = RecordingDetailFragment.P;
                q activity = recordingDetailFragment.getActivity();
                RecordingDetailActivity recordingDetailActivity = activity instanceof RecordingDetailActivity ? (RecordingDetailActivity) activity : null;
                if (recordingDetailActivity != null) {
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Uri) it.next()).toString());
                    }
                    recordingDetailActivity.V(arrayList);
                }
                return Unit.a;
            case 18:
                rn rnVar = (rn) obj;
                rnVar.getClass();
                dfs dfsVar = (dfs) this.receiver;
                dfsVar.getClass();
                e6x e6xVar3 = (e6x) dfsVar.u.n;
                do {
                    value3 = e6xVar3.getValue();
                } while (!e6xVar3.k(value3, kds.a((kds) value3, false, false, null, null, null, null, false, false, false, rnVar.getKey(), 511)));
                return Unit.a;
            case 19:
                u7y u7yVar = (u7y) obj;
                u7yVar.getClass();
                ((b9y) this.receiver).D6(u7yVar);
                return Unit.a;
            case 20:
                String str5 = (String) obj;
                str5.getClass();
                ((g5q) this.receiver).K6(str5);
                return Unit.a;
            case 21:
                ((g5q) this.receiver).L6((Uri) obj);
                return Unit.a;
            case 22:
                u7y u7yVar2 = (u7y) obj;
                u7yVar2.getClass();
                ((b9y) this.receiver).D6(u7yVar2);
                return Unit.a;
            case 23:
                long jLongValue = ((Number) obj).longValue();
                q activity2 = ((RecordingDetailFragment) this.receiver).getActivity();
                z13 z13Var = activity2 instanceof z13 ? (z13) activity2 : null;
                if (z13Var != null) {
                    z13Var.D(jLongValue, null);
                }
                return Unit.a;
            case 24:
                ((g5q) this.receiver).D6(((Number) obj).longValue());
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((g5q) this.receiver).C6(((Number) obj).longValue());
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((g5q) this.receiver).D6(((Number) obj).longValue());
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((g5q) this.receiver).C6(((Number) obj).longValue());
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                String str6 = (String) obj;
                str6.getClass();
                ((g5q) this.receiver).K6(str6);
                return Unit.a;
            default:
                ((g5q) this.receiver).L6((Uri) obj);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wyp(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
