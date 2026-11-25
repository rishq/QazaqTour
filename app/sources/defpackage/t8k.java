package defpackage;

import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t8k extends jal {
    public final v78 s;
    public final IQazaqTourService t;
    public final wxc u;
    public final s5k v;
    public final za30 w;
    public final zdk x;

    public t8k(v78 v78Var, IQazaqTourService iQazaqTourService, wxc wxcVar, s5k s5kVar, za30 za30Var, zdk zdkVar) {
        this.s = v78Var;
        this.t = iQazaqTourService;
        this.u = wxcVar;
        this.v = s5kVar;
        this.w = za30Var;
        this.x = zdkVar;
    }

    public final de5 a0(long j) {
        y.a("MapPhotoWorker", "markMapPhotoForDeletion: mapPhotoLocalId " + j);
        return new de5(new m8k(this, j, (byte) 1), (byte) 1);
    }
}
