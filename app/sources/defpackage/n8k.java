package defpackage;

import android.text.TextUtils;
import com.alltrails.alltrails.apiclient.EndpointUpdateMapMetadata;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.community.service.privacy.a;
import com.alltrails.alltrails.track.util.MapVerifier;
import com.alltrails.model.rpc.response.MapPhotoCollectionResponse;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.TileRegionCallback;
import com.mapbox.common.TileStore;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n8k implements uin, ifw, TileRegionCallback {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n8k(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        MapVerifier.onTrackUpdated$lambda$0((MapVerifier) this.d, (abz) this.e, this.c, qewVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.uin
    public void f(final ihn ihnVar) throws Throwable {
        HashMap map;
        yfl yflVar;
        qgn<MapPhotoCollectionResponse> qgnVarCreateMapPhoto;
        String str;
        ggz activity;
        byte b = this.b;
        int rating = 0;
        usk uskVarS = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                final t8k t8kVar = (t8k) obj2;
                final a8k a8kVar = (a8k) obj;
                s5k s5kVar = t8kVar.v;
                if (a8kVar == null || a8kVar.getTrailPhoto() == null) {
                    ihnVar.b(new FileNotFoundException("Invalid Map Photo"));
                } else {
                    Locale locale = Locale.US;
                    final hvp hvpVar = new hvp("MapPhotoWorker", d6e.i(a8kVar.getLocalId(), "createMapPhotoOnServer "));
                    s5kVar.a(hvpVar, a8kVar.getMapLocalId());
                    final long jO = t8kVar.s.O(a8kVar.getMapLocalId());
                    if (jO == -1 || jO == 0) {
                        long localId = a8kVar.getLocalId();
                        long mapLocalId = a8kVar.getMapLocalId();
                        StringBuilder sbP = fbu.p(localId, "Failed sending mapPhoto ", " - Map does not have a remote id: ");
                        sbP.append(mapLocalId);
                        hvpVar.b(sbP.toString());
                        s5kVar.c(hvpVar, a8kVar.getMapLocalId());
                        ihnVar.a();
                    } else {
                        File file = new File(a8kVar.getTrailPhoto().getLocalPath());
                        if (!file.exists()) {
                            s5kVar.c(hvpVar, a8kVar.getMapLocalId());
                            ihnVar.b(new FileNotFoundException(rr4.l("Map Photo not found at ", a8kVar.getTrailPhoto().getLocalPath())));
                        } else {
                            y.e("MapPhotoWorker", "has file: " + file + " of length " + file.length());
                            boolean z = (a8kVar.getLocation() == null || a8kVar.getLocation().getLat() == Double.MIN_VALUE || a8kVar.getLocation().getLng() == Double.MIN_VALUE) ? false : true;
                            ml6 ml6VarA = t8kVar.w.a(file, z ? Double.valueOf(a8kVar.getLocation().getLat()) : null, z ? Double.valueOf(a8kVar.getLocation().getLng()) : null);
                            final boolean z2 = ml6VarA instanceof pm5;
                            final File fileH = ml6VarA.H();
                            URI uri = fileH.toURI();
                            HashMap map2 = new HashMap();
                            if (!TextUtils.isEmpty(a8kVar.getTrailPhoto().getTitle())) {
                                x2j.E(LinkHeader.Parameters.Title, a8kVar.getTrailPhoto().getTitle(), map2);
                            }
                            String createdDate = a8kVar.getCreatedDate();
                            if (!TextUtils.isEmpty(createdDate)) {
                                x2j.E("taken_at", createdDate, map2);
                            }
                            if (z) {
                                x2j.E("latitude", String.valueOf(a8kVar.getLocation().getLat()), map2);
                                x2j.E("longitude", String.valueOf(a8kVar.getLocation().getLng()), map2);
                            }
                            String name = fileH.getName();
                            wxc wxcVar = t8kVar.u;
                            String string = uri.toString();
                            wxcVar.getClass();
                            String strH = wxc.h(string);
                            Pattern pattern = usk.e;
                            strH.getClass();
                            try {
                                uskVarS = eo1.s(strH);
                                break;
                            } catch (IllegalArgumentException unused) {
                            }
                            yfl yflVarZ = x9j.z(ContentType.Image.TYPE, name, t6t.create(uskVarS, fileH));
                            hvpVar.e("Uploading map photo: local id " + a8kVar.getLocalId());
                            IAllTrailsService iAllTrailsService = t8kVar.t;
                            final boolean z3 = this.c;
                            if (z3) {
                                qgnVarCreateMapPhoto = iAllTrailsService.createMapPhoto(jO, map2, yflVarZ, syx.a);
                                map = map2;
                                yflVar = yflVarZ;
                            } else {
                                map = map2;
                                yflVar = yflVarZ;
                                qgnVarCreateMapPhoto = iAllTrailsService.createMapPhoto(jO, map, yflVar);
                            }
                            ehn ehnVarW = qgnVarCreateMapPhoto.E(tvu.b).w(tvu.c);
                            final boolean z4 = z;
                            r96 r96Var = new r96() { // from class: o8k
                                @Override // defpackage.r96
                                public final void accept(Object obj3) {
                                    hvp hvpVar2;
                                    File file2 = fileH;
                                    MapPhotoCollectionResponse mapPhotoCollectionResponse = (MapPhotoCollectionResponse) obj3;
                                    t8k t8kVar2 = t8kVar;
                                    s5k s5kVar2 = t8kVar2.v;
                                    boolean zY = cn3.Y(mapPhotoCollectionResponse);
                                    hvp hvpVar3 = hvpVar;
                                    a8k a8kVar2 = a8kVar;
                                    ihn ihnVar2 = ihnVar;
                                    if (zY) {
                                        s5kVar2.c(hvpVar3, a8kVar2.getMapLocalId());
                                        hvpVar3.e("Error creating map photo");
                                        y.b("MapPhotoWorker", "Error creating map photo", new RuntimeException(cn3.T(mapPhotoCollectionResponse.getErrors())));
                                        ihnVar2.a();
                                        return;
                                    }
                                    if (mapPhotoCollectionResponse == null || mapPhotoCollectionResponse.getPhotos() == null || mapPhotoCollectionResponse.getPhotos().isEmpty()) {
                                        hvpVar2 = hvpVar3;
                                    } else {
                                        a8k a8kVar3 = mapPhotoCollectionResponse.getPhotos().get(0);
                                        a8kVar3.setMapLocalId(a8kVar2.getMapLocalId());
                                        a8kVar3.setMapRemoteId(jO);
                                        a8kVar3.setLocalId(a8kVar2.getLocalId());
                                        a8kVar3.getTrailPhoto().setLocalId(a8kVar2.getTrailPhoto().getLocalId());
                                        a8kVar3.getTrailPhoto().setLocalPath(a8kVar2.getTrailPhoto().getLocalPath());
                                        t8kVar2.x.u(a8kVar3.getRemoteId(), z4, z3, kbq.Map, rbo.MapWorker);
                                        Locale locale2 = Locale.US;
                                        long localId2 = a8kVar2.getLocalId();
                                        long remoteId = a8kVar3.getRemoteId();
                                        hvpVar2 = hvpVar3;
                                        long remoteId2 = a8kVar3.getTrailPhoto().getRemoteId();
                                        StringBuilder sbP2 = fbu.p(localId2, "Map photo uploaded: local id ", ", remoteid ");
                                        sbP2.append(remoteId);
                                        sbP2.append(", photoRemoteId ");
                                        sbP2.append(remoteId2);
                                        hvpVar2.e(sbP2.toString());
                                    }
                                    s5kVar2.c(hvpVar2, a8kVar2.getMapLocalId());
                                    if (mapPhotoCollectionResponse != null && mapPhotoCollectionResponse.getPhotos() != null) {
                                        Iterator<a8k> it = mapPhotoCollectionResponse.getPhotos().iterator();
                                        while (it.hasNext()) {
                                            new rew(new qoi(t8kVar2, it.next(), (byte) 8), (byte) 0).h(new r8k(ihnVar2, (byte) 0), cn1.g);
                                        }
                                    }
                                    if (z2) {
                                        try {
                                            file2.delete();
                                        } catch (Exception unused2) {
                                            WeakReference weakReference = y.a;
                                            y.c("MapPhotoWorker", "failed to delete image file", true);
                                        }
                                    }
                                    hvpVar2.a();
                                    ihnVar2.a();
                                }
                            };
                            final HashMap map3 = map;
                            final yfl yflVar2 = yflVar;
                            ehnVarW.b(new vnh(r96Var, new r96(hvpVar, a8kVar, jO, map3, yflVar2, z2, fileH, ihnVar) { // from class: p8k
                                public final /* synthetic */ hvp c;
                                public final /* synthetic */ a8k d;
                                public final /* synthetic */ long e;
                                public final /* synthetic */ yfl f;
                                public final /* synthetic */ boolean g;
                                public final /* synthetic */ File h;
                                public final /* synthetic */ ihn i;

                                {
                                    this.f = yflVar2;
                                    this.g = z2;
                                    this.h = fileH;
                                    this.i = ihnVar;
                                }

                                @Override // defpackage.r96
                                public final void accept(Object obj3) {
                                    long j = this.e;
                                    yfl yflVar3 = this.f;
                                    File file2 = this.h;
                                    s5k s5kVar2 = this.b.v;
                                    a8k a8kVar2 = this.d;
                                    long mapLocalId2 = a8kVar2.getMapLocalId();
                                    hvp hvpVar2 = this.c;
                                    s5kVar2.c(hvpVar2, mapLocalId2);
                                    y.b("MapPhotoWorker", "Error creating photo", (Throwable) obj3);
                                    try {
                                        ect ectVar = gct.c;
                                        k8j location = a8kVar2.getLocation();
                                        Double dValueOf = location != null ? Double.valueOf(location.getLat()) : null;
                                        k8j location2 = a8kVar2.getLocation();
                                        Double dValueOf2 = location2 != null ? Double.valueOf(location2.getLng()) : null;
                                        y.e("MapPhotoWorker", "Map photo creation failed debug info - mapRemoteId: " + j + ", lat: " + dValueOf + ", lng: " + dValueOf2 + ", imagePart size: " + yflVar3.b.contentLength());
                                        Unit unit = Unit.a;
                                    } catch (Throwable unused2) {
                                        ect ectVar2 = gct.c;
                                    }
                                    if (this.g) {
                                        try {
                                            file2.delete();
                                        } catch (Exception unused3) {
                                            y.c("MapPhotoWorker", "failed to delete image file", true);
                                        }
                                    }
                                    hvpVar2.b("Error creating photo");
                                    this.i.a();
                                }
                            }, cn1.e));
                        }
                    }
                }
                break;
            default:
                b40 b40Var = (b40) obj2;
                sfk sfkVar = (sfk) obj;
                hvp hvpVar2 = new hvp("MapWorker", d6e.i(b40Var.getLocalId(), "updateMapToServer "));
                sfkVar.z.a(hvpVar2, b40Var.getLocalId());
                tfj tfjVar = sfkVar.F;
                long remoteId = b40Var.getRemoteId();
                long localId2 = b40Var.getLocalId();
                StringBuilder sbP2 = fbu.p(remoteId, "Map Update: remoteId ", " mapLocalId ");
                sbP2.append(localId2);
                tfj.c(tfjVar, "MapWorker", sbP2.toString(), null, 12);
                long trailId = b40Var.getTrailId();
                v2y v2yVarB = myh.b(new efk(b40Var));
                if (b40Var.getRating() != 0) {
                    rating = b40Var.getRating();
                } else {
                    abz abzVar = (abz) v2yVarB.getValue();
                    if (abzVar != null) {
                        rating = abzVar.getRating();
                    }
                }
                ggz activity2 = b40Var.getActivity();
                if (activity2 == null || (uid = activity2.getUid()) == null) {
                    abz abzVar2 = (abz) v2yVarB.getValue();
                    if (abzVar2 == null || (activity = abzVar2.getActivity()) == null) {
                        str = null;
                    } else {
                        String uid = activity.getUid();
                        str = uid;
                    }
                } else {
                    str = uid;
                }
                a privacyLevel = b40Var.getPrivacyLevel();
                String strA = privacyLevel != null ? l7r.a(privacyLevel) : null;
                String name2 = b40Var.getName();
                String strP0 = name2 != null ? sfk.p0(name2) : null;
                String description = b40Var.getDescription();
                String strP1 = description != null ? sfk.p0(description) : null;
                Long l = (Long) gn1.U(h.b, new lfk(sfkVar, b40Var, objArr2 == true ? 1 : 0, (byte) 4));
                if (l != null) {
                    gn1.V(new lfk(sfkVar, b40Var, objArr == true ? 1 : 0, (byte) 3));
                }
                EndpointUpdateMapMetadata.MapUpdateRequest mapUpdateRequest = new EndpointUpdateMapMetadata.MapUpdateRequest(strP0, strP1, Long.valueOf(trailId), String.valueOf(rating), str, "deep", b40Var.getReviewComment(), b40Var.getObstacleUids(), b40Var.getRatingReasonUids(), b40Var.getTrailInfoUids(), b40Var.getDifficulty(), strA, l);
                IAllTrailsService iAllTrailsService2 = sfkVar.u;
                (this.c ? iAllTrailsService2.updateMapMetadata(b40Var.getRemoteId(), mapUpdateRequest, syx.a) : iAllTrailsService2.updateMapMetadata(b40Var.getRemoteId(), mapUpdateRequest)).E(tvu.b).w(tvu.c).b(new vnh(new moi(new ai((Object) sfkVar, (Object) hvpVar2, (Object) b40Var, (Object) ihnVar, (byte) 26), (byte) 19), new moi(new nw1(sfkVar, mapUpdateRequest, strA, ihnVar, hvpVar2, b40Var, (byte) 7), (byte) 20), cn1.e));
                break;
        }
    }

    @Override // com.mapbox.common.TileRegionCallback
    public void run(Expected expected) {
        rb20 rb20Var = (rb20) this.d;
        ogk ogkVar = (ogk) this.e;
        expected.getClass();
        boolean zIsError = expected.isError();
        boolean z = this.c;
        if (zIsError) {
            tfj.k(rb20Var.d.a(), "V11OfflineManagerBehavior", "failed to purge " + ogkVar + " because of error: " + expected.getError(), null, null, null, 28);
        } else {
            if (z) {
                rb20Var.c.invoke(ogkVar, dn9.a);
            }
            tfj.i(rb20Var.d.a(), "V11OfflineManagerBehavior", "successfully purged " + ogkVar, null, 12);
        }
        if (z) {
            rb20Var.a.b(ogkVar.b, null, true);
        }
        ((TileStore) rb20Var.i.getValue()).clearAmbientCache(new w920(rb20Var));
    }
}
