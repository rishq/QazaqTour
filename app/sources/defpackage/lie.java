package defpackage;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lie {
    public static final List b = a.c("com.google.android.apps.messaging");
    public final Context a;

    public lie(Context context) {
        context.getClass();
        this.a = context;
    }

    public final void a(HashMap map, Intent intent, Uri uri) {
        Context context = this.a;
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        listQueryIntentActivities.getClass();
        if (listQueryIntentActivities.isEmpty()) {
            return;
        }
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            if (!map.containsKey(resolveInfo.activityInfo.packageName)) {
                Intent intent2 = new Intent(intent);
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                map.put(resolveInfo.activityInfo.packageName, intent2);
                if (uri != null) {
                    context.grantUriPermission(resolveInfo.activityInfo.packageName, uri, 1);
                }
            }
        }
    }

    public final tnt b(Uri uri, String str, String str2) {
        Context context;
        uri.getClass();
        str2.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            String strH = fbu.h(uri, "handleSharingFile - ");
            new s5d((byte) 2);
            gvp gvpVar = new gvp("GenericShareIntentBuilder", strH);
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
            lgjVar.f(gvpVar);
            HashMap map = new HashMap();
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.SUBJECT", str2);
            intent.putExtra("android.intent.extra.TEXT", str);
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.addFlags(1);
            intent.setType("image/*");
            a(map, intent, uri);
            map.remove("com.facebook.katana");
            map.remove("com.facebook.orca");
            map.remove("com.android.mms");
            map.remove("com.Slack");
            Intent intent2 = new Intent();
            intent2.setAction("android.intent.action.SEND");
            intent2.putExtra("android.intent.extra.SUBJECT", str2);
            intent2.putExtra("android.intent.extra.TEXT", str);
            intent2.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
            a(map, intent2, null);
            Intent intent3 = new Intent();
            intent3.setAction("android.intent.action.SEND");
            intent3.putExtra("android.intent.extra.STREAM", uri);
            intent3.addFlags(1);
            intent3.setType("image/*");
            a(map, intent3, uri);
            ArrayList arrayList = new ArrayList();
            Serializable[] serializableArr = d0f.j;
            for (int i = 0; i < 16; i++) {
                Serializable serializable = serializableArr[i];
                Intent intent4 = (Intent) map.get(serializable);
                if (intent4 != null) {
                    p310.c(map).remove(serializable);
                    arrayList.add(intent4);
                }
            }
            arrayList.addAll(map.values());
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            ((ykg) lgjVar.o()).g(gvpVar, new ruw("Intents selected and ordered", gvpVar.asSpanRoot()), hvw.a("Intents selected and ordered"));
            String str3 = !StringsKt.T("") ? "" : null;
            if (str3 != null) {
                ((ykg) lgjVar.o()).g(gvpVar, new ruw(str3, gvpVar.asSpanRoot()), hvw.a(str3));
            }
            lgjVar.c(gvpVar);
            return new tnt(intent, intentArr, 4);
        }
        Intent intent5 = new Intent();
        intent5.setAction("android.intent.action.SEND");
        intent5.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
        intent5.putExtra("android.intent.extra.SUBJECT", str2);
        intent5.putExtra("android.intent.extra.TITLE", str2);
        intent5.putExtra("android.intent.extra.TEXT", str);
        intent5.setFlags(1);
        Map mapE = sjk.e(new Pair("com.instagram.android", "com.instagram.share.handleractivity.ShareHandlerActivity"), new Pair("com.google.android.gm", "com.google.android.gm.ComposeActivityGmailExternal"));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = mapE.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            context = this.a;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            Iterator it2 = it;
            Intent intent6 = new Intent();
            intent6.setAction("android.intent.action.SEND");
            intent6.addFlags(1);
            intent6.addFlags(268435456);
            intent6.putExtra("android.intent.extra.SUBJECT", str2);
            intent6.putExtra("android.intent.extra.TEXT", str);
            intent6.putExtra("android.intent.extra.STREAM", uri);
            intent6.setPackage(str4);
            intent6.setType("image/*");
            intent6.setComponent(new ComponentName(str4, str5));
            PackageManager packageManager = context.getPackageManager();
            packageManager.getClass();
            List listW = w7.w(packageManager, intent6);
            if (listW.size() == 1) {
                context.grantUriPermission(str4, uri, 1);
            } else {
                y.c("GenericShareIntentBuilder", "resolve info list must be 1 for " + str4 + " target. Size: " + listW.size(), true);
                intent6 = null;
            }
            if (intent6 != null) {
                arrayList2.add(intent6);
            }
            it = it2;
        }
        y.a("GenericShareIntentBuilder", "Initial intents " + arrayList2);
        Intent intent7 = new Intent();
        intent7.setAction("android.intent.action.SEND");
        intent7.setType("image/*");
        intent7.putExtra("android.intent.extra.SUBJECT", str2);
        intent7.putExtra("android.intent.extra.TEXT", str);
        intent7.putExtra("android.intent.extra.STREAM", uri);
        intent7.setFlags(1);
        Bundle bundle = new Bundle();
        PackageManager packageManager2 = context.getPackageManager();
        packageManager2.getClass();
        for (ResolveInfo resolveInfo : w7.w(packageManager2, intent7)) {
            d6e.C("Image sharing supported by ", resolveInfo.activityInfo.packageName, "GenericShareIntentBuilder");
            context.grantUriPermission(resolveInfo.activityInfo.packageName, uri, 1);
            if (!b.contains(resolveInfo.activityInfo.packageName)) {
                String str6 = resolveInfo.activityInfo.packageName;
                Bundle bundle2 = new Bundle();
                bundle2.putString("android.intent.extra.MIME_TYPES", "image/*");
                bundle2.putParcelable("android.intent.extra.STREAM", uri);
                Unit unit = Unit.a;
                bundle.putBundle(str6, bundle2);
            }
        }
        return new tnt(intent5, arrayList2.isEmpty() ? null : (Intent[]) arrayList2.toArray(new Intent[0]), bundle.isEmpty() ? null : bundle);
    }

    public final tnt c(Uri uri, String str, String str2) {
        str.getClass();
        str2.getClass();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
        intent.putExtra("android.intent.extra.SUBJECT", str);
        intent.putExtra("android.intent.extra.TITLE", str);
        intent.putExtra("android.intent.extra.TEXT", str2);
        if (uri != null) {
            intent.setClipData(ClipData.newUri(this.a.getContentResolver(), "Thumbnail", uri));
            intent.setFlags(1);
        }
        return new tnt(intent, (Intent[]) null, 6);
    }
}
