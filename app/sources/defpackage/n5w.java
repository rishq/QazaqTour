package defpackage;

import com.qazaqtour.qazaqtour.apiclient.EndpointRetrieveMapSharableLink;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n5w implements ifw, uin {
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ szr d;

    public /* synthetic */ n5w(long j, long j2, p5w p5wVar) {
        this.b = j;
        this.c = j2;
        this.d = p5wVar;
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        p5w p5wVar = (p5w) this.d;
        long j = this.b;
        Long lValueOf = Long.valueOf(j);
        long j2 = this.c;
        y.e("SharingWorker", String.format("Retrieving shareable links for map %d photo %d", Arrays.copyOf(new Object[]{lValueOf, Long.valueOf(j2)}, 2)));
        cn1.k0(p5wVar.n.retrieveMapSharableLink(j, new EndpointRetrieveMapSharableLink.ShareableLinkRequest(j2, null)).E(tvu.b).w(tvu.c), new x32(p5wVar, j, qewVar, (byte) 18), null, new l5w(j, j2, qewVar, (byte) 1), 2);
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        v78 v78Var = ((nyx) this.d).n;
        long j = this.b;
        long j2 = this.c;
        v78Var.Q(j, j2, "user_photos");
        ihnVar.c(Long.valueOf(j2));
        ihnVar.a();
    }

    public /* synthetic */ n5w(nyx nyxVar, long j, long j2) {
        this.d = nyxVar;
        this.b = j;
        this.c = j2;
    }
}
