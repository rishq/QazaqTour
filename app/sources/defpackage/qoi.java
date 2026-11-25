package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import androidx.health.platform.client.permission.Permission;
import androidx.health.platform.client.proto.p;
import androidx.health.platform.client.request.RequestContext;
import androidx.health.platform.client.request.UpsertDataRequest;
import androidx.media3.common.a;
import androidx.preference.Preference;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.apiclient.EndpointUpdateReview;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.alltrails.model.rpc.response.BaseResponse;
import com.google.android.gms.location.LocationRequest;
import com.mapbox.bindgen.Expected;
import com.mapbox.maps.QueriedRenderedFeature;
import com.mapbox.maps.QueryFeatureExtensionCallback;
import java.io.File;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qoi implements uin, b5o, QueryFeatureExtensionCallback, pe5, ifw, dsy, qpk, q96, gwc, m9k, kcg, bzq, g8w, ink, izs, uw3, d72 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qoi(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.m9k
    public boolean F(k9k k9kVar) {
        return ((unm) this.c).F(k9kVar) || ((dqm) this.d).F(k9kVar);
    }

    @Override // defpackage.izs
    public void a(IInterface iInterface, ouv ouvVar) {
        byte b = this.b;
        Object obj = this.d;
        boolean z = true;
        xnv xnvVar = (xnv) this.c;
        switch (b) {
            case 24:
                Set set = (Set) obj;
                w6g w6gVar = (w6g) iInterface;
                String str = xnvVar.g;
                str.getClass();
                String string = xnvVar.f.getSharedPreferences("PermissionTokenManager.healthdata", 0).getString("token", null);
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                int i = runningAppProcessInfo.importance;
                if (i != 100 && i != 125 && i != 200) {
                    z = false;
                }
                RequestContext requestContext = new RequestContext(str, SyslogConstants.LOG_ALERT, string, z);
                Set set2 = set;
                ArrayList arrayList = new ArrayList(jz4.q(10, set2));
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Permission((p) it.next()));
                }
                List listM0 = CollectionsKt.M0(arrayList);
                a0d a0dVar = new a0d(ouvVar, (byte) 0);
                u6g u6gVar = (u6g) w6gVar;
                u6gVar.getClass();
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.health.platform.client.service.IHealthDataService");
                    e250.U(parcelObtain, requestContext);
                    if (listM0 == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        int size = listM0.size();
                        parcelObtain.writeInt(size);
                        for (int i2 = 0; i2 < size; i2++) {
                            e250.U(parcelObtain, (Parcelable) listM0.get(i2));
                        }
                    }
                    parcelObtain.writeStrongInterface(a0dVar);
                    u6gVar.b.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            default:
                UpsertDataRequest upsertDataRequest = (UpsertDataRequest) obj;
                w6g w6gVar2 = (w6g) iInterface;
                String str2 = xnvVar.g;
                str2.getClass();
                String string2 = xnvVar.f.getSharedPreferences("PermissionTokenManager.healthdata", 0).getString("token", null);
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo2);
                int i3 = runningAppProcessInfo2.importance;
                RequestContext requestContext2 = new RequestContext(str2, SyslogConstants.LOG_ALERT, string2, i3 == 100 || i3 == 125 || i3 == 200);
                a0d a0dVar2 = new a0d(ouvVar, (byte) 1);
                u6g u6gVar2 = (u6g) w6gVar2;
                u6gVar2.getClass();
                Parcel parcelObtain3 = Parcel.obtain();
                Parcel parcelObtain4 = Parcel.obtain();
                try {
                    parcelObtain3.writeInterfaceToken("androidx.health.platform.client.service.IHealthDataService");
                    e250.U(parcelObtain3, requestContext2);
                    e250.U(parcelObtain3, upsertDataRequest);
                    parcelObtain3.writeStrongInterface(a0dVar2);
                    u6gVar2.b.transact(10, parcelObtain3, parcelObtain4, 0);
                    parcelObtain4.readException();
                    return;
                } finally {
                    parcelObtain4.recycle();
                    parcelObtain3.recycle();
                }
        }
    }

    @Override // defpackage.q96
    public void accept(Object obj) {
        kt9 kt9Var = (kt9) this.c;
        ((erk) obj).h(kt9Var.a, kt9Var.b, (jqk) this.d);
    }

    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) {
        u2y u2yVar = (u2y) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        List list = (List) obj;
        chj.D("SyncCaptureSessionBase", "[" + u2yVar + "] getSurface done with results: " + list);
        if (list.isEmpty()) {
            return new dfg(new IllegalArgumentException("Unable to open capture session without surfaces"), (byte) 1);
        }
        return list.contains(null) ? new dfg(new DeferrableSurface$SurfaceClosedException("Surface closed", (bt8) arrayList.get(list.indexOf(null))), (byte) 1) : k4q.T(list);
    }

    @Override // defpackage.gwc
    public void b(File file) {
        z6l z6lVar = (z6l) this.c;
        z6lVar.g = (m6l) this.d;
        z6lVar.f = file;
        Runnable runnable = z6lVar.h;
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        t8k t8kVar = (t8k) this.c;
        a8k a8kVar = (a8k) this.d;
        v78 v78Var = t8kVar.s;
        hvp hvpVar = new hvp("MapPhotoWorker", "saveMapPhoto " + a8kVar.getLocalId());
        s5k s5kVar = t8kVar.v;
        s5kVar.a(hvpVar, a8kVar.getMapLocalId());
        long localId = a8kVar.getLocalId();
        try {
            if (a8kVar.getLocalId() != 0) {
                v78Var.R(a8kVar);
            } else {
                localId = v78Var.G(a8kVar.getMapLocalId(), a8kVar);
            }
            s5kVar.c(hvpVar, a8kVar.getMapLocalId());
            a8k a8kVarU = v78Var.u(localId);
            if (a8kVarU == null) {
                hvpVar.b("Error retrieving photo after insert/update");
                qewVar.a(new RuntimeException("Error retrieving photo after insert/update"));
                return;
            }
            qewVar.b(a8kVarU);
            t8kVar.Y(new vs5());
            Locale locale = Locale.US;
            hvpVar.b("Retrieved MapPhoto " + a8kVarU.getLocalId());
            hvpVar.b("Retrieved MapPhoto " + a8kVarU.getLocalId());
        } catch (Throwable th) {
            s5kVar.c(hvpVar, a8kVar.getMapLocalId());
            throw th;
        }
    }

    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        String uid;
        int i;
        b3v b3vVarA;
        epb epbVar;
        byte b = this.b;
        boolean z = true;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                ((j1k) obj2).Y((i1k) obj);
                ee5Var.a();
                break;
            case 16:
                bgn bgnVar = (bgn) obj2;
                new s5d((byte) 2);
                gvp gvpVar = new gvp("OTCRepository", "purgeCachedTilesByLayer");
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                jq6.m0(bgnVar.a(false).E(bgnVar.c).q(new zfn(new s2n((byte) 3), (byte) 1)), new moi(new w94((List) obj, (byte) 6), (byte) 28), cn1.g, cn1.e);
                String str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                }
                lgjVar.c(gvpVar);
                ee5Var.a();
                break;
            case 20:
                fet fetVar = (fet) obj2;
                ast astVar = (ast) obj;
                if (fetVar.getUser() == null) {
                    ee5Var.onError(new RuntimeException(d6e.r(fbu.p(fetVar.getLocalId(), "Error uploading review - Review ", " - "), " has no user", fetVar.getRemoteId())));
                } else {
                    if (fetVar.getActivity() != null) {
                        ggz activity = fetVar.getActivity();
                        activity.getClass();
                        uid = activity.getUid();
                    } else {
                        uid = null;
                    }
                    List<ggz> obstacles = fetVar.getObstacles();
                    obstacles.getClass();
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = obstacles.iterator();
                    while (it.hasNext()) {
                        String uid2 = ((ggz) it.next()).getUid();
                        if (uid2 != null) {
                            arrayList.add(uid2);
                        }
                    }
                    List<iyr> ratingAttributes = fetVar.getRatingAttributes();
                    ratingAttributes.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = ratingAttributes.iterator();
                    while (it2.hasNext()) {
                        String str2 = ((iyr) it2.next()).a;
                        if (str2 != null) {
                            arrayList2.add(str2);
                        }
                    }
                    List<rnp> infoAttributes = fetVar.getInfoAttributes();
                    infoAttributes.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<T> it3 = infoAttributes.iterator();
                    while (it3.hasNext()) {
                        String str3 = ((rnp) it3.next()).a;
                        if (str3 != null) {
                            arrayList3.add(str3);
                        }
                    }
                    int rating = fetVar.getRating();
                    String comment = fetVar.getComment();
                    i2l metadata = fetVar.getMetadata();
                    EndpointUpdateReview.ReviewRequest reviewRequest = new EndpointUpdateReview.ReviewRequest(rating, uid, comment, arrayList, metadata != null ? metadata.getCreatedAt() : null, arrayList2, arrayList3, Integer.valueOf(fetVar.getDifficulty()), fetVar.getDifficultyReasonUids());
                    IAllTrailsService iAllTrailsService = astVar.t;
                    wq10 user = fetVar.getUser();
                    lbt lbtVar = (lbt) iAllTrailsService.updateReview(user != null ? user.getRemoteId() : 0L, fetVar.getRemoteId(), reviewRequest).d();
                    kbt kbtVar = lbtVar.a;
                    if (kbtVar.b()) {
                        BaseResponse baseResponse = (BaseResponse) lbtVar.b;
                        baseResponse.getClass();
                        String strT = cn3.T(baseResponse.getErrors());
                        if (strT == null) {
                            ee5Var.a();
                        } else {
                            ee5Var.onError(new RuntimeException("Unable to update review: error code ".concat(strT)));
                        }
                    } else {
                        try {
                            if (kbtVar.b() || ((i = kbtVar.e) != 404 && i != 403)) {
                                z = false;
                            }
                            if (z) {
                                y.h("ReviewWorker", "Review " + fetVar.getLocalId() + " - " + fetVar.getRemoteId() + " was already deleted on server, deleting locally");
                                jq6.o0(astVar.a0(fetVar.getLocalId()), szr.w("ReviewWorker"));
                            }
                            ee5Var.a();
                        } catch (Exception unused) {
                            ee5Var.onError(new RuntimeException("Error parsing response error body - " + lbtVar));
                            return;
                        }
                    }
                }
                break;
            default:
                h3v h3vVar = (h3v) obj2;
                y3v y3vVar = (y3v) obj;
                c3v c3vVar = h3vVar.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (y3vVar != null) {
                    if (y3vVar instanceof x3v) {
                        dpb dpbVar = dpb.TRAIL;
                        x3v x3vVar = (x3v) y3vVar;
                        String str4 = x3vVar.d;
                        v3v v3vVar = x3vVar.g;
                        if (v3vVar != null) {
                            String str5 = v3vVar.a;
                            Double d = v3vVar.b;
                            g600 g600Var = v3vVar.c;
                            epbVar = new epb(str5, d, g600Var != null ? g600Var.toLabel() : null, v3vVar.d, v3vVar.f, v3vVar.g);
                        } else {
                            epbVar = null;
                        }
                        b3vVarA = h3v.a(h3vVar, y3vVar, jCurrentTimeMillis, dpbVar, str4, null, null, null, null, null, null, null, epbVar, null, null, 7160);
                    } else if (y3vVar instanceof s3v) {
                        s3v s3vVar = (s3v) y3vVar;
                        b3vVarA = h3v.a(h3vVar, s3vVar, jCurrentTimeMillis, dpb.PARK, s3vVar.d, null, null, null, s3vVar.i, s3vVar.h.name(), null, null, null, null, null, 7992);
                    } else if (y3vVar instanceof t3v) {
                        t3v t3vVar = (t3v) y3vVar;
                        b3vVarA = h3v.a(h3vVar, y3vVar, jCurrentTimeMillis, dpb.PLACE, t3vVar.d, null, null, null, null, null, t3vVar.h, t3vVar.i, null, null, null, 7416);
                    } else if (y3vVar instanceof u3v) {
                        u3v u3vVar = (u3v) y3vVar;
                        b3vVarA = h3v.a(h3vVar, y3vVar, jCurrentTimeMillis, dpb.POI, u3vVar.d, u3vVar.g, null, null, null, null, null, null, null, null, null, 8176);
                    } else if (y3vVar instanceof o3v) {
                        b3vVarA = h3v.a(h3vVar, y3vVar, jCurrentTimeMillis, dpb.FILTER, null, null, ((o3v) y3vVar).e, null, null, null, null, null, null, null, null, 8172);
                    } else if (y3vVar instanceof p3v) {
                        p3v p3vVar = (p3v) y3vVar;
                        b3vVarA = h3v.a(h3vVar, y3vVar, jCurrentTimeMillis, dpb.GUIDE, null, null, null, p3vVar.d, p3vVar.e, null, null, null, null, null, null, 8092);
                    } else if (y3vVar instanceof w3v) {
                        b3vVarA = h3v.a(h3vVar, y3vVar, jCurrentTimeMillis, dpb.SPONSORED_LIST, null, null, null, null, null, null, null, null, null, ((w3v) y3vVar).d, null, 6140);
                    } else if (y3vVar instanceof n3v) {
                        b3vVarA = h3v.a(h3vVar, y3vVar, jCurrentTimeMillis, dpb.EXPLORE_COLLECTION, null, null, null, null, null, null, null, null, null, null, ((n3v) y3vVar).d, 4092);
                    } else if (y3vVar instanceof r3v) {
                        b3vVarA = h3v.a(h3vVar, y3vVar, jCurrentTimeMillis, dpb.PAGE, null, ((r3v) y3vVar).d, null, null, null, null, null, null, null, null, null, 8180);
                    } else if (y3vVar instanceof q3v) {
                        b3vVarA = h3v.a(h3vVar, y3vVar, jCurrentTimeMillis, dpb.NLS_QUERY, null, null, null, null, null, null, null, null, null, null, null, 8188);
                    }
                    e3v e3vVar = (e3v) c3vVar;
                    e3vVar.getClass();
                    khg.x0(e3vVar.a, false, true, new suu((Object) e3vVar, (Object) b3vVarA, (byte) 9));
                    ee5Var.a();
                }
                k530.a();
                break;
        }
    }

    @Override // defpackage.ink
    public void e(smk smkVar) {
        CoroutineContext coroutineContext = (CoroutineContext) this.c;
        Function2 function2 = (Function2) this.d;
        CoroutineContext coroutineContextA = go6.a(h.b, coroutineContext, true);
        jq8 jq8Var = pi9.b;
        if (coroutineContextA != jq8Var && coroutineContextA.get(e.m1) == null) {
            coroutineContextA = coroutineContextA.plus(jq8Var);
        }
        afu afuVar = new afu(coroutineContextA, smkVar);
        jj9.set(smkVar, new e74(new seu(afuVar), (byte) 0));
        yo6.DEFAULT.invoke(function2, afuVar, afuVar);
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        boolean z;
        byte b = 1;
        byte b2 = 0;
        switch (this.b) {
            case 0:
                jpi jpiVar = (jpi) this.c;
                r020 r020Var = (r020) this.d;
                v78 v78Var = jpiVar.s;
                a120 a120Var = (a120) v78Var.d.U();
                a120Var.getClass();
                r020Var.getClass();
                r020 r020VarB = ((a120) v78Var.d.U()).b(((Number) khg.x0(a120Var.a, false, true, new v020(a120Var, r020Var, (byte) 2))).longValue());
                if (r020VarB != null) {
                    ihnVar.c(r020VarB);
                    long listLocalId = r020VarB.getListLocalId();
                    r020.b type = r020VarB.getType();
                    long id = r020VarB.getId();
                    Long remoteId = r020VarB.getRemoteId();
                    jpiVar.Y(new dpi(listLocalId, 0L, type, id, remoteId != null ? remoteId.longValue() : 0L, 0L));
                }
                ihnVar.a();
                return;
            case 4:
                g8k g8kVar = (g8k) this.c;
                laz lazVar = (laz) this.d;
                v5k v5kVar = new v5k((Object) g8kVar, (Object) ihnVar, (byte) 4);
                e3o e3oVar = h8k.e;
                ofy ofyVar = lazVar.a;
                eaz eazVar = lazVar.b;
                ruw ruwVar = new ruw("MapPhotoSync", lazVar.c);
                lvw lvwVar = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("MapPhotoSync", ofyVar.o(), eazVar, ruwVar);
                try {
                    v5kVar.invoke(lvwVar);
                    phd.k("MapPhotoSync", ofyVar.o(), eazVar, ruwVar);
                    return;
                } catch (Throwable th) {
                    phd.k("MapPhotoSync", ofyVar.o(), eazVar, lvwVar.c);
                    throw th;
                }
            case 5:
                g8k g8kVar2 = (g8k) this.c;
                lvw lvwVar2 = (lvw) this.d;
                ofy ofyVar2 = lvwVar2.a;
                eaz eazVar2 = lvwVar2.b;
                ruw ruwVar2 = new ruw("syncDeviceToServer", lvwVar2.c);
                lvw lvwVar3 = new lvw(ofyVar2, eazVar2, ruwVar2);
                phd.r("syncDeviceToServer", ofyVar2.o(), eazVar2, ruwVar2);
                try {
                    try {
                        h8k.g(lvwVar3, new qyj((Object) g8kVar2, (byte) 3));
                        ihnVar.a();
                    } catch (Throwable th2) {
                        phd.k("syncDeviceToServer", ofyVar2.o(), eazVar2, lvwVar3.c);
                        throw th2;
                    }
                    break;
                } catch (Exception e) {
                    kvw kvwVar = lvwVar3.d;
                    h8k.e.getClass();
                    String str = e3o.k;
                    tfj.k(kvwVar, "NoFile-MapPhotoSyncTask", "Error syncing to server", e, null, null, 24);
                    ihnVar.b(e);
                }
                Unit unit = Unit.a;
                phd.k("syncDeviceToServer", ofyVar2.o(), eazVar2, ruwVar2);
                return;
            case 6:
                j8k j8kVar = (j8k) this.c;
                laz lazVar2 = (laz) this.d;
                v5k v5kVar2 = new v5k((Object) j8kVar, (Object) ihnVar, (byte) 5);
                ss4 ss4Var = k8k.f;
                ofy ofyVar3 = lazVar2.a;
                eaz eazVar3 = lazVar2.b;
                ruw ruwVar3 = new ruw("MapPhotoUpdateSync", lazVar2.c);
                lvw lvwVar4 = new lvw(ofyVar3, eazVar3, ruwVar3);
                phd.r("MapPhotoUpdateSync", ofyVar3.o(), eazVar3, ruwVar3);
                try {
                    v5kVar2.invoke(lvwVar4);
                    phd.k("MapPhotoUpdateSync", ofyVar3.o(), eazVar3, ruwVar3);
                    return;
                } catch (Throwable th3) {
                    phd.k("MapPhotoUpdateSync", ofyVar3.o(), eazVar3, lvwVar4.c);
                    throw th3;
                }
            case 7:
                j8k j8kVar2 = (j8k) this.c;
                lvw lvwVar5 = (lvw) this.d;
                ofy ofyVar4 = lvwVar5.a;
                eaz eazVar4 = lvwVar5.b;
                ruw ruwVar4 = new ruw("syncDeviceToServer", lvwVar5.c);
                lvw lvwVar6 = new lvw(ofyVar4, eazVar4, ruwVar4);
                phd.r("syncDeviceToServer", ofyVar4.o(), eazVar4, ruwVar4);
                try {
                    try {
                        k8k.f(lvwVar6, new i8k(j8kVar2, b));
                        k8k.k(lvwVar6, new i8k(j8kVar2, b2));
                        ihnVar.a();
                    } catch (Throwable th4) {
                        phd.k("syncDeviceToServer", ofyVar4.o(), eazVar4, lvwVar6.c);
                        throw th4;
                    }
                    break;
                } catch (Exception e2) {
                    kvw kvwVar2 = lvwVar6.d;
                    k8k.f.getClass();
                    String str2 = ss4.o;
                    tfj.k(kvwVar2, "NoFile-MapPhotoUpdateSyncTask", "Error syncing to server", e2, null, null, 24);
                    ihnVar.b(e2);
                }
                Unit unit2 = Unit.a;
                phd.k("syncDeviceToServer", ofyVar4.o(), eazVar4, ruwVar4);
                return;
            case 14:
                ConnectivityManager connectivityManager = (ConnectivityManager) this.c;
                Resources resources = (Resources) this.d;
                synchronized (p0n.class) {
                    if (System.currentTimeMillis() - p0n.b < 30000) {
                        z = p0n.c;
                    } else {
                        hvp hvpVar = new hvp("NetworkUtil", "isServerRecentlyReachable");
                        if (p0n.e(connectivityManager)) {
                            InetAddress byName = null;
                            try {
                                String string = p0n.a;
                                if (string == null) {
                                    string = resources.getString(R.string.connectivity_check_host);
                                    p0n.a = string;
                                }
                                byName = InetAddress.getByName(string);
                                hvpVar.e("Address resolved");
                                break;
                            } catch (Exception unused) {
                            }
                            if (byName == null) {
                                p0n.c = false;
                                p0n.b = System.currentTimeMillis();
                                hvpVar.e("No IP address, server not reachable");
                            } else {
                                p0n.c = true;
                                p0n.b = System.currentTimeMillis();
                                hvpVar.e("IP address, server reachable");
                            }
                            hvpVar.a();
                            z = p0n.c;
                        } else {
                            p0n.c = false;
                            p0n.b = System.currentTimeMillis();
                            hvpVar.b("Fast fail, no connection");
                            z = p0n.c;
                        }
                    }
                }
                ihnVar.c(Boolean.valueOf(z));
                ihnVar.a();
                return;
            default:
                kqt kqtVar = (kqt) this.c;
                laz lazVar3 = (laz) this.d;
                lgt lgtVar = new lgt(kqtVar, ihnVar, (byte) 15);
                lqt lqtVar = mqt.g;
                ofy ofyVar5 = lazVar3.a;
                eaz eazVar5 = lazVar3.b;
                ruw ruwVar5 = new ruw("ReviewSync", lazVar3.c);
                lvw lvwVar7 = new lvw(ofyVar5, eazVar5, ruwVar5);
                phd.r("ReviewSync", ofyVar5.o(), eazVar5, ruwVar5);
                try {
                    lgtVar.invoke(lvwVar7);
                    phd.k("ReviewSync", ofyVar5.o(), eazVar5, ruwVar5);
                    return;
                } catch (Throwable th5) {
                    phd.k("ReviewSync", ofyVar5.o(), eazVar5, lvwVar7.c);
                    throw th5;
                }
        }
    }

    @Override // defpackage.g8w
    public boolean g() {
        w0r w0rVar = (w0r) this.c;
        ww2 ww2Var = (ww2) this.d;
        boolean z = w0rVar.q;
        if (z) {
            return z;
        }
        w0rVar.h();
        long jA = ww2.a(w0rVar.o, ww2Var.a);
        ww2Var.a = jA;
        boolean z2 = !w0rVar.g(w0rVar.n, jA + ww2Var.b);
        w0rVar.q = z2;
        return z2;
    }

    @Override // defpackage.qpk
    public int h(Object obj) {
        Context context = (Context) this.c;
        a aVar = (a) this.d;
        kpk kpkVar = (kpk) obj;
        String str = kpkVar.b;
        return ((str.equals(aVar.p) || str.equals(rpk.c(aVar))) && kpkVar.c(context, aVar, false) && kpkVar.d(aVar)) ? 1 : 0;
    }

    @Override // defpackage.kcg
    public void i(lcg lcgVar) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 15:
                ((kcg) obj).i((phm) obj2);
                break;
            default:
                ((kcg) obj).i((wfu) obj2);
                break;
        }
    }

    public ak3 j(u4u u4uVar) {
        iny inyVar = (iny) this.c;
        uf1 uf1Var = (uf1) this.d;
        eny enyVar = (eny) ((nqw) inyVar.a).getValue();
        if (enyVar == null) {
            return new ak3(0, 0, new ekx((byte) 26));
        }
        uf1 uf1VarC = iny.c(uf1Var, enyVar);
        if (uf1VarC == null) {
            return new ak3(0, 0, new ekx((byte) 25));
        }
        qug qugVarT = gn1.T(enyVar.j(uf1VarC.b, uf1VarC.c).e());
        return new ak3(qugVarT.g(), qugVarT.b(), new h0x(qugVarT, (byte) 10));
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        lj4 lj4Var = (lj4) this.c;
        LocationRequest locationRequest = (LocationRequest) this.d;
        exc.getClass();
        tfj.h(lj4Var.a.a(), "LogLocationSettingsUseCase", "Location settings check failed for " + locationRequest + ": " + exc.getMessage(), null, null, null, 28);
    }

    @Override // defpackage.bzq
    public void r(Preference preference) {
        String str = (String) this.c;
        uzq uzqVar = (uzq) this.d;
        y.a("AllTrailsSettingsFragment", str);
        uzqVar.u().invoke();
    }

    @Override // defpackage.dsy
    public void run() {
        npk npkVar = (npk) this.c;
        npkVar.D.set(npkVar.y((anc) this.d, npkVar.x, 0));
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((AtomicReference) obj).set(tw3Var);
                return "SurfaceRequest-surface-recreation(" + ((cux) obj2).hashCode() + ")";
            default:
                tpy tpyVar = (tpy) obj2;
                Surface surface = (Surface) obj;
                chj.D("TextureViewImpl", "Surface set on Preview.");
                tpyVar.h.a(surface, pg9.b(), new wtx(tw3Var, (byte) 2));
                return "provideSurface[request=" + tpyVar.h + " surface=" + surface + "]";
        }
    }

    @Override // com.mapbox.maps.QueryFeatureExtensionCallback
    public void run(Expected expected) {
        MapDisplayFragment.onMapClick$lambda$0$0$0((MapDisplayFragment) this.c, (QueriedRenderedFeature) this.d, expected);
    }
}
