package defpackage;

import com.qazaqtour.qazaqtour.apiclient.EndpointRetrieveTrailSharableLink;
import com.qazaqtour.qazaqtour.apiclient.EndpointUpdateMapProfilePhoto;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.model.rpc.response.SyncStatusResponse;
import java.util.Arrays;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q8k implements pe5, uin, ifw {
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q8k(long j, long j2, p5w p5wVar, String str) {
        this.b = j;
        this.c = j2;
        this.d = p5wVar;
        this.e = str;
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        p5w p5wVar = (p5w) this.d;
        String str = (String) this.e;
        long j = this.b;
        Long lValueOf = Long.valueOf(j);
        long j2 = this.c;
        y.e("SharingWorker", String.format("Retrieving shareable links for trail %d photo %d", Arrays.copyOf(new Object[]{lValueOf, Long.valueOf(j2)}, 2)));
        cn1.k0(p5wVar.n.retrieveTrailSharableLink(j, new EndpointRetrieveTrailSharableLink.ShareableLinkRequest(j2, str)).E(tvu.b).w(tvu.c), new yoi(qewVar, (byte) 1), null, new l5w(j, j2, qewVar, (byte) 0), 2);
    }

    @Override // defpackage.pe5
    public void d(final ee5 ee5Var) {
        final t8k t8kVar = (t8k) this.d;
        final b40 b40Var = (b40) this.e;
        long remoteId = b40Var.getRemoteId();
        final long j = this.b;
        if (remoteId != 0) {
            IQazaqTourService iQazaqTourService = t8kVar.t;
            long remoteId2 = b40Var.getRemoteId();
            final long j2 = this.c;
            iQazaqTourService.updateMapProfilePhoto(remoteId2, new EndpointUpdateMapProfilePhoto.ProfilePhotoBody(j2)).E(tvu.b).w(tvu.c).b(new vnh(new r96() { // from class: s8k
                @Override // defpackage.r96
                public final void accept(Object obj) {
                    kbt kbtVar = ((lbt) obj).a;
                    int i = kbtVar.e;
                    boolean zB = kbtVar.b();
                    b40 b40Var2 = b40Var;
                    ee5 ee5Var2 = ee5Var;
                    if (zB) {
                        b40Var2.setLocalId(j);
                        b40Var2.setProfilePhotoId(j2);
                        v78 v78Var = t8kVar.s;
                        ekk ekkVarE = c88.e(b40Var2, v78Var.B);
                        v78Var.F(b40Var2, ekkVarE);
                        v78Var.p.i(ekkVarE);
                        ee5Var2.a();
                        return;
                    }
                    y.c("MapPhotoWorker", "Error setting profile photo for map " + b40Var2.getRemoteId() + " - HTTP " + i, true);
                    ee5Var2.onError(new IllegalStateException("Unable to set profile photo for map " + b40Var2.getRemoteId() + " - HTTP " + i));
                }
            }, new moi(ee5Var, (byte) 11), cn1.e));
            return;
        }
        y.h("MapPhotoWorker", "Not setting profile photo - map " + j + " has not been uploaded yet");
        ee5Var.onError(new IllegalStateException(d6e.j(j, "Cannot set profile photo before map ", " has been uploaded")));
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        kqt kqtVar = (kqt) this.d;
        lvw lvwVar = (lvw) this.e;
        kvw kvwVar = lvwVar.d;
        mqt.g.getClass();
        String str = lqt.b;
        long j = this.b;
        tfj.i(kvwVar, str, d6e.i(j, "syncServerToDevice - from timestamp "), null, 12);
        hyx hyxVar = kqtVar.n;
        ehn ehnVarW = ((iyx) hyxVar).a.syncReviews(hyg.d(j, TimeZone.getTimeZone("UTC")), syx.a).E(tvu.b).w(tvu.c);
        long j2 = this.c;
        cn1.h0(new qin(ehnVarW, new bis(new ua5((Object) kqtVar, j2, j, (byte) 3), (byte) 8), (byte) 1).r(SyncStatusResponse.NONE), new m79(1, ihnVar, vhn.class, "onError", "onError(Ljava/lang/Throwable;)V", 0, (byte) 3), new jqt(kqtVar, lvwVar, ihnVar, j2));
    }

    public /* synthetic */ q8k(Object obj, Object obj2, long j, long j2) {
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
