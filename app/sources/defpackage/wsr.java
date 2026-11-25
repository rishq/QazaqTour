package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wsr[], still in use, count: 1, list:
  (r0v1 wsr[]) from 0x0058: CONSTRUCTOR (r0v1 wsr[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:89) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wsr {
    NEW_FOLLOWERS_FOLLOW_REQUESTS(R.string.notification_settings_item_new_followers_follow_requests, R.string.notification_channel_key_community_new_followers_follow_requests),
    NEW_LIKES(R.string.notification_settings_item_new_likes, R.string.notification_channel_key_community_new_likes),
    NEW_COMMENTS(R.string.notification_settings_item_comments, R.string.notification_channel_key_community_new_comments),
    PRODUCT_OFFERS_DISCOUNTS(R.string.notification_settings_item_offers_discounts, R.string.notification_channel_key_product_push_offers_discounts),
    PRODUCT_TIPS_UPDATES(R.string.notification_settings_item_tips_updates_howto, R.string.notification_channel_key_product_push_tips_updates);

    public static final /* synthetic */ yra e;
    public final int b;
    public final int c;

    static {
        e = new yra(wsrVarArr);
    }

    public wsr(int i, int i2) {
        super(str, i);
        this.b = i;
        this.c = i2;
    }

    public static wra getEntries() {
        return e;
    }

    public static wsr valueOf(String str) {
        return (wsr) Enum.valueOf(wsr.class, str);
    }

    public static wsr[] values() {
        return (wsr[]) d.clone();
    }

    public final String getDisplayName(Context context) {
        context.getClass();
        String string = context.getString(this.b);
        string.getClass();
        return string;
    }

    public final int getDisplayNameResId() {
        return this.b;
    }

    public final int getImportanceLevel() {
        return 3;
    }

    public final String getKey(Context context) {
        context.getClass();
        String string = context.getString(this.c);
        string.getClass();
        return string;
    }

    public final int getKeyResId() {
        return this.c;
    }
}
