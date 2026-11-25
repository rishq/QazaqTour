package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.ContactsContract;
import android.util.Pair;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import com.canhub.cropper.CropImage$ActivityResult;
import com.canhub.cropper.CropImageActivity;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wj extends vj {
    public final /* synthetic */ byte a;

    public /* synthetic */ wj(boolean z) {
        this.a = (byte) 1;
    }

    @Override // defpackage.vj
    public final Intent a(Context context, Object obj) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                str.getClass();
                Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str);
                type.getClass();
                return type;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{str2});
                intentPutExtra.getClass();
                return intentPutExtra;
            case 2:
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) obj;
                intentSenderRequest.getClass();
                Intent intentPutExtra2 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
                intentPutExtra2.getClass();
                return intentPutExtra2;
            case 3:
                Uri uri = (Uri) obj;
                uri.getClass();
                Intent intentAddFlags = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uri).addFlags(1).addFlags(2);
                intentAddFlags.getClass();
                return intentAddFlags;
            case 4:
                sw6 sw6Var = (sw6) obj;
                sw6Var.getClass();
                Intent intent = new Intent(context, (Class<?>) CropImageActivity.class);
                Bundle bundle = new Bundle(2);
                bundle.putParcelable("CROP_IMAGE_EXTRA_SOURCE", sw6Var.a);
                bundle.putParcelable("CROP_IMAGE_EXTRA_OPTIONS", sw6Var.b);
                Unit unit = Unit.a;
                intent.putExtra("CROP_IMAGE_EXTRA_BUNDLE", bundle);
                return intent;
            case 5:
                Intent intent2 = (Intent) obj;
                intent2.getClass();
                return intent2;
            case 6:
                rcf rcfVar = (rcf) obj;
                rcfVar.getClass();
                int i = GalleryPagerActivity.r;
                return us5.j(context, rcfVar.a, new p8e(rcfVar.b, rcfVar.c));
            case 7:
                drh drhVar = (drh) obj;
                drhVar.getClass();
                if (drhVar instanceof crh) {
                    Intent intent3 = new Intent("android.intent.action.PICK");
                    crh crhVar = (crh) drhVar;
                    intent3.setType(crhVar.b.getType());
                    intent3.putExtra("android.intent.extra.ALLOW_MULTIPLE", crhVar.a);
                    return intent3;
                }
                if (drhVar instanceof lrh) {
                    Intent intent4 = new Intent("android.intent.action.PICK");
                    intent4.setType("video/*");
                    intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                    return intent4;
                }
                if (!(drhVar instanceof mrh)) {
                    k530.a();
                    return null;
                }
                Intent intent5 = new Intent("android.intent.action.GET_CONTENT");
                intent5.setType("*/*");
                intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent5.putExtra("android.intent.extra.MIME_TYPES", new String[]{bcg.ANY.getType(), "video/*"});
                return intent5;
            case 8:
                Intent intent6 = (Intent) obj;
                intent6.getClass();
                return intent6;
            default:
                ((Unit) obj).getClass();
                if (Build.VERSION.SDK_INT < 37) {
                    return new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Email.CONTENT_URI);
                }
                Intent intent7 = new Intent("android.provider.action.PICK_CONTACTS");
                intent7.putExtra("android.intent.extra.USE_SYSTEM_CONTACTS_PICKER", true);
                intent7.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent7.putExtra("android.provider.extra.PICK_CONTACTS_MATCH_ALL_DATA_FIELDS", false);
                intent7.putStringArrayListExtra("android.provider.extra.PICK_CONTACTS_REQUESTED_DATA_FIELDS", iz4.f("vnd.android.cursor.item/phone_v2", "vnd.android.cursor.item/email_v2"));
                return intent7;
        }
    }

    @Override // defpackage.vj
    public n030 b(Context context, Object obj) {
        switch (this.a) {
            case 0:
                ((String) obj).getClass();
                return null;
            case 1:
                String str = (String) obj;
                str.getClass();
                if (szr.n(context, str) == 0) {
                    return new n030(Boolean.TRUE);
                }
                return null;
            case 2:
            default:
                return super.b(context, obj);
            case 3:
                ((Uri) obj).getClass();
                return null;
        }
    }

    @Override // defpackage.vj
    public final Object c(Intent intent, int i) {
        Uri data;
        boolean z = false;
        Object objB = null;
        switch (this.a) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                if (intent == null || i != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra != null) {
                    for (int i2 : intArrayExtra) {
                        if (i2 == 0) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                return new ActivityResult(intent, i);
            case 3:
                return Boolean.valueOf(i == -1);
            case 4:
                if (intent != null) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("CROP_IMAGE_EXTRA_RESULT");
                    objB = (CropImage$ActivityResult) (parcelableExtra instanceof CropImage$ActivityResult ? parcelableExtra : null);
                }
                return (objB == null || i == 0) ? lw6.j : objB;
            case 5:
                if (intent == null) {
                    return null;
                }
                if (i != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                t8h t8hVar = u8h.d;
                try {
                    String stringExtra = intent.getStringExtra("feature_benefits_result");
                    if (stringExtra != null) {
                        t8hVar.getClass();
                        objB = t8hVar.b(cn3.V(ddc.Companion.serializer()), stringExtra);
                    }
                    break;
                } catch (Exception unused) {
                }
                return (ddc) objB;
            case 6:
                return Boolean.valueOf(i == 64);
            case 7:
                if (i == -1) {
                    return intent != null ? p9q.D(intent) : y9a.b;
                }
                return y9a.b;
            case 8:
                Pair pairCreate = Pair.create(Integer.valueOf(i), intent);
                pairCreate.getClass();
                return pairCreate;
            default:
                if (intent == null || (data = intent.getData()) == null || i != -1) {
                    return null;
                }
                return data;
        }
    }

    public /* synthetic */ wj(byte b) {
        this.a = b;
    }
}
