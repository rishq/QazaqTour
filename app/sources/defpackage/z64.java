package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.view.View;
import androidx.core.app.NotificationManagerCompat;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import com.alltrails.crop.recording.ui.CropRecordingActivity;
import com.alltrails.infra.db.database.user.UserDatabase;
import com.alltrails.model.MapIdentifier;
import com.alltrails.shared.device.integration.ui.settings.ConnectedDeviceSettingsFragment;
import io.ktor.client.plugins.sse.DefaultClientSSESession;
import io.ktor.http.CodecsKt;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z64 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z64(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Object value;
        oz5 oz5VarA;
        nsy nsyVar;
        byte b = this.b;
        byte b2 = 2;
        byte b3 = 1;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((qcw) obj2).close(null);
                return Unit.a;
            case 1:
                return Boolean.valueOf(((Integer) obj).intValue() < ((yl4) obj2).b.f);
            case 2:
                return CodecsKt.encodeURLPath$lambda$6$lambda$5((StringBuilder) obj2, ((Byte) obj).byteValue());
            case 3:
                CollabListActionModalDialogFragment collabListActionModalDialogFragment = (CollabListActionModalDialogFragment) obj;
                collabListActionModalDialogFragment.getClass();
                collabListActionModalDialogFragment.u = (ou00) obj2;
                return Unit.a;
            case 4:
                o35 o35Var = (o35) obj2;
                Throwable th = (Throwable) obj;
                th.getClass();
                if (th instanceof p35) {
                    return new k25(o35Var.a);
                }
                return null;
            case 5:
                c7o c7oVar = s2l.p;
                v2y v2yVar = ((h65) obj2).h;
                Throwable th2 = (Throwable) obj;
                j4o j4oVar = evg.p;
                th2.getClass();
                if (th2 instanceof bmc) {
                    return ((flc) v2yVar.getValue()).a(new epc(), -1, null, c7oVar, j4oVar);
                }
                if (th2 instanceof amc) {
                    return ((flc) v2yVar.getValue()).a(new fpc(42L, false), -1, null, c7oVar, j4oVar);
                }
                if (th2 instanceof ync) {
                    return ((flc) v2yVar.getValue()).a(new ppc(((ync) th2).b), -1, null, c7oVar, j4oVar);
                }
                return ((flc) v2yVar.getValue()).a(new upc(), -1, null, c7oVar, j4oVar);
            case 6:
                oeg oegVar = (oeg) obj2;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                int iM = vbh.M(1, 2000, 59);
                if (1 <= iM) {
                    int i = 1;
                    while (true) {
                        m0i.e(m0iVar, null, null, new gh5(true, -343757856, new ni5(i, oegVar, false ? (byte) 1 : (byte) 0)), 3);
                        if (i != iM) {
                            i += 59;
                        }
                    }
                }
                return Unit.a;
            case 7:
                bi3 bi3Var = (bi3) obj;
                bi3Var.getClass();
                return Boolean.valueOf(jq6.L((xi50) obj2, bi3Var));
            case 8:
                w0s w0sVar = (w0s) obj2;
                evw evwVar = (evw) obj;
                evwVar.getClass();
                if (evwVar.x()) {
                    evwVar.b(w0sVar);
                }
                return qao.b;
            case 9:
                a1s a1sVar = (a1s) obj2;
                evw evwVar2 = (evw) obj;
                evwVar2.getClass();
                if (evwVar2.x()) {
                    evwVar2.c(a1sVar);
                }
                return qao.b;
            case 10:
                fy5 fy5Var = (fy5) obj2;
                ((gy5) obj).getClass();
                hy5 hy5Var = fy5Var.e;
                gy5 gy5Var = (gy5) fy5Var.d.d.b.getValue();
                ux5 ux5Var = ux5.FINISHED;
                hy5Var.getClass();
                gy5Var.getClass();
                ux5Var.getClass();
                return gy5.c(gy5Var, 0, ux5Var, gsv.g, null, 9);
            case 11:
                qn10 qn10Var = (qn10) obj;
                qn10Var.getClass();
                nz5 nz5Var = (nz5) ((ConnectedDeviceSettingsFragment) obj2).b.getValue();
                if (qn10Var instanceof pn10) {
                    e6x e6xVar = nz5Var.t;
                    do {
                        value = e6xVar.getValue();
                        oz5VarA = (oz5) value;
                        ea9 ea9Var = oz5VarA.b;
                        ba9 ba9Var = ea9Var instanceof ba9 ? (ba9) ea9Var : null;
                        if (ba9Var != null) {
                            oz5VarA = oz5.a(oz5VarA, null, ba9.b(ba9Var, false, false, false, false, 495), null, null, 13);
                        }
                    } while (!e6xVar.k(value, oz5VarA));
                } else if (!(qn10Var instanceof ln10) && !qn10Var.equals(mn10.INSTANCE)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            case 12:
                Map map = (Map) obj;
                map.getClass();
                byte b4 = 24;
                return new qin(((qgn) obj2).z(new LinkedHashMap(map), new f84(new qi5(b4), (byte) 19)), new f84(new oi5(b4), (byte) 20), (byte) 0);
            case 13:
                g46 g46Var = (g46) obj2;
                p0p p0pVar = (p0p) obj;
                p0pVar.getClass();
                if (g46Var instanceof b46) {
                    if (((b46) g46Var).c) {
                        return bti.N(p0pVar, new tr1(b2, null == true ? 1 : 0, HttpConstants.CR));
                    }
                    return p0pVar;
                }
                if (g46Var instanceof d46) {
                    return p0pVar;
                }
                return bti.N(p0pVar, new tr1(b2, null == true ? 1 : 0, (byte) 12));
            case 14:
                ((b56) obj2).k.g((p0p) obj);
                return Unit.a;
            case 15:
                MapIdentifier mapIdentifier = (MapIdentifier) obj2;
                vyj vyjVar = (vyj) obj;
                vyjVar.getClass();
                byte b5 = vyjVar instanceof tyj ? (byte) 0 : vyjVar instanceof uyj ? (byte) 1 : (byte) -2;
                if (b5 != 0) {
                    if (b5 == 1) {
                        return new nsy(mapIdentifier, (List) null, (Map) null, false, 16);
                    }
                    k530.a();
                    return null;
                }
                tyj tyjVar = (tyj) vyjVar;
                Map map2 = tyjVar.f;
                Map map3 = tyjVar.e;
                Long l = (Long) tyjVar.b.get(mapIdentifier.getMapLocalId());
                Long mapLocalId = mapIdentifier.getMapLocalId();
                Long mapLocalId2 = (mapLocalId != null ? x2j.l0(mapLocalId.longValue()) : null) == null ? (Long) tyjVar.c.get(mapIdentifier.getMapRemoteId()) : mapIdentifier.getMapLocalId();
                LinkedHashMap linkedHashMap = tyjVar.d;
                Long mapRemoteId = mapIdentifier.getMapRemoteId();
                if (mapRemoteId == null) {
                    mapRemoteId = l;
                }
                Long l2 = (Long) linkedHashMap.get(mapRemoteId);
                Long mapRemoteId2 = mapIdentifier.getMapRemoteId();
                if (mapRemoteId2 != null) {
                    l = mapRemoteId2;
                }
                if (l2 != null) {
                    mapLocalId2 = l2;
                }
                MapIdentifier mapIdentifierCopy$default = MapIdentifier.copy$default(mapIdentifier, l, mapLocalId2, null, null, 12, null);
                if (mapIdentifierCopy$default.getMapLocalId() == null) {
                    y.a("ContentDownloadStatusResourceProvider", "returning null for downloads for mapIdentifier " + mapIdentifier);
                    nsyVar = new nsy(mapIdentifierCopy$default, (List) null, (Map) null, false, 24);
                } else {
                    List list = (List) map3.get(mapIdentifierCopy$default.getMapLocalId());
                    if (list == null) {
                        list = (List) map3.get(mapIdentifier.getMapLocalId());
                    }
                    List list2 = list;
                    Map map4 = (Map) map2.get(mapIdentifierCopy$default.getMapLocalId());
                    if (map4 == null) {
                        map4 = (Map) map2.get(mapIdentifier.getMapLocalId());
                    }
                    y.a("ContentDownloadStatusResourceProvider", "returning NOT null for downloads for mapIdentifier " + mapIdentifier);
                    nsyVar = new nsy(mapIdentifierCopy$default, list2, map4, false, 24);
                }
                return nsyVar;
            case 16:
                fy10 fy10Var = (fy10) obj;
                fy10Var.getClass();
                return new Pair((h220) obj2, fy10Var);
            case 17:
                s0k s0kVar = (s0k) obj;
                s0kVar.getClass();
                qty qtyVar = (qty) ((mu6) obj2).a;
                qtyVar.getClass();
                return new ank(new tmk(new kty(qtyVar, s0kVar, false ? (byte) 1 : (byte) 0)), new au6(new ys6(b3), (byte) 5), b3);
            case 18:
                ((View) obj).getClass();
                ((qu6) obj2).f.j6();
                return Unit.a;
            case 19:
                int i2 = CropRecordingActivity.i;
                ((c4o) obj).getClass();
                uy6 uy6Var = (uy6) ((CropRecordingActivity) obj2).f.getValue();
                ln1.f0(a930.G(uy6Var), null, null, new ty6(uy6Var, null == true ? 1 : 0, b3), 3);
                return Unit.a;
            case 20:
                Properties properties = (Properties) obj;
                properties.getClass();
                ((f47) obj2).C6(new q37(properties));
                return Unit.a;
            case 21:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                v87 v87Var = (v87) CollectionsKt.W(iIntValue, ((n77) obj2).b);
                if (v87Var == null) {
                    return num;
                }
                return iIntValue + ". " + tos.a.b(v87Var.getClass()).A();
            case 22:
                ((g99) obj).getClass();
                ((t77) obj2).b3();
                return Unit.a;
            case 23:
                v78 v78Var = (v78) obj2;
                UserDatabase userDatabase = v78Var.d;
                String strConcat = "Error creating DAOs";
                hvp hvpVar = new hvp("DataManager", "start");
                q0e q0eVar = v78Var.e;
                if (q0eVar == null || !q0eVar.isOpen()) {
                    v78Var.e = userDatabase.l().L0();
                    hvpVar.e("Writable Database found");
                    try {
                        v78Var.c();
                        hvpVar.e("DAOs created found");
                    } catch (SQLiteException e) {
                        try {
                            strConcat = "Error creating DAOs".concat(String.format(" - DB Version %d", Integer.valueOf(v78Var.e.j())));
                            break;
                        } catch (Exception unused) {
                        }
                        y.b("DataManager", strConcat, e);
                        lsx lsxVarL = userDatabase.l();
                        try {
                            v78Var.e.close();
                            lsxVarL.close();
                        } catch (Exception e2) {
                            y.b("DataManager", "Error resetting database", e2);
                        }
                        v78Var.c.deleteDatabase("alltrails");
                        v78Var.e = lsxVarL.L0();
                        v78Var.c();
                        hvpVar.e("Database reset");
                    }
                    q0e q0eVar2 = v78Var.e;
                    q0eVar2.getClass();
                    new de5(new rw7(q0eVar2, "UserDatabaseDump", false ? (byte) 1 : (byte) 0), b2).k(tvu.d).i(new e74((byte) 1));
                    hvpVar.e("Database integrity check completed");
                    break;
                }
                hvpVar.a();
                if (v78Var.a) {
                    k530.o("Error, already started, cannot start again");
                    return null;
                }
                v78Var.a = true;
                return Unit.a;
            case 24:
                ca8 ca8Var = (ca8) obj2;
                v2y v2yVar2 = ca8Var.j;
                Throwable th3 = (Throwable) obj;
                if (th3 != null) {
                    ca8Var.h.r(new r1d(th3));
                }
                if (v2yVar2.a()) {
                    ((gax) v2yVar2.getValue()).close();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                id8 id8Var = (id8) obj2;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM table_log_session");
                try {
                    int iG = syi.G(ufuVarI1, "sessionId");
                    int iG2 = syi.G(ufuVarI1, "processId");
                    int iG3 = syi.G(ufuVarI1, "threadId");
                    int iG4 = syi.G(ufuVarI1, "startTimeMs");
                    int iG5 = syi.G(ufuVarI1, "endTimeMs");
                    int iG6 = syi.G(ufuVarI1, "logModelVersion");
                    int iG7 = syi.G(ufuVarI1, "appState");
                    int iG8 = syi.G(ufuVarI1, "startMode");
                    qjj qjjVar = new qjj((Object) null);
                    qjj qjjVar2 = new qjj((Object) null);
                    qjj qjjVar3 = new qjj((Object) null);
                    qjj qjjVar4 = new qjj((Object) null);
                    while (ufuVarI1.g1()) {
                        int i3 = iG7;
                        int i4 = iG8;
                        long j = ufuVarI1.getLong(iG);
                        if (!qjjVar.b(j)) {
                            qjjVar.g(j, new ArrayList());
                        }
                        long j2 = ufuVarI1.getLong(iG);
                        if (!qjjVar2.b(j2)) {
                            qjjVar2.g(j2, new ArrayList());
                        }
                        long j3 = ufuVarI1.getLong(iG);
                        if (!qjjVar3.b(j3)) {
                            qjjVar3.g(j3, new ArrayList());
                        }
                        long j4 = ufuVarI1.getLong(iG);
                        if (!qjjVar4.b(j4)) {
                            qjjVar4.g(j4, new ArrayList());
                        }
                        iG7 = i3;
                        iG8 = i4;
                    }
                    int i5 = iG7;
                    int i6 = iG8;
                    ufuVarI1.reset();
                    id8Var.d(ofuVar, qjjVar);
                    id8Var.b(ofuVar, qjjVar2);
                    id8Var.c(ofuVar, qjjVar3);
                    id8Var.a(ofuVar, qjjVar4);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        int i7 = i5;
                        int i8 = i6;
                        cqa cqaVar = new cqa(ufuVarI1.getLong(iG), ufuVarI1.Q0(iG2), ufuVarI1.Q0(iG3), ufuVarI1.getLong(iG4), ufuVarI1.getLong(iG5), ufuVarI1.Q0(iG6), ufuVarI1.Q0(i7), ufuVarI1.Q0(i8));
                        Object objC = qjjVar.c(ufuVarI1.getLong(iG));
                        if (objC == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        List list3 = (List) objC;
                        int i9 = iG2;
                        int i10 = iG3;
                        Object objC2 = qjjVar2.c(ufuVarI1.getLong(iG));
                        if (objC2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        List list4 = (List) objC2;
                        Object objC3 = qjjVar3.c(ufuVarI1.getLong(iG));
                        if (objC3 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        List list5 = (List) objC3;
                        Object objC4 = qjjVar4.c(ufuVarI1.getLong(iG));
                        if (objC4 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList.add(new b8h(cqaVar, list3, list4, list5, (List) objC4));
                        iG2 = i9;
                        iG3 = i10;
                        i5 = i7;
                        i6 = i8;
                    }
                    ufuVarI1.close();
                    return arrayList;
                } catch (Throwable th4) {
                    ufuVarI1.close();
                    throw th4;
                }
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                lf8 lf8Var = (lf8) obj2;
                String str = (String) obj;
                str.getClass();
                lf8Var.getClass();
                ((nqw) lf8Var.a).setValue(str);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return DefaultClientSSESession._init_$lambda$0((DefaultClientSSESession) obj2, (Throwable) obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                l6i l6iVar = (l6i) obj;
                l6iVar.getClass();
                return v30.b(l6iVar.a.c.b, ((a9b) obj2).b) ? 0 : 1;
            default:
                ym9 ym9Var = (ym9) obj2;
                ((Integer) obj).getClass();
                NotificationManagerCompat notificationManagerCompat = ym9Var.a;
                Context context = ym9Var.b;
                int iE = ym9Var.e();
                if (iE > 1) {
                    y.a("DownloadNotificationGroupManager", "Showing Grouped download notification");
                    d8n d8nVar = new d8n(context, "offline");
                    d8nVar.e = d8n.e(context.getString(R.string.download_group_notification_title));
                    d8nVar.f = d8n.e(context.getResources().getQuantityString(R.plurals.download_group_notification_text, iE));
                    d8nVar.G.icon = R.drawable.alltrails_notification_icon;
                    d8nVar.r = "DOWNLOAD_GROUP";
                    d8nVar.s = true;
                    d8nVar.H = true;
                    notificationManagerCompat.notify(1111, d8nVar.c());
                } else {
                    notificationManagerCompat.cancel(1111);
                }
                return Unit.a;
        }
    }
}
