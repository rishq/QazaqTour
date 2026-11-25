package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.view.MenuItem;
import android.view.textclassifier.TextClassification;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import com.alltrails.alltrails.ui.photo.TrackDetailsPhotoFragment;
import com.alltrails.alltrails.ui.photo.UserPhotoFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o91 implements MenuItem.OnMenuItemClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o91(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ljy) obj2).d.invoke(((p91) obj).a);
                return true;
            case 1:
                menuItem.getClass();
                ((GalleryPagerFragment) obj2).b0().E6((ccq) obj, r6q.TrailDetails);
                return true;
            case 2:
                Context context = (Context) obj2;
                TextClassification textClassification = (TextClassification) obj;
                String text = textClassification.getText();
                PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                if (Build.VERSION.SDK_INT >= 34) {
                    n7.s(activity);
                } else {
                    activity.send();
                }
                return true;
            case 3:
                ((TrackDetailsPhotoFragment) obj2).u.E6((ccq) obj, r6q.ActivityPhotos);
                return false;
            default:
                ((UserPhotoFragment) obj2).A.E6((ccq) obj, r6q.UserProfilePhotos);
                return false;
        }
    }
}
