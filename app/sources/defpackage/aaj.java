package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.qazaqtour.qazaqtour.ui.sharing.MapShareFragment;
import com.qazaqtour.ui.alerts.compose.UiAlertDialogFragment;
import com.qazaqtour.ui.alerts.compose.UiAlertSnackbarDialogFragment;
import com.qazaqtour.ui.alerts.domain.UiAlert$Parameters;
import com.mapbox.common.OfflineSwitch;
import com.mapbox.common.TileStore;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class aaj extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aaj(MapShareFragment mapShareFragment, byte b) {
        super(1, mapShareFragment, MapShareFragment.class, "handleMap", "handleMap(Lcom/qazaqtour/model/QazaqTourMap;)V", 0);
        this.b = b;
        switch (b) {
            case 23:
                super(1, mapShareFragment, MapShareFragment.class, "handleStaticMap", "handleStaticMap(Landroid/graphics/Bitmap;)V", 0);
                break;
            case 24:
                super(1, mapShareFragment, MapShareFragment.class, "handleStaticMapError", "handleStaticMapError(Ljava/lang/Throwable;)V", 0);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                super(1, mapShareFragment, MapShareFragment.class, "handleShareableLink", "handleShareableLink(Lcom/qazaqtour/model/ShareableLink;)V", 0);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                super(1, mapShareFragment, MapShareFragment.class, "handleShareableLinkError", "handleShareableLinkError(Ljava/lang/Throwable;)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x05e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v78, types: [hu5, java.lang.String] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        kl0 kl0Var;
        byte b = 4;
        boolean z = true;
        char c = 1;
        char c2 = 1;
        byte b2 = 3;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                List list = (List) obj;
                list.getClass();
                daj dajVar = (daj) this.receiver;
                gbj gbjVar = dajVar.a;
                if (((epr[]) dajVar.j.c.get()).length != 0 || list.contains(caj.Accurate)) {
                    ln1.f0(gbjVar.d, null, null, new ebj(gbjVar, null, b2), 3);
                } else if (((epr[]) dajVar.h.c.get()).length != 0 || list.contains(caj.AccurateDeferred)) {
                    y.e("LocationObservableBroker", "requestHighAccuracyDeferred");
                    ln1.f0(gbjVar.d, null, null, new ebj(gbjVar, null, (byte) 2), 3);
                } else if (((u93[]) dajVar.f.c.get()).length == 0 && !list.contains(caj.Approximate)) {
                    y.e("LocationObservableBroker", "requestNoLocation - No observers");
                    ln1.f0(gbjVar.d, null, null, new ebj(gbjVar, null, b), 3);
                } else {
                    Location location = dajVar.l;
                    if (location == null || location.equals(daj.n)) {
                        Continuation continuation2 = null;
                        y.e("LocationObservableBroker", "requestApproximateLocation");
                        ln1.f0(gbjVar.d, null, null, new ebj(gbjVar, continuation2, c == true ? 1 : 0), 3);
                    } else {
                        Location location2 = dajVar.l;
                        location2.getClass();
                        if (location2.getAccuracy() >= 10000.0f) {
                            Continuation continuation3 = null;
                            y.e("LocationObservableBroker", "requestApproximateLocation");
                            ln1.f0(gbjVar.d, null, null, new ebj(gbjVar, continuation3, c == true ? 1 : 0), 3);
                        } else {
                            y.e("LocationObservableBroker", "requestNoLocation - Approximate observers but sufficient cached location - " + dajVar.l);
                            ln1.f0(gbjVar.d, null, null, new ebj(gbjVar, null, b), 3);
                        }
                    }
                }
                return Unit.a;
            case 1:
                Throwable th = (Throwable) obj;
                th.getClass();
                tfj.k(((daj) this.receiver).b.a(), "LocationObservableBroker", "Location source reported error.  No location information available", th, null, luv.b(pfj.a), 8);
                return Unit.a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                inj injVar = (inj) this.receiver;
                sfy sfyVar = injVar.l;
                if (zBooleanValue && sfyVar == null) {
                    hvo.r(injVar, null, new gzh(injVar, (byte) 22), 3);
                } else if (!zBooleanValue && sfyVar != null) {
                    baj.e0(sfyVar, null, 3);
                    injVar.l = null;
                }
                return Unit.a;
            case 3:
                z710 z710Var = (z710) obj;
                z710Var.getClass();
                ((g810) this.receiver).getClass();
                UiAlertDialogFragment uiAlertDialogFragment = new UiAlertDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putInt("UiAlertParcel.Dialog.Args.ImageResId", z710Var.a);
                bundle.putString("UiAlertParcel.Dialog.Args.Title", z710Var.b);
                bundle.putString("UiAlertParcel.Dialog.Args.Description", z710Var.c);
                bundle.putString("UiAlertParcel.Dialog.Args.CtaText", z710Var.d);
                UiAlert$Parameters uiAlert$Parameters = z710Var.e;
                if (uiAlert$Parameters != null) {
                    bundle.putParcelable("UiAlertParcel.Dialog.Args.Parameters", uiAlert$Parameters);
                }
                uiAlertDialogFragment.setArguments(bundle);
                return uiAlertDialogFragment;
            case 4:
                b810 b810Var = (b810) obj;
                b810Var.getClass();
                ((u810) this.receiver).getClass();
                return u810.a(b810Var);
            case 5:
                x7k x7kVar = (x7k) obj;
                x7kVar.getClass();
                rek rekVar = (rek) this.receiver;
                List list2 = igk.a;
                rek.e(rekVar, x7kVar.a, x7kVar.b, 4);
                return Unit.a;
            case 6:
                ((MapDisplayFragment) this.receiver).styleLoaded((Style) obj);
                return Unit.a;
            case 7:
                ((MapDisplayFragment) this.receiver).setPanGestureEnabled(((Boolean) obj).booleanValue());
                return Unit.a;
            case 8:
                ((MapDisplayFragment) this.receiver).setPanGestureEnabled(((Boolean) obj).booleanValue());
                return Unit.a;
            case 9:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                ((syj) this.receiver).a(b40Var);
                return Unit.a;
            case 10:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                ((syj) this.receiver).c(th2);
                return Unit.a;
            case 11:
                b40 b40Var2 = (b40) obj;
                b40Var2.getClass();
                ((syj) this.receiver).a(b40Var2);
                return Unit.a;
            case 12:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                ((syj) this.receiver).c(th3);
                return Unit.a;
            case 13:
                b40 b40Var3 = (b40) obj;
                b40Var3.getClass();
                ((syj) this.receiver).a(b40Var3);
                return Unit.a;
            case 14:
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                ((syj) this.receiver).c(th4);
                return Unit.a;
            case 15:
                Throwable th5 = (Throwable) obj;
                th5.getClass();
                ((syj) this.receiver).c(th5);
                return Unit.a;
            case 16:
                Throwable th6 = (Throwable) obj;
                th6.getClass();
                y.i("MapDownloadProvider", "Error loading data " + ((syj) this.receiver).b, th6);
                return Unit.a;
            case 17:
                int iIntValue = ((Number) obj).intValue();
                g4k g4kVar = (g4k) ((a2k) this.receiver);
                g4kVar.getClass();
                b6x b6xVar = g4kVar.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((h4k) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value, g4kVar.e.f(g4kVar.U4(), iIntValue)));
                z1k z1kVar = g4kVar.f;
                MapPageContext mapPageContext = g4kVar.d.i;
                mapPageContext.getClass();
                switch (cz0.b[mapPageContext.ordinal()]) {
                    case 1:
                        kl0Var = kl0.Activity;
                        break;
                    case 2:
                        kl0Var = kl0.AddCustomMap;
                        break;
                    case 3:
                        kl0Var = kl0.CustomRoute;
                        break;
                    case 4:
                        kl0Var = kl0.Explore;
                        break;
                    case 5:
                        kl0Var = kl0.Navigator;
                        break;
                    case 6:
                        kl0Var = kl0.SavedMap;
                        break;
                    case 7:
                        kl0Var = kl0.Trail;
                        break;
                    case 8:
                        kl0Var = kl0.UserLists;
                        break;
                    case 9:
                        kl0Var = kl0.Unknown;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                z1kVar.s4(new w1k(g4kVar.S6(), kl0Var));
                return Unit.a;
            case 18:
                dba dbaVar = (dba) obj;
                dbaVar.getClass();
                ((g4k) ((a2k) this.receiver)).M6(dbaVar);
                return Unit.a;
            case 19:
                String str = (String) obj;
                str.getClass();
                ((g4k) ((a2k) this.receiver)).J6(str);
                return Unit.a;
            case 20:
                w23 w23Var = (w23) obj;
                w23Var.getClass();
                ((g4k) ((a2k) this.receiver)).K6(w23Var);
                return Unit.a;
            case 21:
                rg5 rg5Var = (rg5) obj;
                rg5Var.getClass();
                ((g4k) ((a2k) this.receiver)).I6(rg5Var);
                return Unit.a;
            case 22:
                b40 b40Var4 = (b40) obj;
                b40Var4.getClass();
                MapShareFragment mapShareFragment = (MapShareFragment) this.receiver;
                int i = MapShareFragment.E;
                mapShareFragment.B = b40Var4;
                if (Intrinsics.f(b40Var4.getPresentationType(), b40.PRESENTATION_TYPE_MAP)) {
                    Toolbar toolbarY = mapShareFragment.Y();
                    if (toolbarY != null) {
                        toolbarY.setTitle(mapShareFragment.getString(R.string.share_map_title));
                    }
                } else {
                    Toolbar toolbarY2 = mapShareFragment.Y();
                    if (toolbarY2 != null) {
                        toolbarY2.setTitle(mapShareFragment.getString(R.string.share_recording_title));
                    }
                }
                mapShareFragment.r0();
                mapShareFragment.q0();
                return Unit.a;
            case 23:
                Bitmap bitmap = (Bitmap) obj;
                bitmap.getClass();
                MapShareFragment mapShareFragment2 = (MapShareFragment) this.receiver;
                int i2 = MapShareFragment.E;
                mapShareFragment2.C = bitmap;
                mapShareFragment2.s0().g = mapShareFragment2.C;
                mapShareFragment2.r0();
                mapShareFragment2.q0();
                return Unit.a;
            case 24:
                Throwable th7 = (Throwable) obj;
                th7.getClass();
                MapShareFragment mapShareFragment3 = (MapShareFragment) this.receiver;
                int i3 = MapShareFragment.E;
                y.b("MapShareFragment", "Error retrieving map " + mapShareFragment3.x, th7);
                mapShareFragment3.q0();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                w3w w3wVar = (w3w) obj;
                w3wVar.getClass();
                MapShareFragment mapShareFragment4 = (MapShareFragment) this.receiver;
                mapShareFragment4.getClass();
                Context context = mapShareFragment4.getContext();
                if (context != null) {
                    String str2 = "BaseShareFragment";
                    mapShareFragment4.e0().b(new czv(null, mapShareFragment4.g0(), Long.valueOf(mapShareFragment4.x)));
                    hvp hvpVar = new hvp(str2, "Building share selection");
                    y.e(str2, "Shareable link retrieved: " + w3wVar);
                    try {
                        els elsVar = new els();
                        String str3 = w3wVar.getDisplayText() + "\n" + w3wVar.getPageUrl();
                        try {
                            if (TextUtils.isEmpty(w3wVar.getImageUrl())) {
                                y.c(str2, "Server returned null as an image", true);
                                mapShareFragment4.l0();
                                mapShareFragment4.c0();
                            } else {
                                q qVarRequireActivity = mapShareFragment4.requireActivity();
                                qVarRequireActivity.getClass();
                                String str4 = "sharingFile_" + System.currentTimeMillis();
                                File file = new File(qVarRequireActivity.getFilesDir(), "photos");
                                if (!file.exists()) {
                                    file.mkdirs();
                                }
                                File fileCreateTempFile = File.createTempFile(str4, ".jpg", file);
                                fileCreateTempFile.getClass();
                                hvpVar.e("Begin retrieving " + fileCreateTempFile + " - " + w3wVar.getImageUrl());
                                p5w p5wVar = mapShareFragment4.g;
                                if (p5wVar == null) {
                                    Intrinsics.l("sharingWorker");
                                    throw null;
                                }
                                String imageUrl = w3wVar.getImageUrl();
                                String lowerCase = mapShareFragment4.g0().getAnalyticsValue().toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                yd5 yd5VarH0 = cn1.h0(p5wVar.W(fileCreateTempFile, imageUrl, lowerCase, mapShareFragment4.l).l(tvu.b).g(tvu.e), new p63(mapShareFragment4, (byte) 1), new nw1(hvpVar, mapShareFragment4, elsVar, context, str3, w3wVar, (byte) 3));
                                al5 al5Var = mapShareFragment4.p;
                                al5Var.getClass();
                                al5Var.a(yd5VarH0);
                            }
                        } catch (Exception e) {
                            e = e;
                            y.b(str2, "Error creating file on external storage", e);
                            mapShareFragment4.l0();
                            ?? r1 = str2;
                            mapShareFragment4.U(r1, mapShareFragment4.getString(R.string.share_failure_text), r1);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str2 = null;
                    }
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Throwable th8 = (Throwable) obj;
                th8.getClass();
                MapShareFragment mapShareFragment5 = (MapShareFragment) this.receiver;
                mapShareFragment5.getClass();
                mapShareFragment5.l0();
                y.b("BaseShareFragment", "Unable to retrieve sharable link", th8);
                mapShareFragment5.U(null, mapShareFragment5.getString(R.string.share_failure_text), null);
                mapShareFragment5.e0().b(new bzv(null, mapShareFragment5.g0(), Long.valueOf(mapShareFragment5.x)));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vdk vdkVar = (vdk) obj;
                vdkVar.getClass();
                wdk wdkVar = (wdk) this.receiver;
                mgk mgkVar = wdkVar.c;
                if (vdkVar.equals(ndk.a)) {
                    TileStore tileStoreCreate = TileStore.create();
                    tileStoreCreate.getAllTileRegions(new api(tileStoreCreate, (byte) 29));
                } else {
                    byte b3 = 0;
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    if (vdkVar.equals(odk.a)) {
                        MapboxMap.INSTANCE.clearData(new lgk(mgkVar, b3));
                    } else {
                        byte b4 = 12;
                        if (vdkVar.equals(pdk.a)) {
                            ln1.f0(a930.G(wdkVar), null, null, new q93(wdkVar, z, continuation, b4), 3);
                        } else if (vdkVar instanceof udk) {
                            e6x e6xVar2 = wdkVar.i;
                            boolean z2 = ((udk) vdkVar).a;
                            e6xVar2.m(null, Boolean.valueOf(z2));
                            OfflineSwitch.getInstance().setMapboxStackConnected(!z2);
                        } else if (vdkVar.equals(rdk.a)) {
                            ln1.f0(a930.G(wdkVar), null, null, new q93(wdkVar, objArr2 == true ? 1 : 0, continuation, b4), 3);
                        } else {
                            boolean zEquals = vdkVar.equals(sdk.a);
                            byte b5 = HttpConstants.CR;
                            if (zEquals) {
                                ln1.f0(a930.G(wdkVar), null, null, new q93(wdkVar, objArr == true ? 1 : 0, continuation, b5), 3);
                            } else if (vdkVar.equals(qdk.a)) {
                                ln1.f0(a930.G(wdkVar), null, null, new q93(wdkVar, c2 == true ? 1 : 0, continuation, b5), 3);
                            } else {
                                if (!vdkVar.equals(tdk.a)) {
                                    k530.a();
                                    return null;
                                }
                                jp8 jp8Var = wdkVar.d;
                                jp8Var.d.setValue(jp8Var, jp8.e[1], Boolean.TRUE);
                            }
                        }
                    }
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Throwable th9 = (Throwable) obj;
                th9.getClass();
                if (!((smk) ((wmk) this.receiver)).c(th9)) {
                    eo1.E(th9);
                }
                return Unit.a;
            default:
                List list3 = (List) obj;
                list3.getClass();
                uad uadVar = (uad) this.receiver;
                uadVar.getClass();
                uadVar.J4(new m7d(list3));
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aaj(byte b) {
        super(1, UiAlertDialogFragment.t, g810.class, "newInstance", "newInstance(Lcom/qazaqtour/ui/alerts/domain/UiAlert$Dialog;)Lcom/qazaqtour/ui/alerts/compose/UiAlertDialogFragment;", 0);
        this.b = b;
        switch (b) {
            case 4:
                super(1, UiAlertSnackbarDialogFragment.y, u810.class, "newInstance", "newInstance(Lcom/qazaqtour/ui/alerts/domain/UiAlert$Snackbar;)Lcom/qazaqtour/ui/alerts/compose/UiAlertSnackbarDialogFragment;", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aaj(MapDisplayFragment mapDisplayFragment, byte b) {
        super(1, mapDisplayFragment, MapDisplayFragment.class, "styleLoaded", "styleLoaded(Lcom/mapbox/maps/Style;)V", 0);
        this.b = b;
        switch (b) {
            case 7:
                super(1, mapDisplayFragment, MapDisplayFragment.class, "setPanGestureEnabled", "setPanGestureEnabled(Z)V", 0);
                break;
            case 8:
                super(1, mapDisplayFragment, MapDisplayFragment.class, "setPanGestureEnabled", "setPanGestureEnabled(Z)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aaj(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
