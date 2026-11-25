package defpackage;

import com.qazaqtour.qazaqtour.apiclient.EndpointGetMaps;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gfk implements uin, q96 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gfk(kt9 kt9Var, yzi yziVar, jqk jqkVar, IOException iOException, boolean z) {
        this.c = kt9Var;
        this.d = yziVar;
        this.e = jqkVar;
        this.f = iOException;
        this.b = z;
    }

    @Override // defpackage.q96
    public void accept(Object obj) {
        kt9 kt9Var = (kt9) this.c;
        ((erk) obj).d(kt9Var.a, kt9Var.b, (yzi) this.d, (jqk) this.e, (IOException) this.f, this.b);
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        sfk sfkVar = (sfk) this.c;
        EndpointGetMaps.IdArrayDeepRequest idArrayDeepRequest = (EndpointGetMaps.IdArrayDeepRequest) this.d;
        hvp hvpVar = (hvp) this.e;
        List list = (List) this.f;
        IQazaqTourService iQazaqTourService = sfkVar.u;
        cn1.h0((this.b ? iQazaqTourService.getMaps(idArrayDeepRequest, syx.a) : iQazaqTourService.getMaps(idArrayDeepRequest)).E(tvu.b).w(tvu.c).r(MapCollectionResponse.NONE), new wm2(ihnVar, hvpVar, (byte) 4), new ai((Object) sfkVar, (Object) list, (Object) hvpVar, (Object) ihnVar, (byte) 28));
    }

    public /* synthetic */ gfk(boolean z, sfk sfkVar, EndpointGetMaps.IdArrayDeepRequest idArrayDeepRequest, hvp hvpVar, List list) {
        this.b = z;
        this.c = sfkVar;
        this.d = idArrayDeepRequest;
        this.e = hvpVar;
        this.f = list;
    }
}
