package defpackage;

import android.content.res.Resources;
import android.widget.ImageView;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.a;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dqc {
    public static final void a(ImageView imageView, a aVar, Resources resources) {
        Integer numValueOf;
        String str;
        int i;
        String string;
        int i2;
        aVar.getClass();
        resources.getClass();
        imageView.setVisibility(!aVar.equals(a.d.INSTANCE) ? 0 : 8);
        boolean z = aVar instanceof a.c;
        Integer numValueOf2 = null;
        if (z) {
            int i3 = cqc.b[((a.c) aVar).getLevel().ordinal()];
            if (i3 == 1) {
                i2 = R.string.privacy_preference_level_public;
            } else if (i3 == 2) {
                i2 = R.string.privacy_preference_level_followers_only;
            } else {
                if (i3 != 3) {
                    k530.a();
                    return;
                }
                i2 = R.string.privacy_preference_level_private;
            }
            numValueOf = Integer.valueOf(i2);
        } else {
            if (!(aVar instanceof a.C0032a) && !(aVar instanceof a.d)) {
                k530.a();
                return;
            }
            numValueOf = null;
        }
        if (numValueOf == null || (string = resources.getString(numValueOf.intValue())) == null) {
            str = "";
        } else {
            String string2 = resources.getString(R.string.privacy_preference_level_description);
            string2.getClass();
            str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        }
        imageView.setContentDescription(str);
        if (z) {
            int i4 = cqc.b[((a.c) aVar).getLevel().ordinal()];
            if (i4 == 1) {
                i = R.drawable.ic_denali_globe;
            } else if (i4 == 2) {
                i = R.drawable.ic_denali_community;
            } else {
                if (i4 != 3) {
                    k530.a();
                    return;
                }
                i = R.drawable.ic_denali_lock;
            }
            numValueOf2 = Integer.valueOf(i);
        } else if (!(aVar instanceof a.C0032a) && !(aVar instanceof a.d)) {
            k530.a();
            return;
        }
        if (numValueOf2 != null) {
            imageView.setImageResource(numValueOf2.intValue());
        }
    }
}
