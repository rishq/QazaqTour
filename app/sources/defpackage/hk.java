package defpackage;

import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResult;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.connections.integrations.permission.ConnectPermissionPromptFragment;
import com.alltrails.invalid.localmunity.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;
import com.alltrails.invalid.localmunity.connections.integrations.permission.a;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.list.createactivity.collablists.result.CreateListFragmentResult;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementResult;
import com.alltrails.infra.permissions.android.PermissionDialog;
import com.alltrails.trails.gallery.ui.interop.TrailGalleryFragment;
import com.canhub.cropper.CropImageActivity;
import com.canhub.cropper.CropImageView;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hk implements uj {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hk(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.uj
    public final void a(Object obj) {
        Uri data;
        byte b = this.b;
        Continuation continuation = null;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((Function1) ((uhl) obj2).getValue()).invoke(obj);
                break;
            case 1:
                BasePhotoUploadFragment basePhotoUploadFragment = (BasePhotoUploadFragment) obj2;
                if (((Boolean) obj).booleanValue()) {
                    basePhotoUploadFragment.d0();
                }
                break;
            case 2:
                ConnectPermissionPromptFragment connectPermissionPromptFragment = (ConnectPermissionPromptFragment) obj2;
                Uri uri = (Uri) obj;
                hw5 hw5Var = ConnectPermissionPromptFragment.i;
                if (uri != null) {
                    a aVar = (a) connectPermissionPromptFragment.e.getValue();
                    d0e d0eVar = aVar.c;
                    d0eVar.getClass();
                    cl20 cl20Var = d0eVar.d;
                    ((kw5) d0eVar.c).getClass();
                    kw5 kw5Var = aVar.e;
                    ConnectionIntegrationsFragmentConfig.Contacts contacts = new ConnectionIntegrationsFragmentConfig.Contacts(((ow5) aVar.d.U4()).c.getB(), uri);
                    kw5Var.getClass();
                    cl20Var.b(new mw5(contacts));
                }
                break;
            case 3:
                qs6.a((qs6) obj2, (ActivityResult) obj);
                break;
            case 4:
                tw6 tw6Var = (tw6) obj2;
                ActivityResult activityResult = (ActivityResult) obj;
                CropImageActivity cropImageActivity = (CropImageActivity) tw6Var.b.b;
                if (activityResult.b != -1) {
                    cropImageActivity.u();
                } else {
                    Intent intent = activityResult.c;
                    if (intent == null || (data = intent.getData()) == null) {
                        data = tw6Var.e;
                    }
                    if (data != null) {
                        cropImageActivity.c = data;
                        CropImageView cropImageView = cropImageActivity.e;
                        if (cropImageView != null) {
                            cropImageView.setImageUriAsync(data);
                        }
                    } else {
                        cropImageActivity.u();
                    }
                }
                break;
            case 5:
                CustomRouteDetailsActivity customRouteDetailsActivity = (CustomRouteDetailsActivity) obj2;
                int i = CustomRouteDetailsActivity.z;
                if (((Boolean) obj).booleanValue()) {
                    ka7 ka7VarV = customRouteDetailsActivity.v();
                    ka7VarV.getClass();
                    ln1.f0(a930.G(ka7VarV), null, null, new z97(ka7VarV, continuation, (byte) 0), 3);
                } else if (!customRouteDetailsActivity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    xh xhVar = new xh("PermissionDialog", customRouteDetailsActivity, new gsn((byte) 27), new sxn(1, PermissionDialog.v, lwp.class, "newInstance", "newInstance(Lcom/alltrails/alltrails/permissions/RationaleDialogContent$Text;)Lcom/alltrails/infra/permissions/android/PermissionDialog;", 0, (byte) 27), new j6f(new b77(customRouteDetailsActivity, (byte) 1), new nj5((byte) 28), (byte) 1));
                    String string = customRouteDetailsActivity.getString(R.string.permission_prompt_allow_files_title);
                    string.getClass();
                    String string2 = customRouteDetailsActivity.getString(R.string.permission_prompt_allow_files_description);
                    string2.getClass();
                    xhVar.I(new vyr(string, string2, customRouteDetailsActivity.getString(R.string.permission_prompt_never_mind), 4));
                }
                break;
            case 6:
                GuideActivity guideActivity = (GuideActivity) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i2 = GuideActivity.C;
                if (zBooleanValue) {
                    guideActivity.H().G6();
                }
                break;
            case 7:
                ((d81) obj2).invoke((ActivityResult) obj);
                break;
            case 8:
                List list = (List) obj;
                cv5 cv5Var = RecordingDetailFragment.P;
                list.getClass();
                dfs dfsVarE0 = ((RecordingDetailFragment) obj2).e0();
                Set setQ0 = CollectionsKt.Q0(list);
                setQ0.getClass();
                ln1.f0(a930.G(dfsVarE0), null, null, new riq((Object) dfsVarE0, (Object) setQ0, continuation, (byte) 19), 3);
                break;
            case 9:
                SubscriptionManagementResult subscriptionManagementResult = (SubscriptionManagementResult) obj;
                subscriptionManagementResult.getClass();
                ((i00) obj2).invoke(subscriptionManagementResult);
                break;
            case 10:
                TrailGalleryFragment trailGalleryFragment = (TrailGalleryFragment) obj2;
                if (((Boolean) obj).booleanValue()) {
                    trailGalleryFragment.m.a(new crh(true), null);
                }
                break;
            default:
                UserContentListActivity userContentListActivity = (UserContentListActivity) obj2;
                CreateListFragmentResult createListFragmentResult = (CreateListFragmentResult) obj;
                int i3 = UserContentListActivity.Q;
                createListFragmentResult.getClass();
                if (createListFragmentResult instanceof CreateListFragmentResult.DeleteList) {
                    userContentListActivity.K().C6();
                    break;
                } else if (createListFragmentResult instanceof CreateListFragmentResult.LeaveCollaborativeList) {
                    userContentListActivity.J().G6(((CreateListFragmentResult.LeaveCollaborativeList) createListFragmentResult).b);
                    break;
                } else if (createListFragmentResult.equals(CreateListFragmentResult.ShowOwnershipTransfer.b)) {
                    userContentListActivity.J().L6();
                    break;
                } else if (!createListFragmentResult.equals(CreateListFragmentResult.NoActionRequired.b)) {
                    k530.a();
                    break;
                }
                break;
        }
    }
}
