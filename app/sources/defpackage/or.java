package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.authentication.AuthActivity;
import com.alltrails.alltrails.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;
import com.alltrails.explore.header.ui.ExploreHeaderViewState;
import com.alltrails.model.filter.BoundingBoxFilter;
import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.FilterKt;
import com.alltrails.model.filter.LocationFilter;
import com.alltrails.model.rpc.response.BaseResponse;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.gson.GeometryGeoJson;
import com.mapbox.maps.interactions.FeaturesetFeature;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class or extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ or(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                return new or((ks) obj2, continuation, (byte) 0);
            case 1:
                return new or((AllTrailsSettingsFragment) obj2, continuation, (byte) 1);
            case 2:
                return new or((xo1) obj2, continuation, (byte) 2);
            case 3:
                return new or((fhl) obj2, continuation, (byte) 3);
            case 4:
                return new or((ky1) obj2, continuation, (byte) 4);
            case 5:
                return new or((u22) obj2, continuation, (byte) 5);
            case 6:
                return new or((a42) obj2, continuation, (byte) 6);
            case 7:
                return new or((ftg) obj2, continuation, (byte) 7);
            case 8:
                return new or((AuthActivity) obj2, continuation, (byte) 8);
            case 9:
                return new or((pk2) obj2, continuation, (byte) 9);
            case 10:
                return new or((mq50) obj2, continuation, (byte) 10);
            case 11:
                return new or((mf4) obj2, continuation, (byte) 11);
            case 12:
                return new or((CollabListActionModalDialogFragment) obj2, continuation, (byte) 12);
            case 13:
                return new or((CollaboratorActionModalDialogFragment) obj2, continuation, HttpConstants.CR);
            case 14:
                return new or((i75) obj2, continuation, (byte) 14);
            case 15:
                return new or((l85) obj2, continuation, (byte) 15);
            case 16:
                return new or((xb5) obj2, continuation, (byte) 16);
            case 17:
                return new or((Bitmap) obj2, continuation, (byte) 17);
            case 18:
                return new or((f47) obj2, continuation, (byte) 18);
            case 19:
                return new or((bp5) obj2, continuation, (byte) 19);
            case 20:
                return new or((va7) obj2, continuation, (byte) 20);
            case 21:
                return new or((CustomRouteEditorActivity) obj2, continuation, (byte) 21);
            case 22:
                return new or((ed8) obj2, continuation, (byte) 22);
            case 23:
                return new or((ze8) obj2, continuation, (byte) 23);
            case 24:
                return new or((zh9) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new or((uab) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new or((ExploreFragment) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new or((c) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new or((hvb) obj2, continuation, (byte) 28);
            default:
                return new or((acb) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((or) create((BaseResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                long j = ((l40) obj).a;
                return new or((l85) this.i, (Continuation) obj2, (byte) 15).invokeSuspend(Unit.a);
            case 16:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((or) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((or) create((sm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((or) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((or) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [com.alltrails.alltrails.ui.homepage.HomepageState$InputMode] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlin.coroutines.Continuation, yo6] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        tfg tfgVarG;
        tjf tjfVar;
        ArrayList arrayList;
        boolean z;
        Object value2;
        Intent intent;
        ?? r9;
        Object next;
        HomepageState homepageState;
        cj3 cj3Var;
        LocationFilter location;
        BoundingBoxFilter boundingBox;
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        Bundle extras4;
        byte b = 29;
        byte b2 = 2;
        byte b3 = 1;
        Continuation continuation = null;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ks ksVar = (ks) this.i;
                ((nqw) ksVar.e).setValue(Boolean.FALSE);
                ksVar.l.h(0.0f);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                AllTrailsSettingsFragment allTrailsSettingsFragment = (AllTrailsSettingsFragment) this.i;
                if (allTrailsSettingsFragment.C1 == null) {
                    Intrinsics.l("showMapOptionsBottomSheetForSelectionOnly");
                    throw null;
                }
                y parentFragmentManager = allTrailsSettingsFragment.getParentFragmentManager();
                parentFragmentManager.getClass();
                jp8 jp8Var = allTrailsSettingsFragment.B1;
                if (jp8Var == null) {
                    Intrinsics.l("defaultMapTypePreference");
                    throw null;
                }
                String layerUid = jp8Var.a().getLayerUid();
                layerUid.getClass();
                MapOptionsArgs mapOptionsArgs = new MapOptionsArgs(true, true, new MapOptionsArgs.MapDetailArgs(y9a.b, false, false), new MapOptionsArgs.MapTypeArgs(null, layerUid), false, false, true, MapPageContext.Unknown, null, false);
                a aVar = new a(parentFragmentManager);
                MapLayerMenuSheetFragment mapLayerMenuSheetFragment = new MapLayerMenuSheetFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("ShowMapOptionsArgs", mapOptionsArgs);
                mapLayerMenuSheetFragment.setArguments(bundle);
                aVar.j(R.id.content, mapLayerMenuSheetFragment, "MapLayerMenuSheetFragment", 1);
                aVar.d("MapLayerMenuSheetFragment");
                aVar.h(true, true);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                xo1 xo1Var = (xo1) this.i;
                double dB = xo1Var.b();
                hz0 hz0Var = xo1Var.b;
                uo1 uo1VarA = xo1Var.a();
                hz0Var.b(new jo1(uo1VarA != null ? uo1VarA.getAnalyticsId() : null, dB));
                xo1Var.h.set(true);
                g0r g0rVar = xo1Var.a;
                g0rVar.f("current_tab");
                g0rVar.f("current_tab_start_time");
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((fhl) this.i).c();
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ky1 ky1Var = (ky1) this.i;
                dph dphVar = ky1Var.l;
                int i = 0;
                dphVar.a.setValue(dphVar, dph.c[0], Boolean.FALSE);
                e6x e6xVar = ky1Var.m.a;
                while (true) {
                    Object value3 = e6xVar.getValue();
                    if (e6xVar.k(value3, new jph(i, kph.b))) {
                        return Unit.a;
                    }
                    i = 0;
                }
                break;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                u22 u22Var = (u22) this.i;
                wd1 wd1Var = new wd1((byte) 26);
                u22Var.getClass();
                u22Var.c.I4(wd1Var);
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dl20 dl20Var = ((a42) this.i).d;
                dl20Var.getClass();
                q32 q32Var = q32.a;
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(q32Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, q32Var, (Continuation) null, b), 3);
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((v78) ((n92) ((ftg) this.i).e)).b();
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y supportFragmentManager = ((AuthActivity) this.i).getSupportFragmentManager();
                a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
                aVarD.n(R.id.content, new AuthBottomSheetFragment(), "AuthBottomSheetDialogFragment");
                aVarD.h(true, true);
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((pk2) this.i).B6(ye2.b);
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    return w7.e((Context) ((mq50) this.i).c, "observation", "observations");
                } catch (IOException e) {
                    y.b("CameraFileManager", "Error creating file", e);
                    return null;
                }
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mf4 mf4Var = (mf4) this.i;
                e6x e6xVar2 = mf4Var.g;
                do {
                    value = e6xVar2.getValue();
                    tfgVarG = isg.G(new jf4(new kf4(mf4Var.e)));
                    tjfVar = nf4.c;
                    vyv[] vyvVarArr = {qyv.e, ryv.e, pyv.e, uyv.e, syv.e};
                    tfg tfgVarB = e89.b(mf4Var.c, false, true, false, false, 24);
                    arrayList = new ArrayList();
                    for (int i2 = 0; i2 < 5; i2++) {
                        vyv vyvVar = vyvVarArr[i2];
                        if (tfgVarB.b.contains(vyvVar)) {
                            arrayList.add(vyvVar);
                        }
                    }
                } while (!e6xVar2.k(value, new nf4(tfgVarG, new k3w(tjfVar, isg.c0(arrayList), tfgVarG.b.size(), 0, 0.0f, 248))));
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                CollabListActionModalDialogFragment collabListActionModalDialogFragment = (CollabListActionModalDialogFragment) this.i;
                hz0 hz0Var2 = collabListActionModalDialogFragment.s;
                if (hz0Var2 == null) {
                    Intrinsics.l("analyticsLogger");
                    throw null;
                }
                me0 me0VarA = com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.a.a(collabListActionModalDialogFragment.g0());
                String strValueOf = String.valueOf(collabListActionModalDialogFragment.g0().getB());
                CollabListActionModalDialogConfig collabListActionModalDialogConfigG0 = collabListActionModalDialogFragment.g0();
                collabListActionModalDialogConfigG0.getClass();
                if ((collabListActionModalDialogConfigG0 instanceof CollabListActionModalDialogConfig.Delete) || (collabListActionModalDialogConfigG0 instanceof CollabListActionModalDialogConfig.TransferOwnershipInstantly)) {
                    z = true;
                } else {
                    if (!(collabListActionModalDialogConfigG0 instanceof CollabListActionModalDialogConfig.LeaveAsCollaborator)) {
                        k530.a();
                        return null;
                    }
                    z = false;
                }
                s9 s9Var = collabListActionModalDialogFragment.t;
                if (s9Var == null) {
                    Intrinsics.l("withCurrentUser");
                    throw null;
                }
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                hz0Var2.b(new su4(String.valueOf(ws10Var.p()), strValueOf, me0VarA, Boolean.valueOf(z), 8));
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                CollaboratorActionModalDialogFragment collaboratorActionModalDialogFragment = (CollaboratorActionModalDialogFragment) this.i;
                iw4 iw4Var = collaboratorActionModalDialogFragment.s;
                if (iw4Var == null) {
                    Intrinsics.l("analyticsLogger");
                    throw null;
                }
                CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfigG0 = collaboratorActionModalDialogFragment.g0();
                collaboratorActionModalDialogConfigG0.getClass();
                iw4Var.b.b(new su4(String.valueOf(iw4Var.a(collaboratorActionModalDialogConfigG0)), String.valueOf(collaboratorActionModalDialogConfigG0.getB()), iw4.b(collaboratorActionModalDialogConfigG0), Boolean.valueOf(iw4.c(collaboratorActionModalDialogConfigG0)), 8));
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                i75 i75Var = (i75) this.i;
                cl20 cl20Var = i75Var.l;
                i75Var.c.getClass();
                cl20Var.b(y85.a);
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dl20 dl20Var2 = ((l85) this.i).c;
                dl20Var2.getClass();
                soc socVar = soc.a;
                qxa qxaVar2 = dl20Var2.c;
                if (qxaVar2 != null) {
                    ((p8b) qxaVar2).b(socVar);
                }
                ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, socVar, (Continuation) null, b), 3);
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                xb5 xb5Var = (xb5) this.i;
                FeaturesetFeature featuresetFeature = xb5Var.b;
                if (featuresetFeature != null) {
                    xb5Var.a(featuresetFeature, false);
                }
                xb5Var.b = null;
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Bitmap bitmap = (Bitmap) this.i;
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                float fMax = Math.max(1080.0f / width, 1920.0f / height);
                int i3 = (int) (width * fMax);
                int i4 = (int) (height * fMax);
                float f = (i3 - 1080) / 2.0f;
                float f2 = (i4 - 1920) / 2.0f;
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1080, 1920, config);
                bitmapCreateBitmap.getClass();
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, (Rect) null, new RectF(-f, -f2, i3 - f, i4 - f2), new Paint(1));
                return bitmapCreateBitmap;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((f47) this.i).j.a();
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((bp5) this.i).invoke();
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                va7 va7Var = (va7) this.i;
                ofy ofyVar = va7Var.b;
                File file = new File(va7Var.a.getNoBackupFilesDir(), "customRouteDraft");
                if (!file.exists()) {
                    tfj.i(ofyVar.a(), "CustomRouteDraftFileDataSource", "Draft directory does not exist, nothing to clear", null, 12);
                    return Unit.a;
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        String name = file2.getName();
                        name.getClass();
                        if (kotlin.text.c.t(name, "draft_", false) && !file2.delete()) {
                            tfj.h(ofyVar.a(), "CustomRouteDraftFileDataSource", rr4.l("Failed to delete draft file: ", file2.getName()), null, null, null, 28);
                        }
                    }
                }
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                CustomRouteEditorActivity customRouteEditorActivity = (CustomRouteEditorActivity) this.i;
                int i5 = CustomRouteEditorActivity.z;
                e6x e6xVar3 = customRouteEditorActivity.v().X1;
                do {
                    value2 = e6xVar3.getValue();
                    ((Boolean) value2).getClass();
                } while (!e6xVar3.k(value2, Boolean.TRUE));
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ed8 ed8Var = (ed8) this.i;
                ed8Var.b(new rc8(((Number) ed8Var.e.invoke()).longValue()));
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ze8) this.i).g.a();
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zh9 zh9Var = (zh9) this.i;
                synchronized (zh9Var) {
                    if (!zh9Var.m || zh9Var.n) {
                        return Unit.a;
                    }
                    try {
                        zh9Var.o();
                        break;
                    } catch (IOException unused) {
                        zh9Var.o = true;
                    }
                    try {
                        if (zh9Var.j >= 2000) {
                            zh9Var.r();
                        }
                        break;
                    } catch (IOException unused2) {
                        zh9Var.p = true;
                        zh9Var.k = new i1s(new pd3());
                    }
                    return Unit.a;
                }
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((uab) this.i).B5();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ExploreFragment exploreFragment = (ExploreFragment) this.i;
                dgh[] dghVarArr = ExploreFragment.O;
                ueb uebVar = (ueb) exploreFragment.x.getValue();
                q3c q3cVar = uebVar.a;
                hvb hvbVar = uebVar.b;
                Intent intent2 = (Intent) uebVar.i.invoke();
                boolean z2 = (intent2 == null || (extras4 = intent2.getExtras()) == null || !extras4.getBoolean("ExploreLandingMapKey")) ? false : true;
                long j = (intent2 == null || (extras3 = intent2.getExtras()) == null) ? 0L : extras3.getLong("ParkIdKey");
                boolean z3 = (intent2 == null || (extras2 = intent2.getExtras()) == null || !extras2.getBoolean("StartInDownloadAreaModeKey")) ? false : true;
                Continuation continuation2 = null;
                if (j != 0) {
                    c cVar = uebVar.c;
                    ktb ktbVar = q3cVar.J1;
                    ktbVar.getClass();
                    Object value4 = ktbVar.b.b.getValue();
                    atb atbVar = value4 instanceof atb ? (atb) value4 : null;
                    vrb vrbVar = atbVar != null ? atbVar.a : null;
                    Intent intent3 = intent2;
                    boolean z4 = vrbVar != null && j == vrbVar.a;
                    boolean z5 = (intent3 == null || (extras = intent3.getExtras()) == null || !extras.getBoolean("ParkLandingMapKey")) ? false : true;
                    if (z4 && z5) {
                        ktb ktbVar2 = q3cVar.J1;
                        ktbVar2.getClass();
                        Object value5 = ktbVar2.b.b.getValue();
                        atb atbVar2 = value5 instanceof atb ? (atb) value5 : null;
                        if (atbVar2 != null && (cj3Var = atbVar2.b) != null) {
                            String json = FeatureCollection.fromFeature(Feature.fromGeometry(GeometryGeoJson.fromJson(cj3Var.a.a))).toJson();
                            un8 un8Var = q3cVar.x;
                            json.getClass();
                            qbw qbwVarX = un8Var.x(json);
                            tbb tbbVar = q3cVar.k;
                            boolean z6 = (6 & 2) == 0;
                            boolean z7 = (6 & 8) == 0;
                            dab dabVar = (dab) tbbVar;
                            dabVar.getClass();
                            y.e("ExploreFilterProvider", "Updating filter to bounds - " + qbwVarX);
                            Filter filterD = dabVar.d();
                            if (qbwVarX != null) {
                                LocationFilter location2 = filterD.getLocation();
                                if (!Intrinsics.f((location2 == null || (boundingBox = location2.getBoundingBox()) == null) ? null : FilterKt.toSimpleBounds(boundingBox), qbwVarX)) {
                                    veb exploreLocation = (!z7 || (location = filterD.getLocation()) == null) ? null : location.getExploreLocation();
                                    BoundingBoxFilter boundingBoxFilter = new BoundingBoxFilter(qbwVarX, null, 0.0d, false, false, 26, null);
                                    LocationFilter location3 = dabVar.d().getLocation();
                                    tbb.a(dabVar, Filter.copy$default(filterD, null, null, false, new LocationFilter(null, boundingBoxFilter, exploreLocation, location3 != null ? location3.getCenterPoint() : null, null, z6, 1, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 25165815, null), 6);
                                }
                            }
                        }
                        q3cVar = q3cVar;
                        cVar = cVar;
                        r9 = 0;
                        intent = intent3;
                    } else {
                        Iterator it = ((r3c) q3cVar.d.d.b.getValue()).d.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                Iterator it2 = it;
                                if (((vrb) next).a != j) {
                                    it = it2;
                                }
                            } else {
                                next = null;
                            }
                        }
                        vrb vrbVar2 = (vrb) next;
                        if (vrbVar2 != null) {
                            q3cVar.Y6(vrbVar2.i, vrbVar2.a, vrbVar2.b);
                            r9 = 0;
                        } else {
                            r9 = 0;
                            ln1.f0((to6) uebVar.h.invoke(), null, null, new pa1(uebVar, j, continuation2, (byte) 11), 3);
                        }
                        if (cVar.D6()) {
                            b6x b6xVar = cVar.d;
                            b6xVar.getClass();
                            e6x e6xVar4 = b6xVar.c;
                            while (true) {
                                Object value6 = e6xVar4.getValue();
                                ((ExploreHeaderViewState) b6xVar.U4()).getClass();
                                ga6 ga6Var = cVar.f;
                                ExploreHeaderViewState exploreHeaderViewStateC6 = cVar.U4();
                                ga6Var.getClass();
                                exploreHeaderViewStateC6.getClass();
                                intent = intent3;
                                if (!e6xVar4.k(value6, ExploreHeaderViewState.c(exploreHeaderViewStateC6, null, false, 0, false, false, 0.0f, false, null, 239))) {
                                    intent3 = intent;
                                }
                            }
                        } else {
                            intent = intent3;
                        }
                    }
                    Object value7 = q3cVar.r2.b.getValue();
                    ?? r4 = value7 instanceof HomepageState.InputMode ? (HomepageState.InputMode) value7 : r9;
                    if (r4 != 0 && (homepageState = r4.c) != null) {
                        q3cVar.i7(homepageState);
                    }
                    if (z5) {
                        hvbVar.E6(cVar.D6() ? f7w.Hidden : f7w.Collapsed);
                    } else {
                        q3cVar.V6();
                        hvbVar.E6(f7w.Expanded);
                    }
                    if (intent != null) {
                        intent.removeExtra("ParkIdKey");
                    }
                } else {
                    q3cVar = q3cVar;
                    intent = intent2;
                    r9 = 0;
                }
                if (z2) {
                    hvbVar.E6(f7w.Collapsed);
                    intent.removeExtra("ExploreLandingMapKey");
                }
                if (z3) {
                    q3cVar.getClass();
                    ln1.f0(a930.G(q3cVar), q3cVar.A, r9, new v0c(q3cVar, r9, (byte) 1), 2);
                    intent.removeExtra("StartInDownloadAreaModeKey");
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                c cVar2 = (c) this.i;
                cVar2.getClass();
                ln1.f0(a930.G(cVar2), null, null, new myf(cVar2, continuation, b3), 3);
                ln1.f0(a930.G(cVar2), null, null, new myf(cVar2, continuation, b2), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hvb hvbVar2 = (hvb) this.i;
                hvbVar2.c.I4(new stb(hvbVar2, b2));
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((acb) this.i).invoke();
                return Unit.a;
        }
    }
}
