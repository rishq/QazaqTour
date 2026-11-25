package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.alltrails.invalid.localmunity.notifications.NotificationsInboxFragment;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileFragment;
import com.alltrails.alltrails.ui.util.LocationPromptFragment;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.tagcloud.TagCloud;
import com.braze.models.cards.Card;
import com.braze.ui.actions.UriAction;
import com.braze.ui.contentcards.view.BaseContentCardView;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class du implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ du(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        Object[] objArr = 0;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                iu iuVar = (iu) obj3;
                ln1.f0((to6) iuVar.g, null, null, new fu((List) obj2, iuVar, (SaveToListItem) obj, (Continuation) null), 3);
                break;
            case 1:
                BaseContentCardView.m71bindViewHolder$lambda0((BaseContentCardView) obj3, (Card) obj2, (UriAction) obj, view);
                break;
            case 2:
                ln1.f0((to6) obj3, null, null, new ym7(obj2, obj, (Continuation) (objArr == true ? 1 : 0), (byte) 23), 3);
                break;
            case 3:
                yob yobVar = (yob) obj2;
                LocationPromptFragment locationPromptFragment = (LocationPromptFragment) ((jt) obj3).d;
                ((b6v) obj).getAbsoluteAdapterPosition();
                Fragment parentFragment = locationPromptFragment.getParentFragment();
                if (parentFragment != null && (parentFragment instanceof EditProfileFragment)) {
                    veb vebVar = yobVar.e;
                    if (vebVar != null) {
                        k8j k8jVar = vebVar.d;
                        Resources resources = locationPromptFragment.getResources();
                        resources.getClass();
                        String strK = bb20.K(resources, vebVar.b, k8jVar != null ? k8jVar.getRegionName() : null, k8jVar != null ? k8jVar.getCountryName() : null);
                        String objectId = yobVar.getObjectId();
                        objectId.getClass();
                        mgl mglVar = ((EditProfileFragment) parentFragment).a0().i;
                        Object objD = mglVar.d();
                        if (objD != null) {
                            mglVar.k(mz9.a((mz9) objD, null, null, null, null, null, objectId, new kdr(strK), null, null, null, null, false, 3999));
                        }
                    }
                }
                Context context = locationPromptFragment.getContext();
                Object systemService = context != null ? context.getSystemService("input_method") : null;
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(locationPromptFragment.c0().getWindowToken(), 0);
                }
                locationPromptFragment.U();
                break;
            case 4:
                y7n y7nVar = (y7n) obj3;
                qig qigVar = (qig) obj;
                y7nVar.b((r7n) obj2);
                qigVar.getClass();
                tcn tcnVar = y7nVar.b;
                NotificationsInboxFragment notificationsInboxFragment = (NotificationsInboxFragment) tcnVar.b.g;
                notificationsInboxFragment.getClass();
                fdn fdnVar = notificationsInboxFragment.a0().k;
                fdnVar.getClass();
                r7n r7nVarR = iym.r(qigVar.b);
                if (r7nVarR != null) {
                    fdnVar.c.put(new uzs(r7nVarR.e()), qig.a(qigVar, null, !qigVar.c, 27));
                    fdnVar.d.a(Unit.a);
                }
                tcnVar.c.a(qigVar);
                break;
            case 5:
                TagCloud.d((TagCloud) obj3, (i6y) obj2, (TextView) obj);
                break;
            default:
                ((s5p) obj3).invoke(((a6z) obj2).b, ((a6z) obj).b);
                break;
        }
    }
}
