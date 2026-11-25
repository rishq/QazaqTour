package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.compose.foundation.lazy.layout.b;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuOfflineDialog;
import io.embrace.android.embracesdk.internal.api.delegate.EmbraceInternalInterfaceImpl;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y2e implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y2e(byte b, Object obj, Function1 function1) {
        this.b = b;
        this.c = function1;
        this.d = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v2 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        kl0 kl0Var;
        Object value;
        Object objA;
        byte b = this.b;
        int iD = 0;
        Long lValueOf = 0;
        pair = null;
        Pair pair = null;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                nqq nqqVar = (nqq) obj;
                Function1 function1 = (Function1) obj2;
                if (nqqVar != null) {
                    function1.invoke(new w30(nqqVar.a));
                }
                return Unit.a;
            case 1:
                ((Function1) obj2).invoke((zae) obj);
                return Unit.a;
            case 2:
                ((l9e) obj).getClass();
                return new z9q((i9e) obj2);
            case 3:
                ecl eclVar = (ecl) obj2;
                ((wce) obj).Z(eclVar.a, eclVar.g, eclVar.b, true);
                return Unit.a;
            case 4:
                Uri uri = (Uri) obj2;
                ContentResolver contentResolverV = ((hze) obj).b.v();
                long jLongValue = 0;
                if (contentResolverV != null && (assetFileDescriptorOpenAssetFileDescriptor = contentResolverV.openAssetFileDescriptor(uri, "r")) != null) {
                    try {
                        long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                        lValueOf = length >= 0 ? Long.valueOf(length) : 0;
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                        if (lValueOf != 0) {
                            jLongValue = lValueOf.longValue();
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(assetFileDescriptorOpenAssetFileDescriptor, th);
                            throw th2;
                        }
                    }
                }
                return Long.valueOf(jLongValue);
            case 5:
                ((f6f) obj).c.setValue(Boolean.TRUE);
                g4k g4kVar = (g4k) ((q5f) obj2).a;
                z1k z1kVar = g4kVar.f;
                cl0 cl0Var = cl0.Layers;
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
                z1kVar.n6(new ppj(cl0Var, kl0Var));
                return Unit.a;
            case 6:
                b53 b53Var = (b53) obj;
                y2e y2eVar = (y2e) obj2;
                b53Var.getClass();
                if (!b53Var.d) {
                    b53Var.d = true;
                    ln1.f0(b53Var.a, null, null, new gw(b53Var, y2eVar, lValueOf, (byte) 10), 3);
                }
                return Unit.a;
            case 7:
                ((mbf) obj).invoke(Long.valueOf(((ncf) obj2).j));
                return Unit.a;
            case 8:
                ((mbf) obj).invoke(Long.valueOf(((ncf) obj2).j));
                return Unit.a;
            case 9:
                ((mbf) obj).invoke(Long.valueOf(((scf) obj2).a.j));
                return Unit.a;
            case 10:
                ((Function1) obj2).invoke(new aef(((cgf) obj).a));
                return Unit.a;
            case 11:
                q3c q3cVar = (q3c) obj;
                l8b l8bVar = (l8b) obj2;
                q3cVar.getClass();
                if (l8bVar instanceof e8b) {
                    q3cVar.E6();
                } else if ((l8bVar instanceof c8b) || (l8bVar instanceof d8b)) {
                    q3cVar.B6(true);
                } else if (l8bVar instanceof i8b) {
                    q3cVar.V6();
                } else if (l8bVar instanceof f8b) {
                    q3cVar.G6(false);
                } else if (l8bVar instanceof j8b) {
                    ln1.f0(a930.G(q3cVar), null, null, new o0c(q3cVar, lValueOf, (byte) 5), 3);
                } else if (l8bVar instanceof k8b) {
                    HomepageState homepageState = (HomepageState) q3cVar.r2.b.getValue();
                    if (homepageState instanceof HomepageState.InputMode) {
                        q3cVar.k7(((HomepageState.InputMode) homepageState).c);
                    }
                } else if (l8bVar instanceof h8b) {
                    ((dab) q3cVar.k).e();
                    q3cVar.i7(HomepageState.Default.c);
                } else if (!(l8bVar instanceof g8b)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            case 12:
                Context context = (Context) obj2;
                swf swfVar = ((hkf) obj).h;
                swfVar.getClass();
                context.getClass();
                ((xiv) swfVar.c).a(context);
                return Unit.a;
            case 13:
                ((Function1) obj2).invoke(((erf) obj).getEvent());
                return Unit.a;
            case 14:
                HomepageFragment homepageFragment = (HomepageFragment) obj;
                c56 c56Var = HomepageFragment.G;
                homepageFragment.u.g((rd) obj2);
                homepageFragment.b0().O6();
                return Unit.a;
            case 15:
                ((Function1) obj2).invoke((gng) obj);
                return Unit.a;
            case 16:
                ((Function1) obj2).invoke(((xa6) obj).b);
                return Unit.a;
            case 17:
                long j = ((brg) ((erg) obj2).b).a;
                e6x e6xVar = ((uqg) ((pog) obj)).m;
                do {
                    value = e6xVar.getValue();
                    objA = (yrg) value;
                    if (objA instanceof prg) {
                        objA = prg.a((prg) objA, null, null, new jrg(j), null, false, false, null, null, null, 65503);
                    }
                } while (!e6xVar.k(value, objA));
                return Unit.a;
            case 18:
                long j2 = ((jrg) ((lrg) obj2)).a;
                uqg uqgVar = (uqg) ((pog) obj);
                uqgVar.getClass();
                ln1.f0(a930.G(uqgVar), null, null, new sqg(uqgVar, j2, null, (byte) 1), 3);
                return Unit.a;
            case 19:
                return new EmbraceInternalInterfaceImpl((xs5) obj, ((ktp) ((itp) obj2)).c);
            case 20:
                InviteInformationModalDialog inviteInformationModalDialog = (InviteInformationModalDialog) obj2;
                ((uhl) obj).setValue(Boolean.TRUE);
                xcj xcjVar = inviteInformationModalDialog.t;
                if (xcjVar == null) {
                    Intrinsics.l("logCollabListModalAnalytics");
                    throw null;
                }
                xcj.f(xcjVar, ((l220) inviteInformationModalDialog.v.getValue()).a, f6l.InviteCollaboratorsModal);
                inviteInformationModalDialog.w.invoke();
                return Unit.a;
            case 21:
                k930 k930Var = (k930) obj;
                xd5 xd5Var = (xd5) ((ConcurrentHashMap) k930Var.c).remove(obj2);
                if (xd5Var != null) {
                    byte b2 = 21;
                    ((ConcurrentHashMap) k930Var.d).put(obj2, cn1.i0(xd5Var, new uxd(obj2, k930Var, b2), new y2e(k930Var, obj2, b2)));
                }
                return Unit.a;
            case 22:
                Function0 function0 = (Function0) obj2;
                if (!((ooh) obj).d) {
                    function0.invoke();
                }
                return Unit.a;
            case 23:
                xfy xfyVar = (xfy) obj2;
                vie vieVar = (vie) ((w5x) obj).getValue();
                if (vieVar != null) {
                    xfyVar.c(vieVar);
                }
                return Unit.a;
            case 24:
                ((Function1) obj2).invoke(new zs1((ls1) obj));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                q0k q0kVar = (q0k) obj;
                uhl uhlVar = (uhl) obj2;
                if (q0kVar != null) {
                    uhlVar.setValue(q0kVar);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new LayerMenuOfflineDialog((String) obj, (String) obj2);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                yth ythVar = (yth) obj;
                Function2 function2 = (Function2) obj2;
                ((nqw) ythVar.d).setValue(Boolean.FALSE);
                uhl uhlVar2 = ythVar.c;
                Integer num = (Integer) ((nqw) uhlVar2).getValue();
                if (num != null) {
                    int iIntValue = num.intValue();
                    float fG = ythVar.e.g();
                    float f = ythVar.a;
                    int i = ythVar.b;
                    if (i > 0 && f > 0.0f) {
                        iD = ixr.d(gmk.b(fG / f), 0, i - 1);
                    }
                    if (iIntValue == iD) {
                        ((nqw) uhlVar2).setValue(null);
                    }
                    Pair pair2 = new Pair(num, Integer.valueOf(iD));
                    if (iIntValue != iD) {
                        pair = pair2;
                    }
                }
                if (pair != null) {
                    function2.invoke(Integer.valueOf(((Number) pair.b).intValue()), Integer.valueOf(((Number) pair.c).intValue()));
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ywh ywhVar = (ywh) obj2;
                gwh gwhVar = (gwh) ((k49) obj).getValue();
                return new hwh(ywhVar, gwhVar, new b((IntRange) ((ozh) ywhVar.d.f).getValue(), gwhVar));
            default:
                ((Function1) obj2).invoke((bfi) obj);
                return Unit.a;
        }
    }

    public /* synthetic */ y2e(Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }
}
