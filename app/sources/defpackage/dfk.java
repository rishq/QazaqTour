package defpackage;

import com.alltrails.alltrails.apiclient.EndpointCreateDiagnosticsData;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dfk implements Function1 {
    public final /* synthetic */ sfk b;
    public final /* synthetic */ ihn c;
    public final /* synthetic */ hvp d;
    public final /* synthetic */ long e;
    public final /* synthetic */ b40 f;
    public final /* synthetic */ b40 g;

    public /* synthetic */ dfk(sfk sfkVar, ihn ihnVar, hvp hvpVar, long j, b40 b40Var, b40 b40Var2) {
        this.b = sfkVar;
        this.c = ihnVar;
        this.d = hvpVar;
        this.e = j;
        this.f = b40Var;
        this.g = b40Var2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x017c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0181  */
    /* JADX WARN: Code duplicated, block: B:34:0x0184  */
    /* JADX WARN: Code duplicated, block: B:36:0x018c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0197  */
    /* JADX WARN: Code duplicated, block: B:48:0x01f2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r37v3 */
    /* JADX WARN: Type inference failed for: r4v10, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, yo6] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [x9i] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.Set, kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, yo6] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        sfk sfkVar;
        long j;
        s5k s5kVar;
        String str;
        ihn ihnVar;
        b40 b40Var;
        boolean z;
        sfk sfkVar2;
        boolean z2;
        int i;
        String str2;
        ?? r8;
        b40 b40Var2;
        abz abzVar;
        ?? lineTimedGeoStats;
        ?? ValueOf;
        Double elevationGain;
        kci lineTimedGeoStats2;
        sfk sfkVar3 = this.b;
        s5k s5kVar2 = sfkVar3.z;
        to6 to6Var = sfkVar3.C;
        tfj tfjVar = sfkVar3.F;
        MapCollectionResponse mapCollectionResponse = (MapCollectionResponse) obj;
        boolean zY = cn3.Y(mapCollectionResponse);
        ihn ihnVar2 = this.c;
        hvp hvpVar = this.d;
        long j2 = this.e;
        if (zY) {
            tfj.k(sfkVar3.F, "MapWorker", "Error creating map", new RuntimeException(cn3.T(mapCollectionResponse.getErrors())), null, null, 24);
            ihnVar2.a();
            s5kVar2.c(hvpVar, j2);
            hvpVar.b("");
        } else {
            List<b40> maps = mapCollectionResponse.getMaps();
            b40 b40Var3 = this.f;
            if (maps == null || !(!maps.isEmpty())) {
                sfkVar = sfkVar3;
                j = j2;
                s5kVar = s5kVar2;
                mapCollectionResponse = mapCollectionResponse;
                str = "";
                ihnVar = ihnVar2;
                b40Var = b40Var3;
                hvpVar = hvpVar;
                z = false;
                tfj.c(tfjVar, "MapWorker", d6e.j(b40Var.getLocalId(), "Map Creation: create localid ", " returned no map but no errors"), null, 12);
            } else {
                List<b40> maps2 = mapCollectionResponse.getMaps();
                maps2.getClass();
                b40 b40Var4 = (b40) CollectionsKt.firstOrNull(maps2);
                if (b40Var4 != null) {
                    long localId = b40Var3.getLocalId();
                    s5kVar = s5kVar2;
                    long remoteId = b40Var4.getRemoteId();
                    String slug = b40Var4.getSlug();
                    cck mapSummaryStats = b40Var4.getMapSummaryStats();
                    List<r9k> ratingAttributes = b40Var4.getRatingAttributes();
                    str = "";
                    StringBuilder sbP = fbu.p(localId, "Map Creation: create local id ", " returned map remote id: ");
                    jg3.j(remoteId, ", slug: ", slug, sbP);
                    sbP.append(", stats: ");
                    sbP.append(mapSummaryStats);
                    sbP.append(", ratingAttributes: ");
                    sbP.append(ratingAttributes);
                    tfj.c(tfjVar, "MapWorker", sbP.toString(), null, 12);
                    if (szj.isActivity(b40Var4)) {
                        abz abzVar2 = (abz) CollectionsKt.firstOrNull(b40Var3.getTracks());
                        lqc lqcVar = (abzVar2 == null || (lineTimedGeoStats2 = abzVar2.getLineTimedGeoStats()) == null) ? null : new lqc(new n3l(lineTimedGeoStats2.getElevationGain()).c());
                        cck mapSummaryStats2 = b40Var4.getMapSummaryStats();
                        lqc lqcVar2 = (mapSummaryStats2 == null || (elevationGain = mapSummaryStats2.getElevationGain()) == null) ? null : new lqc(new n3l(elevationGain.doubleValue()).c());
                        tfj.i(tfjVar, "MapWorker", rr4.l("Server confirmed map with ", b40Var4.getDataUid()), null, 12);
                        mapCollectionResponse = mapCollectionResponse;
                        b40Var3 = b40Var3;
                        r8 = 0;
                        sfkVar2 = sfkVar3;
                        j = j2;
                        i = 3;
                        str2 = "MapWorker";
                        z = false;
                        ln1.f0(to6Var, null, null, new zx5(sfkVar2, b40Var4, lqcVar2, lqcVar, null, (byte) 12), 3);
                    } else {
                        sfkVar2 = sfkVar3;
                        j = j2;
                        z2 = false;
                        i = 3;
                        str2 = "MapWorker";
                    }
                    b40Var2 = mapCollectionResponse.getMaps().get(z ? 1 : 0);
                    b40Var2.setLocalId(b40Var3.getLocalId());
                    b40Var = b40Var3;
                    ln1.f0(to6Var, r8, r8, new lfk(sfkVar2, b40Var, r8, z ? (byte) 1 : (byte) 0), i);
                    b40 b40Var5 = this.g;
                    abzVar = (abz) CollectionsKt.firstOrNull(b40Var5.getTracks());
                    if (abzVar != null) {
                        lineTimedGeoStats = abzVar.getLineTimedGeoStats();
                    } else {
                        lineTimedGeoStats = r8;
                    }
                    if (lineTimedGeoStats != 0) {
                        if (lineTimedGeoStats.getElevationGainLegacy() > 0) {
                            ValueOf = Long.valueOf(lineTimedGeoStats.getElevationGainLegacy());
                        } else {
                            ValueOf = r8;
                        }
                        String str3 = sfkVar2.y.a;
                        str3.getClass();
                        EndpointCreateDiagnosticsData.DiagnosticsRequest diagnosticsRequest = new EndpointCreateDiagnosticsData.DiagnosticsRequest(new EndpointCreateDiagnosticsData.DiagnosticsDataRequest(str3, lineTimedGeoStats.getDistanceTotal(), lineTimedGeoStats.getElevationGain(), ValueOf));
                        try {
                            ihnVar = ihnVar2;
                            try {
                                tfj.c(tfjVar, str2, "Sent map diagnostics - " + ((lbt) sfkVar2.u.createDiagnosticsData(b40Var2.getRemoteId(), diagnosticsRequest).d()), r8, 12);
                            } catch (Throwable th) {
                                th = th;
                                tfj.k(sfkVar2.F, "MapWorker", "Error sending map diagnostics", th, null, null, 24);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            ihnVar = ihnVar2;
                        }
                    } else {
                        ihnVar = ihnVar2;
                    }
                    sfk sfkVar4 = sfkVar2;
                    ?? r4 = r8;
                    sfkVar = sfkVar4;
                    ln1.f0(to6Var, r4, r4, new n0j(sfkVar4, b40Var2, b40Var5, r4, (byte) 14), 3);
                } else {
                    sfkVar2 = sfkVar3;
                    j = j2;
                    s5kVar = s5kVar2;
                    str = "";
                    z2 = false;
                    i = 3;
                    str2 = "MapWorker";
                }
                z = false;
                r8 = z2;
                b40Var2 = mapCollectionResponse.getMaps().get(z ? 1 : 0);
                b40Var2.setLocalId(b40Var3.getLocalId());
                b40Var = b40Var3;
                ln1.f0(to6Var, r8, r8, new lfk(sfkVar2, b40Var, r8, z ? (byte) 1 : (byte) 0), i);
                b40 b40Var6 = this.g;
                abzVar = (abz) CollectionsKt.firstOrNull(b40Var6.getTracks());
                if (abzVar != null) {
                    lineTimedGeoStats = abzVar.getLineTimedGeoStats();
                } else {
                    lineTimedGeoStats = r8;
                }
                if (lineTimedGeoStats != 0) {
                    if (lineTimedGeoStats.getElevationGainLegacy() > 0) {
                        ValueOf = Long.valueOf(lineTimedGeoStats.getElevationGainLegacy());
                    } else {
                        ValueOf = r8;
                    }
                    String str4 = sfkVar2.y.a;
                    str4.getClass();
                    EndpointCreateDiagnosticsData.DiagnosticsRequest diagnosticsRequest2 = new EndpointCreateDiagnosticsData.DiagnosticsRequest(new EndpointCreateDiagnosticsData.DiagnosticsDataRequest(str4, lineTimedGeoStats.getDistanceTotal(), lineTimedGeoStats.getElevationGain(), ValueOf));
                    ihnVar = ihnVar2;
                    tfj.c(tfjVar, str2, "Sent map diagnostics - " + ((lbt) sfkVar2.u.createDiagnosticsData(b40Var2.getRemoteId(), diagnosticsRequest2).d()), r8, 12);
                } else {
                    ihnVar = ihnVar2;
                }
                sfk sfkVar5 = sfkVar2;
                ?? r5 = r8;
                sfkVar = sfkVar5;
                ln1.f0(to6Var, r5, r5, new n0j(sfkVar5, b40Var2, b40Var6, r5, (byte) 14), 3);
            }
            sfkVar.s0(new pni(ihnVar, (byte) 9), mapCollectionResponse, z, 100);
            hvp hvpVar2 = hvpVar;
            hvpVar2.e("Upload to server was successful.  Cleaning up track point location data.");
            try {
                Iterator it = b40Var.getTracks().iterator();
                while (it.hasNext()) {
                    List<lci> lineTimedSegments = ((abz) it.next()).getLineTimedSegments();
                    lineTimedSegments.getClass();
                    for (lci lciVar : lineTimedSegments) {
                        hvpVar2.e("Remove TPL data for segment " + lciVar.getLocalId());
                        mpd mpdVar = sfkVar.H;
                        long localId2 = lciVar.getLocalId();
                        rz1 rz1Var = ((v78) ((tv8) mpdVar.c)).w;
                        if (localId2 > 0) {
                            rz1Var.b.e("trackpoints", "segment_id = ?", new String[]{String.valueOf(localId2)});
                        } else {
                            rz1Var.getClass();
                        }
                    }
                }
            } catch (Throwable th3) {
                tfj.k(sfkVar.F, "MapWorker", "Error cleaning up TPL data", th3, null, null, 24);
            }
            ihnVar.a();
            s5kVar.c(hvpVar2, j);
            hvpVar2.b(str);
        }
        return Unit.a;
    }
}
