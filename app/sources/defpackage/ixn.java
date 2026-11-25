package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import com.qazaqtour.observations.domain.navigation.UploadEntryPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ixn implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ixn(cyo cyoVar) {
        this.b = (byte) 22;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                ((qc1) obj).getClass();
                return ipa.b;
            case 1:
                ((qc1) obj).getClass();
                return w1b.b;
            case 2:
                long jLongValue = ((Long) obj).longValue();
                dgh[] dghVarArr = OtherUserReviewsFragment.u;
                return new qmt(jLongValue);
            case 3:
                i2j i2jVar = (i2j) obj;
                dgh[] dghVarArr2 = OtherUserReviewsFragment.u;
                i2jVar.getClass();
                return i2jVar.d;
            case 4:
                uz5 uz5Var = (uz5) obj;
                uz5Var.getClass();
                return new f36.c(uz5Var);
            case 5:
                rv5 rv5Var = (rv5) obj;
                rv5Var.getClass();
                List<uz5> suggestions = rv5Var.getSuggestions();
                if (suggestions == null) {
                    return y9a.b;
                }
                List<uz5> list = suggestions;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new d26((uz5) it.next(), false));
                }
                return arrayList;
            case 6:
                uz5 uz5Var2 = (uz5) obj;
                uz5Var2.getClass();
                return new d26(uz5Var2, false);
            case 7:
                d26 d26Var = (d26) obj;
                d26Var.getClass();
                return a.c(d26Var);
            case 8:
                List list2 = (List) obj;
                list2.getClass();
                return yg8.t(CollectionsKt.firstOrNull(list2));
            case 9:
                lvp lvpVar = (lvp) obj;
                lvpVar.getClass();
                return Boolean.valueOf(lvpVar instanceof kvp);
            case 10:
                kvp kvpVar = (kvp) obj;
                kvpVar.getClass();
                return (d26) kvpVar.a;
            case 11:
                e56 e56Var = (e56) obj;
                e56Var.getClass();
                List<uz5> connections = e56Var.getConnections();
                ArrayList arrayList2 = new ArrayList(jz4.q(10, connections));
                Iterator<T> it2 = connections.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new d26((uz5) it2.next(), false));
                }
                return arrayList2;
            case 12:
                Long l = (Long) obj;
                l.getClass();
                return new f36.b(l.longValue());
            case 13:
                Long l2 = (Long) obj;
                l2.getClass();
                return new f36.a(l2.longValue());
            case 14:
                ((MapIdentifier) obj).getClass();
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                ((UpsellTrigger) obj).getClass();
                return Unit.a;
            case 17:
                ((UploadEntryPoint) obj).getClass();
                return Unit.a;
            case 18:
                ayx ayxVar = (ayx) obj;
                ayxVar.getClass();
                ayxVar.l("OverlayLocationMarkerMapElementController.ImageName");
                ayxVar.i(true);
                ayxVar.k();
                ayxVar.j(r7g.f);
                return ayxVar;
            case 19:
                q2q q2qVar = (q2q) obj;
                int i = n71.a;
                bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
                q2qVar.getClass();
                Context context = (Context) hzg.N(q2qVar, bx9Var);
                j39 j39Var = (j39) hzg.N(q2qVar, lm5.h);
                sqo sqoVar = (sqo) hzg.N(q2qVar, tqo.a);
                if (sqoVar == null) {
                    return null;
                }
                return new u51(context, j39Var, sqoVar.a, sqoVar.b);
            case 20:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.c = true;
                d9b d9bVar = new d9b();
                ceh cehVarB = tos.a.b(rxo.class);
                ArrayList<Pair> arrayList3 = new ArrayList();
                ixn ixnVar = new ixn((byte) 21);
                for (Pair pair : arrayList3) {
                    ceh cehVar = (ceh) pair.b;
                    egh eghVar = (egh) pair.c;
                    cehVar.getClass();
                    eghVar.getClass();
                    d9b.k(d9bVar, cehVarB, cehVar, eghVar);
                }
                d9bVar.j(cehVarB, ixnVar);
                z8hVar.m = d9bVar.g();
                return Unit.a;
            case 21:
                return qxo.INSTANCE.serializer();
            case 22:
                j15 j15Var = (j15) obj;
                j15Var.getClass();
                boolean zD = cyo.D(j15Var.c);
                boolean zD2 = cyo.D(j15Var.b);
                c1j c1jVar = j15Var.a;
                return new i2j(zD, zD2, cyo.D(c1jVar), c1jVar instanceof z0j ? new c1p(((z0j) c1jVar).b) : d1p.a);
            case 23:
                i2j i2jVar2 = (i2j) obj;
                i2jVar2.getClass();
                return i2jVar2.d;
            case 24:
                i2j i2jVar3 = (i2j) obj;
                i2jVar3.getClass();
                return Boolean.valueOf(i2jVar3.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                i2j i2jVar4 = (i2j) obj;
                i2jVar4.getClass();
                return Boolean.valueOf(i2jVar4.b);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                i2j i2jVar5 = (i2j) obj;
                i2jVar5.getClass();
                return Boolean.valueOf(i2jVar5.c);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((miv) obj).getClass();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Unit.a;
            default:
                Function0 function0 = (Function0) obj;
                function0.getClass();
                function0.invoke();
                return Unit.a;
        }
    }

    public /* synthetic */ ixn(byte b) {
        this.b = b;
    }
}
