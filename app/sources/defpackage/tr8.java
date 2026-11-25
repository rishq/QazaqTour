package defpackage;

import android.text.TextUtils;
import com.qazaqtour.qazaqtour.apiclient.EndpointReviewTrail;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.model.rpc.response.ReviewCollectionResponse;
import com.qazaqtour.model.rpc.response.TrailPhotoCollectionResponse;
import com.qazaqtour.model.rpc.response.UserListCollectionResponse;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tr8 implements as8, uin, ifw {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tr8(ds8 ds8Var, yr8 yr8Var, boolean z, int[] iArr) {
        this.b = (byte) 0;
        this.d = ds8Var;
        this.e = yr8Var;
        this.c = z;
        this.f = iArr;
    }

    @Override // defpackage.as8
    public cqs b(int i, gbz gbzVar, int[] iArr) {
        ds8 ds8Var = (ds8) this.d;
        yr8 yr8Var = (yr8) this.e;
        int[] iArr2 = (int[]) this.f;
        ds8Var.getClass();
        sr8 sr8Var = new sr8(ds8Var, yr8Var);
        int i2 = iArr2[i];
        nfg nfgVarS = sfg.s();
        for (int i3 = 0; i3 < gbzVar.a; i3++) {
            nfgVarS.b(new ur8(i, gbzVar, i3, yr8Var, iArr[i3], this.c, sr8Var, i2));
        }
        return nfgVarS.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [qew] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    @Override // defpackage.ifw
    public void c(qew qewVar) throws Throwable {
        String uid;
        ast astVar = (ast) this.d;
        fet fetVar = (fet) this.e;
        hvp hvpVar = (hvp) this.f;
        boolean z = this.c;
        hvp hvpVar2 = hvpVar == null ? new hvp("ReviewWorker", "uploadReviewToServer") : hvpVar;
        ggz activity = fetVar.getActivity();
        String str = (activity == null || (uid = activity.getUid()) == null) ? "" : uid;
        List<ggz> obstacles = fetVar.getObstacles();
        obstacles.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = obstacles.iterator();
        while (it.hasNext()) {
            String uid2 = ((ggz) it.next()).getUid();
            if (uid2 != null) {
                arrayList.add(uid2);
            }
        }
        List<iyr> ratingAttributes = fetVar.getRatingAttributes();
        ratingAttributes.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ratingAttributes.iterator();
        while (it2.hasNext()) {
            String str2 = ((iyr) it2.next()).a;
            if (str2 != null) {
                arrayList2.add(str2);
            }
        }
        List<rnp> infoAttributes = fetVar.getInfoAttributes();
        infoAttributes.getClass();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = infoAttributes.iterator();
        while (it3.hasNext()) {
            String str3 = ((rnp) it3.next()).a;
            if (str3 != null) {
                arrayList3.add(str3);
            }
        }
        int rating = fetVar.getRating();
        String comment = fetVar.getComment();
        i2l metadata = fetVar.getMetadata();
        ?? r6 = 0;
        r6 = 0;
        r6 = 0;
        EndpointReviewTrail.ReviewRequest reviewRequest = new EndpointReviewTrail.ReviewRequest(rating, str, comment, arrayList, metadata != null ? metadata.getCreatedAt() : null, arrayList2, arrayList3, Integer.valueOf(fetVar.getDifficulty()), fetVar.getDifficultyReasonUids());
        hvpVar2.e("Uploading new review to server");
        long trailId = fetVar.getTrailId();
        IQazaqTourService iQazaqTourService = astVar.t;
        qgn<ReviewCollectionResponse> qgnVarReviewTrail = z ? iQazaqTourService.reviewTrail(trailId, reviewRequest, syx.a) : iQazaqTourService.reviewTrail(trailId, reviewRequest);
        bis bisVar = new bis(new f9s(trailId, HttpConstants.CR), (byte) 10);
        qgnVarReviewTrail.getClass();
        ReviewCollectionResponse reviewCollectionResponse = (ReviewCollectionResponse) new qin(qgnVarReviewTrail, bisVar, (byte) 2).d();
        if (reviewCollectionResponse != ReviewCollectionResponse.INSTANCE.getNONE() && reviewCollectionResponse.getReviews() != null && reviewCollectionResponse.getReviews().size() == 1) {
            fet fetVar2 = reviewCollectionResponse.getReviews().get(0);
            hvpVar2.e("Server response contained review");
            tmk tmkVarN = zti.N(astVar.v, new wrt(astVar, fetVar2.getRemoteId(), r6, (byte) 1));
            fet fetVar3 = fet.NONE;
            cn1.d0(fetVar3, "defaultValue is null");
            ff3 ff3Var = new ff3(1);
            tmkVarN.c(ff3Var);
            if (ff3Var.getCount() != 0) {
                try {
                    ff3Var.await();
                } catch (InterruptedException e) {
                    ff3Var.e = true;
                    cj9 cj9Var = ff3Var.d;
                    if (cj9Var != null) {
                        cj9Var.dispose();
                    }
                    throw jza.d(e);
                }
            }
            Throwable th = ff3Var.c;
            if (th != null) {
                throw jza.d(th);
            }
            Object obj = ff3Var.b;
            if (obj == null) {
                obj = fetVar3;
            }
            fet fetVar4 = (fet) obj;
            if (fetVar4.equals(fetVar3)) {
                hvpVar2.e("No existing review for remote id " + fetVar2.getRemoteId() + " found - updating review");
                fetVar2.setLocalId(fetVar.getLocalId());
                r6 = (fet) astVar.c0(fetVar2).d();
            } else {
                long remoteId = fetVar2.getRemoteId();
                long localId = fetVar4.getLocalId();
                long localId2 = fetVar.getLocalId();
                StringBuilder sbP = fbu.p(remoteId, "Server returned remote id ", " which was already on record ");
                sbP.append(localId);
                sbP.append("- deleting review ");
                sbP.append(localId2);
                hvpVar2.e(sbP.toString());
                fetVar2.setLocalId(fetVar4.getLocalId());
                jq6.o0(astVar.c0(fetVar2), szr.w("ReviewWorker"));
                jq6.n0(astVar.a0(fetVar.getLocalId()));
                r6 = fetVar4;
            }
        }
        if (hvpVar == null) {
            hvpVar2.b("");
            Unit unit = Unit.a;
        }
        if (r6 == 0) {
            throw new Throwable("could not update review, invalid or no response");
        }
        qewVar.b(r6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.uin
    public void f(final ihn ihnVar) throws Throwable {
        usk uskVarS;
        qgn<TrailPhotoCollectionResponse> qgnVarCreateTrailPhoto;
        byte b = this.b;
        byte b2 = 1;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 1:
                List list = (List) obj3;
                jpi jpiVar = (jpi) obj2;
                IQazaqTourService.IdArrayRequest idArrayRequest = (IQazaqTourService.IdArrayRequest) obj;
                hvp hvpVar = new hvp("ListWorker", d6e.h(list.size(), "retrieveCurrentUserListsByRemoteId - ", " lists"));
                hvpVar.e("List remote ids to retrieve: " + list);
                IQazaqTourService iQazaqTourService = jpiVar.t;
                qin qinVar = new qin((this.c ? iQazaqTourService.getLists(idArrayRequest, syx.a) : iQazaqTourService.getLists(idArrayRequest)).E(jpiVar.x).w(jpiVar.y), new qni(new w94(list, (byte) 4), (byte) 17), (byte) 2);
                UserListCollectionResponse userListCollectionResponse = UserListCollectionResponse.NONE;
                cn1.d0(userListCollectionResponse, "defaultItem is null");
                cn1.k0(new shn(qinVar, qgn.u(userListCollectionResponse), b2), new pni(ihnVar, (byte) 3), null, new ai((Object) hvpVar, (Object) list, (Object) jpiVar, (Object) ihnVar, (byte) 23), 2);
                break;
            default:
                final oe00 oe00Var = (oe00) obj3;
                final pd00 pd00Var = (pd00) obj2;
                Long l = (Long) obj;
                File file = new File(pd00Var.getLocalPath());
                if (!file.exists()) {
                    ihnVar.b(new FileNotFoundException(rr4.l("Trail Photo not found at ", pd00Var.getLocalPath())));
                } else {
                    long trailRemoteId = pd00Var.getTrailRemoteId();
                    if (trailRemoteId == 0 && l.longValue() != 0) {
                        trailRemoteId = l.longValue();
                    }
                    long j = trailRemoteId;
                    final boolean z = (pd00Var.getLocation() == null || pd00Var.getLocation().getLat() == Double.MIN_VALUE || pd00Var.getLocation().getLng() == Double.MIN_VALUE) ? (byte) 0 : (byte) 1;
                    ml6 ml6VarA = oe00Var.x.a(file, z != 0 ? Double.valueOf(pd00Var.getLocation().getLat()) : null, z != 0 ? Double.valueOf(pd00Var.getLocation().getLng()) : null);
                    final boolean z2 = ml6VarA instanceof pm5;
                    final File fileH = ml6VarA.H();
                    URI uri = fileH.toURI();
                    HashMap map = new HashMap();
                    if (pd00Var.getMetadata() != null && pd00Var.getMetadata().getCreatedAt() != null) {
                        x2j.E("taken_at", pd00Var.getMetadata().getCreatedAt(), map);
                    }
                    if (!TextUtils.isEmpty(pd00Var.getTitle())) {
                        x2j.E(LinkHeader.Parameters.Title, pd00Var.getTitle(), map);
                    }
                    if (z != 0) {
                        x2j.E("latitude", String.valueOf(pd00Var.getLocation().getLat()), map);
                        x2j.E("longitude", String.valueOf(pd00Var.getLocation().getLng()), map);
                    }
                    String name = fileH.getName();
                    wxc wxcVar = oe00Var.v;
                    String string = uri.toString();
                    wxcVar.getClass();
                    String strH = wxc.h(string);
                    Pattern pattern = usk.e;
                    strH.getClass();
                    try {
                        uskVarS = eo1.s(strH);
                    } catch (IllegalArgumentException unused) {
                        uskVarS = null;
                    }
                    yfl yflVarZ = x9j.z(ContentType.Image.TYPE, name, t6t.create(uskVarS, fileH));
                    y.e("TrailPhotoWorker", String.format("Uploading trail photo for trail %d: local id %d", Long.valueOf(j), Long.valueOf(pd00Var.getLocalId())));
                    bf00 bf00Var = oe00Var.t;
                    final boolean z3 = this.c;
                    if (z3) {
                        bf00Var.getClass();
                        qgnVarCreateTrailPhoto = bf00Var.a.createTrailPhoto(j, map, yflVarZ, syx.a);
                    } else {
                        bf00Var.getClass();
                        qgnVarCreateTrailPhoto = bf00Var.a.createTrailPhoto(j, map, yflVarZ);
                    }
                    qgnVarCreateTrailPhoto.E(tvu.b).w(tvu.c).b(new vnh(new r96() { // from class: ne00
                        @Override // defpackage.r96
                        public final void accept(Object obj4) {
                            File file2 = fileH;
                            TrailPhotoCollectionResponse trailPhotoCollectionResponse = (TrailPhotoCollectionResponse) obj4;
                            boolean zY = cn3.Y(trailPhotoCollectionResponse);
                            ihn ihnVar2 = ihnVar;
                            if (zY) {
                                y.b("TrailPhotoWorker", "Error creating trail photo", new RuntimeException(cn3.T(trailPhotoCollectionResponse.getErrors())));
                                ihnVar2.a();
                                return;
                            }
                            oe00 oe00Var2 = oe00Var;
                            if (trailPhotoCollectionResponse != null && trailPhotoCollectionResponse.getPhotos() != null && !trailPhotoCollectionResponse.getPhotos().isEmpty()) {
                                pd00 pd00Var2 = trailPhotoCollectionResponse.getPhotos().get(0);
                                pd00 pd00Var3 = pd00Var;
                                pd00Var2.setLocalId(pd00Var3.getLocalId());
                                pd00Var2.setLocalPath(pd00Var3.getLocalPath());
                                oe00Var2.y.u(pd00Var2.getRemoteId(), z, z3, kbq.Trail, rbo.TrailWorker);
                                y.e("TrailPhotoWorker", String.format("Trail photo uploaded: local id %d, remoteid %d", Long.valueOf(pd00Var3.getLocalId()), Long.valueOf(pd00Var2.getRemoteId())));
                            }
                            ArrayList arrayListA = oe00Var2.w.a(trailPhotoCollectionResponse);
                            if (!arrayListA.isEmpty()) {
                                ihnVar2.c((pd00) arrayListA.get(0));
                            }
                            if (z2) {
                                try {
                                    file2.delete();
                                } catch (Exception unused2) {
                                    WeakReference weakReference = y.a;
                                    y.c("TrailPhotoWorker", "failed to delete image file", true);
                                }
                            }
                            ihnVar2.a();
                        }
                    }, new r8k(ihnVar, (byte) 2), cn1.e));
                }
                break;
        }
    }

    public /* synthetic */ tr8(jal jalVar, Serializable serializable, Object obj, boolean z, byte b) {
        this.b = b;
        this.d = jalVar;
        this.e = serializable;
        this.f = obj;
        this.c = z;
    }

    public /* synthetic */ tr8(List list, boolean z, jpi jpiVar, IQazaqTourService.IdArrayRequest idArrayRequest) {
        this.b = (byte) 1;
        this.d = list;
        this.c = z;
        this.e = jpiVar;
        this.f = idArrayRequest;
    }
}
