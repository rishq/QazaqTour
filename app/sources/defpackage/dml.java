package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import ch.qos.logback.core.joran.action.Action;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dml {
    public static final dml a;
    public static final ArrayList b;
    public static final AtomicBoolean c;
    public static final Integer[] d;

    static {
        dml dmlVar = new dml();
        a = dmlVar;
        b = dmlVar.a();
        byte b2 = 0;
        ArrayList arrayList = null;
        if (!qp6.a.contains(dmlVar)) {
            try {
                ArrayList arrayListF = iz4.f(new aml(b2));
                arrayListF.addAll(dmlVar.a());
                arrayList = arrayListF;
            } catch (Throwable th) {
                qp6.a(dmlVar, th);
            }
        }
        dml dmlVar2 = a;
        if (!qp6.a.contains(dmlVar2)) {
            try {
                HashMap map = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new aml((byte) 2));
                ArrayList arrayList3 = b;
                map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.FEED_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.LIKE_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList2);
                map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList2);
                map.put("com.facebook.platform.action.request.CAMERA_EFFECT", arrayList);
                map.put("com.facebook.platform.action.request.SHARE_STORY", arrayList3);
            } catch (Throwable th2) {
                qp6.a(dmlVar2, th2);
            }
        }
        c = new AtomicBoolean(false);
        d = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    public static final int b(TreeSet treeSet, int i, int[] iArr) {
        if (qp6.a.contains(dml.class)) {
            return 0;
        }
        if (treeSet != null) {
            try {
                int length = iArr.length - 1;
                Iterator itDescendingIterator = treeSet.descendingIterator();
                int iMax = -1;
                while (itDescendingIterator.hasNext()) {
                    Integer num = (Integer) itDescendingIterator.next();
                    num.getClass();
                    iMax = Math.max(iMax, num.intValue());
                    while (length >= 0 && iArr[length] > num.intValue()) {
                        length--;
                    }
                    if (length < 0) {
                        break;
                    }
                    if (iArr[length] == num.intValue()) {
                        if (length % 2 != 0) {
                            break;
                        }
                        return Math.min(iMax, i);
                    }
                }
            } catch (Throwable th) {
                qp6.a(dml.class, th);
                return 0;
            }
        }
        return -1;
    }

    public static final Intent d(Context context) {
        if (!qp6.a.contains(dml.class)) {
            try {
                context.getClass();
                Iterator it = b.iterator();
                while (it.hasNext()) {
                    Intent intentAddCategory = new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(((cml) it.next()).c()).addCategory("android.intent.category.DEFAULT");
                    if (qp6.a.contains(dml.class) || intentAddCategory == null) {
                        intentAddCategory = null;
                    } else {
                        try {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intentAddCategory, 0);
                            if (resolveInfoResolveService != null) {
                                HashSet hashSet = a9c.a;
                                String str = resolveInfoResolveService.serviceInfo.packageName;
                                str.getClass();
                                if (!a9c.a(context, str)) {
                                }
                            }
                        } catch (Throwable th) {
                            qp6.a(dml.class, th);
                        }
                        intentAddCategory = null;
                    }
                    if (intentAddCategory != null) {
                        return intentAddCategory;
                    }
                }
            } catch (Throwable th2) {
                qp6.a(dml.class, th2);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048 A[Catch: all -> 0x0093, TryCatch #1 {all -> 0x0093, blocks: (B:5:0x000c, B:24:0x0048, B:26:0x0064, B:35:0x008f, B:34:0x008b, B:38:0x0095, B:40:0x009a, B:21:0x0041, B:9:0x001b, B:11:0x0025, B:13:0x002b, B:19:0x003c, B:17:0x0034, B:29:0x0070, B:31:0x0082), top: B:47:0x000c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0064 A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #1 {all -> 0x0093, blocks: (B:5:0x000c, B:24:0x0048, B:26:0x0064, B:35:0x008f, B:34:0x008b, B:38:0x0095, B:40:0x009a, B:21:0x0041, B:9:0x001b, B:11:0x0025, B:13:0x002b, B:19:0x003c, B:17:0x0034, B:29:0x0070, B:31:0x0082), top: B:47:0x000c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #2 {all -> 0x008a, blocks: (B:29:0x0070, B:31:0x0082), top: B:49:0x0070, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #1 {all -> 0x0093, blocks: (B:5:0x000c, B:24:0x0048, B:26:0x0064, B:35:0x008f, B:34:0x008b, B:38:0x0095, B:40:0x009a, B:21:0x0041, B:9:0x001b, B:11:0x0025, B:13:0x002b, B:19:0x003c, B:17:0x0034, B:29:0x0070, B:31:0x0082), top: B:47:0x000c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public static final Intent e(Intent intent, Bundle bundle, FacebookException facebookException) {
        String stringExtra;
        UUID uuidFromString;
        Intent intent2;
        Bundle bundle2;
        Bundle bundle3;
        Set set = qp6.a;
        if (!set.contains(dml.class)) {
            try {
                intent.getClass();
                if (set.contains(dml.class)) {
                    uuidFromString = null;
                    if (uuidFromString != null) {
                        intent2 = new Intent();
                        intent2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", j(intent));
                        bundle2 = new Bundle();
                        bundle2.putString("action_id", uuidFromString.toString());
                        if (facebookException != null) {
                            if (qp6.a.contains(dml.class)) {
                                bundle3 = null;
                                bundle2.putBundle("error", bundle3);
                            } else {
                                try {
                                    bundle3 = new Bundle();
                                    bundle3.putString("error_description", facebookException.toString());
                                    if (facebookException instanceof FacebookOperationCanceledException) {
                                        bundle3.putString("error_type", "UserCanceled");
                                    }
                                } catch (Throwable th) {
                                    qp6.a(dml.class, th);
                                    bundle3 = null;
                                }
                                bundle2.putBundle("error", bundle3);
                            }
                        }
                        intent2.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
                        if (bundle != null) {
                            intent2.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
                        }
                        return intent2;
                    }
                } else {
                    try {
                        if (k(j(intent))) {
                            Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                            stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
                        } else {
                            stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
                        }
                        if (stringExtra != null) {
                            try {
                                uuidFromString = UUID.fromString(stringExtra);
                            } catch (IllegalArgumentException unused) {
                                uuidFromString = null;
                            }
                            if (uuidFromString != null) {
                                intent2 = new Intent();
                                intent2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", j(intent));
                                bundle2 = new Bundle();
                                bundle2.putString("action_id", uuidFromString.toString());
                                if (facebookException != null) {
                                    if (qp6.a.contains(dml.class)) {
                                        bundle3 = null;
                                        bundle2.putBundle("error", bundle3);
                                    } else {
                                        bundle3 = new Bundle();
                                        bundle3.putString("error_description", facebookException.toString());
                                        if (facebookException instanceof FacebookOperationCanceledException) {
                                            bundle3.putString("error_type", "UserCanceled");
                                        }
                                        bundle2.putBundle("error", bundle3);
                                    }
                                }
                                intent2.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
                                if (bundle != null) {
                                    intent2.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
                                }
                                return intent2;
                            }
                        } else {
                            uuidFromString = null;
                            if (uuidFromString != null) {
                                intent2 = new Intent();
                                intent2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", j(intent));
                                bundle2 = new Bundle();
                                bundle2.putString("action_id", uuidFromString.toString());
                                if (facebookException != null) {
                                    if (qp6.a.contains(dml.class)) {
                                        bundle3 = null;
                                        bundle2.putBundle("error", bundle3);
                                    } else {
                                        bundle3 = new Bundle();
                                        bundle3.putString("error_description", facebookException.toString());
                                        if (facebookException instanceof FacebookOperationCanceledException) {
                                            bundle3.putString("error_type", "UserCanceled");
                                        }
                                        bundle2.putBundle("error", bundle3);
                                    }
                                }
                                intent2.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
                                if (bundle != null) {
                                    intent2.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
                                }
                                return intent2;
                            }
                        }
                    } catch (Throwable th2) {
                        qp6.a(dml.class, th2);
                    }
                }
            } catch (Throwable th3) {
                qp6.a(dml.class, th3);
                return null;
            }
        }
        return null;
    }

    public static final int h() {
        if (qp6.a.contains(dml.class)) {
            return 0;
        }
        try {
            return d[0].intValue();
        } catch (Throwable th) {
            qp6.a(dml.class, th);
            return 0;
        }
    }

    public static final Bundle i(Intent intent) {
        if (qp6.a.contains(dml.class)) {
            return null;
        }
        try {
            intent.getClass();
            return !k(j(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            qp6.a(dml.class, th);
            return null;
        }
    }

    public static final int j(Intent intent) {
        if (qp6.a.contains(dml.class)) {
            return 0;
        }
        try {
            intent.getClass();
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            qp6.a(dml.class, th);
            return 0;
        }
    }

    public static final boolean k(int i) {
        if (qp6.a.contains(dml.class)) {
            return false;
        }
        try {
            return w52.t(Integer.valueOf(i), d) && i >= 20140701;
        } catch (Throwable th) {
            qp6.a(dml.class, th);
            return false;
        }
    }

    public static final void l() {
        if (qp6.a.contains(dml.class)) {
            return;
        }
        try {
            if (c.compareAndSet(false, true)) {
                y8c.c().execute(new en1((byte) 3));
            }
        } catch (Throwable th) {
            qp6.a(dml.class, th);
        }
    }

    public final ArrayList a() {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            return iz4.f(new aml((byte) 1), new aml((byte) 3));
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    public final Intent c(cml cmlVar, String str, Collection collection, String str2, boolean z, dl8 dl8Var, String str3, String str4, boolean z2, String str5, boolean z3, eij eijVar, boolean z4, boolean z5, String str6) {
        if (!qp6.a.contains(this)) {
            try {
                String strB = cmlVar.b();
                if (strB != null) {
                    Intent intentPutExtra = new Intent().setClassName(cmlVar.c(), strB).putExtra("client_id", str);
                    intentPutExtra.getClass();
                    y8c y8cVar = y8c.a;
                    intentPutExtra.putExtra("facebook_sdk_version", "15.0.2");
                    if (!(collection == null || collection.isEmpty())) {
                        intentPutExtra.putExtra(Action.SCOPE_ATTRIBUTE, TextUtils.join(",", collection));
                    }
                    if (!bb20.c0(str2)) {
                        intentPutExtra.putExtra("e2e", str2);
                    }
                    intentPutExtra.putExtra("state", str3);
                    intentPutExtra.putExtra("response_type", cmlVar.d());
                    intentPutExtra.putExtra("nonce", str6);
                    intentPutExtra.putExtra("return_scopes", "true");
                    if (z) {
                        intentPutExtra.putExtra("default_audience", dl8Var.getNativeProtocolAudience());
                    }
                    intentPutExtra.putExtra("legacy_override", y8c.d());
                    intentPutExtra.putExtra("auth_type", str4);
                    if (z2) {
                        intentPutExtra.putExtra("fail_on_logged_out", true);
                    }
                    intentPutExtra.putExtra("messenger_page_id", str5);
                    intentPutExtra.putExtra("reset_messenger_state", z3);
                    if (z4) {
                        intentPutExtra.putExtra("fx_app", eijVar.toString());
                    }
                    if (z5) {
                        intentPutExtra.putExtra("skip_dedupe", true);
                    }
                    return intentPutExtra;
                }
            } catch (Throwable th) {
                qp6.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final TreeSet f(cml cmlVar) {
        Uri uri;
        Throwable th;
        Cursor cursor;
        ProviderInfo providerInfoResolveContentProvider;
        Cursor cursorQuery;
        Set set = qp6.a;
        if (set.contains(this)) {
            return null;
        }
        try {
            TreeSet treeSet = new TreeSet();
            ContentResolver contentResolver = y8c.a().getContentResolver();
            String[] strArr = {"version"};
            if (set.contains(this)) {
                uri = null;
            } else {
                try {
                    Uri uri2 = Uri.parse("content://" + cmlVar.c() + ".provider.PlatformProvider/versions");
                    uri2.getClass();
                    uri = uri2;
                } catch (Throwable th2) {
                    qp6.a(this, th2);
                    uri = null;
                }
            }
            try {
                try {
                    providerInfoResolveContentProvider = y8c.a().getPackageManager().resolveContentProvider(Intrinsics.j(".provider.PlatformProvider", cmlVar.c()), 0);
                } catch (RuntimeException e) {
                    Log.e("dml", "Failed to query content resolver.", e);
                    providerInfoResolveContentProvider = null;
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        try {
                            try {
                                cursorQuery = contentResolver.query(uri, strArr, null, null, null);
                            } catch (IllegalArgumentException unused) {
                                Log.e("dml", "Failed to query content resolver.");
                                cursorQuery = null;
                            }
                        } catch (NullPointerException unused2) {
                            Log.e("dml", "Failed to query content resolver.");
                            cursorQuery = null;
                        }
                    } catch (SecurityException unused3) {
                        Log.e("dml", "Failed to query content resolver.");
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("version"))));
                            } catch (Throwable th3) {
                                cursor = cursorQuery;
                                th = th3;
                                if (cursor == null) {
                                    throw th;
                                }
                                cursor.close();
                                throw th;
                            }
                        }
                    }
                } else {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return treeSet;
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
            }
        } catch (Throwable th5) {
            qp6.a(this, th5);
            return null;
        }
    }

    public final ad2 g(List list, int[] iArr) {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            l();
            if (list == null) {
                return scj.w();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cml cmlVar = (cml) it.next();
                TreeSet treeSet = cmlVar.a;
                if (treeSet == null || !Boolean.valueOf(treeSet.isEmpty()).equals(Boolean.FALSE)) {
                    cmlVar.a(false);
                }
                int iB = b(cmlVar.a, h(), iArr);
                if (iB != -1) {
                    return scj.v(iB);
                }
            }
            return scj.w();
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }
}
