package defpackage;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.FullscreenActivity;
import com.qazaqtour.qazaqtour.ui.FullscreenActivity$Destination$CustomRouteFlyovers;
import com.qazaqtour.qazaqtour.ui.trail.flyovers.ui.FlyoverArgs;
import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import java.io.Serializable;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z8 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z8(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object e(Object obj, Continuation continuation) {
        o95 o95Var;
        if (continuation instanceof o95) {
            o95Var = (o95) continuation;
            int i = o95Var.i;
            if ((i & Level.ALL_INT) != 0) {
                o95Var.i = i - Level.ALL_INT;
            } else {
                o95Var = new o95(this, continuation);
            }
        } else {
            o95Var = new o95(this, continuation);
        }
        Object obj2 = o95Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o95Var.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            Boolean boolValueOf = Boolean.valueOf(((String) obj).length() > ((Number) ((v2y) ((ftg) this.d).c).getValue()).intValue());
            o95Var.i = 1;
            if (addVar.emit(boolValueOf, o95Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object f(Object obj, Continuation continuation) {
        ka5 ka5Var;
        if (continuation instanceof ka5) {
            ka5Var = (ka5) continuation;
            int i = ka5Var.i;
            if ((i & Level.ALL_INT) != 0) {
                ka5Var.i = i - Level.ALL_INT;
            } else {
                ka5Var = new ka5(this, continuation);
            }
        } else {
            ka5Var = new ka5(this, continuation);
        }
        Object obj2 = ka5Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ka5Var.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            p0p p0pVarB0 = (p0p) obj;
            la5 la5Var = (la5) this.d;
            if (la5Var.n != null) {
                p0pVarB0 = bti.b0(p0pVarB0, new y61(2, la5Var, la5.class, "applyFocusIfPending", "applyFocusIfPending(Lcom/qazaqtour/qazaqtour/community/reactions/model/comments/Comment;)Lcom/qazaqtour/qazaqtour/community/reactions/model/comments/Comment;", 4, (byte) 1));
            }
            ka5Var.i = 1;
            if (addVar.emit(p0pVarB0, ka5Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    private final Object g(Object obj, Continuation continuation) {
        if (((Boolean) obj).booleanValue()) {
            kn5 kn5Var = (kn5) this.c;
            if (kn5Var.e == null) {
                kn5Var.e = ln1.f0((mr4) this.d, null, null, new jn5((Object) kn5Var, (Continuation) null, (byte) 0), 3);
                return Unit.a;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object h(Object obj, Continuation continuation) {
        ox5 ox5Var;
        if (continuation instanceof ox5) {
            ox5Var = (ox5) continuation;
            int i = ox5Var.i;
            if ((i & Level.ALL_INT) != 0) {
                ox5Var.i = i - Level.ALL_INT;
            } else {
                ox5Var = new ox5(this, continuation);
            }
        } else {
            ox5Var = new ox5(this, continuation);
        }
        Object obj2 = ox5Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ox5Var.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            nen nenVar = new nen(((gy5) obj).d.equals(gjk.e) ? new zqi((jg2) this.d) : ss4.e);
            ox5Var.i = 1;
            if (addVar.emit(nenVar, ox5Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object i(Object obj, Continuation continuation) {
        ba6 ba6Var;
        if (continuation instanceof ba6) {
            ba6Var = (ba6) continuation;
            int i = ba6Var.i;
            if ((i & Level.ALL_INT) != 0) {
                ba6Var.i = i - Level.ALL_INT;
            } else {
                ba6Var = new ba6(this, continuation);
            }
        } else {
            ba6Var = new ba6(this, continuation);
        }
        Object obj2 = ba6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ba6Var.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            pen penVarN = ((fa6) obj).b ? ((xs4) this.d).n() : null;
            ba6Var.i = 1;
            if (addVar.emit(penVarN, ba6Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object j(Object obj, Continuation continuation) {
        h27 h27Var;
        if (continuation instanceof h27) {
            h27Var = (h27) continuation;
            int i = h27Var.i;
            if ((i & Level.ALL_INT) != 0) {
                h27Var.i = i - Level.ALL_INT;
            } else {
                h27Var = new h27(this, continuation);
            }
        } else {
            h27Var = new h27(this, continuation);
        }
        Object obj2 = h27Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h27Var.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            vie vieVar = (vie) obj;
            Location location = (Location) this.d;
            if (vieVar == null) {
                vieVar = new vie(location.getLatitude(), location.getLongitude(), location.hasAltitude() ? new n3l(location.getAltitude()) : null);
            }
            n3l n3lVar = new n3l(location.getAccuracy());
            if (!location.hasAccuracy()) {
                n3lVar = null;
            }
            n3l n3lVar2 = new n3l(location.getVerticalAccuracyMeters());
            if (!location.hasVerticalAccuracy()) {
                n3lVar2 = null;
            }
            f27 f27Var = new f27(vieVar, n3lVar, n3lVar2, location.hasBearingAccuracy() ? new qt8(location.getBearingAccuracyDegrees()) : null);
            h27Var.i = 1;
            if (addVar.emit(f27Var, h27Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object k(Object obj, Continuation continuation) {
        c47 c47Var;
        if (continuation instanceof c47) {
            c47Var = (c47) continuation;
            int i = c47Var.i;
            if ((i & Level.ALL_INT) != 0) {
                c47Var.i = i - Level.ALL_INT;
            } else {
                c47Var = new c47(this, continuation);
            }
        } else {
            c47Var = new c47(this, continuation);
        }
        Object obj2 = c47Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c47Var.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            ws10 ws10Var = ((f47) this.d).d.a.k;
            ws10Var.getClass();
            n37 n37Var = new n37(ws10Var.i().a, hvo.N(ws10Var));
            c47Var.i = 1;
            if (addVar.emit(n37Var, c47Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    private final Object l(Object obj, Continuation continuation) {
        g77 g77Var;
        yj yjVar;
        if (continuation instanceof g77) {
            g77Var = (g77) continuation;
            int i = g77Var.i;
            if ((i & Level.ALL_INT) != 0) {
                g77Var.i = i - Level.ALL_INT;
            } else {
                g77Var = new g77(this, continuation);
            }
        } else {
            g77Var = new g77(this, continuation);
        }
        Object obj2 = g77Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g77Var.i;
        Continuation continuation2 = null;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            x97 x97Var = (x97) obj;
            CustomRouteDetailsActivity customRouteDetailsActivity = (CustomRouteDetailsActivity) this.d;
            int i3 = CustomRouteDetailsActivity.z;
            int i4 = CustomRouteEditorActivity.z;
            if (x97Var != null) {
                if (x97Var instanceof j97) {
                    customRouteDetailsActivity.finish();
                } else if (x97Var instanceof m97) {
                    yuf yufVar = customRouteDetailsActivity.g;
                    if (yufVar == null) {
                        Intrinsics.l("navigateToCustomRouteEditorUseCase");
                        throw null;
                    }
                    customRouteDetailsActivity.startActivity(vs5.i(customRouteDetailsActivity, mg0.Unknown, (u8h) yufVar.c, null, 24));
                } else if (x97Var instanceof k97) {
                    k97 k97Var = (k97) x97Var;
                    yuf yufVar2 = customRouteDetailsActivity.g;
                    if (yufVar2 == null) {
                        Intrinsics.l("navigateToCustomRouteEditorUseCase");
                        throw null;
                    }
                    h40 h40Var = k97Var.a;
                    customRouteDetailsActivity.startActivity(vs5.i(customRouteDetailsActivity, mg0.Unknown, (u8h) yufVar2.c, new gb7(h40Var.b, Long.valueOf(h40Var.a)), 16));
                } else if (x97Var instanceof l97) {
                    tab tabVar = customRouteDetailsActivity.k;
                    if (tabVar == null) {
                        Intrinsics.l("navigateToCustomRoutesAndMapsListUseCase");
                        throw null;
                    }
                    tabVar.C(customRouteDetailsActivity);
                } else {
                    byte b = 3;
                    if (x97Var instanceof n97) {
                        ln1.f0(vbh.B(customRouteDetailsActivity.getLifecycle()), null, null, new l26((Object) customRouteDetailsActivity, x97Var, continuation2, (byte) 21), 3);
                    } else if (x97Var instanceof o97) {
                        CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs customRoutePhotoTourArgs = ((o97) x97Var).a;
                        Intent intent = new Intent(customRouteDetailsActivity, (Class<?>) CustomRoutePhotoTourActivity.class);
                        intent.putExtra("custom_route_photo_tour_args", customRoutePhotoTourArgs);
                        customRouteDetailsActivity.startActivity(intent);
                    } else if (x97Var instanceof q97) {
                        q97 q97Var = (q97) x97Var;
                        ykg ykgVar = customRouteDetailsActivity.j;
                        if (ykgVar == null) {
                            Intrinsics.l("openDirectionsChooserUseCase");
                            throw null;
                        }
                        vie vieVar = q97Var.a;
                        if (ykgVar.d(customRouteDetailsActivity, vieVar.b, vieVar.c) instanceof r8o) {
                            customRouteDetailsActivity.v().F6();
                        }
                    } else if (x97Var instanceof p97) {
                        p97 p97Var = (p97) x97Var;
                        if (customRouteDetailsActivity.h == null) {
                            Intrinsics.l("navigateToRouteFlyoverUseCase");
                            throw null;
                        }
                        FullscreenActivity$Destination$CustomRouteFlyovers fullscreenActivity$Destination$CustomRouteFlyovers = new FullscreenActivity$Destination$CustomRouteFlyovers(new FlyoverArgs.CustomRoute(p97Var.a, p97Var.b, p97Var.c));
                        Intent intent2 = new Intent(customRouteDetailsActivity, (Class<?>) FullscreenActivity.class);
                        intent2.putExtra("FullscreenDestinationKey", (Serializable) fullscreenActivity$Destination$CustomRouteFlyovers);
                        customRouteDetailsActivity.startActivity(intent2);
                    } else {
                        byte b2 = 0;
                        if (x97Var instanceof w97) {
                            w97 w97Var = (w97) x97Var;
                            da2 da2Var = customRouteDetailsActivity.f;
                            if (da2Var == null) {
                                Intrinsics.l("downloadUseCase");
                                throw null;
                            }
                            h40 h40Var2 = w97Var.a;
                            y supportFragmentManager = customRouteDetailsActivity.getSupportFragmentManager();
                            supportFragmentManager.getClass();
                            UpsellTrigger.Feature.Paywall paywall = UpsellTrigger.Feature.Paywall.CustomRouteDetailsDownloadMap;
                            ka7 ka7VarV = customRouteDetailsActivity.v();
                            jy6 jy6Var = new jy6(0, customRouteDetailsActivity.v(), ka7.class, "onOneTapDownloadStarted", "onOneTapDownloadStarted()V", 0, (byte) 21);
                            int i5 = da2.g;
                            y92 y92Var = new y92((byte) 0);
                            paywall.getClass();
                            ka7VarV.getClass();
                            da2Var.c("CustomRouteDetailsActivity", j0k.toLegacyMapIdentifier(h40Var2), customRouteDetailsActivity, supportFragmentManager, customRouteDetailsActivity, paywall, ka7VarV, jy6Var, y92Var);
                        } else if (x97Var instanceof t97) {
                            baw bawVar = customRouteDetailsActivity.i;
                            if (bawVar == null) {
                                Intrinsics.l("showUpsellUseCase");
                                throw null;
                            }
                            ((car) bawVar).c(customRouteDetailsActivity, UpsellTrigger.Feature.Paywall.CustomRouteEditorTrailPageCta, customRouteDetailsActivity.u);
                        } else if (x97Var instanceof u97) {
                            baw bawVar2 = customRouteDetailsActivity.i;
                            if (bawVar2 == null) {
                                Intrinsics.l("showUpsellUseCase");
                                throw null;
                            }
                            ((car) bawVar2).c(customRouteDetailsActivity, UpsellTrigger.Feature.Paywall.TDPGalleryUnlockTourTrailCta, customRouteDetailsActivity.v);
                        } else if (x97Var instanceof v97) {
                            UpsellTrigger.Feature feature = ((v97) x97Var).a;
                            if (feature == UpsellTrigger.Feature.Paywall.SendToGarminCta) {
                                yjVar = customRouteDetailsActivity.w;
                            } else {
                                yjVar = feature == UpsellTrigger.Feature.Paywall.SendToCorosCta ? customRouteDetailsActivity.x : null;
                            }
                            baw bawVar3 = customRouteDetailsActivity.i;
                            if (bawVar3 == null) {
                                Intrinsics.l("showUpsellUseCase");
                                throw null;
                            }
                            ((car) bawVar3).c(customRouteDetailsActivity, feature, yjVar);
                        } else if (x97Var instanceof i97) {
                            ((blv) customRouteDetailsActivity.q.getValue()).B6(new r30(((i97) x97Var).a.a), null);
                        } else if (x97Var instanceof h97) {
                            vjv.E6((vjv) customRouteDetailsActivity.r.getValue(), new r30(((h97) x97Var).a.a), null, 6);
                        } else if (x97Var instanceof g97) {
                            if (Build.VERSION.SDK_INT >= 29 || szr.n(customRouteDetailsActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                ka7 ka7VarV2 = customRouteDetailsActivity.v();
                                ka7VarV2.getClass();
                                ln1.f0(a930.G(ka7VarV2), null, null, new z97(ka7VarV2, continuation2, b2), 3);
                            } else {
                                customRouteDetailsActivity.y.a("android.permission.WRITE_EXTERNAL_STORAGE", null);
                            }
                        } else if (x97Var instanceof r97) {
                            URI uri = ((r97) x97Var).a;
                            lj4 lj4Var = customRouteDetailsActivity.o;
                            if (lj4Var == null) {
                                Intrinsics.l("getUriFromFile");
                                throw null;
                            }
                            Context baseContext = customRouteDetailsActivity.getBaseContext();
                            baseContext.getClass();
                            lj4Var.a(uri, baseContext, new c77(customRouteDetailsActivity, b));
                        } else if (x97Var instanceof s97) {
                            ((fs6) customRouteDetailsActivity.t.getValue()).B6(new atf(((s97) x97Var).a));
                        }
                    }
                }
                Unit unit = Unit.a;
                g77Var.i = 1;
                if (addVar.emit(unit, g77Var) == vo6Var) {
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
    }

    private final Object m(Object obj, Continuation continuation) {
        fvg fvgVar = (fvg) obj;
        ArrayList arrayList = (ArrayList) this.c;
        if (fvgVar instanceof ar9) {
            arrayList.add(fvgVar);
        } else if (fvgVar instanceof br9) {
            arrayList.remove(((br9) fvgVar).a);
        } else if (fvgVar instanceof zq9) {
            arrayList.remove(((zq9) fvgVar).a);
        }
        ((uhl) this.d).setValue(Boolean.valueOf(!arrayList.isEmpty()));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object n(Object obj, Continuation continuation) {
        f2a f2aVar;
        if (continuation instanceof f2a) {
            f2aVar = (f2a) continuation;
            int i = f2aVar.i;
            if ((i & Level.ALL_INT) != 0) {
                f2aVar.i = i - Level.ALL_INT;
            } else {
                f2aVar = new f2a(this, continuation);
            }
        } else {
            f2aVar = new f2a(this, continuation);
        }
        Object obj2 = f2aVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f2aVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            Pair pair = new Pair(new Double(((Number) obj).doubleValue()), (quq) this.d);
            f2aVar.i = 1;
            if (addVar.emit(pair, f2aVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    private final Object o(Object obj, Continuation continuation) {
        Object value;
        Object value2;
        Pair pair = (Pair) obj;
        double dDoubleValue = ((Number) pair.b).doubleValue();
        List<xmm> list = ((quq) pair.c).b.a;
        m2a m2aVar = (m2a) this.c;
        to6 to6Var = (to6) this.d;
        for (xmm xmmVar : list) {
            e6x e6xVar = m2aVar.j;
            e6x e6xVar2 = m2aVar.i;
            Map map = (Map) e6xVar2.getValue();
            String str = xmmVar.a;
            float f = xmmVar.f.a;
            Continuation continuation2 = null;
            if (yqk.E(str, map) && dDoubleValue >= f && !((Set) e6xVar.getValue()).contains(new pq4(str))) {
                do {
                    value2 = e6xVar.getValue();
                } while (!e6xVar.k(value2, nuv.g(new pq4(str), (Set) value2)));
                ln1.f0(to6Var, null, null, new ym7((Object) m2aVar, (Object) xmmVar, continuation2, (byte) 26), 3);
            }
            float f2 = xmmVar.e.a;
            float fA = u.a(f, f2, 0.75f, f2);
            Map map2 = (Map) e6xVar2.getValue();
            String str2 = xmmVar.a;
            if (!yqk.E(str2, map2) && f2 <= dDoubleValue && dDoubleValue <= fA) {
                tfj.b(m2aVar.d.a(), "ElevationModeStateContainer", "Climb started: ".concat(pq4.a(str2)), null, 12);
                do {
                    value = e6xVar2.getValue();
                } while (!e6xVar2.k(value, sjk.i((Map) value, new Pair(new pq4(str2), rq4.Started))));
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object b(cd20 cd20Var, Continuation continuation) {
        u4b u4bVar;
        Object value;
        n4b n4bVar;
        x3b x3bVar = (x3b) this.d;
        v4b v4bVar = (v4b) this.c;
        if (continuation instanceof u4b) {
            u4bVar = (u4b) continuation;
            int i = u4bVar.k;
            if ((i & Level.ALL_INT) != 0) {
                u4bVar.k = i - Level.ALL_INT;
            } else {
                u4bVar = new u4b(this, continuation);
            }
        } else {
            u4bVar = new u4b(this, continuation);
        }
        Object objB6 = u4bVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = u4bVar.k;
        if (i2 == 0) {
            hzg.W(objB6);
            u4bVar.h = cd20Var;
            u4bVar.k = 1;
            objB6 = v4bVar.B6(x3bVar, u4bVar);
            if (objB6 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cd20Var = u4bVar.h;
            hzg.W(objB6);
        }
        v4bVar.i.getClass();
        b6a b6aVar = new b6a(nv5.A(x3bVar, cd20Var, (String) objB6), v4bVar, cd20Var);
        e6x e6xVar = v4bVar.j;
        do {
            value = e6xVar.getValue();
            n4bVar = (n4b) value;
            if (n4bVar instanceof l4b) {
                n4bVar = (n4b) b6aVar.invoke(n4bVar);
            }
        } while (!e6xVar.k(value, n4bVar));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public Object d(Pair pair, Continuation continuation) {
        t4b t4bVar;
        List list;
        String str;
        ?? r2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        d4b d4bVar;
        Object value;
        Object objA;
        isp ispVar = (isp) this.d;
        v4b v4bVar = (v4b) this.c;
        e6x e6xVar = v4bVar.j;
        if (continuation instanceof t4b) {
            t4bVar = (t4b) continuation;
            int i2 = t4bVar.o;
            if ((i2 & Level.ALL_INT) != 0) {
                t4bVar.o = i2 - Level.ALL_INT;
            } else {
                t4bVar = new t4b(this, continuation);
            }
        } else {
            t4bVar = new t4b(this, continuation);
        }
        Object obj = t4bVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = t4bVar.o;
        if (i3 == 0) {
            hzg.W(obj);
            jsp jspVar = (jsp) pair.b;
            List list2 = (List) pair.c;
            if (jspVar == null || (d4bVar = jspVar.a) == null || (list = d4bVar.g) == null) {
                list = y9a.b;
            }
            ?? r0 = jspVar != null ? jspVar.b : 0;
            Object value2 = e6xVar.getValue();
            l4b l4bVar = value2 instanceof l4b ? (l4b) value2 : null;
            String str2 = l4bVar != null ? l4bVar.a.g : null;
            osp.a.getClass();
            ArrayList arrayListB = ksp.b(ispVar, list, str2);
            ArrayList arrayListA = ksp.a(ispVar, list2, str2);
            int i4 = str2 == null ? 1 : 0;
            t4bVar.h = arrayListB;
            t4bVar.i = arrayListA;
            str = "Remote";
            t4bVar.j = "Remote";
            t4bVar.k = r0;
            t4bVar.l = i4;
            t4bVar.o = 1;
            Object objB6 = v4bVar.B6(ispVar, t4bVar);
            if (objB6 == vo6Var) {
                return vo6Var;
            }
            r2 = r0;
            arrayList = arrayListA;
            obj = objB6;
            arrayList2 = arrayListB;
            i = i4;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = t4bVar.l;
            int i5 = t4bVar.k;
            String str3 = t4bVar.j;
            arrayList = t4bVar.i;
            arrayList2 = t4bVar.h;
            hzg.W(obj);
            str = str3;
            r2 = i5;
        }
        p5b p5bVar = new p5b(str, i != 0, (String) obj, (bah) null, false, 56);
        boolean z = r2 != 0;
        do {
            value = e6xVar.getValue();
            objA = (n4b) value;
            if (objA instanceof l4b) {
                l4b l4bVar2 = (l4b) objA;
                ArrayList arrayListT0 = CollectionsKt.t0(CollectionsKt.s0(arrayList2, arrayList), p5bVar);
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayListT0) {
                    if (hashSet.add(((p5b) obj2).a)) {
                        arrayList3.add(obj2);
                    }
                }
                objA = l4b.a(l4bVar2, null, null, new o4b(arrayList3, z), null, 23);
            }
        } while (!e6xVar.k(value, objA));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0237  */
    /* JADX WARN: Code duplicated, block: B:170:0x0382  */
    /* JADX WARN: Code duplicated, block: B:186:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:227:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:398:0x084c  */
    /* JADX WARN: Code duplicated, block: B:414:0x089c  */
    /* JADX WARN: Code duplicated, block: B:473:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:476:0x0abd  */
    /* JADX WARN: Code duplicated, block: B:483:0x0ad6  */
    /* JADX WARN: Code duplicated, block: B:508:0x0b45  */
    /* JADX WARN: Code duplicated, block: B:527:0x0b93  */
    /* JADX WARN: Code duplicated, block: B:544:0x0be3  */
    /* JADX WARN: Code duplicated, block: B:54:0x012f A[PHI: r0
  0x012f: PHI (r0v172 add) = (r0v169 add), (r0v173 add) binds: [B:48:0x011a, B:53:0x012d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:571:0x0c5b  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:90:0x020f A[PHI: r0 r1
  0x020f: PHI (r0v157 add) = (r0v155 add), (r0v156 add), (r0v160 add) binds: [B:83:0x01ee, B:88:0x020c, B:80:0x01cb] A[DONT_GENERATE, DONT_INLINE]
  0x020f: PHI (r1v93 j15) = (r1v91 j15), (r1v92 j15), (r1v95 j15) binds: [B:83:0x01ee, B:88:0x020c, B:80:0x01cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0124, code lost:
    
        if (r2 == r6) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013c, code lost:
    
        if (r0.emit(r1, r5) == r6) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0219, code lost:
    
        if (r0.emit(r1, r4) == r5) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r22v4, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [f04, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r30, kotlin.coroutines.Continuation r31) {
        /*
            Method dump skipped, instruction units count: 3230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
