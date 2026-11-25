package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class si10 {
    public static ti10 a(Context context) {
        context.getClass();
        String string = context.getString(R.string.mod_upsell_error_cannot_upgrade_existing_title);
        String strP = sh5.p(context, R.string.mod_upsell_error_cannot_upgrade_existing_description, string);
        String string2 = context.getString(R.string.mod_upsell_error_cannot_upgrade_existing_cta);
        return new ti10(string, strP, string2, sh5.p(context, R.string.mod_upsell_error_cannot_upgrade_existing_dismiss, string2));
    }

    public final egh serializer() {
        return ri10.a;
    }
}
