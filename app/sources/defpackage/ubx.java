package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ubx extends v0r {
    public final Context a;
    public final v2y b;
    public final v2y c;
    public final v2y d;

    public ubx(Context context) {
        context.getClass();
        this.a = context;
        final byte b = 0;
        this.b = myh.b(new Function0(this) { // from class: sbx
            public final /* synthetic */ ubx c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                ubx ubxVar = this.c;
                switch (b2) {
                    case 0:
                        Uri uri = Uri.parse("stub-string-for-matching");
                        final ubx ubxVar2 = this.c;
                        int i = 3;
                        Class<ubx> cls = ubx.class;
                        final byte b3 = 0;
                        s0r s0rVar = new s0r("facebook_story", ubxVar2.b(uri, "stub-string-for-matching"), R.string.share_facebook_story, new q31(i, ubxVar2, cls, "buildFacebookStoryIntent", "buildFacebookStoryIntent(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", 0, (byte) 9), new Function1() { // from class: tbx
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                byte b4 = b3;
                                ubx ubxVar3 = ubxVar2;
                                Uri uri2 = (Uri) obj;
                                switch (b4) {
                                    case 0:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.facebook.katana", uri2, 1);
                                        break;
                                    default:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.instagram.android", uri2, 1);
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        final byte b4 = 1;
                        s0r s0rVar2 = new s0r("instagram_story", ubxVar2.c(Uri.parse("stub-string-for-matching"), "stub-string-for-matching"), R.string.share_instagram_stories, new q31(i, ubxVar2, cls, "buildInstagramStoryIntent", "buildInstagramStoryIntent(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", 0, (byte) 10), new Function1() { // from class: tbx
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                byte b5 = b4;
                                ubx ubxVar3 = ubxVar2;
                                Uri uri2 = (Uri) obj;
                                switch (b5) {
                                    case 0:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.facebook.katana", uri2, 1);
                                        break;
                                    default:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.instagram.android", uri2, 1);
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        Intent intent = new Intent("android.intent.action.SENDTO");
                        intent.putExtra("sms_body", "stub-string-for-matching");
                        intent.setData(Uri.parse("smsto:"));
                        return iz4.j(s0rVar, s0rVar2, new t0r("sms", intent, R.string.share_sms, new wyp(1, ubxVar2, v0r.class, "buildSmsIntent", "buildSmsIntent(Ljava/lang/String;)Landroid/content/Intent;", 0, (byte) 12)));
                    case 1:
                        return rr4.l("#", Integer.toHexString(ubxVar.a.getColor(R.color.cuttlefish_green_tint)));
                    default:
                        return rr4.l("#", Integer.toHexString(ubxVar.a.getColor(R.color.cuttlefish_green)));
                }
            }
        });
        final byte b2 = 1;
        this.c = myh.b(new Function0(this) { // from class: sbx
            public final /* synthetic */ ubx c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                ubx ubxVar = this.c;
                switch (b3) {
                    case 0:
                        Uri uri = Uri.parse("stub-string-for-matching");
                        final ubx ubxVar2 = this.c;
                        int i = 3;
                        Class<ubx> cls = ubx.class;
                        final byte b4 = 0;
                        s0r s0rVar = new s0r("facebook_story", ubxVar2.b(uri, "stub-string-for-matching"), R.string.share_facebook_story, new q31(i, ubxVar2, cls, "buildFacebookStoryIntent", "buildFacebookStoryIntent(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", 0, (byte) 9), new Function1() { // from class: tbx
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                byte b5 = b4;
                                ubx ubxVar3 = ubxVar2;
                                Uri uri2 = (Uri) obj;
                                switch (b5) {
                                    case 0:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.facebook.katana", uri2, 1);
                                        break;
                                    default:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.instagram.android", uri2, 1);
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        final byte b5 = 1;
                        s0r s0rVar2 = new s0r("instagram_story", ubxVar2.c(Uri.parse("stub-string-for-matching"), "stub-string-for-matching"), R.string.share_instagram_stories, new q31(i, ubxVar2, cls, "buildInstagramStoryIntent", "buildInstagramStoryIntent(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", 0, (byte) 10), new Function1() { // from class: tbx
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                byte b6 = b5;
                                ubx ubxVar3 = ubxVar2;
                                Uri uri2 = (Uri) obj;
                                switch (b6) {
                                    case 0:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.facebook.katana", uri2, 1);
                                        break;
                                    default:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.instagram.android", uri2, 1);
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        Intent intent = new Intent("android.intent.action.SENDTO");
                        intent.putExtra("sms_body", "stub-string-for-matching");
                        intent.setData(Uri.parse("smsto:"));
                        return iz4.j(s0rVar, s0rVar2, new t0r("sms", intent, R.string.share_sms, new wyp(1, ubxVar2, v0r.class, "buildSmsIntent", "buildSmsIntent(Ljava/lang/String;)Landroid/content/Intent;", 0, (byte) 12)));
                    case 1:
                        return rr4.l("#", Integer.toHexString(ubxVar.a.getColor(R.color.cuttlefish_green_tint)));
                    default:
                        return rr4.l("#", Integer.toHexString(ubxVar.a.getColor(R.color.cuttlefish_green)));
                }
            }
        });
        final byte b3 = 2;
        this.d = myh.b(new Function0(this) { // from class: sbx
            public final /* synthetic */ ubx c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                ubx ubxVar = this.c;
                switch (b4) {
                    case 0:
                        Uri uri = Uri.parse("stub-string-for-matching");
                        final ubx ubxVar2 = this.c;
                        int i = 3;
                        Class<ubx> cls = ubx.class;
                        final byte b5 = 0;
                        s0r s0rVar = new s0r("facebook_story", ubxVar2.b(uri, "stub-string-for-matching"), R.string.share_facebook_story, new q31(i, ubxVar2, cls, "buildFacebookStoryIntent", "buildFacebookStoryIntent(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", 0, (byte) 9), new Function1() { // from class: tbx
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                byte b6 = b5;
                                ubx ubxVar3 = ubxVar2;
                                Uri uri2 = (Uri) obj;
                                switch (b6) {
                                    case 0:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.facebook.katana", uri2, 1);
                                        break;
                                    default:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.instagram.android", uri2, 1);
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        final byte b6 = 1;
                        s0r s0rVar2 = new s0r("instagram_story", ubxVar2.c(Uri.parse("stub-string-for-matching"), "stub-string-for-matching"), R.string.share_instagram_stories, new q31(i, ubxVar2, cls, "buildInstagramStoryIntent", "buildInstagramStoryIntent(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", 0, (byte) 10), new Function1() { // from class: tbx
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                byte b7 = b6;
                                ubx ubxVar3 = ubxVar2;
                                Uri uri2 = (Uri) obj;
                                switch (b7) {
                                    case 0:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.facebook.katana", uri2, 1);
                                        break;
                                    default:
                                        uri2.getClass();
                                        ubxVar3.a.grantUriPermission("com.instagram.android", uri2, 1);
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        Intent intent = new Intent("android.intent.action.SENDTO");
                        intent.putExtra("sms_body", "stub-string-for-matching");
                        intent.setData(Uri.parse("smsto:"));
                        return iz4.j(s0rVar, s0rVar2, new t0r("sms", intent, R.string.share_sms, new wyp(1, ubxVar2, v0r.class, "buildSmsIntent", "buildSmsIntent(Ljava/lang/String;)Landroid/content/Intent;", 0, (byte) 12)));
                    case 1:
                        return rr4.l("#", Integer.toHexString(ubxVar.a.getColor(R.color.cuttlefish_green_tint)));
                    default:
                        return rr4.l("#", Integer.toHexString(ubxVar.a.getColor(R.color.cuttlefish_green)));
                }
            }
        });
    }

    @Override // defpackage.v0r
    public final List a() {
        return (List) this.b.getValue();
    }

    public final Intent b(Uri uri, String str) {
        Intent intent = new Intent("com.facebook.stories.ADD_TO_STORY");
        intent.setType("image/jpeg");
        intent.putExtra("com.facebook.platform.extra.APPLICATION_ID", this.a.getString(R.string.facebook_app_id));
        intent.putExtra("interactive_asset_uri", uri);
        intent.putExtra("content_url", str);
        intent.putExtra("top_background_color", (String) this.c.getValue());
        intent.putExtra("bottom_background_color", (String) this.d.getValue());
        return intent;
    }

    public final Intent c(Uri uri, String str) {
        Intent intent = new Intent("com.instagram.share.ADD_TO_STORY");
        intent.setType("image/jpeg");
        intent.putExtra("content_url", str);
        intent.putExtra("interactive_asset_uri", uri);
        intent.putExtra("top_background_color", (String) this.c.getValue());
        intent.putExtra("bottom_background_color", (String) this.d.getValue());
        return intent;
    }
}
