package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;
import com.alltrails.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class syj {
    public b40 a;
    public final MapIdentifier b;
    public final Context c;
    public final hm2 d;
    public final ryj e;
    public final sfk f;
    public final ti00 g;
    public final cm9 h;
    public final l8i i;
    public final io6 j;
    public t60 k;
    public final v93 l;
    public final v93 m;

    public syj(MapIdentifier mapIdentifier, Context context, hm2 hm2Var, ryj ryjVar, sfk sfkVar, ti00 ti00Var, cm9 cm9Var, l8i l8iVar, io6 io6Var) {
        context.getClass();
        hm2Var.getClass();
        sfkVar.getClass();
        ti00Var.getClass();
        l8iVar.getClass();
        io6Var.getClass();
        this.a = null;
        this.b = mapIdentifier;
        this.c = context;
        this.d = hm2Var;
        this.e = ryjVar;
        this.f = sfkVar;
        this.g = ti00Var;
        this.h = cm9Var;
        this.i = l8iVar;
        this.j = io6Var;
        Boolean bool = Boolean.FALSE;
        this.l = v93.r(bool);
        v93 v93VarR = v93.r(bool);
        this.m = v93VarR;
        b40 b40Var = this.a;
        if (b40Var != null) {
            a(b40Var);
            return;
        }
        if (mapIdentifier != null) {
            hvp hvpVar = new hvp("MapDownloadProvider", "loadMapFromMapIdentifier - " + mapIdentifier);
            if (szj.isValidTrailId(mapIdentifier.getTrailRemoteId())) {
                hvpVar.e("Trail data is expected");
                v93VarR.g(bool);
            } else {
                hvpVar.e("Trail data is not expected");
                v93VarR.g(Boolean.TRUE);
            }
            Long mapLocalId = mapIdentifier.getMapLocalId();
            Long mapRemoteId = mapIdentifier.getMapRemoteId();
            Long trailRemoteId = mapIdentifier.getTrailRemoteId();
            if (mapLocalId != null && mapLocalId.longValue() != 0) {
                long jLongValue = mapLocalId.longValue();
                hvpVar.e("Retrieving map by local id");
                int i = 0;
                int i2 = 1;
                Class<syj> cls = syj.class;
                ut3.l0(cn1.j0(ln1.R(sfkVar.c0(jLongValue)), new aaj(i2, this, cls, "onMapLoadingError", "onMapLoadingError(Ljava/lang/Throwable;)V", i, (byte) 12), new eej(0, this, cls, "onMapLoadingComplete", "onMapLoadingComplete()V", i, (byte) 7), new aaj(i2, this, cls, "onMapLoaded", "onMapLoaded(Lcom/alltrails/model/AlltrailsMap;)V", i, (byte) 11)), l8iVar);
                return;
            }
            if (mapRemoteId == null || mapRemoteId.longValue() == 0) {
                if (trailRemoteId == null || !szj.isValidTrailId(trailRemoteId)) {
                    y.c("MapDownloadProvider", "Nothing to load for mapCardIdentifier " + mapIdentifier, true);
                    cm9Var.i(context.getString(R.string.map_unable_to_download));
                    return;
                }
                long jLongValue2 = trailRemoteId.longValue();
                hvpVar.e("Retrieving map by trail id");
                d(jLongValue2, oxe.MapDownloadProviderLoadMapByTrailId, new aaj(1, this, syj.class, "onMapLoadingError", "onMapLoadingError(Ljava/lang/Throwable;)V", 0, (byte) 15));
                return;
            }
            long jLongValue3 = mapRemoteId.longValue();
            hvpVar.e("Retrieving map by remote id");
            int i3 = 0;
            int i4 = 1;
            Class<syj> cls2 = syj.class;
            ut3.l0(cn1.j0(new pin(sfkVar.f0(jLongValue3), (byte) 0).m().E(tvu.a).w(tvu.e), new aaj(i4, this, cls2, "onMapLoadingError", "onMapLoadingError(Ljava/lang/Throwable;)V", i3, (byte) 14), new eej(0, this, cls2, "onMapLoadingComplete", "onMapLoadingComplete()V", i3, (byte) 8), new aaj(i4, this, cls2, "onMapLoaded", "onMapLoaded(Lcom/alltrails/model/AlltrailsMap;)V", i3, HttpConstants.CR)), l8iVar);
        }
    }

    public final void a(b40 b40Var) {
        syj syjVar;
        System.currentTimeMillis();
        gvp gvpVar = new gvp("MapDownloadProvider", "handleMapRetrieval");
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        boolean z = true;
        mgj mgjVar = new mgj(new anc(new z(aaaVar), qfj.INFO), w2l.t, true);
        mgjVar.f(gvpVar);
        this.a = b40Var;
        wq10 user = b40Var.getUser();
        long remoteId = user != null ? user.getRemoteId() : 0L;
        hm2 hm2Var = this.d;
        long jP = hm2Var.k.p();
        boolean zEquals = b40.PRESENTATION_TYPE_MAP.equals(b40Var.getPresentationType());
        boolean z2 = remoteId == jP;
        boolean zT = hm2Var.k.t();
        ykg ykgVar = mgjVar.g;
        if (zT && z2 && zEquals) {
            ruw ruwVar = new ruw("Map is owned by current user and is of type MAP", gvpVar.asSpanRoot());
            mgj mgjVar2 = (mgj) ykgVar.c;
            long jG = mgjVar2.g(gvpVar);
            mgjVar2.r(gvpVar);
            mgjVar2.p(gvpVar, "Split", ruwVar, d6e.B(mgj.b(mgjVar2.g(gvpVar), jG), " - ", "Map is owned by current user and is of type MAP"));
        }
        b40 b40Var2 = this.a;
        Long lValueOf = b40Var2 != null ? Long.valueOf(b40Var2.getTrailId()) : null;
        boolean z3 = lValueOf != null && szj.isValidTrailId(lValueOf);
        t60 t60Var = this.k;
        if (t60Var != null && Intrinsics.f(Long.valueOf(t60Var.f.b), lValueOf)) {
            z = false;
        }
        v93 v93Var = this.m;
        if (lValueOf != null && z3 && z) {
            v93Var.g(Boolean.FALSE);
            String str = "Retrieving trail for map - " + lValueOf;
            ruw ruwVar2 = new ruw(str, gvpVar.asSpanRoot());
            mgj mgjVar3 = (mgj) ykgVar.c;
            long jG2 = mgjVar3.g(gvpVar);
            mgjVar3.r(gvpVar);
            mgjVar3.p(gvpVar, "Split", ruwVar2, d6e.B(mgj.b(mgjVar3.g(gvpVar), jG2), " - ", str));
            syjVar = this;
            syjVar.d(lValueOf.longValue(), oxe.MapDownloadProviderOnMapLoaded, new aaj(1, syjVar, syj.class, "handleNoncriticalError", "handleNoncriticalError(Ljava/lang/Throwable;)V", 0, (byte) 16));
        } else {
            syjVar = this;
            ruw ruwVar3 = new ruw("Trail will not be retrieved", gvpVar.asSpanRoot());
            mgj mgjVar4 = (mgj) ykgVar.c;
            long jG3 = mgjVar4.g(gvpVar);
            mgjVar4.r(gvpVar);
            mgjVar4.p(gvpVar, "Split", ruwVar3, d6e.B(mgj.b(mgjVar4.g(gvpVar), jG3), " - ", "Trail will not be retrieved"));
            v93Var.g(Boolean.TRUE);
        }
        syjVar.l.g(Boolean.TRUE);
        syjVar.e.B(syjVar);
    }

    public final void b() {
        y.e("MapDownloadProvider", "Map retrieval complete");
        this.l.g(Boolean.TRUE);
        if (this.a == null) {
            this.e.B(this);
        }
    }

    public final void c(Throwable th) {
        y.b("MapDownloadProvider", "Error loading data from mapCardIdentifier " + this.b, th);
        this.h.i(this.c.getString(R.string.map_unable_to_download));
    }

    public final void d(long j, oxe oxeVar, Function1 function1) {
        ln1.f0(szr.x(this.i), this.j, null, new so8(this, j, oxeVar, function1, (Continuation) null), 2).m(new qyj((Object) this, (byte) 0));
    }
}
