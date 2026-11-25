package defpackage;

import androidx.health.platform.client.error.ErrorStatus;
import androidx.health.platform.client.proto.k;
import com.qazaqtour.invalid.localmunity.connections.friendsuggestionspage.FriendSuggestionsFragment;
import com.qazaqtour.qazaqtour.ui.gdpremailsignup.GdprEmailSignupFragment;
import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListFragment;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import com.qazaqtour.qazaqtour.ui.navigator.listdetails.ListDetailsFragment;
import com.qazaqtour.qazaqtour.ui.settings.facebookconnection.FacebookConnectionFragment;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfileFragment;
import com.qazaqtour.qazaqtour.ui.user.followlists.FollowListsFragment;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ca6 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca6(Object obj, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        cm5 cm5Var;
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return (ol20) ((hw) obj).invoke();
            case 1:
                return (ol20) ((bd6) obj).invoke();
            case 2:
                return (ol20) ((bd6) obj).invoke();
            case 3:
                return (CreateListFragment) obj;
            case 4:
                return (ol20) ((ca6) obj).invoke();
            case 5:
                return new fs9((gs9) obj);
            case 6:
                return (EditProfileFragment) obj;
            case 7:
                return (ol20) ((ca6) obj).invoke();
            case 8:
                return (ol20) ((hz9) obj).invoke();
            case 9:
                xta xtaVarS = k.s();
                ErrorStatus errorStatus = (ErrorStatus) obj;
                int i = errorStatus.c;
                xtaVarS.c();
                ((k) xtaVarS.c).u(i);
                String str = errorStatus.d;
                if (str != null) {
                    xtaVarS.c();
                    ((k) xtaVarS.c).v(str);
                }
                return (k) xtaVarS.b();
            case 10:
                return u.p(new StringBuilder("Flag "), ((sva) obj).a, " evaluation returned a null result.");
            case 11:
                iya iyaVar = (iya) obj;
                dax daxVar = iyaVar.e;
                va0 va0Var = iyaVar.a;
                jt5 jt5Var = va0Var.a;
                to6 to6Var = iyaVar.f;
                io6 io6Var = va0Var.f;
                l91 l91Var = (l91) daxVar;
                l91Var.getClass();
                to6Var.getClass();
                return new dxc(l91Var, iyaVar, jt5Var, to6Var, io6Var, l91Var.a, l91Var.c.get());
            case 12:
                return (FacebookConnectionFragment) obj;
            case 13:
                return (ol20) ((ca6) obj).invoke();
            case 14:
                return (ol20) ((b5d) obj).invoke();
            case 15:
                return (ol20) ((b5d) obj).invoke();
            case 16:
                return (FollowListsFragment) obj;
            case 17:
                return (ol20) ((ca6) obj).invoke();
            case 18:
                return (FriendSuggestionsFragment) obj;
            case 19:
                return (ol20) ((ca6) obj).invoke();
            case 20:
                return (GalleryPagerFragment) obj;
            case 21:
                return (ol20) ((ca6) obj).invoke();
            case 22:
                return (GdprEmailSignupFragment) obj;
            case 23:
                return (ol20) ((ca6) obj).invoke();
            case 24:
                return Boolean.valueOf(((n2s) ((z2s) ((vif) obj).p).a.getValue()).c.b > 1.0f);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                hvh hvhVar = (hvh) obj;
                if (!((Boolean) ((nqw) hvhVar.g).getValue()).booleanValue() && (cm5Var = hvhVar.c) != null) {
                    cm5Var.o();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                x0i x0iVar = (x0i) obj;
                xo00 xo00VarO = zlv.o(CollectionsKt.J(x0iVar.a.h().k), w0i.b);
                Iterator it = xo00VarO.a.iterator();
                Object obj2 = null;
                while (it.hasNext()) {
                    Object objInvoke = xo00VarO.b.invoke(it.next());
                    y0i y0iVar = (y0i) objInvoke;
                    if (y0iVar.a.o <= ((Number) x0iVar.b.invoke(x0iVar, y0iVar)).intValue()) {
                        obj2 = objInvoke;
                    }
                }
                return (y0i) obj2;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                goj gojVar = (goj) ((t8i) obj).a.c;
                if (!gojVar.c) {
                    if (gojVar.d) {
                        gyq.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    gojVar.a();
                    gojVar.d = true;
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return (ListDetailsFragment) obj;
            default:
                return (ol20) ((ca6) obj).invoke();
        }
    }
}
