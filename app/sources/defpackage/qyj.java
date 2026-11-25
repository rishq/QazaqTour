package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.navigator.NavigatorAction$RequestSheetAtState;
import com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import io.ktor.http.ContentType;
import io.ktor.http.MimesKt;
import io.ktor.http.cio.MultipartEvent;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qyj implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qyj(oil oilVar, nil nilVar) {
        this.b = (byte) 15;
        this.c = oilVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList;
        a8k a8kVar;
        Object value;
        byte b = this.b;
        Object[] objArr = 0;
        byte b2 = 2;
        Continuation continuation = null;
        boolean z = true;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                y.e("MapDownloadProvider", "Trail retrieval complete");
                ((syj) obj2).m.g(Boolean.TRUE);
                return Unit.a;
            case 1:
                ((s6w) obj).getClass();
                ((g4k) ((a2k) obj2)).P6();
                return Unit.a;
            case 2:
                g4k g4kVar = (g4k) obj2;
                ((h4k) obj).getClass();
                j4k j4kVar = g4kVar.e;
                h4k h4kVarF6 = g4kVar.U4();
                f7w f7wVar = f7w.Hidden;
                j4kVar.getClass();
                h4kVarF6.getClass();
                f7wVar.getClass();
                return h4k.d(h4kVarF6, null, 0, false, false, null, null, null, null, null, false, f7wVar, null, false, null, 63487);
            case 3:
                g8k g8kVar = (g8k) obj2;
                lvw lvwVar = (lvw) obj;
                lvwVar.getClass();
                kvw kvwVar = lvwVar.d;
                v78 v78Var = g8kVar.o;
                String[] strArr = rz1.j;
                ArrayList<a8k> arrayList2 = new ArrayList();
                rz1 rz1Var = v78Var.l;
                rz1Var.getClass();
                osx osxVar = new osx("map_photos");
                osxVar.b = strArr;
                String[] strArr2 = {String.valueOf(0)};
                osxVar.c = "remote_id=?";
                osxVar.d = strArr2;
                ArrayList<w8k> arrayListH = rz1.h(rz1Var.b.o(osxVar.a()));
                if (!arrayListH.isEmpty()) {
                    for (w8k w8kVar : arrayListH) {
                        a8k a8kVarG = c88.g(w8kVar);
                        k8j k8jVarD = c88.d(v78Var.k.o(w8kVar.i));
                        if (k8jVarD != null) {
                            a8kVarG.setLocation(k8jVarD);
                            if (a8kVarG.getTrailPhoto() != null) {
                                a8kVarG.getTrailPhoto().setLocation(k8jVarD);
                            }
                        }
                        wq10 wq10VarZ = v78Var.z(v78Var.x.r(w8kVar.j), false);
                        if (wq10VarZ != null && a8kVarG.getTrailPhoto() != null) {
                            a8kVarG.getTrailPhoto().setUser(wq10VarZ);
                        }
                        arrayList2.add(a8kVarG);
                    }
                }
                int size = arrayList2.size();
                String str = e3o.k;
                e3o e3oVar = h8k.e;
                lvwVar.g(Integer.valueOf(size), "map_photo_photos_to_upload");
                if (size == 0) {
                    e3oVar.getClass();
                    tfj.i(kvwVar, "NoFile-MapPhotoSyncTask", " , no photos without remote IDs found, nothing to do", null, 12);
                } else {
                    e3oVar.getClass();
                    tfj.i(kvwVar, "NoFile-MapPhotoSyncTask", "  processing " + size + " photos", null, 12);
                }
                if (arrayList2.isEmpty()) {
                    return Unit.a;
                }
                int i = 0;
                for (a8k a8kVar2 : arrayList2) {
                    pd00 trailPhoto = a8kVar2.getTrailPhoto();
                    if (trailPhoto == null) {
                        v78Var.i(a8kVar2);
                        h8k.e.getClass();
                        String str2 = e3o.k;
                        arrayList = arrayList2;
                        tfj.k(kvwVar, "NoFile-MapPhotoSyncTask", " , map photo has no inner photo, state invalid", null, null, null, 28);
                    } else {
                        arrayList = arrayList2;
                        if (trailPhoto.getLocalPath() == null) {
                            v78Var.i(a8kVar2);
                            h8k.e.getClass();
                            String str3 = e3o.k;
                            tfj.k(kvwVar, "NoFile-MapPhotoSyncTask", " , photo has no local path, invalid state", null, null, null, 28);
                        } else if (trailPhoto.getUploadAttemptCount() >= 6) {
                            int uploadAttemptCount = trailPhoto.getUploadAttemptCount();
                            h8k.e.getClass();
                            String str4 = e3o.k;
                            tfj.k(kvwVar, "NoFile-MapPhotoSyncTask", d6e.h(uploadAttemptCount, "photo upload attempt count=", ", ignoring this photo"), null, null, null, 28);
                        } else {
                            try {
                                t8k t8kVar = g8kVar.l.a;
                                t8kVar.getClass();
                                a8kVar = (a8k) new vf3(new n8k(t8kVar, a8kVar2, z, objArr == true ? 1 : 0), b2).e(null);
                            } catch (Exception e) {
                                h8k.e.getClass();
                                String str5 = e3o.k;
                                long localId = a8kVar2.getLocalId();
                                long mapLocalId = a8kVar2.getMapLocalId();
                                StringBuilder sbP = fbu.p(localId, "Error uploading photo ", " for map local id ");
                                sbP.append(mapLocalId);
                                tfj.k(kvwVar, "NoFile-MapPhotoSyncTask", sbP.toString(), e, null, null, 24);
                                a8kVar = null;
                            }
                            if (a8kVar != null) {
                                long jO = v78Var.O(a8kVar.getMapLocalId());
                                if (jO != 0) {
                                    g8kVar.q.put(Long.valueOf(jO), Long.valueOf(jO));
                                }
                            }
                            if (a8kVar != null) {
                                i++;
                            }
                        }
                    }
                    arrayList2 = arrayList;
                    break;
                }
                int size2 = arrayList2.size();
                lvwVar.g(Integer.valueOf(i), "map_photo_photos_uploaded");
                lvwVar.g(Integer.valueOf(size2 - i), "map_photo_photo_uploads_failed");
                return Unit.a;
            case 4:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                b40Var.setPrivacyLevel((a) obj2);
                b40Var.setMarkedForSync(true);
                return b40Var;
            case 5:
                b40 b40Var2 = (b40) obj;
                b40Var2.getClass();
                ((smk) obj2).b(b40Var2);
                return Unit.a;
            case 6:
                vks vksVar = (vks) obj2;
                vksVar.n.getClass();
                vksVar.k(obj);
                return Unit.a;
            case 7:
                return ((zkk) obj2).f(((Integer) obj).intValue());
            case 8:
                ((ttg) obj).getClass();
                ((hat) ((yuf) obj2).c).getClass();
                return new vo5();
            case 9:
                return MimesKt.loadMimes$lambda$1$lambda$0((ContentType) obj2, (String) obj);
            case 10:
                ((Float) obj).getClass();
                return Float.valueOf(((j39) obj2).x0(56.0f));
            case 11:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                ((ew2) obj2).b = szr.k(guhVar, true);
                return Unit.a;
            case 12:
                ModularUpsellFragment modularUpsellFragment = (ModularUpsellFragment) obj2;
                b030 b030Var = (b030) obj;
                b030Var.getClass();
                if (u2j.H(b030Var)) {
                    dol dolVar = modularUpsellFragment.f;
                    if (dolVar == null) {
                        Intrinsics.l("navController");
                        throw null;
                    }
                    dolVar.e();
                }
                s9l s9lVarT = modularUpsellFragment.T();
                tfj tfjVar = s9lVarT.g;
                q8l q8lVar = s9lVarT.r;
                dl20 dl20Var = s9lVarT.d;
                qxa qxaVar = dl20Var.c;
                pfj pfjVar = pfj.a;
                if (b030Var.equals(vz20.a)) {
                    tfj.h(s9lVarT.g, "ModularUpsellViewModel", "Rei WebView loaded with Google Pay disabled", null, null, luv.b(pfjVar), 12);
                } else if (b030Var.equals(uz20.a)) {
                    q8lVar.b.b(new n8y((byte) 5));
                    tfj.i(tfjVar, "ModularUpsellViewModel", "web checkout screen loaded", null, 12);
                } else if (b030Var.equals(zz20.a)) {
                    b6x b6xVar = s9lVarT.c;
                    e6x e6xVar = b6xVar.c;
                    do {
                        value = e6xVar.getValue();
                        ((tp10) b6xVar.U4()).getClass();
                    } while (!e6xVar.k(value, zdk.R(s9lVarT.U4(), true)));
                    q8lVar.b.b(new n8y((byte) 4));
                    tfj.i(tfjVar, "ModularUpsellViewModel", "web checkout screen dismissed", null, 12);
                } else {
                    boolean z2 = b030Var instanceof yz20;
                    byte b3 = 29;
                    a9l a9lVar = a9l.a;
                    if (z2) {
                        yz20 yz20Var = (yz20) b030Var;
                        boolean z3 = yz20Var.a;
                        tfj.k(s9lVarT.g, "ModularUpsellViewModel", "Web server error, code: " + yz20Var.b + ", onPurchase: " + z3, null, null, luv.b(pfjVar), 12);
                        if (z3) {
                            if (qxaVar != null) {
                                ((p8b) qxaVar).b(a9lVar);
                            }
                            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, a9lVar, continuation, b3), 3);
                            s9lVarT.F6();
                        }
                    } else if (b030Var instanceof a030) {
                        a030 a030Var = (a030) b030Var;
                        boolean z4 = a030Var.a;
                        tfj.k(s9lVarT.g, "ModularUpsellViewModel", "Webview internal error, code: " + a030Var.b + ", onPurchase: " + z4, null, null, luv.b(pfjVar), 12);
                        if (z4) {
                            if (qxaVar != null) {
                                ((p8b) qxaVar).b(a9lVar);
                            }
                            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, a9lVar, continuation, b3), 3);
                            s9lVarT.F6();
                        }
                    } else if (b030Var.equals(wz20.a)) {
                        dl20Var.K2(new k9l(s9lVarT, b2));
                    } else if (!(b030Var instanceof xz20)) {
                        k530.a();
                        return null;
                    }
                }
                return Unit.a;
            case 13:
                np10 np10Var = (np10) obj;
                np10Var.getClass();
                return np10.a(np10Var, (yi10) obj2, false, 62);
            case 14:
                return MultipartEvent.MultipartPart.release$lambda$0((MultipartEvent.MultipartPart) obj2, (Throwable) obj);
            case 15:
                ((oil) obj2).c(null);
                return Unit.a;
            case 16:
                String str6 = (String) obj;
                str6.getClass();
                return Boolean.valueOf(!((Bundle) obj2).containsKey(str6));
            case 17:
                ool oolVar = (ool) obj;
                oolVar.getClass();
                oolVar.b(((kbe) obj2).b);
                oolVar.a(-1);
                Unit unit = Unit.a;
                oolVar.f = true;
                oolVar.g = true;
                oolVar.b = true;
                oolVar.c = true;
                return Unit.a;
            case 18:
                ((nqw) ((gvl) obj2).a).setValue((jvl) obj);
                return Unit.a;
            case 19:
                uql uqlVar = (uql) obj2;
                ud0 ud0Var = (ud0) obj;
                ud0Var.getClass();
                uqlVar.getClass();
                hz0 hz0Var = uqlVar.l;
                dhm dhmVar = (dhm) uqlVar.r.getValue();
                hz0Var.b(new jf3(ud0Var, dhmVar != null ? Long.valueOf(dhmVar.a) : null));
                uqlVar.r.l(null);
                return Unit.a;
            case 20:
                com.alltrails.alltrails.ui.navigator.a aVar = (com.alltrails.alltrails.ui.navigator.a) obj2;
                b40 b40Var3 = (b40) obj;
                aVar.b7(b40Var3.getLocalId());
                aVar.e2 = b40Var3.getBounds();
                wq10 user = b40Var3.getUser();
                aVar.f2 = user != null ? Long.valueOf(user.getRemoteId()) : null;
                aVar.k.u(b40Var3);
                aVar.U.a.m(null, b40Var3);
                return Unit.a;
            case 21:
                FrameLayout frameLayout = (FrameLayout) obj2;
                ((Context) obj).getClass();
                return frameLayout;
            case 22:
                ((gj9) obj).getClass();
                return new ik((i4m) obj2, (byte) 19);
            case 23:
                vie vieVar = (vie) obj;
                vieVar.getClass();
                ((plm) obj2).C6(new dlm(vieVar));
                return Unit.a;
            case 24:
                esm esmVar = (esm) obj2;
                f7w f7wVar2 = (f7w) obj;
                f7wVar2.getClass();
                dsm dsmVar = (dsm) esmVar;
                dsmVar.getClass();
                dsmVar.h.B6(new NavigatorAction$RequestSheetAtState(f7wVar2));
                ((dsm) esmVar).h.B6(izl.b);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                oom oomVar = (oom) obj2;
                y20 y20Var = (y20) obj;
                y20Var.getClass();
                if (!(y20Var instanceof x20)) {
                    return new bpy(R.string.navigator_maps_pro_upsell);
                }
                e1e e1eVar = oomVar.c;
                x20 x20Var = (x20) y20Var;
                n20 n20Var = x20Var.c;
                e1eVar.getClass();
                tfj.i(e1eVar.a, "FreeTrialCopyEngine.GetNavigatorSelectRouteText", "Getting settings text for " + x20Var, null, 12);
                if (coi.v(1, n20Var.a)) {
                    return new bpy(R.string.navigator_maps_pro_free_trial);
                }
                return coi.v(2, n20Var.a) ? new bpy(R.string.navigator_maps_pro_free_trial14) : new bpy(R.string.navigator_maps_pro_free_trial);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.g(mivVar, ((gk5) obj2).toString());
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Boolean.valueOf(((evm) obj).b == ((ecl) obj2));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                axm axmVar = (axm) obj2;
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                zti.y(ufyVar, new owu(axmVar.a, axmVar.b, axmVar.c, axmVar.d, axmVar.e, axmVar.f, axmVar.g, axmVar.h, axmVar.i, axmVar.j, axmVar.k, axmVar.l, axmVar.m, axmVar.n, axmVar.o, axmVar.r, axmVar.s, axmVar.t, axmVar.u), kfj.INFO, axmVar.e, null, 24);
                return Unit.a;
            default:
                ya30 ya30Var = (ya30) obj;
                ya30Var.getClass();
                return new vf3(new kty((qty) ya30Var, (xsy) obj2, b2), b2);
        }
    }

    public /* synthetic */ qyj(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
