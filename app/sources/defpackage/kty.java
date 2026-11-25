package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.infra.map.data.offline.DatabaseOfflineTileCache;
import com.mapbox.bindgen.Expected;
import com.mapbox.maps.StylePack;
import com.mapbox.maps.StylePackCallback;
import com.mapbox.maps.StylePackError;
import io.ktor.http.ContentType;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.net.URI;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kty implements ink, pe5, uin, g5y, ifw, StylePackCallback, d72, kv20 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kty(HashMap map, v710 v710Var, n710 n710Var) {
        this.b = (byte) 7;
        this.c = map;
        this.d = v710Var;
    }

    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) {
        zp zpVar = (zp) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        s3x s3xVar = (s3x) zpVar.d;
        Integer num = (Integer) ((y74) arrayList.get(0)).b.b(y74.j, 100);
        Objects.requireNonNull(num);
        int iIntValue = num.intValue();
        Integer num2 = (Integer) ((y74) arrayList.get(0)).b.b(y74.i, 0);
        Objects.requireNonNull(num2);
        int iIntValue2 = num2.intValue();
        hys hysVar = ((hcx) s3xVar.c).u;
        if (hysVar == null) {
            return new dfg(new Exception("Failed to take picture: pipeline is not ready."), (byte) 1);
        }
        gr8 gr8Var = (gr8) hysVar.c;
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            gr8Var.d(new om8(gr8Var, new ts2(iIntValue, iIntValue2, tw3Var), (byte) 7), new cr8(tw3Var, (byte) 0));
            tw3Var.a = "DefaultSurfaceProcessor#snapshot";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        return k4q.U(ww3Var);
    }

    @Override // defpackage.g5y
    public void b(t4y t4yVar, int i) {
        w5z w5zVar = (w5z) this.c;
        s5p s5pVar = (s5p) this.d;
        a6z a6zVar = (a6z) CollectionsKt.W(i, w5zVar.d);
        a6z a6zVar2 = (a6z) CollectionsKt.firstOrNull(w5zVar.d);
        if (a6zVar == null || a6zVar2 == null) {
            return;
        }
        t4yVar.a(a6zVar.a);
        t4yVar.e.setOnClickListener(new du(s5pVar, a6zVar, a6zVar2, (byte) 6));
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        byte b = this.b;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 6:
                Pair pair = (Pair) obj2;
                n710 n710Var = (n710) obj;
                Integer num = (Integer) pair.b;
                v710 v710Var = (v710) pair.c;
                k710 k710Var = n710Var.b;
                long j = n710Var.f;
                num.getClass();
                int iIntValue = num.intValue();
                ll00 ll00Var = (ll00) k710Var;
                ll00Var.getClass();
                v710Var.getClass();
                n710.a("fetched and processed: " + ((Integer) new xe5(new tew(new rew(new kl00(ll00Var, j, v710Var, iIntValue), b2), new qbz(new m710(n710Var, (byte) 2), HttpConstants.CR), b3), new vaz((byte) 15), null, b3).d()));
                qewVar.b(pair);
                break;
            case 7:
                Object obj3 = (v710) obj;
                ue5 ue5Var = (ue5) ((HashMap) obj2).get(obj3);
                if (ue5Var != null) {
                    new zd5(ue5Var, cn1.h, b3).d();
                }
                n710.a("waited for initial fetch");
                qewVar.b(obj3);
                break;
            default:
                Uri uri = (Uri) obj2;
                z420 z420Var = (z420) obj;
                try {
                    String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
                    if (TextUtils.isEmpty(fileExtensionFromUrl)) {
                        fileExtensionFromUrl = ".jpg";
                    } else {
                        fileExtensionFromUrl.getClass();
                        if (!c.t(fileExtensionFromUrl, ".", false)) {
                            fileExtensionFromUrl = ".".concat(fileExtensionFromUrl);
                        }
                    }
                    File fileF = z420Var.z.f(fileExtensionFromUrl);
                    if (z420Var.z.a(uri, fileF) <= 0) {
                        qewVar.a(new IllegalArgumentException("Unable to upload selected image"));
                    } else {
                        qewVar.b(fileF);
                    }
                } catch (Exception e) {
                    y.b("UserProfileWorker", "Error creating temporary file for URI " + uri, e);
                    qewVar.a(e);
                }
                break;
        }
    }

    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        qty qtyVar = (qty) this.c;
        List list = (List) this.d;
        String str = qtyVar.d;
        str.getClass();
        new s5d((byte) 2);
        gvp gvpVar = new gvp(str, "purgeCachedTilesByLayer");
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
        lgjVar.f(gvpVar);
        w58 w58VarD = qtyVar.d().D();
        w58VarD.getClass();
        StringBuilder sbN = coi.n("DELETE FROM STORE_TILE\nWHERE NOT EXISTS( SELECT 1 FROM MAP_LAYER_DOWNLOAD_TILE WHERE MAP_LAYER_DOWNLOAD_TILE.TILE_LOCAL_ID = STORE_TILE._id) AND STORE_TILE.LAYER_UID IN (");
        p45.l(list.size(), sbN);
        sbN.append(")");
        int iIntValue = ((Number) khg.x0(w58VarD.a, false, true, new u58(sbN.toString(), list, (byte) 0))).intValue();
        y.a(str, ((Number) khg.x0(qtyVar.d().D().a, true, false, new ij((byte) 21))).longValue() + " store tiles remaining after " + iIntValue + " purging orphans");
        String str2 = StringsKt.T("") ? null : "";
        if (str2 != null) {
            ((ykg) lgjVar.o()).g(gvpVar, new ruw(str2, gvpVar.asSpanRoot()), hvw.a(str2));
        }
        lgjVar.c(gvpVar);
        ee5Var.a();
    }

    @Override // defpackage.ink
    public void e(smk smkVar) {
        qty qtyVar = (qty) this.c;
        s0k s0kVar = (s0k) this.d;
        if (!uq50.p(qtyVar.e)) {
            q2 q2Var = new q2((byte) 10);
            if (smkVar.c(q2Var)) {
                return;
            }
            eo1.E(q2Var);
            return;
        }
        DatabaseOfflineTileCache databaseOfflineTileCacheD = qtyVar.d();
        o58 o58VarB = databaseOfflineTileCacheD.B();
        c1k c1kVar = new c1k(s0kVar.b, Instant.now().getEpochSecond(), 0L, s0kVar.c);
        o58VarB.getClass();
        ((Number) khg.x0(o58VarB.a, false, true, new m58(o58VarB, c1kVar, (byte) 2))).longValue();
        s58 s58VarZ = databaseOfflineTileCacheD.z();
        s58VarZ.getClass();
        long jLongValue = ((Number) khg.x0(s58VarZ.a, false, true, new q58(s58VarZ, s0kVar, (byte) 1))).longValue();
        y.a(qtyVar.d, "saveMapLayerDownload: result: " + jLongValue);
        if (jLongValue > 0) {
            smkVar.b(s0k.a(s0kVar, jLongValue, 0L, null, 0, null, 8190));
        } else {
            smkVar.a();
        }
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        usk uskVarS;
        byte b = this.b;
        byte b2 = 5;
        byte b3 = 28;
        byte b4 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                qty qtyVar = (qty) obj2;
                String str = qtyVar.d;
                xsy xsyVar = (xsy) obj;
                try {
                    v93 v93Var = qtyVar.e;
                    String str2 = qtyVar.b;
                    if (!uq50.p(v93Var)) {
                        ihnVar.b(new q2((byte) 10));
                        return;
                    }
                    w58 w58VarD = qtyVar.d().D();
                    final String str3 = xsyVar.a;
                    final int i = xsyVar.b;
                    final int i2 = xsyVar.c;
                    final int i3 = xsyVar.d;
                    final int i4 = xsyVar.e;
                    w58VarD.getClass();
                    cbx cbxVar = (cbx) khg.x0(w58VarD.a, true, false, new Function1() { // from class: v58
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) throws Exception {
                            String str4 = str3;
                            int i5 = i;
                            int i6 = i2;
                            int i7 = i3;
                            int i8 = i4;
                            ofu ofuVar = (ofu) obj3;
                            ofuVar.getClass();
                            ufu ufuVarI1 = ofuVar.i1("SELECT * FROM STORE_TILE WHERE LAYER_UID = ? AND X = ? AND Y = ? AND ZOOM = ? AND SCALE = ? AND IMAGE_BYTE_COUNT > 0");
                            try {
                                ufuVarI1.I(1, str4);
                                ufuVarI1.p(2, i5);
                                ufuVarI1.p(3, i6);
                                ufuVarI1.p(4, i7);
                                ufuVarI1.p(5, i8);
                                int iG = syi.G(ufuVarI1, "_id");
                                int iG2 = syi.G(ufuVarI1, "LAYER_UID");
                                int iG3 = syi.G(ufuVarI1, "X");
                                int iG4 = syi.G(ufuVarI1, "Y");
                                int iG5 = syi.G(ufuVarI1, "ZOOM");
                                int iG6 = syi.G(ufuVarI1, "SCALE");
                                int iG7 = syi.G(ufuVarI1, "DOWNLOAD_STATUS");
                                int iG8 = syi.G(ufuVarI1, "DOWNLOAD_FAILURE");
                                int iG9 = syi.G(ufuVarI1, "DOWNLOAD_ATTEMPTS");
                                int iG10 = syi.G(ufuVarI1, "IMAGE_DATA");
                                int iG11 = syi.G(ufuVarI1, "IMAGE_BYTE_COUNT");
                                int iG12 = syi.G(ufuVarI1, "CREATED_AT");
                                int iG13 = syi.G(ufuVarI1, "LAST_ACCESSED_AT");
                                Object cbxVar2 = null;
                                if (ufuVarI1.g1()) {
                                    cbxVar2 = new cbx(ufuVarI1.getLong(iG), ufuVarI1.Q0(iG2), (int) ufuVarI1.getLong(iG3), (int) ufuVarI1.getLong(iG4), (int) ufuVarI1.getLong(iG5), (int) ufuVarI1.getLong(iG6), (int) ufuVarI1.getLong(iG7), (int) ufuVarI1.getLong(iG8), (int) ufuVarI1.getLong(iG9), ufuVarI1.isNull(iG10) ? null : ufuVarI1.getBlob(iG10), ufuVarI1.getLong(iG11), ufuVarI1.isNull(iG12) ? null : ufuVarI1.Q0(iG12), ufuVarI1.isNull(iG13) ? null : ufuVarI1.Q0(iG13));
                                }
                                return cbxVar2;
                            } finally {
                                ufuVarI1.close();
                            }
                        }
                    });
                    if (cbxVar != null) {
                        cbx cbxVarA = cbx.a(cbxVar, hyg.a());
                        w58 w58VarD2 = qtyVar.d().D();
                        w58VarD2.getClass();
                        ((Number) khg.x0(w58VarD2.a, false, true, new nb4(w58VarD2, cbxVarA, b3))).intValue();
                        y.g(str, "Database Cache Hit: " + cbxVarA + " @ " + str2);
                        ihnVar.c(cbxVarA);
                    } else {
                        y.g(str, "Database Cache Miss: " + xsyVar + " @ " + str2);
                    }
                    ihnVar.a();
                    return;
                } catch (Exception e) {
                    y.b(str, "Error retrieving store tile", e);
                }
                break;
            case 3:
            default:
                z420 z420Var = (z420) obj2;
                File file = (File) obj;
                hvp hvpVar = new hvp("UserProfileWorker", "updateProfilePhoto");
                s9 s9Var = z420Var.t;
                s9Var.getClass();
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                if (!ws10Var.t()) {
                    ihnVar.b(new IllegalArgumentException("User is not authenticated"));
                    return;
                }
                if (!file.exists()) {
                    ihnVar.b(new IllegalArgumentException("Image file does not exist"));
                    return;
                }
                URI uri = file.toURI();
                String name = file.getName();
                s6t s6tVar = t6t.Companion;
                Pattern pattern = usk.e;
                wxc wxcVar = z420Var.z;
                String string = uri.toString();
                wxcVar.getClass();
                String strH = wxc.h(string);
                strH.getClass();
                try {
                    uskVarS = eo1.s(strH);
                    break;
                } catch (IllegalArgumentException unused) {
                    uskVarS = null;
                }
                s6tVar.getClass();
                ln1.D0(new qin(z420Var.w.updateProfilePhoto(x9j.z(ContentType.Image.TYPE, name, new p6t(uskVarS, file))).E(tvu.b).w(tvu.c), new ozz(new tc00(z420Var, (byte) 23), b3), (byte) 1), "UserProfileWorker", "Error updating profile photo", null, new wm2(ihnVar, hvpVar, b2), 4);
                return;
            case 4:
                laz lazVar = (laz) obj;
                zd00 zd00Var = new zd00((je00) obj2, ihnVar, b4);
                String str4 = ke00.a;
                ofy ofyVar = lazVar.a;
                eaz eazVar = lazVar.b;
                ruw ruwVar = new ruw("TrailPhotoSync", lazVar.c);
                lvw lvwVar = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("TrailPhotoSync", ofyVar.o(), eazVar, ruwVar);
                try {
                    zd00Var.invoke(lvwVar);
                    phd.k("TrailPhotoSync", ofyVar.o(), eazVar, ruwVar);
                    return;
                } catch (Throwable th) {
                    phd.k("TrailPhotoSync", ofyVar.o(), eazVar, lvwVar.c);
                    throw th;
                }
            case 5:
                oe00 oe00Var = (oe00) obj2;
                bf00 bf00Var = oe00Var.t;
                bf00Var.getClass();
                ehn ehnVarW = bf00Var.a.getPhotos(new IAllTrailsService.IdArrayRequest((List<Long>) obj), syx.a).E(tvu.b).w(tvu.c);
                ozz ozzVar = new ozz(oe00Var, (byte) 2);
                vnh vnhVar = new vnh(new w13(oe00Var, ihnVar, b2), new r8k(ihnVar, (byte) 1), cn1.e);
                try {
                    tin tinVar = new tin(vnhVar, ozzVar);
                    vnhVar.c((e74) tinVar.f);
                    ehnVarW.b(tinVar);
                    return;
                } catch (NullPointerException e2) {
                    throw e2;
                } catch (Throwable th2) {
                    hvo.K(th2);
                    eo1.E(th2);
                    NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                    nullPointerException.initCause(th2);
                    throw nullPointerException;
                }
        }
    }

    @Override // defpackage.kv20
    public void invoke() {
        ((jv20) this.c).m0(((ev20) this.d).a);
    }

    @Override // com.mapbox.maps.StylePackCallback
    public void run(Expected expected) {
        StylePack stylePack;
        rb20 rb20Var = (rb20) this.c;
        String str = (String) this.d;
        expected.getClass();
        if (expected.isValue() && (stylePack = (StylePack) expected.getValue()) != null) {
            tfj tfjVarA = rb20Var.d.a();
            StringBuilder sbT = u.t(stylePack.getCompletedResourceSize(), "Stylepack ", str, ": Downloaded ");
            sbT.append(" bytes.");
            tfj.b(tfjVarA, "V11OfflineManagerBehavior", sbT.toString(), null, 12);
        }
        StylePackError stylePackError = (StylePackError) expected.getError();
        if (stylePackError != null) {
            tfj.k(rb20Var.d.a(), "V11OfflineManagerBehavior", u.j("Error downloading stylepack for ", str, ": ", stylePackError.getMessage()), null, null, null, 28);
        }
    }

    public /* synthetic */ kty(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
