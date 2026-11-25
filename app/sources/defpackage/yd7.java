package defpackage;

import android.content.Intent;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.FullscreenActivity;
import com.alltrails.alltrails.ui.FullscreenActivity$Destination$CustomRouteFlyovers;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.alltrails.ui.trail.flyovers.ui.FlyoverArgs;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import com.alltrails.byot.ui.navigation.GetFlyoverIntentProvider$CustomRouteFlyoverArgs;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yd7 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ CustomRouteEditorActivity d;

    public /* synthetic */ yd7(add addVar, CustomRouteEditorActivity customRouteEditorActivity, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = customRouteEditorActivity;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        xd7 xd7Var;
        Object objF0;
        Object value;
        be7 be7Var;
        byte b = this.b;
        CustomRouteEditorActivity customRouteEditorActivity = this.d;
        add addVar = this.c;
        Continuation continuation2 = null;
        switch (b) {
            case 0:
                if (continuation instanceof xd7) {
                    xd7Var = (xd7) continuation;
                    int i = xd7Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        xd7Var.i = i - Level.ALL_INT;
                    } else {
                        xd7Var = new xd7(this, continuation);
                    }
                } else {
                    xd7Var = new xd7(this, continuation);
                }
                Object obj2 = xd7Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = xd7Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    em7 em7Var = (em7) obj;
                    if (em7Var != null) {
                        if (em7Var instanceof vl7) {
                            int i3 = CustomRouteEditorActivity.z;
                            customRouteEditorActivity.v().t.c(new jr7((byte) 0));
                            customRouteEditorActivity.finish();
                            objF0 = Unit.a;
                        } else if (em7Var instanceof wl7) {
                            wl7 wl7Var = (wl7) em7Var;
                            int i4 = CustomRouteEditorActivity.z;
                            ipl iplVar = customRouteEditorActivity.g;
                            if (iplVar == null) {
                                Intrinsics.l("navigateToCustomRouteDetails");
                                throw null;
                            }
                            ipl.a(iplVar, customRouteEditorActivity, Long.valueOf(wl7Var.a), wl7Var.b, qd0.CustomRouteSaved);
                            customRouteEditorActivity.finish();
                            objF0 = Unit.a;
                        } else if (em7Var instanceof yl7) {
                            int i5 = CustomRouteEditorActivity.z;
                            dol dolVar = customRouteEditorActivity.y;
                            if (dolVar == null) {
                                Intrinsics.l("navController");
                                throw null;
                            }
                            dol.c(dolVar, of7.INSTANCE, null, 6);
                            objF0 = Unit.a;
                        } else if (em7Var instanceof xl7) {
                            xl7 xl7Var = (xl7) em7Var;
                            int i6 = CustomRouteEditorActivity.z;
                            if (customRouteEditorActivity.e == null) {
                                Intrinsics.l("getFlyoverIntentProvider");
                                throw null;
                            }
                            GetFlyoverIntentProvider$CustomRouteFlyoverArgs getFlyoverIntentProvider$CustomRouteFlyoverArgs = xl7Var.a;
                            FullscreenActivity$Destination$CustomRouteFlyovers fullscreenActivity$Destination$CustomRouteFlyovers = new FullscreenActivity$Destination$CustomRouteFlyovers(new FlyoverArgs.TemporaryCustomRoute(getFlyoverIntentProvider$CustomRouteFlyoverArgs.b, getFlyoverIntentProvider$CustomRouteFlyoverArgs.c, getFlyoverIntentProvider$CustomRouteFlyoverArgs.d, getFlyoverIntentProvider$CustomRouteFlyoverArgs.e, getFlyoverIntentProvider$CustomRouteFlyoverArgs.f, getFlyoverIntentProvider$CustomRouteFlyoverArgs.g));
                            Intent intent = new Intent(customRouteEditorActivity, (Class<?>) FullscreenActivity.class);
                            intent.putExtra("FullscreenDestinationKey", (Serializable) fullscreenActivity$Destination$CustomRouteFlyovers);
                            customRouteEditorActivity.startActivity(intent);
                            objF0 = Unit.a;
                        } else if (em7Var instanceof zl7) {
                            int i7 = CustomRouteEditorActivity.z;
                            CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs customRoutePhotoTourArgs = ((zl7) em7Var).a;
                            Intent intent2 = new Intent(customRouteEditorActivity, (Class<?>) CustomRoutePhotoTourActivity.class);
                            intent2.putExtra("custom_route_photo_tour_args", customRoutePhotoTourArgs);
                            customRouteEditorActivity.startActivity(intent2);
                            objF0 = Unit.a;
                        } else {
                            byte b2 = 3;
                            if (em7Var instanceof am7) {
                                int i8 = CustomRouteEditorActivity.z;
                                e2v e2vVar = (e2v) customRouteEditorActivity.w.getValue();
                                e2vVar.B6("");
                                e2vVar.T(true);
                                o6v o6vVar = (o6v) customRouteEditorActivity.x.getValue();
                                ln1.f0(a930.G(o6vVar), null, null, new l6v(o6vVar, continuation2, b2), 3);
                                yq7 yq7VarV = customRouteEditorActivity.v();
                                yq7VarV.t2();
                                e6x e6xVar = yq7VarV.d2;
                                do {
                                    value = e6xVar.getValue();
                                    ((Boolean) value).getClass();
                                } while (!e6xVar.k(value, Boolean.TRUE));
                                objF0 = Unit.a;
                            } else if (em7Var instanceof cm7) {
                                int i9 = CustomRouteEditorActivity.z;
                                objF0 = ln1.f0(vbh.B(customRouteEditorActivity.getLifecycle()), null, null, new l26((Object) customRouteEditorActivity, em7Var, continuation2, (byte) 26), 3);
                            } else if (em7Var instanceof dm7) {
                                int i10 = CustomRouteEditorActivity.z;
                                Object value2 = customRouteEditorActivity.s.getValue();
                                value2.getClass();
                                ((car) ((baw) value2)).c(customRouteEditorActivity, ((dm7) em7Var).a, customRouteEditorActivity.t);
                                objF0 = Unit.a;
                            } else if (em7Var instanceof bm7) {
                                int i11 = CustomRouteEditorActivity.z;
                                customRouteEditorActivity.w(MapOptionsArgs.InitialTab.BaseMap);
                                objF0 = Unit.a;
                            } else if (em7Var instanceof ul7) {
                                int i12 = CustomRouteEditorActivity.z;
                                customRouteEditorActivity.u().J4(z6d.a);
                                objF0 = Unit.a;
                            }
                        }
                        xd7Var.i = 1;
                        if (addVar.emit(objF0, xd7Var) == vo6Var) {
                            return vo6Var;
                        }
                    }
                    k530.a();
                    return null;
                }
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj2);
                return Unit.a;
            default:
                if (continuation instanceof be7) {
                    be7Var = (be7) continuation;
                    int i13 = be7Var.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        be7Var.i = i13 - Level.ALL_INT;
                    } else {
                        be7Var = new be7(this, continuation);
                    }
                } else {
                    be7Var = new be7(this, continuation);
                }
                Object obj3 = be7Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i14 = be7Var.i;
                if (i14 == 0) {
                    hzg.W(obj3);
                    puq puqVar = (puq) obj;
                    int i15 = CustomRouteEditorActivity.z;
                    customRouteEditorActivity.u().J4(new i8d(puqVar.a, ouq.ROUTE_LINE, puqVar.b));
                    Unit unit = Unit.a;
                    be7Var.i = 1;
                    if (addVar.emit(unit, be7Var) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
